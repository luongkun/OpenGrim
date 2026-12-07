package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/h0  (readable: Criticals)
// module: Criticals
public class h0 extends xC implements CEW {

    private bZ X; // La/bZ;
    private ri A; // La/ri;
    private ri D; // La/ri;
    private ri h; // La/ri;
    private ri E; // La/ri;
    private ri V; // La/ri;
    private bJ R; // La/bJ;
    private AQ c; // La/AQ;
    private AQ n; // La/AQ;
    private AQ j; // La/AQ;
    private bN F; // La/bN;
    private AI G; // La/AI;
    private AQ b; // La/AQ;
    private AQ k; // La/AQ;
    private AQ Z; // La/AQ;
    private bN O; // La/bN;
    private AI f; // La/AI;
    private AQ r; // La/AQ;
    private AQ J; // La/AQ;
    private AQ M; // La/AQ;
    private bN u; // La/bN;
    private AI L; // La/AI;
    private AQ q; // La/AQ;
    private AQ z; // La/AQ;
    private AQ N; // La/AQ;
    private bN o; // La/bN;
    private AI I; // La/AI;
    private AQ S; // La/AQ;
    private AQ l; // La/AQ;
    private AQ U; // La/AQ;
    private bN d; // La/bN;
    private AI v; // La/AI;
    private vY[] a; // [La/vY;
    private aZ p; // La/aZ;
    private X s; // La/X;
    private nI w; // La/nI;
    private int g; // I
    private static long ab; // J
    private static String[] cb; // [Ljava/lang/String;
    private static ConcurrentMap db; // Ljava/util/concurrent/ConcurrentMap;
    private static Map fb; // Ljava/util/Map;
    private static long[] gb; // [J
    private static ConcurrentMap hb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map ib; // Ljava/util/Map;
    private static Object[] kb; // [Ljava/lang/Object;
    private static String[] lb; // [Ljava/lang/String;

    public h0() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef394d3b70  (()V)
    // lift confidence: low
    public void W() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v46;
            long v48;
            long v50;
            long v57;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
            long v98;
            long v103;
            long v112;
            long v114;
            long v120;
            long v124;
            long v125;
            long v127;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            byte v143;
            long v145;
            long v146;
            long v148;
            long v150;
            long v157;
            long v159;
            long v166;
            long v172;
            long v176;
            long v178;
            long v179;
            long v184;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v215;
            long v220;
            long v221;
            long v225;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v260;
            long v266;
            long v272;
            long v279;
            long v285;
            long v286;
            long v287;
            long v290;

        v7 = h0.ab ^ 0x2D7CBF9D647F;
        if (((int)(NativeSupport.raw(49242, v285))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "P";
            v76[2] = v74;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 49242, v82);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v286 = v19.intValue();
        v287 = v286;
        if (v286 != 0) {
            if (xC.class == 0) {
                // goto LABEL_116;
            }
            if (xC.class == 0) {
                // goto LABEL_116;
            }
            if (self.W == 0) {
                // goto LABEL_116;
            }
            if (self != 0) {
                super.W();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                // label LABEL_24:
                if (self.w == 0) {
                    return;
                }
                // goto LABEL_29;
                // goto LABEL_116;
                v124 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_24;
                // label LABEL_116:
                v125 = NativeSupport.exceptionOccurred();
                // goto LABEL_117;
            } else {
                v124 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_116;
            }
            v125 = NativeSupport.raw(a1);
            // label LABEL_117:
            v127 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                    v143 = v125 instanceof Pl;
                    // label LABEL_192:
                    if (v143 == 0) {
                        // goto LABEL_207;
                    }
                    // label LABEL_194:
                    if (((int)(NativeSupport.raw(49249, v285))) == 0) {
                        v227 = Object.lookup();
                        return;
                        v229 = new Class[3];
                        v229[0] = MethodHandles.Lookup.class;
                        v229[1] = String.class;
                        v229[2] = MethodType.class;
                        v236 = MethodType.methodType();
                        return;
                        v227.findStatic();
                        return;
                        v241 = new Class[3];
                        v241[0] = Object.class;
                        v241[1] = Long.TYPE;
                        v241[2] = Long.TYPE;
                        v250 = MethodType.methodType();
                        v252 = new Object[3];
                        v252[0] = v227;
                        v252[1] = "P";
                        v252[2] = v250;
                        v285 = InternalUtil.invokeMethodHandle();
                        v285 = InternalUtil.spreadOf();
                        v120 = NewGlobalRef(v285);
                        // label LABEL_236:
                        v285 = sub_46EF4360ED20(a1, 49249, v120);
                    }
                    // label LABEL_195:
                    v215 = new Object[3];
                    v215[0] = v125;
                    v220 = Long.valueOf();
                    v215[1] = v220;
                    v221 = Long.valueOf();
                    v215[2] = v221;
                    v225 = InternalUtil.invokeSpread();
                    if (v225 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_259;
                }
                if (((int)(NativeSupport.raw(49246, v285))) != 0) {
                    // label LABEL_120:
                    v130 = env;
                    v131 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v131[0] = v125;
                    v137 = Long.valueOf();
                    v131[1] = v137;
                    v138 = Long.valueOf();
                    v131[2] = v138;
                    v142 = InternalUtil.invokeSpread();
                    if (v142 != 0) {
                        Throw();
                    } else {
                        v260 = env;
                        if (NullPointerException.class == 0) {
                            v146 = NativeSupport.raw(a1);
                            // goto LABEL_190;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_139;
                    // goto LABEL_189;
                }
                // label LABEL_139:
                v146 = NativeSupport.exceptionOccurred();
                // label LABEL_190:
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_206;
                }
                v143 = NativeSupport.raw(a1, v146, Pl.class);
                // goto LABEL_192;
                v130 = env;
                if (Class.class == 0) {
                    // goto LABEL_189;
                }
                v186 = NativeSupport.raw(a1, 3, Class.class, 0);
                v130 = env;
                // label LABEL_189:
                v146 = NativeSupport.raw(a1);
                // goto LABEL_190;
                NativeSupport.raw(a1, v186, 2, v189);
                if (methodType == 0) {
                    // goto LABEL_139;
                }
                v193 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_139;
                }
                // goto LABEL_139;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_139;
                }
                v195 = env;
                if (self.findStatic == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_190;
                }
                v279 = NativeSupport.raw(a1, "c");
                v145.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_139;
                }
                v200 = env;
                v201 = NativeSupport.raw(a1, 3, Class.class, 0, v279, v193, MethodHandles.Lookup.class, v285);
                v200 = env;
                NativeSupport.raw(a1, v201, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_188;
                }
                v206 = env;
                if (Long.TYPE == 0) {
                    v212 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v201[1] = v208;
                v201[2] = Long.TYPE;
                // label LABEL_188:
                // label LABEL_270:
                if ((v212 instanceof Pl) == 0) {
                    Throw(v212);
                    return;
                }
                // goto LABEL_194;
                v200 = env;
                v266 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
                v266[0] = v145;
                v266[1] = "P";
                v266[2] = v211;
                v285 = InternalUtil.invokeMethodHandle();
                v285 = InternalUtil.spreadOf();
                v272 = NewGlobalRef(v285);
                v285 = sub_46EF4360ED20(a1, 49246, v272);
                // goto LABEL_120;
                // goto LABEL_188;
                v212 = NativeSupport.raw(a1);
                // goto LABEL_270;
                v85 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_207;
        }
        // label LABEL_29:
        if (self == 0) {
            v46 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_82;
        }
        if (self.w == 0) {
            // goto LABEL_82;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (((int)(NativeSupport.raw(49250, v285))) != 0) {
            // goto LABEL_34;
        }
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        if (lookup == 0) {
            // goto LABEL_82;
        }
        v148 = Object.lookup();
        // goto LABEL_82;
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_241;
        }
        v150 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_241;
        }
        NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
        v28 = env;
        if (String.class == 0) {
            // goto LABEL_241;
        }
        NativeSupport.raw(a1, v150, 1, String.class);
        v28 = env;
        if (MethodType.class == 0) {
            // goto LABEL_241;
        }
        NativeSupport.raw(a1, v150, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_82;
        }
        v157 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v159 = env;
        if (self.findStatic == 0) {
            v84 = NativeSupport.raw(a1);
            // label LABEL_83:
            v87 = env;
            if ((NativeSupport.raw(a1, v84, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(49252, v285))) != 0) {
                    // goto LABEL_195;
                }
                v89 = Object.lookup();
                return;
                v91 = new Class[3];
                v91[0] = MethodHandles.Lookup.class;
                v91[1] = String.class;
                v91[2] = MethodType.class;
                v98 = MethodType.methodType();
                return;
                v89.findStatic();
                return;
                v103 = new Class[3];
                v103[0] = Object.class;
                v103[1] = Long.TYPE;
                v103[2] = Long.TYPE;
                v112 = MethodType.methodType();
                v114 = new Object[3];
                v114[0] = v89;
                v114[1] = "P";
                v114[2] = v112;
                v285 = InternalUtil.invokeMethodHandle();
                v285 = InternalUtil.spreadOf();
                v120 = NewGlobalRef(v285);
                // goto LABEL_236;
            }
            // label LABEL_207:
            Throw(v84);
            return;
            // label LABEL_206:
            NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, "c");
        v148.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Boolean.class == 0) {
            // goto LABEL_82;
        }
        v46 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_169;
        }
        v290 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_241;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_241;
        }
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        v46 = env;
        if (Long.TYPE == 0) {
            // label LABEL_169:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_83;
        }
        v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v172;
        v166[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_82;
        }
        v176 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_241;
        }
        v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166, v157);
        v178[0] = v148;
        v179 = &aBxes[3];
        v178[1] = v179;
        v178[2] = v176;
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_82;
        }
        v285 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_82;
        }
        v285 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v184 = NewGlobalRef(v285);
        v285 = sub_46EF4360ED20(a1, 49250, v184);
        // label LABEL_34:
        v28 = env;
        if (Object.class == 0) {
            // label LABEL_241:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_83;
        }
        v29 = NativeSupport.raw(a1, 3, Object.class, 0);
        v29[0] = 0xE2AEDC78AC698945;
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_82;
        }
        v35 = Long.valueOf();
        v29[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v36 = Long.valueOf();
        v29[2] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_82;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Boolean.class == 0) {
            // goto LABEL_82;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_82;
        }
        v287 = (int)(v40.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (v287 != 0) {
            v46 = env;
            v287 = NativeSupport.raw(a1, K3.class, K3.T);
            // goto LABEL_251;
            // goto LABEL_82;
            // goto LABEL_169;
            // label LABEL_82:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_83;
        }
        // label LABEL_251:
        if (v84 != 0) {
            v84.A(&K3.F);
            self.w = 0;
            return;
        }
        // label LABEL_259:
    }

    // native EA: 0x46ef394d6f90  ((La/Yr;)V)
    // lift confidence: low
    public void B(Yr arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v24;
            long v26;
            long v33;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v64;
            long v68;
            long v69;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            byte v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v106;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v140;
            long v142;
            long v149;
            long v151;
            long v156;
            long v157;
            long v162;
            long v164;
            long v167;
            long v168;
            long v173;
            long v179;
            long v184;
            long v188;
            long v189;
            long v190;

        v7 = h0.ab ^ 0x53AA5AB7142D;
        if (((int)(NativeSupport.raw(49255, v188))) == 0) {
            v24 = Object.lookup();
            return;
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v33 = MethodType.methodType();
            v24.findStatic();
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v24;
            v52[1] = "P";
            v52[2] = v50;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 49255, v58);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v189 = v19.intValue();
        v190 = v189;
        if (v189 != 0) {
            // goto LABEL_18;
        }
        // goto LABEL_50;
        v68 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_72:
            v69 = NativeSupport.exceptionOccurred();
            // goto LABEL_73;
        }
        // label LABEL_50:
        if (self.w == 0) {
            return;
        }
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_95:
                v91 = NativeSupport.exceptionOccurred();
                // label LABEL_96:
                v93 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_113;
                }
                v88 = NativeSupport.raw(a1, v91, Pl.class);
                // goto LABEL_98;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_95;
        }
        if (self.w == 0) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (K3.class == 0) {
            // goto LABEL_95;
        }
        if (K3.class == 0) {
            // goto LABEL_95;
        }
        v64 = env;
        if (K3.F == 0) {
            // goto LABEL_169;
        }
        v190 = NativeSupport.raw(a1, K3.class, K3.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (nI.class == 0) {
            // goto LABEL_95;
        }
        if (self.A == 0) {
            // goto LABEL_95;
        }
        if (self.w != 0) {
            self.w.A(v190);
            // label LABEL_18:
            self.w = 0;
            return;
            // goto LABEL_95;
        }
        // label LABEL_167:
        v64 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_95;
        // label LABEL_169:
        v91 = NativeSupport.raw(a1);
        // goto LABEL_96;
        // goto LABEL_72;
        v69 = NativeSupport.raw(a1);
        // label LABEL_73:
        v72 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_90:
            // goto LABEL_113;
        }
        if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
            v88 = v69 instanceof Pl;
            // label LABEL_98:
            if (v88 != 0) {
                // goto LABEL_100;
            }
            // label LABEL_113:
            v106 = env;
            // goto LABEL_114;
        }
        if (((int)(NativeSupport.raw(49257, v188))) != 0) {
            // label LABEL_76:
            v75 = env;
            v76 = NativeSupport.raw(a1, 3, Object.class, 0);
            v76[0] = v69;
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_95;
            }
            v82 = Long.valueOf();
            v76[1] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v83 = Long.valueOf();
            v76[2] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_95;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_95;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_95;
            }
            v87 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (v87 == 0) {
                // goto LABEL_167;
            }
            Throw();
            // goto LABEL_95;
            // label LABEL_163:
            v91 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        if (lookup == 0) {
            // goto LABEL_95;
        }
        v90 = Object.lookup();
        // goto LABEL_95;
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_163;
        }
        v142 = NativeSupport.raw(a1, 3, Class.class, 0);
        v75 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
        v75 = env;
        if (String.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v142, 1, String.class);
        v75 = env;
        if (MethodType.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v142, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v149 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        // goto LABEL_95;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v151 = env;
        if (self.findStatic == 0) {
            v91 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        v184 = NativeSupport.raw(a1, "c");
        v90.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_90;
        }
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_182;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0, v184, v149, MethodHandles.Lookup.class, v188);
        v156 = env;
        if (Object.class == 0) {
            // goto LABEL_182;
        }
        NativeSupport.raw(a1, v157, 0, Object.class);
        v162 = env;
        if (Long.TYPE == 0) {
            v168 = NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v157[1] = v164;
        v157[2] = Long.TYPE;
        v167 = MethodType.methodType();
        v156 = env;
        v173 = NativeSupport.raw(a1, 3, Object.class, 0, v157);
        v173[0] = v90;
        v173[1] = "P";
        v173[2] = v167;
        v188 = InternalUtil.invokeMethodHandle();
        v188 = InternalUtil.spreadOf();
        v179 = NewGlobalRef(v188);
        v188 = sub_46EF4360ED20(a1, 49257, v179);
        // goto LABEL_76;
        // goto LABEL_162;
        // label LABEL_182:
        v168 = NativeSupport.raw(a1);
        // goto LABEL_183;
        // label LABEL_162:
        v168 = NativeSupport.exceptionOccurred();
        // label LABEL_183:
        if ((v168 instanceof Pl) == 0) {
            v106 = env;
            // goto LABEL_114;
        }
        // label LABEL_100:
        if (((int)(NativeSupport.raw(49261, v188))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            return;
            v109.findStatic();
            return;
            v123 = new Class[3];
            v123[0] = Object.class;
            v123[1] = Long.TYPE;
            v123[2] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v109;
            v134[1] = "P";
            v134[2] = v132;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 49261, v140);
        }
        v95 = new Object[3];
        v95[0] = v168;
        v100 = Long.valueOf();
        v95[1] = v100;
        v101 = Long.valueOf();
        v95[2] = v101;
        v105 = InternalUtil.invokeSpread();
        if (v105 != 0) {
            v106 = env;
            // label LABEL_114:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef394d90b0  ((La/JL;)V)
    // lift confidence: low
    public void o(JL arg0) {
        // lifter exception
        throw new UnsupportedOperationException("native lift failed");
    }

    // native EA: 0x46ef39502350  (()Z)
    // lift confidence: low
    public boolean t() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v43;
            long v44;
            long v45;
            long v48;
            long v50;
            long v52;
            long v59;
            long v64;
            long v73;
            long v75;
            long v81;
            long v85;
            long v87;
            long v94;
            long v102;
            long v108;
            long v111;
            long v113;
            long v119;
            long v122;
            long v123;
            long v129;
            long v130;
            long v134;
            long v137;
            long v138;
            long v142;
            long v143;
            long v149;
            long v150;
            long v154;
            long v155;
            long v157;
            long v158;
            long v161;
            long v164;
            long v165;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            byte v185;
            long v187;
            long v188;
            long v190;
            long v194;
            long v195;
            long v199;
            boolean v201;
            long v206;
            long v207;
            long v208;
            long v211;
            long v212;
            long v214;
            long v216;
            long v217;
            long v224;
            long v228;
            long v234;
            long v236;
            long v237;
            long v242;
            long v246;
            long v248;
            long v249;
            long v254;
            long v256;
            long v259;
            long v263;
            long v265;
            long v271;
            long v272;
            long v277;
            long v279;
            long v282;
            long v283;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v317;
            long v321;
            long v322;
            long v326;
            long v329;
            long v333;
            long v335;
            long v341;
            long v342;
            long v347;
            long v349;
            long v352;
            long v353;
            long v356;
            long v361;
            long v362;
            long v366;
            long v367;
            long v370;
            long v372;
            long v379;
            long v384;
            long v393;
            long v395;
            long v401;
            long v405;
            long v411;
            long v413;
            long v419;
            long v421;
            long v427;
            long v431;
            long v433;
            long v434;
            long v439;
            long v443;
            long v448;
            long v449;
            long v453;
            long v456;
            long v458;
            long v459;
            long v465;
            long v469;
            long v474;
            long v476;
            long v477;
            long v481;
            long v485;
            long v487;
            long v488;
            long v493;
            long v495;
            long v502;
            long v507;
            long v516;
            long v518;
            long v525;
            long v527;
            long v530;
            long v536;
            long v540;
            long v541;
            long v548;
            long v550;
            long v556;
            long v560;
            long v562;
            long v569;
            long v574;
            long v583;
            long v585;
            long v591;
            long v595;
            long v597;
            long v601;
            long v604;
            long v615;
            Object[] v616 = new Object[4];
            long v617;
            long v618;
            long v620;

        v8 = h0.ab ^ 0x3E9C21AA5DA8;
        if (((int)(NativeSupport.raw(49263, v617))) == 0) {
            v85 = Object.lookup();
            return false;
            v87 = new Class[3];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v94 = MethodType.methodType();
            v85.findStatic();
            v102 = new Class[2];
            v108 = GetStaticObjectField(Long.class);
            v102[0] = v108;
            v102[1] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v85;
            v113[1] = "P";
            v113[2] = v111;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 49263, v119);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v615 = v20.intValue();
        if (v615 != 0) {
            // goto LABEL_19;
            // label LABEL_124:
            v137 = env;
            if (NullPointerException.class == 0) {
                v138 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_126:
                v138 = NativeSupport.exceptionOccurred();
                // label LABEL_127:
                v48 = env;
                if (Pl.class == 0) {
                    // goto LABEL_516;
                }
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    // goto LABEL_517;
                }
                // goto LABEL_129;
            }
            // label LABEL_19:
            if (v615 != 0) {
                // goto LABEL_23;
            }
            if (((int)(NativeSupport.raw(49267, v617))) != 0) {
                // label LABEL_179:
                v187 = env;
                if (Object.class == 0) {
                    v401 = NativeSupport.raw(a1);
                    // label LABEL_365:
                    v161 = env;
                    if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                        if ((v401 instanceof Pl) == 0) {
                            // goto LABEL_517;
                        }
                        // label LABEL_259:
                        // goto LABEL_260;
                    }
                    // label LABEL_129:
                    if (((int)(NativeSupport.raw(49268, v617))) != 0) {
                        // goto LABEL_130;
                    }
                    // label LABEL_154:
                    v165 = NativeSupport.exceptionOccurred();
                    // label LABEL_257:
                    v48 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_516;
                    }
                    if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                        // goto LABEL_517;
                    }
                    // goto LABEL_259;
                    v142 = env;
                    if (Class.class == 0) {
                        // goto LABEL_256;
                    }
                    v256 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v142 = env;
                    // label LABEL_256:
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_257;
                    NativeSupport.raw(a1, v256, 2, v259);
                    if (methodType == 0) {
                        // goto LABEL_154;
                    }
                    v263 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    // goto LABEL_154;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_154;
                    }
                    v265 = env;
                    if (self.findStatic == 0) {
                        v165 = NativeSupport.raw(a1);
                        // goto LABEL_257;
                    }
                    v601 = NativeSupport.raw(a1, "c");
                    v164.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    v271 = env;
                    v272 = NativeSupport.raw(a1, 3, Class.class, 0, v601, v263);
                    v271 = env;
                    NativeSupport.raw(a1, v272, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_255:
                        v283 = NativeSupport.exceptionOccurred();
                        // goto LABEL_503;
                    }
                    v277 = env;
                    if (Long.TYPE == 0) {
                        v283 = NativeSupport.raw(a1);
                        // goto LABEL_503;
                    }
                    v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v272[1] = v279;
                    v272[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_255;
                    }
                    v282 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_255;
                    }
                    v271 = env;
                    v530 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
                    v530[0] = v164;
                    v530[1] = "P";
                    v530[2] = v282;
                    v617 = InternalUtil.invokeMethodHandle();
                    v617 = InternalUtil.spreadOf();
                    v536 = NewGlobalRef(v617);
                    v617 = sub_46EF4360ED20(a1, 49268, v536);
                    // label LABEL_130:
                    v142 = env;
                    v143 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v143[0] = v401;
                    v149 = Long.valueOf();
                    v143[1] = v149;
                    v150 = Long.valueOf();
                    v143[2] = v150;
                    v154 = InternalUtil.invokeSpread();
                    if (v154 != 0) {
                        Throw();
                    } else {
                        v525 = env;
                        if (NullPointerException.class == 0) {
                            v165 = NativeSupport.raw(a1);
                            // goto LABEL_257;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_154;
                    // goto LABEL_256;
                    // goto LABEL_255;
                    v283 = NativeSupport.raw(a1);
                    // label LABEL_503:
                    if ((v283 instanceof Pl) != 0) {
                        // label LABEL_260:
                        if (((int)(NativeSupport.raw(49269, v617))) == 0) {
                            v286 = Object.lookup();
                            return false;
                            v288 = new Class[3];
                            v288[0] = MethodHandles.Lookup.class;
                            v288[1] = String.class;
                            v288[2] = MethodType.class;
                            v295 = MethodType.methodType();
                            return false;
                            v286.findStatic();
                            return false;
                            v300 = new Class[3];
                            v300[0] = Object.class;
                            v300[1] = Long.TYPE;
                            v300[2] = Long.TYPE;
                            v309 = MethodType.methodType();
                            v311 = new Object[3];
                            v311[0] = v286;
                            v311[1] = "P";
                            v311[2] = v309;
                            v617 = InternalUtil.invokeMethodHandle();
                            v617 = InternalUtil.spreadOf();
                            v317 = NewGlobalRef(v617);
                            // label LABEL_361:
                            v617 = sub_46EF4360ED20(a1, 49269, v317);
                            // goto LABEL_322;
                        }
                        // goto LABEL_322;
                    }
                    // label LABEL_529:
                    v367 = env;
                    // goto LABEL_518;
                    // goto LABEL_477;
                    // label LABEL_369:
                    NativeSupport.raw(a1);
                    // label LABEL_370:
                    // goto LABEL_517;
                }
                v188 = NativeSupport.raw(a1, 3, Object.class, 0);
                v188[0] = v283;
                // label LABEL_363:
                v401 = NativeSupport.exceptionOccurred();
                // goto LABEL_365;
                v194 = v190.method();
                v188[1] = v194;
                v195 = InternalUtil.class.method();
                v188[2] = v195;
                v199 = InternalUtil.invokeSpread();
                v615 = (int)(v199.booleanValue());
                v201 = ((int)v615) == 0;
                if (!v201) {
                    v206 = env;
                    if (Long.valueOf == 0) {
                        v208 = NativeSupport.raw(a1);
                        // goto LABEL_201;
                    }
                    v207 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] h0.ab ^ 0x13F1D061D3B4[0] = /*value unresolved*/ null;
                    if (self != 0) {
                        v615 = self.M(h0.ab ^ 0x13F1D061D3B4);
                        return false;
                    } else {
                        v597 = env;
                        if (NullPointerException.class == 0) {
                            v208 = NativeSupport.raw(a1);
                            // goto LABEL_201;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v208 = NativeSupport.exceptionOccurred();
                    // label LABEL_201:
                    v48 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_516;
                    }
                    if ((NativeSupport.raw(a1, v208, Pl.class)) == 0) {
                        // goto LABEL_517;
                    }
                    // goto LABEL_259;
                }
                // goto LABEL_489;
                v540 = env;
                if (NullPointerException.class == 0) {
                    v541 = NativeSupport.raw(a1);
                    // label LABEL_508:
                    v48 = env;
                    if ((NativeSupport.raw(a1, v541, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(49270, v617))) == 0) {
                            v560 = Object.lookup();
                            return false;
                            v562 = new Class[3];
                            v562[0] = MethodHandles.Lookup.class;
                            v562[1] = String.class;
                            v562[2] = MethodType.class;
                            v569 = MethodType.methodType();
                            return false;
                            v560.findStatic();
                            return false;
                            v574 = new Class[3];
                            v574[0] = Object.class;
                            v574[1] = Long.TYPE;
                            v574[2] = Long.TYPE;
                            v583 = MethodType.methodType();
                            v585 = new Object[3];
                            v585[0] = v560;
                            v585[1] = "P";
                            v585[2] = v583;
                            v617 = InternalUtil.invokeMethodHandle();
                            v617 = InternalUtil.spreadOf();
                            v591 = NewGlobalRef(v617);
                            v617 = sub_46EF4360ED20(a1, 49270, v591);
                        }
                        v443 = new Object[3];
                        v443[0] = v541;
                        v548 = Long.valueOf();
                        v443[1] = v548;
                        // label LABEL_405:
                        v449 = Long.valueOf();
                        v443[2] = v449;
                        v453 = InternalUtil.invokeSpread();
                        if (v453 == 0) {
                            // label LABEL_472:
                            return false;
                        }
                        // label LABEL_332:
                        v367 = env;
                        // label LABEL_518:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_517;
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_489:
                // label LABEL_23:
                if (((int)(NativeSupport.raw(49271, v617))) != 0) {
                    // goto LABEL_24;
                }
                // label LABEL_207:
                v212 = NativeSupport.exceptionOccurred();
                // goto LABEL_398;
                v25 = env;
                v405 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
                v25 = env;
                NativeSupport.raw(a1, v405, 1, String.class);
                v25 = env;
                NativeSupport.raw(a1, v405, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_207;
                }
                v411 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                // goto LABEL_207;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_207;
                }
                v413 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v211.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_207;
                    }
                    v419 = env;
                    v620 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v25 = env;
                    if (Class.class == 0) {
                        // goto LABEL_397;
                    }
                    v421 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v25 = env;
                    if (Object.class == 0) {
                        // goto LABEL_397;
                    }
                    NativeSupport.raw(a1, v421, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_207;
                    }
                    v419 = env;
                    v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v421[1] = v427;
                    v421[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_207;
                    }
                    v431 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    v25 = env;
                    v433 = NativeSupport.raw(a1, 3, Object.class, 0, v421, v411);
                    v433[0] = v211;
                    v434 = &aBxes[3];
                    v433[1] = v434;
                    v433[2] = v431;
                    v617 = InternalUtil.invokeMethodHandle();
                    v617 = InternalUtil.spreadOf();
                    v439 = NewGlobalRef(v617);
                    v617 = sub_46EF4360ED20(a1, 49271, v439);
                    // label LABEL_24:
                    v25 = env;
                    v26 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v26[0] = v453.D;
                    v32 = Long.valueOf();
                    v26[1] = v32;
                    v33 = Long.valueOf();
                    v26[2] = v33;
                    v37 = InternalUtil.invokeSpread();
                    v615 = (int)(v37.booleanValue());
                    if (((int)v615) == 0) {
                        return false;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_45;
                    }
                    // goto LABEL_45;
                    if (Long.class == 0) {
                        // goto LABEL_45;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_45;
                    }
                    v43 = env;
                    if (Long.valueOf != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_45;
                        }
                        v44 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] h0.ab ^ 0x58C418E5BE1B[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_45;
                        }
                        if (h0.class == 0) {
                            // goto LABEL_45;
                        }
                        if (self.b == 0) {
                            // goto LABEL_45;
                        }
                        v615 = self.b(h0.ab ^ 0x58C418E5BE1B);
                        return false;
                        // goto LABEL_45;
                        v595 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_45:
                        v45 = NativeSupport.exceptionOccurred();
                        // goto LABEL_46;
                        v45 = NativeSupport.raw(a1);
                    } else {
                        v45 = NativeSupport.raw(a1);
                    }
                    // label LABEL_46:
                    v48 = env;
                    if ((NativeSupport.raw(a1, v45, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(49273, v617))) == 0) {
                            v50 = Object.lookup();
                            return false;
                            v52 = new Class[3];
                            v52[0] = MethodHandles.Lookup.class;
                            v52[1] = String.class;
                            v52[2] = MethodType.class;
                            v59 = MethodType.methodType();
                            return false;
                            v50.findStatic();
                            return false;
                            v64 = new Class[3];
                            v64[0] = Object.class;
                            v64[1] = Long.TYPE;
                            v64[2] = Long.TYPE;
                            v73 = MethodType.methodType();
                            v75 = new Object[3];
                            v75[0] = v50;
                            v75[1] = "P";
                            v75[2] = v73;
                            v617 = InternalUtil.invokeMethodHandle();
                            v617 = InternalUtil.spreadOf();
                            v81 = NewGlobalRef(v617);
                            // label LABEL_469:
                            v617 = sub_46EF4360ED20(a1, 49273, v81);
                            // goto LABEL_401;
                        }
                        // goto LABEL_401;
                    }
                    // goto LABEL_517;
                    // goto LABEL_516;
                    // goto LABEL_207;
                    // goto LABEL_397;
                    // goto LABEL_207;
                    // goto LABEL_397;
                    v212 = NativeSupport.raw(a1);
                } else {
                    v212 = NativeSupport.raw(a1);
                }
                // label LABEL_398:
                v48 = env;
                if ((NativeSupport.raw(a1, v212, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(49272, v617))) == 0) {
                        v456 = Object.lookup();
                        return false;
                        v495 = new Class[3];
                        v495[0] = MethodHandles.Lookup.class;
                        v495[1] = String.class;
                        v495[2] = MethodType.class;
                        v502 = MethodType.methodType();
                        return false;
                        v456.findStatic();
                        return false;
                        v507 = new Class[3];
                        v507[0] = Object.class;
                        v507[1] = Long.TYPE;
                        v507[2] = Long.TYPE;
                        v516 = MethodType.methodType();
                        v518 = new Object[3];
                        v518[0] = v456;
                        v518[1] = "P";
                        v518[2] = v516;
                        v617 = InternalUtil.invokeMethodHandle();
                        v617 = InternalUtil.spreadOf();
                        v81 = NewGlobalRef(v617);
                        // goto LABEL_469;
                    }
                    // label LABEL_401:
                    v443 = new Object[3];
                    v443[0] = v212;
                    v448 = Long.valueOf();
                    v443[1] = v448;
                    // goto LABEL_405;
                }
                // label LABEL_517:
                v367 = env;
                // goto LABEL_518;
                // label LABEL_516:
                NativeSupport.raw(a1);
                // goto LABEL_517;
                // label LABEL_397:
                v212 = NativeSupport.raw(a1);
                // goto LABEL_398;
                v541 = NativeSupport.exceptionOccurred();
                // goto LABEL_508;
                // goto LABEL_292;
                // goto LABEL_363;
                // label LABEL_292:
                v322 = NativeSupport.exceptionOccurred();
                // goto LABEL_293;
            }
            if (Object.class == 0) {
                // goto LABEL_292;
            }
            if (lookup == 0) {
                // goto LABEL_292;
            }
            v321 = Object.lookup();
            // goto LABEL_292;
            v458 = env;
            if (Class.class == 0) {
                // goto LABEL_470;
            }
            v459 = NativeSupport.raw(a1, 3, Class.class, 0);
            v458 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, v459, 0, MethodHandles.Lookup.class);
            v458 = env;
            if (String.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, v459, 1, String.class);
            v458 = env;
            if (MethodType.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, v459, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_292;
            }
            v465 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_292;
            }
            if (h0.class == 0) {
                // goto LABEL_292;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_292;
            }
            v469 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v321.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_292;
                }
                v474 = env;
                v620 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v458 = env;
                // label LABEL_470:
                v322 = NativeSupport.raw(a1);
                // goto LABEL_293;
                NativeSupport.raw(a1, v476, 0, v477);
                if (Long.class == 0) {
                    // goto LABEL_292;
                }
                v474 = env;
                v481 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v476[1] = v481;
                v476[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_292;
                }
                v485 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                v458 = env;
                v487 = NativeSupport.raw(a1, 3, Object.class, 0, v476, v465);
                v487[0] = v321;
                v488 = &aBxes[3];
                v487[1] = v488;
                v487[2] = v485;
                if (InternalUtil.class == 0) {
                    // goto LABEL_292;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_292;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_292;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                v493 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 49267, v493);
                // goto LABEL_179;
                // goto LABEL_470;
                v322 = NativeSupport.raw(a1);
            } else {
                v322 = NativeSupport.raw(a1);
            }
            // label LABEL_293:
            v161 = env;
            if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
                if ((v322 instanceof Pl) == 0) {
                    // goto LABEL_517;
                }
                // goto LABEL_259;
            }
            // goto LABEL_129;
            // goto LABEL_369;
            // goto LABEL_126;
        }
        if (self == 0) {
            v157 = env;
            if (NullPointerException.class == 0) {
                v155 = NativeSupport.raw(a1);
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_143;
        }
        if (self.A == 0) {
            // goto LABEL_143;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (((int)(NativeSupport.raw(49264, v617))) != 0) {
            // label LABEL_109:
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Object.class, 0);
            v123[0] = v212.A;
            v129 = Long.valueOf();
            v123[1] = v129;
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v130 = Long.valueOf();
            v123[2] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v134 = InternalUtil.invokeSpread();
            v615 = (int)(v134.booleanValue());
            if (((int)v615) != 0) {
                return false;
            }
            // goto LABEL_19;
            // goto LABEL_124;
            // goto LABEL_146;
            // goto LABEL_143;
            // label LABEL_146:
            v158 = NativeSupport.exceptionOccurred();
            // goto LABEL_147;
            // label LABEL_143:
            v155 = NativeSupport.exceptionOccurred();
            // goto LABEL_157;
            v155 = NativeSupport.raw(a1);
            // label LABEL_157:
            v161 = env;
            if (Pl.class == 0) {
                // goto LABEL_369;
            }
            if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                v185 = v155 instanceof Pl;
                // label LABEL_319:
                if (v185 == 0) {
                    // goto LABEL_517;
                }
                // goto LABEL_320;
            }
            // label LABEL_159:
            if (((int)(NativeSupport.raw(49265, v617))) != 0) {
                // goto LABEL_160;
            }
            // label LABEL_176:
            v184 = NativeSupport.exceptionOccurred();
            // label LABEL_317:
            v48 = env;
            if (Pl.class == 0) {
                // goto LABEL_516;
            }
            v185 = NativeSupport.raw(a1, v184, Pl.class);
            // goto LABEL_319;
            v169 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v326 = NativeSupport.raw(a1, 3, Class.class, 0);
            v169 = env;
            // label LABEL_316:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_317;
            NativeSupport.raw(a1, v326, 2, v329);
            if (methodType == 0) {
                // goto LABEL_176;
            }
            v333 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            // goto LABEL_176;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_176;
            }
            v335 = env;
            if (self.findStatic == 0) {
                v184 = NativeSupport.raw(a1);
                // goto LABEL_317;
            }
            v604 = NativeSupport.raw(a1, "c");
            v183.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (Pl.class == 0) {
                // label LABEL_477:
                NativeSupport.exceptionOccurred();
                // goto LABEL_370;
            }
            v341 = env;
            v342 = NativeSupport.raw(a1, 3, Class.class, 0, v604, v333);
            v341 = env;
            NativeSupport.raw(a1, v342, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            v347 = env;
            if (Long.TYPE == 0) {
                v353 = NativeSupport.raw(a1);
                // goto LABEL_527;
            }
            v349 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v342[1] = v349;
            v342[2] = Long.TYPE;
            // label LABEL_315:
            // label LABEL_527:
            if ((v353 instanceof Pl) == 0) {
                // goto LABEL_529;
            }
            // label LABEL_321:
            if (((int)(NativeSupport.raw(49266, v617))) == 0) {
                v370 = Object.lookup();
                return false;
                v372 = new Class[3];
                v372[0] = MethodHandles.Lookup.class;
                v372[1] = String.class;
                v372[2] = MethodType.class;
                v379 = MethodType.methodType();
                return false;
                v370.findStatic();
                return false;
                v384 = new Class[3];
                v384[0] = Object.class;
                v384[1] = Long.TYPE;
                v384[2] = Long.TYPE;
                v393 = MethodType.methodType();
                v395 = new Object[3];
                v395[0] = v370;
                v395[1] = "P";
                v395[2] = v393;
                v617 = InternalUtil.invokeMethodHandle();
                v617 = InternalUtil.spreadOf();
                v317 = NewGlobalRef(v617);
                // goto LABEL_361;
            }
            // label LABEL_322:
            v356 = new Object[3];
            v356[0] = v353;
            v361 = Long.valueOf();
            v356[1] = v361;
            v362 = Long.valueOf();
            v356[2] = v362;
            v366 = InternalUtil.invokeSpread();
            if (v366 == 0) {
                // goto LABEL_472;
            }
            // goto LABEL_332;
            v341 = env;
            v550 = NativeSupport.raw(a1, 3, Object.class, 0, v342);
            v550[0] = v183;
            v550[1] = "P";
            v550[2] = v352;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v556 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 49265, v556);
            // label LABEL_160:
            v169 = env;
            v170 = NativeSupport.raw(a1, 3, Object.class, 0);
            v170[0] = v366;
            v176 = Long.valueOf();
            v170[1] = v176;
            v177 = Long.valueOf();
            v170[2] = v177;
            v181 = InternalUtil.invokeSpread();
            if (v181 != 0) {
                Throw();
            } else {
                v527 = env;
                if (NullPointerException.class == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_317;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_176;
            // goto LABEL_316;
            // goto LABEL_315;
            v353 = NativeSupport.raw(a1);
            // goto LABEL_527;
        }
        if (Object.class == 0) {
            // goto LABEL_146;
        }
        if (lookup == 0) {
            // goto LABEL_146;
        }
        v214 = Object.lookup();
        // goto LABEL_146;
        v216 = env;
        if (Class.class == 0) {
            // goto LABEL_443;
        }
        v217 = NativeSupport.raw(a1, 3, Class.class, 0);
        v216 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_443;
        }
        NativeSupport.raw(a1, v217, 0, MethodHandles.Lookup.class);
        v216 = env;
        if (String.class == 0) {
            // goto LABEL_443;
        }
        NativeSupport.raw(a1, v217, 1, String.class);
        v216 = env;
        if (MethodType.class == 0) {
            // goto LABEL_443;
        }
        NativeSupport.raw(a1, v217, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_146;
        }
        v224 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (h0.class == 0) {
            // goto LABEL_146;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_146;
        }
        v228 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v618 = v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (Boolean.class == 0) {
                // goto LABEL_146;
            }
            v234 = env;
            v620 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v216 = env;
            // label LABEL_443:
            v158 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v236, 0, v237);
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            v234 = env;
            v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v236[1] = v242;
            v236[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_146;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v216 = env;
            v248 = NativeSupport.raw(a1, 3, Object.class, 0, v236, v224);
            v248[0] = v214;
            v249 = &aBxes[3];
            v248[1] = v249;
            v248[2] = v246;
            if (InternalUtil.class == 0) {
                // goto LABEL_146;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_146;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_146;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v254 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 49264, v254);
            // goto LABEL_109;
            // goto LABEL_443;
            v158 = NativeSupport.raw(a1);
        } else {
            v158 = NativeSupport.raw(a1);
        }
        // label LABEL_147:
        v161 = env;
        if (Pl.class == 0) {
            // goto LABEL_369;
        }
        if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
            if ((v158 instanceof Pl) == 0) {
                // goto LABEL_517;
            }
            // label LABEL_320:
            // goto LABEL_321;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef395090f0  ((La/JO;)V)
    // lift confidence: low
    public void j(JO arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v60;
            long v61;
            long v65;
            long v67;
            long v69;
            long v70;
            long v76;
            long v78;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v98;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v120;
            long v122;
            long v129;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v160;
            long v162;
            long v163;
            long v169;
            long v170;
            long v174;
            long v176;
            long v177;
            long v179;
            long v181;
            long v188;
            long v190;
            long v197;
            long v203;
            long v207;
            long v209;
            long v210;
            long v215;
            long v217;
            long v220;
            long v224;
            long v226;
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
            long v279;
            long v280;
            long v285;
            long v287;
            long v290;
            long v291;
            long v295;
            long v296;
            long v302;
            long v303;
            long v307;
            long v309;
            long v310;
            long v312;
            long v319;
            long v321;
            long v327;
            long v328;
            long v333;
            long v335;
            long v338;
            long v339;
            long v342;
            long v347;
            long v348;
            long v352;
            long v353;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v391;
            long v393;
            long v395;
            long v398;
            long v399;
            long v401;
            long v407;
            long v411;
            long v418;
            long v420;
            long v424;
            long v429;
            long v430;
            long v434;
            long v436;
            long v437;
            long v442;
            long v444;
            long v450;
            long v454;
            long v460;
            long v464;
            long v466;
            long v469;
            long v473;
            long v478;
            long v483;
            long v486;
            long v488;
            long v494;
            long v496;
            long v504;
            long v505;
            long v508;
            long v510;
            long v517;
            long v519;
            long v522;
            long v525;
            long v527;
            long v532;
            long v537;
            long v540;
            long v542;
            long v543;
            long v548;
            long v550;
            long v554;
            long v560;
            long v561;
            long v566;
            long v567;
            long v572;
            long v574;
            long v581;
            long v586;
            long v595;
            long v597;
            long v606;
            long v608;
            long v610;
            long v613;
            long v615;
            long v622;
            Object[] v623 = new Object[4];
            long v624;
            long v626;
            long v628;

        v9 = h0.ab ^ 0x506BAEE90AA2;
        if (((int)(NativeSupport.raw(49274, v624))) == 0) {
            v120 = Object.lookup();
            return;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            v120.findStatic();
            v137 = new Class[2];
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v120;
            v148[1] = "P";
            v148[2] = v146;
            v624 = InternalUtil.invokeMethodHandle();
            v624 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v624);
            v624 = sub_46EF4360ED20(a1, 49274, v154);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v622 = v21.intValue();
        v628 = v622;
        if (self == 0) {
            v156 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_135;
        }
        if (self.V == 0) {
            // goto LABEL_135;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (((int)(NativeSupport.raw(49275, v624))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_135:
        v157 = NativeSupport.exceptionOccurred();
        // label LABEL_136:
        v160 = env;
        if (Pl.class == 0) {
            // goto LABEL_554;
        }
        if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
            // goto LABEL_555;
        }
        // goto LABEL_138;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v181 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
        v25 = env;
        if (String.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v181, 1, String.class);
        v25 = env;
        if (MethodType.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v181, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_135;
        }
        v188 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        // goto LABEL_135;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        v190 = env;
        if (self.findStatic == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        NativeSupport.raw(a1, "c");
        v179.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (Boolean.class == 0) {
            // goto LABEL_135;
        }
        v156 = env;
        v626 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v197 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v197, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        v156 = env;
        v203 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v197[1] = v203;
        v197[2] = Long.TYPE;
        v207 = MethodType.methodType();
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        v209 = NativeSupport.raw(a1, 3, Object.class, 0, v197, v188);
        v209[0] = v179;
        v210 = &aBxes[3];
        v209[1] = v210;
        v209[2] = v207;
        v624 = InternalUtil.invokeMethodHandle();
        v624 = InternalUtil.spreadOf();
        v215 = NewGlobalRef(v624);
        v624 = sub_46EF4360ED20(a1, 49275, v215);
        // label LABEL_22:
        v25 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = self.V;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v622 = (int)(v37.booleanValue());
        if (((int)v622) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(49277, v624))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_352;
            }
            if (lookup == 0) {
                // goto LABEL_352;
            }
            v398 = Object.lookup();
            // goto LABEL_352;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v411 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
            v40 = env;
            if (String.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v411, 1, String.class);
            v40 = env;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v411, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_352;
            }
            v418 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_352;
            }
            // goto LABEL_352;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_352;
            }
            v420 = env;
            if (self.findStatic == 0) {
                // goto LABEL_445;
            }
            v613 = NativeSupport.raw(a1, "c");
            v398.findStatic();
            // goto LABEL_352;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v424 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v418);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            NativeSupport.raw(a1, v424, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_352;
            }
            v429 = env;
            if (Long.TYPE == 0) {
                // label LABEL_446:
                v399 = NativeSupport.raw(a1);
                // label LABEL_441:
                v496 = env;
                if (Pl.class == 0) {
                    // goto LABEL_454;
                }
                if ((NativeSupport.raw(a1, v399, Pl.class)) == 0) {
                    if ((v399 instanceof Pl) == 0) {
                        // goto LABEL_555;
                    }
                    // label LABEL_208:
                    // goto LABEL_209;
                }
                // label LABEL_138:
                if (((int)(NativeSupport.raw(49285, v624))) != 0) {
                    // goto LABEL_139;
                }
                // label LABEL_155:
                v177 = NativeSupport.exceptionOccurred();
                // label LABEL_206:
                v160 = env;
                if (Pl.class == 0) {
                    // goto LABEL_554;
                }
                if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                    // goto LABEL_555;
                }
                // goto LABEL_208;
                v162 = env;
                if (Class.class == 0) {
                    // goto LABEL_205;
                }
                v217 = NativeSupport.raw(a1, 3, Class.class, 0);
                v162 = env;
                // label LABEL_205:
                v177 = NativeSupport.raw(a1);
                // goto LABEL_206;
                NativeSupport.raw(a1, v217, 2, v220);
                if (methodType == 0) {
                    // goto LABEL_155;
                }
                v224 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                // goto LABEL_155;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_155;
                }
                v226 = env;
                if (self.findStatic == 0) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_206;
                }
                v606 = NativeSupport.raw(a1, "c");
                v176.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (Pl.class == 0) {
                    // goto LABEL_337;
                }
                v232 = env;
                v233 = NativeSupport.raw(a1, 3, Class.class, 0, v606, v224);
                v232 = env;
                NativeSupport.raw(a1, v233, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_204;
                }
                v238 = env;
                if (Long.TYPE == 0) {
                    v244 = NativeSupport.raw(a1);
                    // goto LABEL_364;
                }
                v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v233[1] = v240;
                v233[2] = Long.TYPE;
                // label LABEL_204:
                // label LABEL_364:
                if ((v244 instanceof Pl) == 0) {
                    // goto LABEL_412;
                }
                // label LABEL_209:
                if (((int)(NativeSupport.raw(49289, v624))) != 0) {
                    // goto LABEL_210;
                }
                // label LABEL_226:
                v262 = NativeSupport.exceptionOccurred();
                // label LABEL_248:
                v160 = env;
                if (Pl.class == 0) {
                    // goto LABEL_554;
                }
                if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                    // goto LABEL_555;
                }
                // goto LABEL_250;
                v247 = env;
                if (Class.class == 0) {
                    // goto LABEL_247;
                }
                v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                v247 = env;
                // label LABEL_247:
                v262 = NativeSupport.raw(a1);
                // goto LABEL_248;
                NativeSupport.raw(a1, v264, 2, v267);
                if (methodType == 0) {
                    // goto LABEL_226;
                }
                v271 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_226;
                }
                // goto LABEL_226;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_226;
                }
                v273 = env;
                if (self.findStatic == 0) {
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_248;
                }
                v608 = NativeSupport.raw(a1, "c");
                v261.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_226;
                }
                v279 = env;
                v280 = NativeSupport.raw(a1, 3, Class.class, 0, v608, v271);
                v279 = env;
                NativeSupport.raw(a1, v280, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                v285 = env;
                if (Long.TYPE == 0) {
                    v291 = NativeSupport.raw(a1);
                    // goto LABEL_399;
                }
                v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v280[1] = v287;
                v280[2] = Long.TYPE;
                // label LABEL_246:
                // label LABEL_399:
                if ((v291 instanceof Pl) == 0) {
                    // goto LABEL_412;
                }
                // label LABEL_251:
                if (((int)(NativeSupport.raw(49292, v624))) != 0) {
                    // goto LABEL_252;
                }
                if (Object.class == 0) {
                    // goto LABEL_268;
                }
                if (lookup == 0) {
                    // goto LABEL_268;
                }
                v309 = Object.lookup();
                // goto LABEL_268;
                v295 = env;
                if (Class.class == 0) {
                    // goto LABEL_288;
                }
                v312 = NativeSupport.raw(a1, 3, Class.class, 0);
                v295 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_288;
                }
                NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
                v295 = env;
                if (String.class == 0) {
                    // goto LABEL_288;
                }
                NativeSupport.raw(a1, v312, 1, String.class);
                v295 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_288;
                }
                NativeSupport.raw(a1, v312, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_268;
                }
                v319 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // goto LABEL_268;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v321 = env;
                if (self.findStatic == 0) {
                    v310 = NativeSupport.raw(a1);
                    // goto LABEL_289;
                }
                v610 = NativeSupport.raw(a1, "c");
                v309.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v327 = env;
                v328 = NativeSupport.raw(a1, 3, Class.class, 0, v610, v319);
                v327 = env;
                NativeSupport.raw(a1, v328, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_287:
                    v339 = NativeSupport.exceptionOccurred();
                    // goto LABEL_410;
                }
                v333 = env;
                if (Long.TYPE == 0) {
                    v339 = NativeSupport.raw(a1);
                    // goto LABEL_410;
                }
                v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v328[1] = v335;
                v328[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_287;
                }
                v338 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_287;
                }
                v327 = env;
                v454 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
                v454[0] = v309;
                v454[1] = "P";
                v454[2] = v338;
                v624 = InternalUtil.invokeMethodHandle();
                v624 = InternalUtil.spreadOf();
                v460 = NewGlobalRef(v624);
                v624 = sub_46EF4360ED20(a1, 49292, v460);
                // label LABEL_252:
                v295 = env;
                v296 = NativeSupport.raw(a1, 3, Object.class, 0);
                v296[0] = v291;
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_268;
                }
                v302 = Long.valueOf();
                v296[1] = v302;
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v303 = Long.valueOf();
                v296[2] = v303;
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_268;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_268;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_268;
                }
                v307 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (v307 != 0) {
                    Throw();
                    // label LABEL_268:
                    v310 = NativeSupport.exceptionOccurred();
                    // goto LABEL_289;
                }
                v395 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_268;
                v310 = NativeSupport.raw(a1);
                // label LABEL_289:
                v160 = env;
                if ((NativeSupport.raw(a1, v310, Pl.class)) != 0) {
                    // label LABEL_291:
                    // label LABEL_292:
                    if (((int)(NativeSupport.raw(49293, v624))) != 0) {
                        // goto LABEL_293;
                    }
                    v356 = Object.lookup();
                    return;
                    v358 = new Class[3];
                    v358[0] = MethodHandles.Lookup.class;
                    v358[1] = String.class;
                    v358[2] = MethodType.class;
                    v365 = MethodType.methodType();
                    return;
                    v356.findStatic();
                    return;
                    v370 = new Class[3];
                    v370[0] = Object.class;
                    v370[1] = Long.TYPE;
                    v370[2] = Long.TYPE;
                    v379 = MethodType.methodType();
                    v381 = new Object[3];
                    v381[0] = v356;
                    v381[1] = "P";
                    v381[2] = v379;
                    v624 = InternalUtil.invokeMethodHandle();
                    v624 = InternalUtil.spreadOf();
                    v387 = NewGlobalRef(v624);
                    // goto LABEL_332;
                }
                // label LABEL_555:
                v353 = env;
                // goto LABEL_556;
                // goto LABEL_554;
                // label LABEL_288:
                v310 = NativeSupport.raw(a1);
                // goto LABEL_289;
                // goto LABEL_287;
                v339 = NativeSupport.raw(a1);
                // label LABEL_410:
                if ((v339 instanceof Pl) != 0) {
                    // goto LABEL_292;
                }
                // label LABEL_412:
                v353 = env;
                // goto LABEL_556;
                // goto LABEL_337;
                v279 = env;
                v444 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
                v444[0] = v261;
                v444[1] = "P";
                v444[2] = v290;
                v624 = InternalUtil.invokeMethodHandle();
                v624 = InternalUtil.spreadOf();
                v450 = NewGlobalRef(v624);
                v624 = sub_46EF4360ED20(a1, 49289, v450);
                // label LABEL_210:
                v247 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                v248[0] = v339;
                v254 = Long.valueOf();
                v248[1] = v254;
                v255 = Long.valueOf();
                v248[2] = v255;
                v259 = InternalUtil.invokeSpread();
                if (v259 != 0) {
                    Throw();
                } else {
                    v393 = env;
                    if (NullPointerException.class == 0) {
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_248;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_226;
                // goto LABEL_247;
                // goto LABEL_246;
                v291 = NativeSupport.raw(a1);
                // goto LABEL_399;
                // label LABEL_337:
                NativeSupport.exceptionOccurred();
                // label LABEL_338:
                // goto LABEL_555;
                v232 = env;
                v401 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                v401[0] = v176;
                v401[1] = "P";
                v401[2] = v243;
                v624 = InternalUtil.invokeMethodHandle();
                v624 = InternalUtil.spreadOf();
                v407 = NewGlobalRef(v624);
                v624 = sub_46EF4360ED20(a1, 49285, v407);
                // label LABEL_139:
                v162 = env;
                v163 = NativeSupport.raw(a1, 3, Object.class, 0);
                v163[0] = v259;
                v169 = Long.valueOf();
                v163[1] = v169;
                v170 = Long.valueOf();
                v163[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 != 0) {
                    Throw();
                } else {
                    v391 = env;
                    if (NullPointerException.class == 0) {
                        v177 = NativeSupport.raw(a1);
                        // goto LABEL_206;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_155;
                // goto LABEL_205;
                // goto LABEL_204;
                v244 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            v430 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v424[1] = v430;
            v424[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_352;
            }
            v434 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_352;
            }
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v436 = NativeSupport.raw(a1, 3, Object.class, 0, v424);
            v436[0] = v398;
            v437 = &aBxes[3];
            v436[1] = v437;
            v436[2] = v434;
            if (InternalUtil.class == 0) {
                // goto LABEL_352;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_352;
            }
            v624 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_352;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_352;
            }
            v624 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_352;
            }
            v442 = NewGlobalRef(v624);
            v624 = sub_46EF4360ED20(a1, 49277, v442);
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0);
        v41[0] = v174;
        if (Long.class == 0) {
            // goto LABEL_352;
        }
        if (Long.class == 0) {
            // goto LABEL_352;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_352;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_352;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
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
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_352;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_352;
        }
        if (((int)(NativeSupport.raw(49282, v624))) != 0) {
            // goto LABEL_49;
        }
        // label LABEL_352:
        v399 = NativeSupport.exceptionOccurred();
        // goto LABEL_441;
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_440;
        }
        v466 = NativeSupport.raw(a1, 3, Class.class, 0);
        v40 = env;
        // label LABEL_440:
        v399 = NativeSupport.raw(a1);
        // goto LABEL_441;
        NativeSupport.raw(a1, v466, 2, v469);
        if (methodType == 0) {
            // goto LABEL_352;
        }
        v473 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_352;
        }
        // goto LABEL_352;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_352;
        }
        v420 = env;
        v615 = NativeSupport.raw(a1, "c");
        v626 = v464.findStatic();
        // goto LABEL_352;
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_440;
        }
        v478 = NativeSupport.raw(a1, 2, Class.class, 0, v615, v473);
        if (Long.class == 0) {
            // goto LABEL_352;
        }
        v429 = env;
        v483 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v478[0] = v483;
        v478[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_352;
        }
        v486 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_352;
        }
        v40 = env;
        v488 = NativeSupport.raw(a1, 3, Object.class, 0, v478);
        v488[0] = v464;
        v488[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
        v488[2] = v486;
        v624 = InternalUtil.invokeMethodHandle();
        v624 = InternalUtil.spreadOf();
        v494 = NewGlobalRef(v624);
        v624 = sub_46EF4360ED20(a1, 49282, v494);
        // label LABEL_49:
        v40 = env;
        v54 = NativeSupport.raw(a1, 2, Object.class, 0, v41);
        v60 = Long.valueOf();
        v54[0] = v60;
        v61 = Long.valueOf();
        v54[1] = v61;
        v65 = InternalUtil.invokeSpread();
        if (v52 != v65) {
            return;
        }
        if (((int)v628) != 0) {
            // label LABEL_457:
            if (Object.class == 0) {
                // goto LABEL_522;
            }
            // goto LABEL_522;
            if (Long.class == 0) {
                // goto LABEL_522;
            }
            if (Long.class == 0) {
                // goto LABEL_522;
            }
            v504 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_516;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            v505 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] h0.ab ^ 0x580154D0A1EF[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            if (h0.class == 0) {
                // goto LABEL_522;
            }
            if (self.A == 0) {
                // goto LABEL_522;
            }
            if (self != 0) {
                v622 = self.A(h0.ab ^ 0x580154D0A1EF);
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                if (((int)v622) == 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(49295, v624))) != 0) {
                    // label LABEL_501:
                    v504 = env;
                    v550 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v550[0] = arg0;
                    v554 = Boolean.valueOf();
                    v550[1] = v554;
                    v560 = Long.valueOf();
                    v550[2] = v560;
                    v561 = Long.valueOf();
                    v550[3] = v561;
                    InternalUtil.invokeSpread();
                    v566 = env;
                    if (NativeSupport.hasException()) {
                        v567 = NativeSupport.raw(a1);
                        // goto LABEL_523;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return;
                    }
                    // goto LABEL_522;
                    // label LABEL_516:
                    v567 = NativeSupport.raw(a1);
                    // goto LABEL_523;
                }
                if (Object.class == 0) {
                    // goto LABEL_522;
                }
                if (lookup == 0) {
                    // goto LABEL_522;
                }
                v508 = Object.lookup();
                // goto LABEL_522;
                v504 = env;
                if (Class.class == 0) {
                    // goto LABEL_516;
                }
                v510 = NativeSupport.raw(a1, 3, Class.class, 0);
                v504 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, v510, 0, MethodHandles.Lookup.class);
                v504 = env;
                if (String.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, v510, 1, String.class);
                v504 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, v510, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_522;
                }
                v517 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                // goto LABEL_522;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_522;
                }
                v519 = env;
                if (self.findStatic == 0) {
                    v567 = NativeSupport.raw(a1);
                    // goto LABEL_523;
                }
                NativeSupport.raw(a1, "c");
                v508.findStatic();
                // label LABEL_522:
                v567 = NativeSupport.exceptionOccurred();
                // label LABEL_523:
                v160 = env;
                if ((NativeSupport.raw(a1, v567, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(49300, v624))) != 0) {
                        // label LABEL_293:
                        v342 = new Object[3];
                        v342[0] = v567;
                        v347 = Long.valueOf();
                        v342[1] = v347;
                        v348 = Long.valueOf();
                        v342[2] = v348;
                        v352 = InternalUtil.invokeSpread();
                        if (v352 == 0) {
                            return;
                        }
                        v353 = env;
                        // label LABEL_556:
                        NativeSupport.raw(a1);
                        return;
                    }
                    v572 = Object.lookup();
                    return;
                    v574 = new Class[3];
                    v574[0] = MethodHandles.Lookup.class;
                    v574[1] = String.class;
                    v574[2] = MethodType.class;
                    v581 = MethodType.methodType();
                    return;
                    v572.findStatic();
                    return;
                    v586 = new Class[3];
                    v586[0] = Object.class;
                    v586[1] = Long.TYPE;
                    v586[2] = Long.TYPE;
                    v595 = MethodType.methodType();
                    v597 = new Object[3];
                    v597[0] = v572;
                    v597[1] = "P";
                    v597[2] = v595;
                    v624 = InternalUtil.invokeMethodHandle();
                    v624 = InternalUtil.spreadOf();
                    v387 = NewGlobalRef(v624);
                    // label LABEL_332:
                    v624 = sub_46EF4360ED20(a1, 49300, v387);
                    // goto LABEL_293;
                }
                // goto LABEL_555;
                // label LABEL_554:
                NativeSupport.raw(a1);
                // goto LABEL_555;
                v525 = env;
                NativeSupport.raw(a1, v522, TYPE);
                v504 = env;
                if (Class.class == 0) {
                    // goto LABEL_516;
                }
                v527 = NativeSupport.raw(a1, 4, Class.class, 0);
                v504 = env;
                if (Object.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, v527, 0, Object.class);
                if (Boolean.class == 0) {
                    // goto LABEL_522;
                }
                v525 = env;
                v532 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v527[1] = v532;
                if (Long.class == 0) {
                    // goto LABEL_522;
                }
                v525 = env;
                v537 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v527[2] = v537;
                v527[3] = Long.TYPE;
                v540 = MethodType.methodType();
                v504 = env;
                if (Object.class == 0) {
                    // goto LABEL_516;
                }
                v542 = NativeSupport.raw(a1, 3, Object.class, 0, v527, v517);
                v542[0] = v508;
                v543 = &aBxes[3];
                v542[1] = v543;
                v542[2] = v540;
                v624 = InternalUtil.invokeMethodHandle();
                v624 = InternalUtil.spreadOf();
                v548 = NewGlobalRef(v624);
                v624 = sub_46EF4360ED20(a1, 49295, v548);
                // goto LABEL_501;
                // goto LABEL_522;
            } else {
                v525 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_522;
            }
            v567 = NativeSupport.raw(a1);
            // goto LABEL_523;
        }
        if (((int)(NativeSupport.raw(49291, v624))) != 0) {
            // goto LABEL_92;
        }
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        if (lookup == 0) {
            // goto LABEL_105;
        }
        v67 = Object.lookup();
        // goto LABEL_105;
        v69 = env;
        v70 = NativeSupport.raw(a1, 3, Class.class, 0);
        v69 = env;
        NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
        v69 = env;
        NativeSupport.raw(a1, v70, 1, String.class);
        v69 = env;
        NativeSupport.raw(a1, v70, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_105;
        }
        v76 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v78 = env;
        if (self.findStatic == 0) {
            v118 = NativeSupport.raw(a1);
            // label LABEL_450:
            v496 = env;
            if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                if ((v118 instanceof Pl) == 0) {
                    // goto LABEL_555;
                }
                // goto LABEL_291;
            }
            // label LABEL_250:
            // goto LABEL_251;
            // label LABEL_454:
            NativeSupport.raw(a1);
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, "c");
        v628 = v67.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        v84 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_447;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v69 = env;
        if (Class.class == 0) {
            // goto LABEL_448;
        }
        v86 = NativeSupport.raw(a1, 3, Class.class, 0);
        v69 = env;
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, v86, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_105:
            v118 = NativeSupport.exceptionOccurred();
            // goto LABEL_450;
        }
        v84 = env;
        if (Long.TYPE == 0) {
            // label LABEL_447:
            v118 = NativeSupport.raw(a1);
            // goto LABEL_450;
        }
        v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v86[1] = v92;
        v86[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v95 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v69 = env;
        v97 = NativeSupport.raw(a1, 3, Object.class, 0, v86, v76);
        v97[0] = v67;
        v98 = &aBxes[3];
        v97[1] = v98;
        v97[2] = v95;
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_105;
        }
        v624 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_105;
        }
        v624 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v103 = NewGlobalRef(v624);
        v624 = sub_46EF4360ED20(a1, 49291, v103);
        // label LABEL_92:
        v69 = env;
        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v54);
        v105[0] = v118;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v111 = Long.valueOf();
        v105[1] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v112 = Long.valueOf();
        v105[2] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v116 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Boolean.class == 0) {
            // goto LABEL_105;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_105;
        }
        v622 = (int)(v116.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (((int)v622) == 0) {
            return;
        }
        // goto LABEL_457;
        // label LABEL_448:
        v118 = NativeSupport.raw(a1);
        // goto LABEL_450;
        // goto LABEL_352;
        // goto LABEL_440;
        // goto LABEL_352;
        // goto LABEL_440;
        // goto LABEL_446;
        // label LABEL_445:
        v399 = NativeSupport.raw(a1);
        // goto LABEL_441;
        // goto LABEL_135;
        // label LABEL_227:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_136;
        // goto LABEL_135;
        // label LABEL_185:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_136;
    }

    // native EA: 0x46ef3950fcd0  ((La/Y5;)V)
    // lift confidence: low
    public void I(Y5 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v26;
            long v32;
            long v33;
            long v34;
            long v38;
            long v44;
            long v48;
            long v53;
            long v54;
            long v58;
            long v63;
            long v65;
            long v72;
            long v80;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v114;
            long v115;
            long v121;
            long v122;
            long v124;
            long v126;
            boolean v128;
            long v133;
            long v134;
            long v135;
            long v136;
            long v138;
            long v140;
            long v141;
            long v143;
            long v145;
            long v147;
            long v150;
            long v151;
            long v157;
            long v158;
            long v162;
            long v164;
            long v165;
            byte v166;
            long v168;
            long v169;
            long v176;
            long v178;
            long v184;
            long v186;
            long v187;
            long v192;
            long v196;
            long v198;
            long v199;
            long v204;
            long v206;
            long v208;
            long v211;
            long v215;
            long v217;
            long v223;
            long v224;
            long v229;
            long v231;
            long v234;
            long v235;
            long v238;
            long v243;
            long v244;
            long v248;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v281;
            long v285;
            long v287;
            long v294;
            long v296;
            long v303;
            long v310;
            long v315;
            long v317;
            long v318;
            long v323;
            long v324;
            long v327;
            long v328;
            byte v331;
            long v333;
            long v334;
            long v340;
            long v341;
            long v347;
            long v348;
            long v352;
            long v354;
            long v355;
            long v357;
            long v359;
            long v360;
            long v367;
            long v369;
            long v375;
            long v377;
            long v378;
            long v383;
            long v387;
            long v389;
            long v390;
            long v395;
            long v397;
            long v400;
            long v404;
            long v406;
            long v412;
            long v413;
            long v418;
            long v420;
            long v423;
            long v424;
            long v427;
            long v428;
            long v434;
            long v435;
            long v439;
            long v441;
            long v442;
            long v444;
            long v447;
            long v451;
            long v453;
            long v459;
            long v460;
            long v465;
            long v467;
            long v470;
            long v471;
            long v474;
            long v475;
            long v481;
            long v482;
            long v486;
            long v488;
            long v489;
            long v491;
            long v497;
            long v501;
            long v508;
            long v510;
            long v516;
            long v517;
            long v522;
            long v524;
            long v527;
            long v528;
            long v531;
            long v533;
            long v540;
            long v545;
            long v554;
            long v556;
            long v563;
            long v565;
            long v572;
            long v580;
            long v582;
            long v589;
            long v594;
            long v603;
            long v605;
            long v612;
            long v613;
            long v617;
            long v623;
            long v626;
            long v632;
            long v635;
            long v637;
            long v644;
            long v652;
            long v661;
            long v663;
            long v664;
            long v669;
            long v671;
            long v677;
            long v683;
            long v688;
            long v689;
            long v693;
            long v695;
            long v697;
            long v704;
            long v709;
            long v718;
            long v720;
            long v726;
            long v729;
            long v731;
            long v736;
            long v738;
            long v740;
            long v751;
            long v752;
            Object[] v753 = new Object[4];
            long v756;

        v7 = h0.ab ^ 0x56FA8C96760B;
        if (((int)(NativeSupport.raw(49302, v751))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v80[0] = Long.TYPE;
            v80[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v63;
            v90[1] = "P";
            v90[2] = v88;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49302, v96);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v752 = v19.intValue();
        if (v752 != 0) {
            // goto LABEL_19;
            // goto LABEL_676;
        }
        if (((int)(NativeSupport.raw(49304, v751))) != 0) {
            // goto LABEL_102;
        }
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        if (lookup == 0) {
            // goto LABEL_149;
        }
        v140 = Object.lookup();
        // goto LABEL_149;
        v168 = env;
        if (Class.class == 0) {
            // goto LABEL_206;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0);
        v168 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
        v168 = env;
        if (String.class == 0) {
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, v169, 1, String.class);
        v168 = env;
        if (MethodType.class == 0) {
            // goto LABEL_206;
        }
        NativeSupport.raw(a1, v169, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_149;
        }
        v176 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        v178 = env;
        if (self.findStatic == 0) {
            v141 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        NativeSupport.raw(a1, "c");
        v140.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Boolean.class == 0) {
            // goto LABEL_149;
        }
        v184 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_312;
        }
        v756 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v168 = env;
        // label LABEL_206:
        v141 = NativeSupport.raw(a1);
        // goto LABEL_150;
        NativeSupport.raw(a1, v186, 0, v187);
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        v184 = env;
        if (Long.TYPE == 0) {
            // label LABEL_312:
            v141 = NativeSupport.raw(a1);
            // label LABEL_150:
            v143 = env;
            if (Pl.class == 0) {
                // goto LABEL_320;
            }
            if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                if ((v141 instanceof Pl) == 0) {
                    // goto LABEL_694;
                }
                // goto LABEL_230;
            }
            // goto LABEL_158;
        }
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v186[1] = v192;
        v186[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_149;
        }
        v196 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v168 = env;
        if (Object.class == 0) {
            // goto LABEL_206;
        }
        v198 = NativeSupport.raw(a1, 3, Object.class, 0, v186, v176);
        v198[0] = v140;
        v199 = &aBxes[3];
        v198[1] = v199;
        v198[2] = v196;
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_149;
        }
        v751 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_149;
        }
        v751 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v204 = NewGlobalRef(v751);
        v751 = sub_46EF4360ED20(a1, 49304, v204);
        // label LABEL_102:
        v98 = env;
        if (Object.class == 0) {
            v145 = NativeSupport.raw(a1);
            // label LABEL_156:
            v147 = env;
            if (Pl.class == 0) {
                // goto LABEL_605;
            }
            if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                v166 = v145 instanceof Pl;
                // label LABEL_229:
                if (v166 == 0) {
                    // goto LABEL_694;
                }
                // label LABEL_230:
                // goto LABEL_231;
            }
            // label LABEL_158:
            if (((int)(NativeSupport.raw(49310, v751))) != 0) {
                // goto LABEL_159;
            }
            // label LABEL_175:
            v165 = NativeSupport.exceptionOccurred();
            // label LABEL_227:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_693;
            }
            v166 = NativeSupport.raw(a1, v165, Pl.class);
            // goto LABEL_229;
            v150 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v208 = NativeSupport.raw(a1, 3, Class.class, 0);
            v150 = env;
            // label LABEL_226:
            v165 = NativeSupport.raw(a1);
            // goto LABEL_227;
            NativeSupport.raw(a1, v208, 2, v211);
            if (methodType == 0) {
                // goto LABEL_175;
            }
            v215 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            // goto LABEL_175;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            v217 = env;
            if (self.findStatic == 0) {
                v165 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v731 = NativeSupport.raw(a1, "c");
            v164.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (Pl.class == 0) {
                // goto LABEL_488;
            }
            v223 = env;
            v224 = NativeSupport.raw(a1, 3, Class.class, 0, v731, v215, MethodHandles.Lookup.class);
            v223 = env;
            NativeSupport.raw(a1, v224, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            v229 = env;
            if (Long.TYPE == 0) {
                v235 = NativeSupport.raw(a1);
                // goto LABEL_467;
            }
            v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v224[1] = v231;
            v224[2] = Long.TYPE;
            // label LABEL_225:
            // label LABEL_467:
            if ((v235 instanceof Pl) == 0) {
                // goto LABEL_670;
            }
            // label LABEL_231:
            if (((int)(NativeSupport.raw(49314, v751))) != 0) {
                // goto LABEL_232;
            }
            v250 = Object.lookup();
            return;
            v252 = new Class[3];
            v252[0] = MethodHandles.Lookup.class;
            v252[1] = String.class;
            v252[2] = MethodType.class;
            v259 = MethodType.methodType();
            return;
            v250.findStatic();
            return;
            v264 = new Class[3];
            v264[0] = Object.class;
            v264[1] = Long.TYPE;
            v264[2] = Long.TYPE;
            v273 = MethodType.methodType();
            v275 = new Object[3];
            v275[0] = v250;
            v275[1] = "P";
            v275[2] = v273;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v751);
            // goto LABEL_271;
            v223 = env;
            v491 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
            v491[0] = v164;
            v491[1] = "P";
            v491[2] = v234;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v497 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49310, v497);
            // label LABEL_159:
            v150 = env;
            v151 = NativeSupport.raw(a1, 3, Object.class, 0);
            v151[0] = v235;
            v157 = Long.valueOf();
            v151[1] = v157;
            v158 = Long.valueOf();
            v151[2] = v158;
            v162 = InternalUtil.invokeSpread();
            if (v162 != 0) {
                Throw();
            } else {
                v327 = env;
                if (NullPointerException.class == 0) {
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_175;
            // goto LABEL_226;
            // goto LABEL_225;
            v235 = NativeSupport.raw(a1);
            // goto LABEL_467;
        }
        v99 = NativeSupport.raw(a1, 3, Object.class, 0);
        v99[0] = v162;
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_154;
        }
        v105 = Long.valueOf();
        v99[1] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v106 = Long.valueOf();
        v99[2] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_154;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_154;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_154;
        }
        v110 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_149:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_150;
        }
        // label LABEL_154:
        v145 = NativeSupport.exceptionOccurred();
        // goto LABEL_156;
        v752 = (int)(v110.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (((int)v752) == 0) {
            return;
        }
        if (self == 0) {
            v333 = env;
            if (NullPointerException.class == 0) {
                v136 = NativeSupport.raw(a1);
                v147 = env;
                if (Pl.class == 0) {
                    // goto LABEL_605;
                }
                if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                    if ((v136 instanceof Pl) == 0) {
                        // goto LABEL_694;
                    }
                    // goto LABEL_398;
                }
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_315;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_308;
        }
        if (self.E == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (((int)(NativeSupport.raw(49316, v751))) != 0) {
            // goto LABEL_121;
        }
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        if (lookup == 0) {
            // goto LABEL_315;
        }
        v357 = Object.lookup();
        // goto LABEL_315;
        v359 = env;
        if (Class.class == 0) {
            // goto LABEL_522;
        }
        v360 = NativeSupport.raw(a1, 3, Class.class, 0);
        v359 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_522;
        }
        NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
        v359 = env;
        if (String.class == 0) {
            // goto LABEL_522;
        }
        NativeSupport.raw(a1, v360, 1, String.class);
        v359 = env;
        if (MethodType.class == 0) {
            // goto LABEL_522;
        }
        NativeSupport.raw(a1, v360, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_315;
        }
        v367 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // goto LABEL_315;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        v369 = env;
        if (self.findStatic == 0) {
            v334 = NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, "c");
        v357.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (Boolean.class == 0) {
            // goto LABEL_315;
        }
        v375 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_563;
        }
        v756 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v359 = env;
        // label LABEL_522:
        v334 = NativeSupport.raw(a1);
        // goto LABEL_316;
        NativeSupport.raw(a1, v377, 0, v378);
        if (Long.class == 0) {
            // goto LABEL_315;
        }
        v375 = env;
        if (Long.TYPE == 0) {
            // label LABEL_563:
            v334 = NativeSupport.raw(a1);
            // label LABEL_316:
            v143 = env;
            if ((NativeSupport.raw(a1, v334, Pl.class)) == 0) {
                if ((v334 instanceof Pl) == 0) {
                    // goto LABEL_694;
                }
                // goto LABEL_398;
            }
            // goto LABEL_324;
            // label LABEL_320:
            NativeSupport.raw(a1);
            // goto LABEL_694;
        }
        v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v377[1] = v383;
        v377[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_315;
        }
        v387 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v359 = env;
        if (Object.class == 0) {
            // goto LABEL_522;
        }
        v389 = NativeSupport.raw(a1, 3, Object.class, 0, v377, v367);
        v389[0] = v357;
        v390 = &aBxes[3];
        v389[1] = v390;
        v389[2] = v387;
        if (InternalUtil.class == 0) {
            // goto LABEL_315;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_315;
        }
        v751 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_315;
        }
        v751 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v395 = NewGlobalRef(v751);
        v751 = sub_46EF4360ED20(a1, 49316, v395);
        // label LABEL_121:
        v114 = env;
        if (Object.class == 0) {
            v328 = NativeSupport.raw(a1);
            // label LABEL_309:
            v147 = env;
            if (Pl.class == 0) {
                // goto LABEL_605;
            }
            if ((NativeSupport.raw(a1, v328, Pl.class)) == 0) {
                v331 = v328 instanceof Pl;
                // label LABEL_397:
                if (v331 == 0) {
                    // goto LABEL_694;
                }
                // label LABEL_398:
                // goto LABEL_399;
            }
            // label LABEL_324:
            if (((int)(NativeSupport.raw(49320, v751))) != 0) {
                // goto LABEL_325;
            }
            // label LABEL_341:
            v355 = NativeSupport.exceptionOccurred();
            // label LABEL_395:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_693;
            }
            v331 = NativeSupport.raw(a1, v355, Pl.class);
            // goto LABEL_397;
            v340 = env;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v397 = NativeSupport.raw(a1, 3, Class.class, 0);
            v340 = env;
            // label LABEL_394:
            v355 = NativeSupport.raw(a1);
            // goto LABEL_395;
            NativeSupport.raw(a1, v397, 2, v400);
            if (methodType == 0) {
                // goto LABEL_341;
            }
            v404 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            // goto LABEL_341;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_341;
            }
            v406 = env;
            if (self.findStatic == 0) {
                v355 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            v736 = NativeSupport.raw(a1, "c");
            v354.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (Pl.class == 0) {
                // goto LABEL_488;
            }
            v412 = env;
            v413 = NativeSupport.raw(a1, 3, Class.class, 0, v736, v404, MethodHandles.Lookup.class);
            v412 = env;
            NativeSupport.raw(a1, v413, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_393;
            }
            v418 = env;
            if (Long.TYPE == 0) {
                v424 = NativeSupport.raw(a1);
                // goto LABEL_616;
            }
            v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v413[1] = v420;
            v413[2] = Long.TYPE;
            // label LABEL_393:
            // label LABEL_616:
            if ((v424 instanceof Pl) == 0) {
                // goto LABEL_670;
            }
            // label LABEL_399:
            if (((int)(NativeSupport.raw(49325, v751))) != 0) {
                // goto LABEL_400;
            }
            // label LABEL_416:
            v442 = NativeSupport.exceptionOccurred();
            // label LABEL_437:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_693;
            }
            if ((NativeSupport.raw(a1, v442, Pl.class)) == 0) {
                // goto LABEL_694;
            }
            // label LABEL_439:
            // goto LABEL_440;
            v427 = env;
            if (Class.class == 0) {
                // goto LABEL_436;
            }
            v444 = NativeSupport.raw(a1, 3, Class.class, 0);
            v427 = env;
            // label LABEL_436:
            v442 = NativeSupport.raw(a1);
            // goto LABEL_437;
            NativeSupport.raw(a1, v444, 2, v447);
            if (methodType == 0) {
                // goto LABEL_416;
            }
            v451 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            // goto LABEL_416;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            v453 = env;
            if (self.findStatic == 0) {
                v442 = NativeSupport.raw(a1);
                // goto LABEL_437;
            }
            v738 = NativeSupport.raw(a1, "c");
            v441.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            v459 = env;
            v460 = NativeSupport.raw(a1, 3, Class.class, 0, v738, v451, MethodHandles.Lookup.class);
            v459 = env;
            NativeSupport.raw(a1, v460, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_435;
            }
            v465 = env;
            if (Long.TYPE == 0) {
                v471 = NativeSupport.raw(a1);
                // goto LABEL_626;
            }
            v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v460[1] = v467;
            v460[2] = Long.TYPE;
            // label LABEL_435:
            // label LABEL_626:
            if ((v471 instanceof Pl) == 0) {
                // goto LABEL_670;
            }
            // label LABEL_440:
            if (((int)(NativeSupport.raw(49330, v751))) != 0) {
                // goto LABEL_441;
            }
            if (Object.class == 0) {
                // goto LABEL_457;
            }
            if (lookup == 0) {
                // goto LABEL_457;
            }
            v488 = Object.lookup();
            // goto LABEL_457;
            v474 = env;
            if (Class.class == 0) {
                // goto LABEL_489;
            }
            v501 = NativeSupport.raw(a1, 3, Class.class, 0);
            v474 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v501, 0, MethodHandles.Lookup.class);
            v474 = env;
            if (String.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v501, 1, String.class);
            v474 = env;
            if (MethodType.class == 0) {
                // goto LABEL_489;
            }
            NativeSupport.raw(a1, v501, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_457;
            }
            v508 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            // goto LABEL_457;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_457;
            }
            v510 = env;
            if (self.findStatic == 0) {
                v489 = NativeSupport.raw(a1);
                // goto LABEL_490;
            }
            v740 = NativeSupport.raw(a1, "c");
            v488.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            v516 = env;
            v517 = NativeSupport.raw(a1, 3, Class.class, 0, v740, v508, MethodHandles.Lookup.class);
            v516 = env;
            NativeSupport.raw(a1, v517, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_487:
                v528 = NativeSupport.exceptionOccurred();
                // goto LABEL_668;
            }
            v522 = env;
            if (Long.TYPE == 0) {
                v528 = NativeSupport.raw(a1);
                // goto LABEL_668;
            }
            v524 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v517[1] = v524;
            v517[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v527 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v516 = env;
            v671 = NativeSupport.raw(a1, 3, Object.class, 0, v517);
            v671[0] = v488;
            v671[1] = "P";
            v671[2] = v527;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v677 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49330, v677);
            // label LABEL_441:
            v474 = env;
            v475 = NativeSupport.raw(a1, 3, Object.class, 0);
            v475[0] = v471;
            if (Long.class == 0) {
                // goto LABEL_457;
            }
            if (Long.class == 0) {
                // goto LABEL_457;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_457;
            }
            v481 = Long.valueOf();
            v475[1] = v481;
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            v482 = Long.valueOf();
            v475[2] = v482;
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_457;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_457;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_457;
            }
            v486 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            if (v486 != 0) {
                Throw();
                // label LABEL_457:
                v489 = NativeSupport.exceptionOccurred();
                // label LABEL_490:
                v138 = env;
                if (Pl.class == 0) {
                    // goto LABEL_693;
                }
                if ((NativeSupport.raw(a1, v489, Pl.class)) == 0) {
                    // goto LABEL_694;
                }
                // goto LABEL_492;
            }
            // goto LABEL_558;
            // label LABEL_489:
            v489 = NativeSupport.raw(a1);
            // goto LABEL_490;
            // goto LABEL_487;
            v528 = NativeSupport.raw(a1);
            // label LABEL_668:
            if ((v528 instanceof Pl) != 0) {
                // label LABEL_493:
                if (((int)(NativeSupport.raw(49335, v751))) == 0) {
                    v531 = Object.lookup();
                    return;
                    v533 = new Class[3];
                    v533[0] = MethodHandles.Lookup.class;
                    v533[1] = String.class;
                    v533[2] = MethodType.class;
                    v540 = MethodType.methodType();
                    return;
                    v531.findStatic();
                    return;
                    v545 = new Class[3];
                    v545[0] = Object.class;
                    v545[1] = Long.TYPE;
                    v545[2] = Long.TYPE;
                    v554 = MethodType.methodType();
                    v556 = new Object[3];
                    v556[0] = v531;
                    v556[1] = "P";
                    v556[2] = v554;
                    v751 = InternalUtil.invokeMethodHandle();
                    v751 = InternalUtil.spreadOf();
                    v281 = NewGlobalRef(v751);
                    // goto LABEL_271;
                }
                // label LABEL_232:
                v238 = new Object[3];
                v238[0] = v528;
                v243 = Long.valueOf();
                v238[1] = v243;
                v244 = Long.valueOf();
                v238[2] = v244;
                v248 = InternalUtil.invokeSpread();
                if (v248 != 0) {
                    // label LABEL_242:
                    Throw();
                    return;
                }
                // label LABEL_304:
                return;
            }
            // label LABEL_670:
            Throw(v528);
            return;
            // goto LABEL_488;
            v459 = env;
            v626 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
            v626[0] = v441;
            v626[1] = "P";
            v626[2] = v470;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v632 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49325, v632);
            // label LABEL_400:
            v427 = env;
            v428 = NativeSupport.raw(a1, 3, Object.class, 0);
            v428[0] = v248;
            v434 = Long.valueOf();
            v428[1] = v434;
            v435 = Long.valueOf();
            v428[2] = v435;
            v439 = InternalUtil.invokeSpread();
            if (v439 != 0) {
                Throw();
            } else {
                v565 = env;
                if (NullPointerException.class == 0) {
                    v442 = NativeSupport.raw(a1);
                    // goto LABEL_437;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_416;
            // goto LABEL_436;
            // goto LABEL_435;
            v471 = NativeSupport.raw(a1);
            // goto LABEL_626;
            // label LABEL_488:
            v136 = NativeSupport.exceptionOccurred();
            // label LABEL_606:
            // goto LABEL_694;
            v412 = env;
            v617 = NativeSupport.raw(a1, 3, Object.class, 0, v413);
            v617[0] = v354;
            v617[1] = "P";
            v617[2] = v423;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v623 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49320, v623);
            // label LABEL_325:
            v340 = env;
            v341 = NativeSupport.raw(a1, 3, Object.class, 0);
            v341[0] = v439;
            v347 = Long.valueOf();
            v341[1] = v347;
            v348 = Long.valueOf();
            v341[2] = v348;
            v352 = InternalUtil.invokeSpread();
            if (v352 != 0) {
                Throw();
            } else {
                v563 = env;
                if (NullPointerException.class == 0) {
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_395;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_341;
            // goto LABEL_394;
            // goto LABEL_393;
            v424 = NativeSupport.raw(a1);
            // goto LABEL_616;
        }
        v115 = NativeSupport.raw(a1, 3, Object.class, 0);
        v115[0] = v352;
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_308;
        }
        v121 = Long.valueOf();
        v115[1] = v121;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v122 = Long.valueOf();
        v115[2] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        // label LABEL_308:
        v328 = NativeSupport.exceptionOccurred();
        // goto LABEL_309;
        v126 = v124.method();
        if (NativeSupport.hasException()) {
            // label LABEL_315:
            v334 = NativeSupport.exceptionOccurred();
            // goto LABEL_316;
        }
        if (Boolean.class == 0) {
            // goto LABEL_308;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_308;
        }
        v752 = (int)(v126.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_315;
        }
        v128 = ((int)v752) == 0;
        if (v128) {
            // goto LABEL_536;
            v612 = env;
            if (NullPointerException.class == 0) {
                v613 = NativeSupport.raw(a1);
                // label LABEL_601:
                v147 = env;
                if ((NativeSupport.raw(a1, v613, Pl.class)) == 0) {
                    if ((v613 instanceof Pl) == 0) {
                        // goto LABEL_694;
                    }
                    // label LABEL_492:
                    // goto LABEL_493;
                }
                // goto LABEL_439;
                // label LABEL_605:
                NativeSupport.raw(a1);
                // goto LABEL_606;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_536:
            if (v613.w == 0) {
                return;
            }
            if (self == 0) {
                v572 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_729;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_457;
                }
            }
            if (h0.class == 0) {
                // goto LABEL_457;
            }
            if (self.w == 0) {
                // goto LABEL_457;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            if (K3.class == 0) {
                // goto LABEL_457;
            }
            if (K3.class == 0) {
                // goto LABEL_457;
            }
            v572 = env;
            if (K3.T == 0) {
                // label LABEL_729:
                v489 = NativeSupport.raw(a1);
                // goto LABEL_490;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_457;
            }
            if (nI.class == 0) {
                // goto LABEL_457;
            }
            if (self.A == 0) {
                // goto LABEL_457;
            }
            if (self.w != 0) {
                self.w.A(NativeSupport.raw(a1, K3.class, K3.T));
                self.w = 0;
                return;
                // goto LABEL_457;
            }
            // label LABEL_558:
            v572 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_457;
            // goto LABEL_729;
            v613 = NativeSupport.exceptionOccurred();
            // goto LABEL_601;
        }
        if (Object.class == 0) {
            v136 = NativeSupport.exceptionOccurred();
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_693;
            }
            if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                // goto LABEL_694;
            }
            // goto LABEL_566;
        }
        // goto LABEL_142;
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        v133 = env;
        if (Long.valueOf == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_143;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        v134 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] h0.ab ^ 0xCBA88FCE841[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (h0.class == 0) {
            // goto LABEL_142;
        }
        if (self.C == 0) {
            // goto LABEL_142;
        }
        if (self == 0) {
            v729 = env;
            if (NullPointerException.class == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_142;
        }
        self.C(h0.ab ^ 0xCBA88FCE841);
        if (NativeSupport.hasException()) {
            // label LABEL_142:
            v135 = NativeSupport.exceptionOccurred();
            // label LABEL_143:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_693;
            }
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                // goto LABEL_694;
            }
            // label LABEL_566:
            if (((int)(NativeSupport.raw(49339, v751))) == 0) {
                v580 = Object.lookup();
                return;
                v582 = new Class[3];
                v582[0] = MethodHandles.Lookup.class;
                v582[1] = String.class;
                v582[2] = MethodType.class;
                v589 = MethodType.methodType();
                return;
                v580.findStatic();
                return;
                v594 = new Class[3];
                v594[0] = Object.class;
                v594[1] = Long.TYPE;
                v594[2] = Long.TYPE;
                v603 = MethodType.methodType();
                v605 = new Object[3];
                v605[0] = v580;
                v605[1] = "P";
                v605[2] = v603;
                v751 = InternalUtil.invokeMethodHandle();
                v751 = InternalUtil.spreadOf();
                v281 = NewGlobalRef(v751);
                // label LABEL_271:
                v751 = sub_46EF4360ED20(a1, 49339, v281);
                // goto LABEL_232;
            }
            // goto LABEL_232;
        }
        if (self == 0) {
            // label LABEL_676:
            v206 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
        }
        // label LABEL_19:
        if (h0.class == 0) {
            // goto LABEL_678;
        }
        if (self.p == 0) {
            // goto LABEL_678;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        if (self == 0) {
            v206 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
        }
        if (self.g == 0) {
            // goto LABEL_678;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        if (((int)(NativeSupport.raw(49343, v751))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_678;
            }
            if (lookup == 0) {
                // goto LABEL_678;
            }
            v285 = Object.lookup();
            // goto LABEL_678;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_301;
            }
            v287 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            NativeSupport.raw(a1, v287, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_301;
            }
            NativeSupport.raw(a1, v287, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            NativeSupport.raw(a1, v287, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_678;
            }
            v294 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
            // goto LABEL_678;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_678;
            }
            v296 = env;
            if (self.findStatic == 0) {
                v324 = NativeSupport.raw(a1);
                // goto LABEL_679;
            }
            NativeSupport.raw(a1, "c");
            v285.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
            if (Boolean.class == 0) {
                // goto LABEL_678;
            }
            v206 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_723;
            }
            v756 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_301;
            }
            v303 = NativeSupport.raw(a1, 4, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            NativeSupport.raw(a1, v303, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_678;
            }
            v206 = env;
            if (Long.TYPE == 0) {
                // label LABEL_723:
                v324 = NativeSupport.raw(a1);
                // label LABEL_679:
                v138 = env;
                if ((NativeSupport.raw(a1, v324, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(49349, v751))) == 0) {
                        v695 = Object.lookup();
                        return;
                        v697 = new Class[3];
                        v697[0] = MethodHandles.Lookup.class;
                        v697[1] = String.class;
                        v697[2] = MethodType.class;
                        v704 = MethodType.methodType();
                        return;
                        v695.findStatic();
                        return;
                        v709 = new Class[3];
                        v709[0] = Object.class;
                        v709[1] = Long.TYPE;
                        v709[2] = Long.TYPE;
                        v718 = MethodType.methodType();
                        v720 = new Object[3];
                        v720[0] = v695;
                        v720[1] = "P";
                        v720[2] = v718;
                        v751 = InternalUtil.invokeMethodHandle();
                        v751 = InternalUtil.spreadOf();
                        v726 = NewGlobalRef(v751);
                        v751 = sub_46EF4360ED20(a1, 49349, v726);
                    }
                    v683 = new Object[3];
                    v683[0] = v324;
                    v688 = Long.valueOf();
                    v683[1] = v688;
                    v689 = Long.valueOf();
                    v683[2] = v689;
                    v693 = InternalUtil.invokeSpread();
                    if (v693 != 0) {
                        // goto LABEL_242;
                    }
                    // goto LABEL_304;
                }
                // label LABEL_694:
                Throw(v324);
                return;
                // label LABEL_693:
                NativeSupport.raw(a1);
                // goto LABEL_694;
            }
            v310 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v303[1] = v310;
            v303[2] = Long.TYPE;
            v303[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_678;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
            v25 = env;
            if (Object.class == 0) {
                // label LABEL_301:
                v324 = NativeSupport.raw(a1);
                // goto LABEL_679;
            }
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v303, v294);
            v317[0] = v285;
            v318 = &aBxes[3];
            v317[1] = v318;
            v317[2] = v315;
            if (InternalUtil.class == 0) {
                // goto LABEL_678;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_678;
            }
            v751 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_678;
            }
            v751 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_678;
            }
            v323 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49343, v323);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_301;
        }
        v26 = NativeSupport.raw(a1, 4, Object.class, 0);
        v26[0] = v693;
        if (Long.class == 0) {
            // goto LABEL_678;
        }
        if (Long.class == 0) {
            // goto LABEL_678;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_678;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        v34 = Long.valueOf();
        v26[3] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_678;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_678;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_678;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        if (Boolean.class == 0) {
            // goto LABEL_678;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_678;
        }
        v752 = (int)(v38.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        if (((int)v752) == 0) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_678;
        }
        // goto LABEL_678;
        if (Long.class == 0) {
            // goto LABEL_678;
        }
        if (Long.class == 0) {
            // goto LABEL_678;
        }
        v25 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        v44 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] h0.ab ^ 0x77861845D62C[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_678;
        }
        if (h0.class == 0) {
            // goto LABEL_678;
        }
        if (self.Y == 0) {
            // goto LABEL_678;
        }
        if (self == 0) {
            v206 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_678;
            // goto LABEL_723;
        }
        self.Y(h0.ab ^ 0x77861845D62C);
        if (NativeSupport.hasException()) {
            // label LABEL_678:
            v324 = NativeSupport.exceptionOccurred();
            // goto LABEL_679;
        }
        if (((int)(NativeSupport.raw(49352, v751))) == 0) {
            v635 = Object.lookup();
            return;
            v637 = new Class[3];
            v637[0] = MethodHandles.Lookup.class;
            v637[1] = String.class;
            v637[2] = MethodType.class;
            v644 = MethodType.methodType();
            return;
            v635.findStatic();
            v652 = new Class[3];
            v652[0] = Object.class;
            v652[1] = Long.TYPE;
            v652[2] = Long.TYPE;
            v661 = MethodType.methodType();
            v663 = new Object[3];
            v663[0] = v635;
            v664 = &aBxes[3];
            v663[1] = v664;
            v663[2] = v661;
            v751 = InternalUtil.invokeMethodHandle();
            v751 = InternalUtil.spreadOf();
            v669 = NewGlobalRef(v751);
            v751 = sub_46EF4360ED20(a1, 49352, v669);
        }
        v48 = new Object[3];
        v48[0] = self.R;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        self.g = (int)(v58.intValue());
    }

    // native EA: 0x46ef395185e0  ((La/YW;)V)
    // lift confidence: low
    public void Q(YW arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v56;
            long v58;
            long v65;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v93;
            long v96;
            long v98;
            long v102;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            long v117;
            byte v118;
            long v120;
            long v121;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v143;
            long v147;
            long v149;
            long v150;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v172;
            long v173;
            long v178;
            long v180;
            long v183;
            long v184;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v199;
            long v202;
            long v204;
            long v211;
            long v216;
            long v225;
            long v227;
            long v233;
            long v237;
            long v239;
            long v240;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v260;
            byte v263;
            long v265;
            long v267;
            long v274;
            long v276;
            long v282;
            long v284;
            long v290;
            long v294;
            long v296;
            long v297;
            long v302;
            long v304;
            long v311;
            long v313;
            long v319;
            long v320;
            long v325;
            long v327;
            long v330;
            long v331;
            long v334;
            long v336;
            long v343;
            long v348;
            long v357;
            long v359;
            long v366;
            long v372;
            long v376;
            long v381;
            long v385;
            long v391;
            long v396;
            long v400;
            long v407;
            long v409;
            long v411;
            long v412;

        v8 = h0.ab ^ 0x33001293C717;
        if (((int)(NativeSupport.raw(49306, v409))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "P";
            v84[2] = v82;
            v409 = InternalUtil.invokeMethodHandle();
            v409 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 49306, v90);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v407 = v20.intValue();
        if (v407 == 0) {
            // goto LABEL_344;
        }
        if (((int)(NativeSupport.raw(49308, v409))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        if (lookup == 0) {
            // goto LABEL_82;
        }
        v92 = Object.lookup();
        // goto LABEL_82;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_136;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_136;
        }
        NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
        v120 = env;
        if (String.class == 0) {
            // goto LABEL_136;
        }
        NativeSupport.raw(a1, v121, 1, String.class);
        v120 = env;
        if (MethodType.class == 0) {
            // goto LABEL_136;
        }
        NativeSupport.raw(a1, v121, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_82;
        }
        v127 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v129 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (Boolean.class == 0) {
                // goto LABEL_82;
            }
            v135 = env;
            v412 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v120 = env;
            // label LABEL_136:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_83;
            NativeSupport.raw(a1, v137, 0, v138);
            if (Long.class == 0) {
                // goto LABEL_82;
            }
            v135 = env;
            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[1] = v143;
            v137[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_82;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v120 = env;
            v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137, v127);
            v149[0] = v92;
            v150 = &aBxes[3];
            v149[1] = v150;
            v149[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_82;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_82;
            }
            v409 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_82;
            }
            v409 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v155 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(a1, 49308, v155);
            // label LABEL_19:
            v24 = env;
            if (Object.class == 0) {
                v98 = NativeSupport.raw(a1);
                // label LABEL_89:
                v96 = env;
                if (Pl.class == 0) {
                    // goto LABEL_237;
                }
                if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                    v118 = v98 instanceof Pl;
                    // label LABEL_159:
                    if (v118 == 0) {
                        // goto LABEL_324;
                    }
                    // goto LABEL_160;
                }
                // label LABEL_91:
                if (((int)(NativeSupport.raw(49313, v409))) != 0) {
                    // goto LABEL_92;
                }
                // label LABEL_108:
                v117 = NativeSupport.exceptionOccurred();
                // label LABEL_157:
                v186 = env;
                if (Pl.class == 0) {
                    // goto LABEL_323;
                }
                v118 = NativeSupport.raw(a1, v117, Pl.class);
                // goto LABEL_159;
                v102 = env;
                if (Class.class == 0) {
                    // goto LABEL_156;
                }
                v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                v102 = env;
                // label LABEL_156:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_157;
                NativeSupport.raw(a1, v157, 2, v160);
                if (methodType == 0) {
                    // goto LABEL_108;
                }
                v164 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                // goto LABEL_108;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_108;
                }
                v166 = env;
                if (self.findStatic == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_157;
                }
                v396 = NativeSupport.raw(a1, "c");
                v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                if (Pl.class == 0) {
                    // label LABEL_288:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_238;
                }
                v172 = env;
                v173 = NativeSupport.raw(a1, 3, Class.class, 0, v396, v164);
                v172 = env;
                NativeSupport.raw(a1, v173, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_155;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_335;
                }
                v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v173[1] = v180;
                v173[2] = Long.TYPE;
                // label LABEL_155:
                // label LABEL_335:
                if ((v184 instanceof Pl) == 0) {
                    // goto LABEL_368;
                }
                // label LABEL_161:
                if (((int)(NativeSupport.raw(49317, v409))) != 0) {
                    // label LABEL_162:
                    v188 = new Object[3];
                    v188[0] = v184;
                    v193 = Long.valueOf();
                    v188[1] = v193;
                    v194 = Long.valueOf();
                    v188[2] = v194;
                    v198 = InternalUtil.invokeSpread();
                    if (v198 != 0) {
                        v199 = env;
                        // label LABEL_325:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_354:
                    return;
                }
                v202 = Object.lookup();
                return;
                v204 = new Class[3];
                v204[0] = MethodHandles.Lookup.class;
                v204[1] = String.class;
                v204[2] = MethodType.class;
                v211 = MethodType.methodType();
                return;
                v202.findStatic();
                return;
                v216 = new Class[3];
                v216[0] = Object.class;
                v216[1] = Long.TYPE;
                v216[2] = Long.TYPE;
                v225 = MethodType.methodType();
                v227 = new Object[3];
                v227[0] = v202;
                v227[1] = "P";
                v227[2] = v225;
                v409 = InternalUtil.invokeMethodHandle();
                v409 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v409);
                // label LABEL_201:
                v409 = sub_46EF4360ED20(a1, 49317, v233);
                // goto LABEL_162;
                v172 = env;
                v366 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
                v366[0] = v116;
                v366[1] = "P";
                v366[2] = v183;
                v409 = InternalUtil.invokeMethodHandle();
                v409 = InternalUtil.spreadOf();
                v372 = NewGlobalRef(v409);
                v409 = sub_46EF4360ED20(a1, 49313, v372);
                // label LABEL_92:
                v102 = env;
                v103 = NativeSupport.raw(a1, 3, Object.class, 0);
                v103[0] = v198;
                v109 = Long.valueOf();
                v103[1] = v109;
                v110 = Long.valueOf();
                v103[2] = v110;
                v114 = InternalUtil.invokeSpread();
                if (v114 != 0) {
                    Throw();
                } else {
                    v237 = env;
                    if (NullPointerException.class == 0) {
                        v117 = NativeSupport.raw(a1);
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_108;
                // goto LABEL_156;
                // goto LABEL_155;
                v184 = NativeSupport.raw(a1);
                // goto LABEL_335;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = v114;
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
                // goto LABEL_82;
            }
            v32 = Long.valueOf();
            v25[2] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // label LABEL_87:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
            v36 = v34.method();
            v407 = (int)(v36.booleanValue());
            if (((int)v407) == 0) {
                return;
            }
            if (self == 0) {
                v239 = env;
                if (NullPointerException.class == 0) {
                    v54 = NativeSupport.raw(a1);
                    // label LABEL_234:
                    v96 = env;
                    if ((NativeSupport.raw(a1, v54, Pl.class)) == 0) {
                        v263 = v54 instanceof Pl;
                        // goto LABEL_292;
                    }
                    // label LABEL_212:
                    if (((int)(NativeSupport.raw(49324, v409))) != 0) {
                        // goto LABEL_213;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_232;
                    }
                    if (lookup == 0) {
                        // goto LABEL_232;
                    }
                    v259 = Object.lookup();
                    // goto LABEL_232;
                    v245 = env;
                    if (Class.class == 0) {
                        // goto LABEL_289;
                    }
                    v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v245 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                    v245 = env;
                    if (String.class == 0) {
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, v304, 1, String.class);
                    v245 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, v304, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_232;
                    }
                    v311 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    // goto LABEL_232;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_232;
                    }
                    v313 = env;
                    if (self.findStatic == 0) {
                        v260 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    v400 = NativeSupport.raw(a1, "c");
                    v259.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    v319 = env;
                    v320 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v311);
                    v319 = env;
                    NativeSupport.raw(a1, v320, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_287:
                        v331 = NativeSupport.exceptionOccurred();
                        // goto LABEL_366;
                    }
                    v325 = env;
                    if (Long.TYPE == 0) {
                        v331 = NativeSupport.raw(a1);
                        // goto LABEL_366;
                    }
                    v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v320[1] = v327;
                    v320[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_287;
                    }
                    v330 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_287;
                    }
                    v319 = env;
                    v385 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
                    v385[0] = v259;
                    v385[1] = "P";
                    v385[2] = v330;
                    v409 = InternalUtil.invokeMethodHandle();
                    v409 = InternalUtil.spreadOf();
                    v391 = NewGlobalRef(v409);
                    v409 = sub_46EF4360ED20(a1, 49324, v391);
                    // label LABEL_213:
                    v245 = env;
                    v246 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v246[0] = v54;
                    if (Long.class == 0) {
                        // goto LABEL_232;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_232;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_232;
                    }
                    v252 = Long.valueOf();
                    v246[1] = v252;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    v253 = Long.valueOf();
                    v246[2] = v253;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_232;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_232;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_232;
                    }
                    v257 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_232;
                    }
                    if (v257 != 0) {
                        Throw();
                        // label LABEL_232:
                        v260 = NativeSupport.exceptionOccurred();
                        // goto LABEL_290;
                    }
                    v376 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_232;
                    v260 = NativeSupport.raw(a1);
                    // label LABEL_290:
                    v186 = env;
                    v263 = NativeSupport.raw(a1, v260, Pl.class);
                    // label LABEL_292:
                    if (v263 != 0) {
                        // goto LABEL_293;
                    }
                    // goto LABEL_324;
                    // label LABEL_323:
                    NativeSupport.raw(a1);
                    // goto LABEL_324;
                    // label LABEL_289:
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                    // goto LABEL_287;
                    v331 = NativeSupport.raw(a1);
                    // label LABEL_366:
                    if ((v331 instanceof Pl) != 0) {
                        // goto LABEL_294;
                    }
                    // label LABEL_368:
                    v199 = env;
                    // goto LABEL_325;
                    // goto LABEL_288;
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
            }
            if (h0.class == 0) {
                // goto LABEL_209;
            }
            if (self.E == 0) {
                // goto LABEL_209;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (((int)(NativeSupport.raw(49319, v409))) != 0) {
                // goto LABEL_38;
            }
            // label LABEL_209:
            v240 = NativeSupport.exceptionOccurred();
            // goto LABEL_210;
            v40 = env;
            v267 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v40 = env;
            NativeSupport.raw(a1, v267, 1, String.class);
            v40 = env;
            NativeSupport.raw(a1, v267, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_209;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v276 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v265.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_209;
                }
                v282 = env;
                v411 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v40 = env;
                if (Class.class == 0) {
                    // goto LABEL_326;
                }
                v284 = NativeSupport.raw(a1, 3, Class.class, 0);
                v40 = env;
                if (Object.class == 0) {
                    // goto LABEL_326;
                }
                NativeSupport.raw(a1, v284, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_209;
                }
                v282 = env;
                v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v284[1] = v290;
                v284[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_209;
                }
                v294 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                v40 = env;
                v296 = NativeSupport.raw(a1, 3, Object.class, 0, v284, v274);
                v296[0] = v265;
                v297 = &aBxes[3];
                v296[1] = v297;
                v296[2] = v294;
                v409 = InternalUtil.invokeMethodHandle();
                v409 = InternalUtil.spreadOf();
                v302 = NewGlobalRef(v409);
                v409 = sub_46EF4360ED20(a1, 49319, v302);
                // label LABEL_38:
                v40 = env;
                v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                v41[0] = v331.E;
                v47 = Long.valueOf();
                v41[1] = v47;
                v48 = Long.valueOf();
                v41[2] = v48;
                v52 = InternalUtil.invokeSpread();
                v54 = NativeSupport.exceptionOccurred();
                // goto LABEL_234;
                if (((int)v407) == 0) {
                    return;
                }
                // label LABEL_344:
                return;
                v381 = Long.valueOf(h0.ab ^ 0xCBA88FCE841);
        // [invalid target] h0.ab ^ 0xCBA88FCE841[0] = /*value unresolved*/ null;
                self.C(h0.ab ^ 0xCBA88FCE841);
                return;
                // goto LABEL_354;
                // goto LABEL_209;
                // goto LABEL_326;
                // goto LABEL_209;
                // goto LABEL_326;
                v240 = NativeSupport.raw(a1);
            } else {
                v240 = NativeSupport.raw(a1);
            }
            // label LABEL_210:
            v96 = env;
            if ((NativeSupport.raw(a1, v240, Pl.class)) == 0) {
                if ((v240 instanceof Pl) != 0) {
                    // label LABEL_293:
                    // label LABEL_294:
                    if (((int)(NativeSupport.raw(49329, v409))) != 0) {
                        // goto LABEL_162;
                    }
                    v334 = Object.lookup();
                    return;
                    v336 = new Class[3];
                    v336[0] = MethodHandles.Lookup.class;
                    v336[1] = String.class;
                    v336[2] = MethodType.class;
                    v343 = MethodType.methodType();
                    return;
                    v334.findStatic();
                    return;
                    v348 = new Class[3];
                    v348[0] = Object.class;
                    v348[1] = Long.TYPE;
                    v348[2] = Long.TYPE;
                    v357 = MethodType.methodType();
                    v359 = new Object[3];
                    v359[0] = v334;
                    v359[1] = "P";
                    v359[2] = v357;
                    v409 = InternalUtil.invokeMethodHandle();
                    v409 = InternalUtil.spreadOf();
                    v233 = NewGlobalRef(v409);
                    // goto LABEL_201;
                }
                // label LABEL_324:
                v199 = env;
                // goto LABEL_325;
            }
            // goto LABEL_212;
            // label LABEL_237:
            NativeSupport.raw(a1);
            // label LABEL_238:
            // goto LABEL_324;
            // label LABEL_326:
            v240 = NativeSupport.raw(a1);
            // goto LABEL_210;
            // goto LABEL_82;
            // goto LABEL_87;
            // label LABEL_82:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_83;
            // goto LABEL_136;
            v93 = NativeSupport.raw(a1);
        } else {
            v93 = NativeSupport.raw(a1);
        }
        // label LABEL_83:
        v96 = env;
        if (Pl.class == 0) {
            // goto LABEL_237;
        }
        if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
            if ((v93 instanceof Pl) == 0) {
                // goto LABEL_324;
            }
            // label LABEL_160:
            // goto LABEL_161;
        }
        // goto LABEL_91;
    }

    // native EA: 0x46ef3951cb70  ((BIILa/YW;)Z)
    // lift confidence: low
    private boolean z(byte arg0, int arg1, int arg2, YW arg3) {
            long v12;
            long v14;
            long v19;
            long v21;
            long v25;
            long v30;
            long v31;
            long v38;
            long v40;
            long v44;
            long v47;
            long v53;
            long v55;
            long v59;
            long v61;
            long v67;
            long v69;
            long v73;
            long v75;
            long v77;
            long v83;
            long v91;
            long v101;
            long v104;
            long v108;
            long v110;
            long v116;
            long v118;
            long v122;
            long v125;
            long v127;
            long v135;
            long v144;
            long v152;
            long v155;
            long v158;
            long v164;
            long v166;
            long v167;
            long v174;
            long v176;
            long v178;
            long v180;
            long v183;
            long v185;
            long v188;
            long v190;
            long v191;
            long v198;
            long v200;
            long v204;
            long v206;
            long v208;
            long v211;
            long v214;
            long v216;
            long v218;
            long v222;
            long v223;
            long v230;
            long v232;
            long v236;
            long v238;
            long v240;
            byte v241;
            long v243;
            long v245;
            long v252;
            long v256;
            long v262;
            long v269;
            long v273;
            long v276;
            long v277;
            long v282;
            long v284;
            long v285;
            long v292;
            long v296;
            long v301;
            long v303;
            long v304;
            long v310;
            long v314;
            long v317;
            long v318;
            long v323;
            long v325;
            long v328;
            long v332;
            long v334;
            long v339;
            long v340;
            long v345;
            long v348;
            long v351;
            long v353;
            long v357;
            long v359;
            long v366;
            long v371;
            long v381;
            long v384;
            long v390;
            long v394;
            long v397;
            long v401;
            long v403;
            long v409;
            long v410;
            long v415;
            long v418;
            long v421;
            long v423;
            long v426;
            long v432;
            long v434;
            long v438;
            long v439;
            long v441;
            long v443;
            long v450;
            long v455;
            long v465;
            long v468;
            long v476;
            long v478;
            long v480;
            long v486;
            long v488;
            long v492;
            byte v496;
            long v499;
            long v505;
            long v509;
            long v511;
            long v518;
            long v523;
            long v530;
            long v533;
            long v536;
            long v542;
            long v545;
            long v551;
            long v555;
            long v557;
            long v564;
            long v569;
            long v572;
            long v581;
            long v584;
            long v585;
            long v590;
            long v592;
            long v594;
            long v600;
            long v604;
            long v614;
            long v617;
            long v618;
            long v621;
            long v622;
            long v626;
            long v627;
            long v634;
            long v636;
            long v640;
            byte v643;
            byte v645;
            long v647;
            long v649;
            long v652;
            long v656;
            long v658;
            long v664;
            long v665;
            long v670;
            long v673;
            long v676;
            long v679;
            long v686;
            long v687;
            byte v691;
            long v696;
            long v697;
            long v699;
            long v703;
            long v709;
            long v711;
            long v715;
            long v717;
            long v719;
            long v726;
            long v731;
            long v741;
            long v744;
            long v750;
            long v752;
            long v753;
            byte v757;
            long v758;
            long v763;
            long v765;
            long v772;
            long v777;
            long v786;
            long v789;
            long v795;
            long v797;
            long v803;
            long v805;
            long v809;
            long v811;
            long v813;
            long v820;
            long v825;
            long v835;
            long v838;
            long v839;
            long v842;
            long v844;
            long v850;
            long v852;
            long v856;
            long v858;
            long v860;
            long v867;
            long v875;
            long v885;
            long v888;
            long v889;
            long v892;
            long v894;
            long v900;
            long v902;
            long v906;
            long v909;
            long v912;
            long v913;
            long v920;
            long v922;
            long v926;
            long v928;
            long v930;
            long v932;
            long v934;
            long v935;
            long v938;
            long v942;
            long v944;
            long v950;
            long v951;
            long v956;
            long v959;
            long v962;
            long v965;
            long v972;
            long v975;
            long v977;
            long v979;
            long v983;
            long v984;
            long v991;
            long v993;
            long v997;
            long v999;
            long v1001;
            long v1003;
            long v1006;
            long v1010;
            long v1012;
            long v1018;
            long v1019;
            long v1024;
            long v1027;
            long v1030;
            long v1033;
            long v1040;
            long v1044;
            long v1046;
            long v1050;
            long v1051;
            long v1058;
            long v1060;
            long v1064;
            long v1066;
            long v1068;
            long v1070;
            long v1073;
            long v1077;
            long v1079;
            long v1085;
            long v1086;
            long v1091;
            long v1094;
            long v1097;
            long v1100;
            long v1107;
            long v1109;
            long v1111;
            long v1115;
            long v1116;
            long v1123;
            long v1125;
            long v1129;
            long v1131;
            long v1133;
            long v1136;
            long v1140;
            long v1142;
            long v1148;
            long v1149;
            long v1154;
            long v1157;
            long v1160;
            long v1163;
            long v1170;
            long v1172;
            long v1173;
            long v1175;
            long v1180;
            long v1181;
            long v1188;
            long v1190;
            long v1194;
            long v1196;
            long v1198;
            long v1201;
            long v1205;
            long v1207;
            long v1213;
            long v1214;
            long v1219;
            long v1222;
            long v1225;
            long v1228;
            long v1235;
            long v1237;
            long v1238;
            long v1240;
            long v1245;
            long v1246;
            long v1253;
            long v1255;
            long v1259;
            long v1261;
            long v1263;
            long v1266;
            long v1270;
            long v1272;
            long v1278;
            long v1279;
            long v1284;
            long v1287;
            long v1290;
            long v1293;
            long v1300;
            long v1302;
            long v1303;
            long v1305;
            long v1310;
            long v1312;
            long v1313;
            long v1316;
            long v1320;
            long v1322;
            long v1328;
            long v1329;
            long v1334;
            long v1337;
            long v1340;
            long v1343;
            long v1350;
            long v1351;
            long v1353;
            long v1356;
            long v1358;
            long v1365;
            long v1367;
            long v1371;
            long v1373;
            long v1376;
            long v1378;
            long v1385;
            long v1387;
            long v1393;
            long v1394;
            long v1399;
            long v1402;
            long v1405;
            long v1408;
            long v1415;
            long v1419;
            long v1421;
            long v1428;
            long v1430;
            long v1434;
            long v1440;
            long v1443;
            long v1451;
            long v1458;
            long v1460;
            long v1462;
            long v1464;
            long v1466;
            long v1468;
            long v1470;
            long v1472;
            long v1480;
            long v1481;
            Object[] v1482 = new Object[4];
            long v1483;
            long v1484;
            long v1485;

        v1481 = ((arg2 & 0xFFFFFF) | (((long)arg0) << 56)) | (((long)((int)arg1)) << 24);
        v12 = v1481 ^ h0.ab;
        if (((int)(NativeSupport.raw(49341, v1480))) == 0) {
            v125 = Object.lookup();
            return false;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v135 = MethodType.methodType();
            v125.findStatic();
            v144 = new Class[2];
            v152 = GetStaticObjectField(Long.class);
            v144[0] = v152;
            v144[1] = Long.TYPE;
            v155 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v125;
            v158[1] = "P";
            v158[2] = v155;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49341, v164);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v1481 = v25.intValue();
        if (v1481 == 0) {
            if (((int)(NativeSupport.raw(49345, v1480))) != 0) {
                // goto LABEL_128;
            }
            if (Object.class == 0) {
                // goto LABEL_165;
            }
            if (lookup == 0) {
                // goto LABEL_165;
            }
            v206 = Object.lookup();
            // goto LABEL_165;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_306;
            }
            v285 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            v284 = env;
            if (String.class == 0) {
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, v285, 1, String.class);
            v284 = env;
            if (MethodType.class == 0) {
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, v285, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_165;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            if (h0.class == 0) {
                // goto LABEL_165;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_165;
            }
            v296 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v206.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_165;
                }
                v301 = env;
                v1485 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v284 = env;
                // label LABEL_306:
                v208 = NativeSupport.raw(a1);
                // goto LABEL_166;
                NativeSupport.raw(a1, v303, 0, v304);
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                v301 = env;
                v310 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v303[1] = v310;
                v303[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_165;
                }
                v314 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v284 = env;
                v317 = NativeSupport.raw(a1, 3, Object.class, 0, v303, v292);
                v317[0] = v206;
                v318 = &aBxes[3];
                v317[1] = v318;
                v317[2] = v314;
                if (InternalUtil.class == 0) {
                    // goto LABEL_165;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_165;
                }
                v1480 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_165;
                }
                v1480 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v323 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49345, v323);
                // label LABEL_128:
                v166 = env;
                if (Object.class == 0) {
                    v218 = NativeSupport.raw(a1);
                    // label LABEL_176:
                    v211 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_641;
                    }
                    if ((NativeSupport.raw(a1, v218, Pl.class)) == 0) {
                        v241 = v218 instanceof Pl;
                        // label LABEL_329:
                        if (v241 == 0) {
                            // goto LABEL_1206;
                        }
                        // goto LABEL_330;
                    }
                    // label LABEL_178:
                    if (((int)(NativeSupport.raw(49351, v1480))) != 0) {
                        // goto LABEL_179;
                    }
                    // label LABEL_195:
                    v240 = NativeSupport.exceptionOccurred();
                    // label LABEL_327:
                    v188 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1205;
                    }
                    v241 = NativeSupport.raw(a1, v240, Pl.class);
                    // goto LABEL_329;
                    v222 = env;
                    if (Class.class == 0) {
                        // goto LABEL_326;
                    }
                    v394 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v222 = env;
                    // label LABEL_326:
                    v240 = NativeSupport.raw(a1);
                    // goto LABEL_327;
                    NativeSupport.raw(a1, v394, 2, v397);
                    if (methodType == 0) {
                        // goto LABEL_195;
                    }
                    v401 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    // goto LABEL_195;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_195;
                    }
                    v403 = env;
                    if (self.findStatic == 0) {
                        v240 = NativeSupport.raw(a1);
                        // goto LABEL_327;
                    }
                    v1443 = NativeSupport.raw(a1, "c");
                    v238.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_1208;
                    }
                    v409 = env;
                    v410 = NativeSupport.raw(a1, 3, Class.class, 0, v1443, v401);
                    v409 = env;
                    NativeSupport.raw(a1, v410, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_325;
                    }
                    v415 = env;
                    if (Long.TYPE == 0) {
                        v423 = NativeSupport.raw(a1);
                        // goto LABEL_453;
                    }
                    v418 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v410[1] = v418;
                    v410[2] = Long.TYPE;
                    // label LABEL_325:
                    v423 = NativeSupport.exceptionOccurred();
                    // label LABEL_453:
                    if ((v423 instanceof Pl) == 0) {
                        // goto LABEL_1215;
                    }
                    // label LABEL_331:
                    if (((int)(NativeSupport.raw(49356, v1480))) == 0) {
                        v441 = Object.lookup();
                        return false;
                        v443 = new Class[3];
                        v443[0] = MethodHandles.Lookup.class;
                        v443[1] = String.class;
                        v443[2] = MethodType.class;
                        v450 = MethodType.methodType();
                        return false;
                        v441.findStatic();
                        return false;
                        v455 = new Class[3];
                        v455[0] = Object.class;
                        v455[1] = Long.TYPE;
                        v455[2] = Long.TYPE;
                        v465 = MethodType.methodType();
                        v468 = new Object[3];
                        v468[0] = v441;
                        v468[1] = "P";
                        v468[2] = v465;
                        v1480 = InternalUtil.invokeMethodHandle();
                        v1480 = InternalUtil.spreadOf();
                        v390 = NewGlobalRef(v1480);
                        // goto LABEL_371;
                    }
                    // label LABEL_332:
                    v426 = new Object[3];
                    v426[0] = v423;
                    v432 = Long.valueOf();
                    v426[1] = v432;
                    v434 = Long.valueOf();
                    v426[2] = v434;
                    v438 = InternalUtil.invokeSpread();
                    if (v438 == 0) {
                        // goto LABEL_374;
                    }
                    // goto LABEL_342;
                    v409 = env;
                    v545 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
                    v545[0] = v238;
                    v545[1] = "P";
                    v545[2] = v421;
                    v1480 = InternalUtil.invokeMethodHandle();
                    v1480 = InternalUtil.spreadOf();
                    v551 = NewGlobalRef(v1480);
                    v1480 = sub_46EF4360ED20(a1, 49351, v551);
                    // label LABEL_179:
                    v222 = env;
                    v223 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v223[0] = v438;
                    v230 = Long.valueOf();
                    v223[1] = v230;
                    v232 = Long.valueOf();
                    v223[2] = v232;
                    v236 = InternalUtil.invokeSpread();
                    if (v236 != 0) {
                        Throw();
                    } else {
                        v478 = env;
                        if (NullPointerException.class == 0) {
                            v240 = NativeSupport.raw(a1);
                            // goto LABEL_327;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_195;
                    // goto LABEL_326;
                    // goto LABEL_325;
                    v423 = NativeSupport.raw(a1);
                    // goto LABEL_453;
                }
                v167 = NativeSupport.raw(a1, 3, Object.class, 0);
                v167[0] = v236;
                if (Long.class == 0) {
                    // goto LABEL_174;
                }
                if (Long.class == 0) {
                    // goto LABEL_174;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_174;
                }
                v174 = Long.valueOf();
                v167[1] = v174;
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v176 = Long.valueOf();
                v167[2] = v176;
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                // label LABEL_174:
                v218 = NativeSupport.exceptionOccurred();
                // goto LABEL_176;
                v180 = v178.method();
                v1481 = (int)(v180.booleanValue());
                if (((int)v1481) == 0) {
                    return false;
                }
                // goto LABEL_19;
                // goto LABEL_143;
                // goto LABEL_165;
                // goto LABEL_174;
                // label LABEL_165:
                v208 = NativeSupport.exceptionOccurred();
                // goto LABEL_166;
                // goto LABEL_306;
                v208 = NativeSupport.raw(a1);
            } else {
                v208 = NativeSupport.raw(a1);
            }
            // label LABEL_166:
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_641;
            }
            if ((NativeSupport.raw(a1, v208, Pl.class)) == 0) {
                if ((v208 instanceof Pl) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_330:
                // goto LABEL_331;
            }
            // goto LABEL_178;
        }
        if (self == 0) {
            // label LABEL_143:
            v183 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
        }
        // label LABEL_19:
        if (h0.class == 0) {
            // goto LABEL_145;
        }
        if (self.E == 0) {
            // goto LABEL_145;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (((int)(NativeSupport.raw(49360, v1480))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_145;
        }
        if (lookup == 0) {
            // goto LABEL_145;
        }
        v243 = Object.lookup();
        // goto LABEL_145;
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_305;
        }
        v245 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v245, 0, MethodHandles.Lookup.class);
        v30 = env;
        if (String.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v245, 1, String.class);
        v30 = env;
        if (MethodType.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v245, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_145;
        }
        v252 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (h0.class == 0) {
            // goto LABEL_145;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_145;
        }
        v256 = env;
        if (self.findStatic == 0) {
            v185 = NativeSupport.raw(a1);
            // label LABEL_146:
            v188 = env;
            if (Pl.class == 0) {
                // goto LABEL_1205;
            }
            if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                // goto LABEL_1206;
            }
            if (((int)(NativeSupport.raw(49365, v1480))) != 0) {
                // label LABEL_149:
                v190 = env;
                v191 = NativeSupport.raw(a1, 3, Object.class, 0);
                v191[0] = v185;
                v198 = Long.valueOf();
                v191[1] = v198;
                v200 = Long.valueOf();
                v191[2] = v200;
                v204 = InternalUtil.invokeSpread();
                if (v204 != 0) {
                    Throw();
                } else {
                    v476 = env;
                    if (NullPointerException.class == 0) {
                        v216 = NativeSupport.raw(a1);
                        // goto LABEL_273;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_173;
                // goto LABEL_272;
            }
            // label LABEL_173:
            v216 = NativeSupport.exceptionOccurred();
            // label LABEL_273:
            v188 = env;
            if (Pl.class == 0) {
                // goto LABEL_1205;
            }
            if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                // goto LABEL_1206;
            }
            // goto LABEL_276;
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v325 = NativeSupport.raw(a1, 3, Class.class, 0);
            v190 = env;
            // label LABEL_272:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_273;
            NativeSupport.raw(a1, v325, 2, v328);
            if (methodType == 0) {
                // goto LABEL_173;
            }
            v332 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            // goto LABEL_173;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            v334 = env;
            if (self.findStatic == 0) {
                v216 = NativeSupport.raw(a1);
                // goto LABEL_273;
            }
            v1440 = NativeSupport.raw(a1, "c");
            v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Pl.class == 0) {
                // goto LABEL_1208;
            }
            v339 = env;
            v340 = NativeSupport.raw(a1, 3, Class.class, 0, v1440, v332);
            v339 = env;
            NativeSupport.raw(a1, v340, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_271;
            }
            v345 = env;
            if (Long.TYPE == 0) {
                v353 = NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            v348 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v340[1] = v348;
            v340[2] = Long.TYPE;
            // label LABEL_271:
            v353 = NativeSupport.exceptionOccurred();
            // label LABEL_415:
            if ((v353 instanceof Pl) == 0) {
                // goto LABEL_1215;
            }
            // label LABEL_276:
            if (((int)(NativeSupport.raw(49371, v1480))) == 0) {
                v357 = Object.lookup();
                return false;
                v359 = new Class[3];
                v359[0] = MethodHandles.Lookup.class;
                v359[1] = String.class;
                v359[2] = MethodType.class;
                v366 = MethodType.methodType();
                return false;
                v357.findStatic();
                return false;
                v371 = new Class[3];
                v371[0] = Object.class;
                v371[1] = Long.TYPE;
                v371[2] = Long.TYPE;
                v381 = MethodType.methodType();
                v384 = new Object[3];
                v384[0] = v357;
                v384[1] = "P";
                v384[2] = v381;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v390 = NewGlobalRef(v1480);
                // label LABEL_371:
                v1480 = sub_46EF4360ED20(a1, 49371, v390);
                // goto LABEL_332;
            }
            // goto LABEL_332;
            v339 = env;
            v499 = NativeSupport.raw(a1, 3, Object.class, 0, v340);
            v499[0] = v214;
            v499[1] = "P";
            v499[2] = v351;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v505 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49365, v505);
            // goto LABEL_149;
            // goto LABEL_271;
            v353 = NativeSupport.raw(a1);
            // goto LABEL_415;
        }
        NativeSupport.raw(a1, "c");
        v243.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (Boolean.class == 0) {
            // goto LABEL_145;
        }
        v183 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_226:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        v1485 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_305;
        }
        v262 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, v262, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_145:
            v185 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
        }
        v183 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_226;
        }
        v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v262[1] = v269;
        v262[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_145;
        }
        v273 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_305;
        }
        v276 = NativeSupport.raw(a1, 3, Object.class, 0, v262, v252);
        v276[0] = v243;
        v277 = &aBxes[3];
        v276[1] = v277;
        v276[2] = v273;
        if (InternalUtil.class == 0) {
            // goto LABEL_145;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_145;
        }
        v1480 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_145;
        }
        v1480 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v282 = NewGlobalRef(v1480);
        v1480 = sub_46EF4360ED20(a1, 49360, v282);
        // label LABEL_23:
        v30 = env;
        if (Object.class == 0) {
            // label LABEL_305:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        v31 = NativeSupport.raw(a1, 3, Object.class, 0);
        v31[0] = v353;
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_145;
        }
        v38 = Long.valueOf();
        v31[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v40 = Long.valueOf();
        v31[2] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_145;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_145;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_145;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (Boolean.class == 0) {
            // goto LABEL_145;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_145;
        }
        v1481 = (int)(v44.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (arg1 <= 0) {
            if (v1481 != 0) {
                return false;
            }
        } else {
            if ((v1481 != 0) || (((int)v1481) == 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(49373, v1480))) == 0) {
                v509 = Object.lookup();
                return false;
                v511 = new Class[3];
                v511[0] = MethodHandles.Lookup.class;
                v511[1] = String.class;
                v511[2] = MethodType.class;
                v518 = MethodType.methodType();
                return false;
                v1483 = v509.findStatic();
                return false;
                v523 = new Class[2];
                v530 = GetStaticObjectField(Long.class);
                v523[0] = v530;
                v523[1] = Long.TYPE;
                v533 = MethodType.methodType();
                v536 = new Object[3];
                v536[0] = v509;
                v536[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v536[2] = v533;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v542 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49373, v542);
            }
            v47 = new Object[2];
            v53 = Long.valueOf();
            v47[0] = v53;
            v55 = Long.valueOf();
            v47[1] = v55;
            v59 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(49374, v1480))) == 0) {
                v592 = Object.lookup();
                return false;
                v594 = new Class[3];
                v594[0] = MethodHandles.Lookup.class;
                v594[1] = String.class;
                v594[2] = MethodType.class;
                v600 = MethodType.methodType();
                return false;
                v1485 = v592.findStatic();
                return false;
                v604 = new Class[3];
                v604[0] = Object.class;
                v604[1] = Long.TYPE;
                v604[2] = Long.TYPE;
                v614 = MethodType.methodType();
                v617 = new Object[3];
                v617[0] = v592;
                v618 = &aBxes[3];
                v617[1] = v618;
                v617[2] = v614;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v621 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49374, v621);
            }
            v61 = new Object[3];
            v61[0] = v59;
            v67 = Long.valueOf();
            v61[1] = v67;
            v69 = Long.valueOf();
            v61[2] = v69;
            v73 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(49375, v1480))) == 0) {
                v75 = Object.lookup();
                return false;
                v77 = new Class[3];
                v77[0] = MethodHandles.Lookup.class;
                v77[1] = String.class;
                v77[2] = MethodType.class;
                v83 = MethodType.methodType();
                return false;
                v1483 = v75.findStatic();
                v91 = new Class[3];
                v91[0] = Object.class;
                v91[1] = Long.TYPE;
                v91[2] = Long.TYPE;
                v101 = MethodType.methodType();
                v104 = new Object[3];
                v104[0] = v75;
                v104[1] = "P";
                v104[2] = v101;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v108 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49375, v108);
            }
            v110 = new Object[3];
            v110[0] = v73;
            v116 = Long.valueOf();
            v110[1] = v116;
            v118 = Long.valueOf();
            v110[2] = v118;
            v122 = InternalUtil.invokeSpread();
            v1481 = (int)(v122.booleanValue());
        }
        if (((int)v1481) == 0) {
            v1481 = 0;
            return false;
        }
        if (((int)(NativeSupport.raw(49379, v1480))) == 0) {
            v555 = Object.lookup();
            return false;
            v557 = new Class[3];
            v557[0] = MethodHandles.Lookup.class;
            v557[1] = String.class;
            v557[2] = MethodType.class;
            v564 = MethodType.methodType();
            return false;
            v555.findStatic();
            return false;
            v569 = new Class[3];
            v572 = env;
            NativeSupport.raw(a1, v569, 0, Object.class);
            v569[1] = Long.TYPE;
            v569[2] = Long.TYPE;
            v581 = MethodType.methodType();
            v584 = new Object[3];
            v584[0] = v555;
            v585 = &aBxes[3];
            v584[1] = v585;
            v584[2] = v581;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v590 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49379, v590);
        }
        v480 = new Object[3];
        v480[0] = arg3;
        v486 = Long.valueOf();
        v480[1] = v486;
        v488 = Long.valueOf();
        v480[2] = v488;
        v492 = InternalUtil.invokeSpread();
        if (CEw.class == 0) {
            v622 = NativeSupport.exceptionOccurred();
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_641;
            }
            if ((NativeSupport.raw(a1, v622, Pl.class)) == 0) {
                if ((v622 instanceof Pl) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_770:
                // label LABEL_771:
                if (((int)(NativeSupport.raw(49382, v1480))) != 0) {
                    // label LABEL_772:
                    v912 = env;
                    if (Object.class == 0) {
                        v932 = NativeSupport.raw(a1);
                        // label LABEL_828:
                        v188 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1205;
                        }
                        if ((NativeSupport.raw(a1, v932, Pl.class)) == 0) {
                            // goto LABEL_1206;
                        }
                        // goto LABEL_835;
                    }
                    v913 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v913[0] = v622;
                    v920 = Long.valueOf();
                    v913[1] = v920;
                    v922 = Long.valueOf();
                    v913[2] = v922;
                    v926 = InternalUtil.invokeSpread();
                    if (v926 != 0) {
                        Throw();
                    } else {
                        v979 = env;
                        if (NullPointerException.class == 0) {
                            v932 = NativeSupport.raw(a1);
                            // goto LABEL_828;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_827:
                    v932 = NativeSupport.exceptionOccurred();
                    // goto LABEL_828;
                }
                if (Object.class == 0) {
                    // goto LABEL_827;
                }
                if (lookup == 0) {
                    // goto LABEL_827;
                }
                v928 = Object.lookup();
                // goto LABEL_827;
                v934 = env;
                if (Class.class == 0) {
                    // goto LABEL_815;
                }
                v935 = NativeSupport.raw(a1, 3, Class.class, 0);
                v934 = env;
                // label LABEL_815:
                v930 = NativeSupport.raw(a1);
                // goto LABEL_832;
                NativeSupport.raw(a1, v935, 2, v938);
                v942 = Object.methodType();
                v944 = env;
                if (self.findStatic == 0) {
                    v930 = NativeSupport.raw(a1);
                    // goto LABEL_832;
                }
                v1458 = NativeSupport.raw(a1, "c");
                v928.findStatic();
                if (Pl.class == 0) {
                    // goto LABEL_1208;
                }
                v950 = env;
                v951 = NativeSupport.raw(a1, 3, Class.class, 0, v1458, v942);
                v950 = env;
                NativeSupport.raw(a1, v951, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_814;
                }
                v956 = env;
                if (Long.TYPE == 0) {
                    v972 = NativeSupport.raw(a1);
                    // goto LABEL_885;
                }
                v959 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v951[1] = v959;
                v951[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_814;
                }
                v962 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_814;
                }
                v950 = env;
                v965 = NativeSupport.raw(a1, 3, Object.class, 0, v951);
                v965[0] = v928;
                v965[1] = "P";
                v965[2] = v962;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v1044 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49382, v1044);
                // goto LABEL_772;
                // label LABEL_814:
                v972 = NativeSupport.exceptionOccurred();
                // label LABEL_885:
                if ((v972 instanceof Pl) == 0) {
                    // goto LABEL_1215;
                }
                // label LABEL_836:
                if (((int)(NativeSupport.raw(49385, v1480))) != 0) {
                    // goto LABEL_837;
                }
                // label LABEL_853:
                v1001 = NativeSupport.exceptionOccurred();
                // label LABEL_880:
                v188 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1205;
                }
                if ((NativeSupport.raw(a1, v1001, Pl.class)) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_882:
                // goto LABEL_895;
                v983 = env;
                if (Class.class == 0) {
                    // goto LABEL_879;
                }
                v1003 = NativeSupport.raw(a1, 3, Class.class, 0);
                v983 = env;
                // label LABEL_879:
                v1001 = NativeSupport.raw(a1);
                // goto LABEL_880;
                NativeSupport.raw(a1, v1003, 2, v1006);
                if (methodType == 0) {
                    // goto LABEL_853;
                }
                v1010 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_853;
                }
                // goto LABEL_853;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_853;
                }
                v1012 = env;
                if (self.findStatic == 0) {
                    v1001 = NativeSupport.raw(a1);
                    // goto LABEL_880;
                }
                v1460 = NativeSupport.raw(a1, "c");
                v999.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_853;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1208;
                }
                v1018 = env;
                v1019 = NativeSupport.raw(a1, 3, Class.class, 0, v1460, v1010);
                v1018 = env;
                NativeSupport.raw(a1, v1019, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_878;
                }
                v1024 = env;
                if (Long.TYPE == 0) {
                    v1040 = NativeSupport.raw(a1);
                    // goto LABEL_893;
                }
                v1027 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1019[1] = v1027;
                v1019[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_878;
                }
                v1030 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_878;
                }
                v1018 = env;
                v1033 = NativeSupport.raw(a1, 3, Object.class, 0, v1019);
                v1033[0] = v999;
                v1033[1] = "P";
                v1033[2] = v1030;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v1109 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49385, v1109);
                // label LABEL_837:
                v983 = env;
                v984 = NativeSupport.raw(a1, 3, Object.class, 0);
                v984[0] = v1001;
                v991 = Long.valueOf();
                v984[1] = v991;
                v993 = Long.valueOf();
                v984[2] = v993;
                v997 = InternalUtil.invokeSpread();
                if (v997 != 0) {
                    Throw();
                } else {
                    v1046 = env;
                    if (NullPointerException.class == 0) {
                        v1001 = NativeSupport.raw(a1);
                        // goto LABEL_880;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_853;
                // goto LABEL_879;
                // label LABEL_878:
                v1040 = NativeSupport.exceptionOccurred();
                // label LABEL_893:
                if ((v1040 instanceof Pl) == 0) {
                    // goto LABEL_1215;
                }
                // label LABEL_895:
                if (((int)(NativeSupport.raw(49388, v1480))) != 0) {
                    // goto LABEL_896;
                }
                // label LABEL_912:
                v1068 = NativeSupport.exceptionOccurred();
                // label LABEL_939:
                v188 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1205;
                }
                if ((NativeSupport.raw(a1, v1068, Pl.class)) == 0) {
                    // goto LABEL_1206;
                }
                // goto LABEL_941;
                v1050 = env;
                if (Class.class == 0) {
                    // goto LABEL_938;
                }
                v1070 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1050 = env;
                // label LABEL_938:
                v1068 = NativeSupport.raw(a1);
                // goto LABEL_939;
                NativeSupport.raw(a1, v1070, 2, v1073);
                if (methodType == 0) {
                    // goto LABEL_912;
                }
                v1077 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_912;
                }
                // goto LABEL_912;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_912;
                }
                v1079 = env;
                if (self.findStatic == 0) {
                    v1068 = NativeSupport.raw(a1);
                    // goto LABEL_939;
                }
                v1462 = NativeSupport.raw(a1, "c");
                v1066.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_912;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1208;
                }
                v1085 = env;
                v1086 = NativeSupport.raw(a1, 3, Class.class, 0, v1462, v1077);
                v1085 = env;
                NativeSupport.raw(a1, v1086, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_937;
                }
                v1091 = env;
                if (Long.TYPE == 0) {
                    v1107 = NativeSupport.raw(a1);
                    // goto LABEL_949;
                }
                v1094 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1086[1] = v1094;
                v1086[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_937;
                }
                v1097 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_937;
                }
                v1085 = env;
                v1100 = NativeSupport.raw(a1, 3, Object.class, 0, v1086);
                v1100[0] = v1066;
                v1100[1] = "P";
                v1100[2] = v1097;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v1173 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49388, v1173);
                // label LABEL_896:
                v1050 = env;
                v1051 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1051[0] = v1040;
                v1058 = Long.valueOf();
                v1051[1] = v1058;
                v1060 = Long.valueOf();
                v1051[2] = v1060;
                v1064 = InternalUtil.invokeSpread();
                if (v1064 != 0) {
                    Throw();
                } else {
                    v1111 = env;
                    if (NullPointerException.class == 0) {
                        v1068 = NativeSupport.raw(a1);
                        // goto LABEL_939;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_912;
                // goto LABEL_938;
                // label LABEL_937:
                v1107 = NativeSupport.exceptionOccurred();
                // label LABEL_949:
                if ((v1107 instanceof Pl) == 0) {
                    // goto LABEL_1215;
                }
                // label LABEL_951:
                if (((int)(NativeSupport.raw(49390, v1480))) != 0) {
                    // goto LABEL_952;
                }
                // label LABEL_999:
                v1172 = NativeSupport.exceptionOccurred();
                // goto LABEL_1000;
                v1115 = env;
                if (Class.class == 0) {
                    // goto LABEL_993;
                }
                v1133 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1115 = env;
                // label LABEL_993:
                v1172 = NativeSupport.raw(a1);
                // label LABEL_1000:
                v188 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1205;
                }
                if ((NativeSupport.raw(a1, v1172, Pl.class)) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_1002:
                // goto LABEL_1007;
                NativeSupport.raw(a1, v1133, 2, v1136);
                if (methodType == 0) {
                    // goto LABEL_999;
                }
                v1140 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_999;
                }
                // goto LABEL_999;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_999;
                }
                v1142 = env;
                if (self.findStatic == 0) {
                    v1172 = NativeSupport.raw(a1);
                    // goto LABEL_1000;
                }
                v1464 = NativeSupport.raw(a1, "c");
                v1131.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_999;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1208;
                }
                v1148 = env;
                v1149 = NativeSupport.raw(a1, 3, Class.class, 0, v1464, v1140);
                v1148 = env;
                NativeSupport.raw(a1, v1149, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_992;
                }
                v1154 = env;
                if (Long.TYPE == 0) {
                    v1170 = NativeSupport.raw(a1);
                    // goto LABEL_1005;
                }
                v1157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1149[1] = v1157;
                v1149[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_992;
                }
                v1160 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_992;
                }
                v1148 = env;
                v1163 = NativeSupport.raw(a1, 3, Object.class, 0, v1149);
                v1163[0] = v1131;
                v1163[1] = "P";
                v1163[2] = v1160;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v1238 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49390, v1238);
                // label LABEL_952:
                v1115 = env;
                v1116 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1116[0] = v1172;
                v1123 = Long.valueOf();
                v1116[1] = v1123;
                v1125 = Long.valueOf();
                v1116[2] = v1125;
                v1129 = InternalUtil.invokeSpread();
                if (v1129 != 0) {
                    Throw();
                } else {
                    v1175 = env;
                    if (NullPointerException.class == 0) {
                        v1172 = NativeSupport.raw(a1);
                        // goto LABEL_1000;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_999;
                // goto LABEL_993;
                // label LABEL_992:
                v1170 = NativeSupport.exceptionOccurred();
                // label LABEL_1005:
                if ((v1170 instanceof Pl) == 0) {
                    // goto LABEL_1215;
                }
                // label LABEL_1007:
                if (((int)(NativeSupport.raw(49393, v1480))) != 0) {
                    // goto LABEL_1008;
                }
                // label LABEL_1055:
                v1237 = NativeSupport.exceptionOccurred();
                // goto LABEL_1056;
                v1180 = env;
                if (Class.class == 0) {
                    // goto LABEL_1049;
                }
                v1198 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1180 = env;
                // label LABEL_1049:
                v1237 = NativeSupport.raw(a1);
                // label LABEL_1056:
                v188 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1205;
                }
                if ((NativeSupport.raw(a1, v1237, Pl.class)) == 0) {
                    // goto LABEL_1206;
                }
                // goto LABEL_1058;
                NativeSupport.raw(a1, v1198, 2, v1201);
                if (methodType == 0) {
                    // goto LABEL_1055;
                }
                v1205 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1055;
                }
                // goto LABEL_1055;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1055;
                }
                v1207 = env;
                if (self.findStatic == 0) {
                    v1237 = NativeSupport.raw(a1);
                    // goto LABEL_1056;
                }
                v1466 = NativeSupport.raw(a1, "c");
                v1196.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1055;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1208;
                }
                v1213 = env;
                v1214 = NativeSupport.raw(a1, 3, Class.class, 0, v1466, v1205);
                v1213 = env;
                NativeSupport.raw(a1, v1214, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1048;
                }
                v1219 = env;
                if (Long.TYPE == 0) {
                    v1235 = NativeSupport.raw(a1);
                    // goto LABEL_1061;
                }
                v1222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1214[1] = v1222;
                v1214[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1048;
                }
                v1225 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1048;
                }
                v1213 = env;
                v1228 = NativeSupport.raw(a1, 3, Object.class, 0, v1214);
                v1228[0] = v1196;
                v1228[1] = "P";
                v1228[2] = v1225;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v1303 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49393, v1303);
                // label LABEL_1008:
                v1180 = env;
                v1181 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1181[0] = v1170;
                v1188 = Long.valueOf();
                v1181[1] = v1188;
                v1190 = Long.valueOf();
                v1181[2] = v1190;
                v1194 = InternalUtil.invokeSpread();
                if (v1194 != 0) {
                    Throw();
                } else {
                    v1240 = env;
                    if (NullPointerException.class == 0) {
                        v1237 = NativeSupport.raw(a1);
                        // goto LABEL_1056;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1055;
                // goto LABEL_1049;
                // label LABEL_1048:
                v1235 = NativeSupport.exceptionOccurred();
                // label LABEL_1061:
                if ((v1235 instanceof Pl) == 0) {
                    // goto LABEL_1215;
                }
                // label LABEL_1063:
                if (((int)(NativeSupport.raw(49396, v1480))) != 0) {
                    // goto LABEL_1064;
                }
                // label LABEL_1111:
                v1302 = NativeSupport.exceptionOccurred();
                // goto LABEL_1112;
                v1245 = env;
                if (Class.class == 0) {
                    // goto LABEL_1105;
                }
                v1263 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1245 = env;
                // label LABEL_1105:
                v1302 = NativeSupport.raw(a1);
                // label LABEL_1112:
                v188 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1205;
                }
                if ((NativeSupport.raw(a1, v1302, Pl.class)) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_1114:
                // goto LABEL_1119;
                NativeSupport.raw(a1, v1263, 2, v1266);
                if (methodType == 0) {
                    // goto LABEL_1111;
                }
                v1270 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1111;
                }
                // goto LABEL_1111;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1111;
                }
                v1272 = env;
                if (self.findStatic == 0) {
                    v1302 = NativeSupport.raw(a1);
                    // goto LABEL_1112;
                }
                v1468 = NativeSupport.raw(a1, "c");
                v1261.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1111;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1208;
                }
                v1278 = env;
                v1279 = NativeSupport.raw(a1, 3, Class.class, 0, v1468, v1270);
                v1278 = env;
                NativeSupport.raw(a1, v1279, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1104;
                }
                v1284 = env;
                if (Long.TYPE == 0) {
                    v1300 = NativeSupport.raw(a1);
                    // goto LABEL_1117;
                }
                v1287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1279[1] = v1287;
                v1279[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1104;
                }
                v1290 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1104;
                }
                v1278 = env;
                v1293 = NativeSupport.raw(a1, 3, Object.class, 0, v1279);
                v1293[0] = v1261;
                v1293[1] = "P";
                v1293[2] = v1290;
                v1480 = InternalUtil.invokeMethodHandle();
                v1480 = InternalUtil.spreadOf();
                v1351 = NewGlobalRef(v1480);
                v1480 = sub_46EF4360ED20(a1, 49396, v1351);
                // label LABEL_1064:
                v1245 = env;
                v1246 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1246[0] = v1302;
                v1253 = Long.valueOf();
                v1246[1] = v1253;
                v1255 = Long.valueOf();
                v1246[2] = v1255;
                v1259 = InternalUtil.invokeSpread();
                if (v1259 != 0) {
                    Throw();
                } else {
                    v1305 = env;
                    if (NullPointerException.class == 0) {
                        v1302 = NativeSupport.raw(a1);
                        // goto LABEL_1112;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1111;
                // goto LABEL_1105;
                // label LABEL_1104:
                v1300 = NativeSupport.exceptionOccurred();
                // label LABEL_1117:
                if ((v1300 instanceof Pl) == 0) {
                    // goto LABEL_1215;
                }
                // label LABEL_1119:
                if (((int)(NativeSupport.raw(49398, v1480))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1172;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1172;
                    }
                    v1310 = Object.lookup();
                    // goto LABEL_1172;
                    v1312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1169;
                    }
                    v1313 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1312 = env;
                    // label LABEL_1169:
                    v1353 = NativeSupport.raw(a1);
                    // goto LABEL_1173;
                    NativeSupport.raw(a1, v1313, 2, v1316);
                    if (methodType == 0) {
                        // goto LABEL_1172;
                    }
                    v1320 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1172;
                    }
                    // goto LABEL_1172;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1172;
                    }
                    v1322 = env;
                    if (self.findStatic == 0) {
                        v1353 = NativeSupport.raw(a1);
                        // label LABEL_1173:
                        v188 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1205;
                        }
                        if ((NativeSupport.raw(a1, v1353, Pl.class)) == 0) {
                            // goto LABEL_1206;
                        }
                        // goto LABEL_1175;
                    }
                    v1470 = NativeSupport.raw(a1, "c");
                    v1310.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_1172:
                        v1353 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1173;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_1208;
                    }
                    v1328 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1148;
                    }
                    v1329 = NativeSupport.raw(a1, 3, Class.class, 0, v1470, v1320);
                    v1328 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1148;
                    }
                    NativeSupport.raw(a1, v1329, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_1147;
                    }
                    v1334 = env;
                    if (Long.TYPE == 0) {
                        v1350 = NativeSupport.raw(a1);
                        // goto LABEL_1153;
                    }
                    v1337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1329[1] = v1337;
                    v1329[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1147;
                    }
                    v1340 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1147;
                    }
                    v1328 = env;
                    if (Object.class == 0) {
                        // label LABEL_1148:
                        v1350 = NativeSupport.raw(a1);
                        // goto LABEL_1153;
                    }
                    v1343 = NativeSupport.raw(a1, 3, Object.class, 0, v1329);
                    v1343[0] = v1310;
                    v1343[1] = "P";
                    v1343[2] = v1340;
                    // label LABEL_1147:
                    v1350 = NativeSupport.exceptionOccurred();
                    // label LABEL_1153:
                    if ((v1350 instanceof Pl) == 0) {
                        // goto LABEL_1215;
                    }
                    // label LABEL_1176:
                    if (((int)(NativeSupport.raw(49401, v1480))) != 0) {
                        // goto LABEL_1217;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_580;
                    }
                    if (lookup == 0) {
                        // goto LABEL_580;
                    }
                    v1376 = Object.lookup();
                    // goto LABEL_580;
                    v696 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1230;
                    }
                    v1378 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v696 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1230;
                    }
                    NativeSupport.raw(a1, v1378, 0, MethodHandles.Lookup.class);
                    v696 = env;
                    if (String.class == 0) {
                        // goto LABEL_1230;
                    }
                    NativeSupport.raw(a1, v1378, 1, String.class);
                    v696 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_1230;
                    }
                    NativeSupport.raw(a1, v1378, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_580;
                    }
                    v1385 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_580;
                    }
                    // goto LABEL_580;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_580;
                    }
                    v1387 = env;
                    if (self.findStatic == 0) {
                        v699 = NativeSupport.raw(a1);
                        // goto LABEL_582;
                    }
                    v1472 = NativeSupport.raw(a1, "c");
                    v1376.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_580;
                    }
                    v1393 = env;
                    v1394 = NativeSupport.raw(a1, 3, Class.class, 0, v1472, v1385);
                    v1393 = env;
                    NativeSupport.raw(a1, v1394, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_1204:
                        v1415 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1213;
                    }
                    v1399 = env;
                    if (Long.TYPE == 0) {
                        v1415 = NativeSupport.raw(a1);
                        // label LABEL_1213:
                        if ((v1415 instanceof Pl) != 0) {
                            // label LABEL_585:
                            if (((int)(NativeSupport.raw(49405, v1480))) == 0) {
                                v717 = Object.lookup();
                                return false;
                                v719 = new Class[3];
                                v719[0] = MethodHandles.Lookup.class;
                                v719[1] = String.class;
                                v719[2] = MethodType.class;
                                v726 = MethodType.methodType();
                                return false;
                                v717.findStatic();
                                return false;
                                v731 = new Class[3];
                                v731[0] = Object.class;
                                v731[1] = Long.TYPE;
                                v731[2] = Long.TYPE;
                                v741 = MethodType.methodType();
                                v744 = new Object[3];
                                v744[0] = v717;
                                v744[1] = "P";
                                v744[2] = v741;
                                v1480 = InternalUtil.invokeMethodHandle();
                                v1480 = InternalUtil.spreadOf();
                                v750 = NewGlobalRef(v1480);
                                v1480 = sub_46EF4360ED20(a1, 49405, v750);
                            }
                            v703 = new Object[3];
                            v703[0] = v1415;
                            v709 = Long.valueOf();
                            v703[1] = v709;
                            v711 = Long.valueOf();
                            v703[2] = v711;
                            v715 = InternalUtil.invokeSpread();
                            if (v715 == 0) {
                                // label LABEL_374:
                                return false;
                            }
                            // label LABEL_342:
                            v439 = env;
                            // label LABEL_1207:
                            NativeSupport.raw();
                            return false;
                        }
                        // label LABEL_1215:
                        v439 = env;
                        // goto LABEL_1207;
                    }
                    v1402 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1394[1] = v1402;
                    v1394[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1204;
                    }
                    v1405 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1204;
                    }
                    v1393 = env;
                    v1408 = NativeSupport.raw(a1, 3, Object.class, 0, v1394);
                    v1408[0] = v1376;
                    v1408[1] = "P";
                    v1408[2] = v1405;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1204;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_1204;
                    }
                    v1480 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1204;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_1204;
                    }
                    v1480 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1204;
                    }
                    v1419 = NewGlobalRef(v1480);
                    v1480 = sub_46EF4360ED20(a1, 49401, v1419);
                    // label LABEL_1217:
                    v696 = env;
                    v1421 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v1421[0] = v715;
                    v1428 = Long.valueOf();
                    v1421[1] = v1428;
                    v1430 = Long.valueOf();
                    v1421[2] = v1430;
                    v1434 = InternalUtil.invokeSpread();
                    if (v1434 != 0) {
                        Throw();
                    } else {
                        v977 = env;
                        if (NullPointerException.class == 0) {
                            // label LABEL_1233:
                            v699 = NativeSupport.raw(a1);
                            // label LABEL_582:
                            v188 = env;
                            if ((NativeSupport.raw(a1, v699, Pl.class)) != 0) {
                                // goto LABEL_585;
                            }
                            // label LABEL_1206:
                            v439 = env;
                            // goto LABEL_1207;
                            // label LABEL_1205:
                            NativeSupport.raw(a1);
                            // goto LABEL_1206;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_580:
                    // label LABEL_581:
                    v699 = NativeSupport.exceptionOccurred();
                    // goto LABEL_582;
                    // label LABEL_1230:
                    v699 = NativeSupport.raw(a1);
                    // goto LABEL_582;
                    v1415 = NativeSupport.raw(a1);
                    // goto LABEL_1213;
                    // label LABEL_1208:
                    NativeSupport.exceptionOccurred();
                    v439 = env;
                    // goto LABEL_1207;
                    v1356 = NewGlobalRef(v1480);
                    v1480 = sub_46EF4360ED20(a1, 49398, v1356);
                }
                v1312 = env;
                v1358 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1358[0] = v699;
                v1365 = Long.valueOf();
                v1358[1] = v1365;
                v1367 = Long.valueOf();
                v1358[2] = v1367;
                v1371 = InternalUtil.invokeSpread();
                if (v1371 != 0) {
                    Throw();
                } else {
                    v1373 = env;
                    if (NullPointerException.class == 0) {
                        v1353 = NativeSupport.raw(a1);
                        // goto LABEL_1173;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1172;
                // goto LABEL_1169;
                v1300 = NativeSupport.raw(a1);
                // goto LABEL_1117;
                v1235 = NativeSupport.raw(a1);
                // goto LABEL_1061;
                v1170 = NativeSupport.raw(a1);
                // goto LABEL_1005;
                v1107 = NativeSupport.raw(a1);
                // goto LABEL_949;
                v1040 = NativeSupport.raw(a1);
                // goto LABEL_893;
                v972 = NativeSupport.raw(a1);
                // goto LABEL_885;
                v930 = NativeSupport.exceptionOccurred();
                // label LABEL_832:
                v188 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1205;
                }
                v643 = NativeSupport.raw(a1, v930, Pl.class);
                // goto LABEL_834;
            }
            if (((int)(NativeSupport.raw(49381, v1480))) != 0) {
                // label LABEL_514:
                v626 = env;
                v627 = NativeSupport.raw(a1, 3, Object.class, 0, v480);
                v627[0] = v930;
                v634 = Long.valueOf();
                v627[1] = v634;
                v636 = Long.valueOf();
                v627[2] = v636;
                v640 = InternalUtil.invokeSpread();
                if (v640 != 0) {
                    Throw();
                } else {
                    v909 = env;
                    if (NullPointerException.class == 0) {
                        v752 = NativeSupport.raw(a1);
                        // goto LABEL_768;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_767;
                // goto LABEL_626;
            }
            // label LABEL_767:
            v752 = NativeSupport.exceptionOccurred();
            // goto LABEL_768;
            v626 = env;
            if (Class.class == 0) {
                // goto LABEL_626;
            }
            v649 = NativeSupport.raw(a1, 3, Class.class, 0);
            v626 = env;
            // label LABEL_626:
            v752 = NativeSupport.raw(a1);
            // label LABEL_768:
            v188 = env;
            if (Pl.class == 0) {
                // goto LABEL_1205;
            }
            if ((NativeSupport.raw(a1, v752, Pl.class)) == 0) {
                // goto LABEL_1206;
            }
            // goto LABEL_770;
            NativeSupport.raw(a1, v649, 2, v652);
            if (methodType == 0) {
                // goto LABEL_767;
            }
            v656 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            v658 = env;
            if (self.findStatic == 0) {
                v752 = NativeSupport.raw(a1);
                // goto LABEL_768;
            }
            v1451 = NativeSupport.raw(a1, "c");
            v647.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (Pl.class == 0) {
                // goto LABEL_1208;
            }
            v664 = env;
            v665 = NativeSupport.raw(a1, 3, Class.class, 0, v1451, v656);
            v664 = env;
            NativeSupport.raw(a1, v665, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_564;
            }
            v670 = env;
            if (Long.TYPE == 0) {
                v686 = NativeSupport.raw(a1);
                // goto LABEL_819;
            }
            v673 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v665[1] = v673;
            v665[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_564;
            }
            v676 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            v664 = env;
            v679 = NativeSupport.raw(a1, 3, Object.class, 0, v665);
            v679[0] = v647;
            v679[1] = "P";
            v679[2] = v676;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v975 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49381, v975);
            // goto LABEL_514;
            // label LABEL_564:
            v686 = NativeSupport.exceptionOccurred();
            // label LABEL_819:
            if ((v686 instanceof Pl) == 0) {
                // goto LABEL_1215;
            }
            // goto LABEL_771;
            v686 = NativeSupport.raw(a1);
            // goto LABEL_819;
        }
        if ((v686 != 0) && ((v686 instanceof CEw) != 0)) {
            // goto LABEL_573;
        }
        if (tD.class == 0) {
            v622 = NativeSupport.exceptionOccurred();
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_641;
            }
            if ((NativeSupport.raw(a1, v622, Pl.class)) == 0) {
                v643 = v622 instanceof Pl;
                // label LABEL_834:
                if (v643 == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_835:
                // goto LABEL_836;
            }
            // goto LABEL_770;
        }
        if (v622 != 0) {
            v496 = v622 instanceof tD;
            if (v496 != 0) {
                // goto LABEL_573;
            }
        }
        if (j1.class == 0) {
            v687 = NativeSupport.exceptionOccurred();
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_641;
            }
            if ((NativeSupport.raw(a1, v687, Pl.class)) == 0) {
                if ((v687 instanceof Pl) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_941:
                // goto LABEL_951;
            }
            // goto LABEL_882;
        }
        if (v687 != 0) {
            v645 = v687 instanceof j1;
            if (v645 != 0) {
                // goto LABEL_573;
            }
        }
        if (rX.class == 0) {
            v753 = NativeSupport.exceptionOccurred();
            v211 = env;
            if (Pl.class == 0) {
                // goto LABEL_641;
            }
            if ((NativeSupport.raw(a1, v753, Pl.class)) == 0) {
                if ((v753 instanceof Pl) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_1058:
                // goto LABEL_1063;
            }
            // goto LABEL_1002;
        }
        if (v753 != 0) {
            v691 = v753 instanceof rX;
            if (v691 != 0) {
                // goto LABEL_573;
            }
        }
        if (CNL.class == 0) {
            v758 = NativeSupport.exceptionOccurred();
            v211 = env;
            if ((NativeSupport.raw(a1, v758, Pl.class)) == 0) {
                if ((v758 instanceof Pl) == 0) {
                    // goto LABEL_1206;
                }
                // label LABEL_1175:
                // goto LABEL_1176;
            }
            // goto LABEL_1114;
            // label LABEL_641:
            NativeSupport.raw(a1);
            // goto LABEL_1206;
        }
        if (v758 == 0) {
            if (arg2 < 0) {
                return false;
            }
            // goto LABEL_649;
        }
        v757 = v758 instanceof CNL;
        if (arg2 < 0) {
            return false;
        }
        if (v757 != 0) {
            // label LABEL_573:
            if (Object.class == 0) {
                // goto LABEL_580;
            }
            // goto LABEL_580;
            if (Long.class == 0) {
                // goto LABEL_580;
            }
            if (Long.class == 0) {
                // goto LABEL_580;
            }
            v696 = env;
            v697 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v12 ^ 0x11D82A223D3C[0] = /*value unresolved*/ null;
            self.Y(v12 ^ 0x11D82A223D3C);
            return false;
            // goto LABEL_580;
            v977 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_581;
            // goto LABEL_1233;
            // goto LABEL_580;
            // goto LABEL_1230;
        }
        // label LABEL_649:
        if (((int)(NativeSupport.raw(49407, v1480))) == 0) {
            v763 = Object.lookup();
            return false;
            v765 = new Class[3];
            v765[0] = MethodHandles.Lookup.class;
            v765[1] = String.class;
            v765[2] = MethodType.class;
            v772 = MethodType.methodType();
            return false;
            v763.findStatic();
            return false;
            v777 = new Class[2];
            v777[0] = Long.TYPE;
            v777[1] = Long.TYPE;
            v786 = MethodType.methodType();
            v789 = new Object[3];
            v789[0] = v763;
            v789[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v789[2] = v786;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v795 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49407, v795);
        }
        v797 = new Object[2];
        v803 = Long.valueOf();
        v797[0] = v803;
        v805 = Long.valueOf();
        v797[1] = v805;
        v809 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49409, v1480))) == 0) {
            v811 = Object.lookup();
            return false;
            v813 = new Class[3];
            v813[0] = MethodHandles.Lookup.class;
            v813[1] = String.class;
            v813[2] = MethodType.class;
            v820 = MethodType.methodType();
            return false;
            v1483 = v811.findStatic();
            return false;
            v825 = new Class[3];
            v825[0] = Object.class;
            v825[1] = Long.TYPE;
            v825[2] = Long.TYPE;
            v835 = MethodType.methodType();
            v838 = new Object[3];
            v838[0] = v811;
            v839 = &aBxes[3];
            v838[1] = v839;
            v838[2] = v835;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v842 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49409, v842);
        }
        v844 = new Object[3];
        v844[0] = v809;
        v850 = Long.valueOf();
        v844[1] = v850;
        v852 = Long.valueOf();
        v844[2] = v852;
        v856 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49410, v1480))) == 0) {
            v858 = Object.lookup();
            return false;
            v860 = new Class[3];
            v860[0] = MethodHandles.Lookup.class;
            v860[1] = String.class;
            v860[2] = MethodType.class;
            v867 = MethodType.methodType();
            return false;
            v1484 = v858.findStatic();
            v875 = new Class[3];
            v875[0] = Object.class;
            v875[1] = Long.TYPE;
            v875[2] = Long.TYPE;
            v885 = MethodType.methodType();
            v888 = new Object[3];
            v888[0] = v858;
            v889 = &aBxes[3];
            v888[1] = v889;
            v888[2] = v885;
            v1480 = InternalUtil.invokeMethodHandle();
            v1480 = InternalUtil.spreadOf();
            v892 = NewGlobalRef(v1480);
            v1480 = sub_46EF4360ED20(a1, 49410, v892);
        }
        v894 = new Object[3];
        v894[0] = v856;
        v900 = Long.valueOf();
        v894[1] = v900;
        v902 = Long.valueOf();
        v894[2] = v902;
        v906 = InternalUtil.invokeSpread();
        v1481 = (int)(v906.booleanValue());
    }

    // native EA: 0x46ef3952c460  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean A(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            int v29;
            long v31;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v90;
            long v92;
            long v93;
            long v100;
            long v102;
            long v106;
            long v110;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v131;
            long v132;
            long v136;
            long v140;
            long v146;
            long v147;
            long v151;
            double v153;
            long v154;
            long v156;
            long v158;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v173;
            long v175;
            long v177;
            long v180;
            long v184;
            long v186;
            long v191;
            long v192;
            long v197;
            long v199;
            long v203;
            long v204;
            long v207;
            long v208;
            long v214;
            long v215;
            long v219;
            long v221;
            long v222;
            long v224;
            long v226;
            long v233;
            long v235;
            long v240;
            long v241;
            long v246;
            long v248;
            long v252;
            long v253;
            long v256;
            long v257;
            long v263;
            long v264;
            long v268;
            long v270;
            long v271;
            long v273;
            long v275;
            long v282;
            long v284;
            long v289;
            long v290;
            long v295;
            long v297;
            long v301;
            long v302;
            long v305;
            long v306;
            long v312;
            long v313;
            long v317;
            long v319;
            long v320;
            long v322;
            long v324;
            long v331;
            long v333;
            long v338;
            long v339;
            long v344;
            long v346;
            long v350;
            long v351;
            long v354;
            long v360;
            long v361;
            long v365;
            long v368;
            long v370;
            long v377;
            long v382;
            long v385;
            long v393;
            long v395;
            long v401;
            long v403;
            long v405;
            long v411;
            long v417;
            long v422;
            long v426;
            long v428;
            long v429;
            long v434;
            long v436;
            long v437;
            long v441;
            long v443;
            long v445;
            long v447;
            long v453;
            long v456;
            long v462;
            long v464;
            long v469;
            long v475;
            long v478;
            long v484;
            long v488;
            long v494;
            long v501;
            long v507;
            long v511;
            long v513;
            long v514;
            long v519;
            long v522;
            long v523;
            long v529;
            long v531;
            long v535;
            long v539;
            long v541;
            long v544;
            long v546;
            long v552;
            long v554;
            long v555;
            long v561;
            long v562;
            long v564;
            long v567;
            long v570;
            long v572;
            long v578;
            long v584;
            long v590;
            long v593;
            long v595;
            long v596;
            long v601;
            long v604;
            long v610;
            long v611;
            long v615;
            long v617;
            long v618;
            long v620;
            long v623;
            long v625;
            long v627;
            long v629;
            long v630;
            long v636;
            long v638;
            long v644;
            long v646;
            long v652;
            long v655;
            long v657;
            long v658;
            long v663;
            long v665;
            long v671;
            long v672;
            long v676;
            byte v678;
            long v679;
            long v684;
            long v685;
            long v691;
            long v693;
            long v697;
            long v701;
            long v703;
            long v706;
            long v708;
            long v714;
            long v716;
            long v722;
            long v723;
            long v724;
            long v730;
            long v732;
            long v733;
            byte v736;
            long v737;
            long v739;
            long v741;
            long v742;
            long v748;
            long v750;
            long v753;
            long v758;
            long v760;
            long v763;
            long v765;
            long v766;
            long v771;
            long v773;
            long v779;
            long v780;
            long v785;
            long v786;
            long v789;
            long v791;
            long v792;
            long v798;
            long v800;
            long v806;
            long v808;
            long v814;
            long v817;
            long v819;
            long v820;
            long v825;
            long v827;
            long v828;
            long v834;
            long v835;
            long v839;
            byte v841;
            long v844;
            long v847;
            long v850;
            long v855;
            long v860;
            long v863;
            long v865;
            long v871;
            long v873;
            long v879;
            long v880;
            long v885;
            long v886;
            long v887;
            long v891;
            long v893;
            long v900;
            long v905;
            long v914;
            long v916;
            long v922;
            long v926;
            long v928;
            long v929;
            long v935;
            long v937;
            long v941;
            long v946;
            long v948;
            long v951;
            long v953;
            long v954;
            long v959;
            long v961;
            long v962;
            long v968;
            long v969;
            long v974;
            long v977;
            long v979;
            long v986;
            long v990;
            long v996;
            long v999;
            long v1001;
            long v1002;
            long v1007;
            long v1010;
            long v1016;
            long v1017;
            long v1022;
            long v1023;
            long v1026;
            long v1028;
            long v1035;
            long v1042;
            long v1048;
            long v1051;
            long v1053;
            long v1059;
            long v1062;
            long v1068;
            long v1069;
            long v1073;
            long v1077;
            long v1079;
            long v1086;
            long v1091;
            long v1100;
            long v1102;
            long v1109;
            long v1114;
            long v1115;
            long v1120;
            long v1122;
            long v1124;
            long v1126;
            long v1128;
            long v1132;
            long v1135;
            long v1138;
            long v1142;
            long v1145;
            long v1147;
            long v1150;
            long v1153;
            long v1162;
            long v1163;
            long v1164;
            long v1165;
            long v1167;

        if (arg0 == 0) {
            // goto LABEL_292;
        }
        if (arg0.length <= 0) {
            // goto LABEL_293;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_293;
        }
        if (arg0[0] == 0) {
            // label LABEL_292:
            // label LABEL_293:
            return false;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(49359, v1162))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "P";
            v79[2] = v77;
            v1162 = InternalUtil.invokeMethodHandle();
            v1162 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49359, v85);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ h0.ab;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.intValue();
        if (((int)(NativeSupport.raw(49362, v1162))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v87 = Object.lookup();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v93 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v92 = env;
            if (String.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v93, 1, String.class);
            v92 = env;
            if (MethodType.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v93, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v102 = env;
            if (self.findStatic == 0) {
                // goto LABEL_457;
            }
            v1120 = NativeSupport.raw(a1, "c");
            v1163 = v87.findStatic();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v106 = NativeSupport.raw(a1, 2, Class.class, 0, v1120, v100);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v110 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_458;
            }
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v106[0] = v113;
            v106[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v92 = env;
            if (Object.class == 0) {
                // goto LABEL_456;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
            v118[0] = v87;
            v118[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v1162 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v1162 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v124 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49362, v124);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v32 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_125;
        }
        v37 = Long.valueOf();
        v32[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_125;
        }
        v42 = InternalUtil.invokeSpread();
        v44 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_35:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(49366, v1162))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v403 = Object.lookup();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v405 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
            v92 = env;
            if (String.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v405, 1, String.class);
            v92 = env;
            if (MethodType.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v405, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v411 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (h0.class == 0) {
                // goto LABEL_68;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v102 = env;
            if (self.findStatic == 0) {
                // goto LABEL_457;
            }
            v1132 = NativeSupport.raw(a1, "c");
            v403.findStatic();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v417 = NativeSupport.raw(a1, 3, Class.class, 0, v1132, v411);
            v92 = env;
            if (Object.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v417, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v110 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_458;
            }
            v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v417[1] = v422;
            v417[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v426 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v92 = env;
            if (Object.class == 0) {
                // goto LABEL_456;
            }
            v428 = NativeSupport.raw(a1, 3, Object.class, 0, v417);
            v428[0] = v403;
            v429 = &aBxes[3];
            v428[1] = v429;
            v428[2] = v426;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v1162 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v1162 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v434 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49366, v434);
        }
        v31 = env;
        if (Object.class == 0) {
            // label LABEL_126:
            v154 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        v126 = NativeSupport.raw(a1, 3, Object.class, 0, v32);
        v126[0] = v42;
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_125;
        }
        v131 = Long.valueOf();
        v126[1] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v132 = Long.valueOf();
        v126[2] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_125;
        }
        v136 = InternalUtil.invokeSpread();
        v44 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(49370, v1162))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v1163 = Object.lookup();
            // goto LABEL_68;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v488 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v488, 0, MethodHandles.Lookup.class);
            v92 = env;
            if (String.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v488, 1, String.class);
            v92 = env;
            if (MethodType.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v488, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v494 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (h0.class == 0) {
                // goto LABEL_68;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v102 = env;
            NativeSupport.raw(a1, "c");
            v1165 = v1163.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (Double.class == 0) {
                // goto LABEL_68;
            }
            v110 = env;
            v1167 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v92 = env;
            v501 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            NativeSupport.raw(a1, v501, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v110 = env;
            v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v501[1] = v507;
            v501[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v511 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v92 = env;
            v513 = NativeSupport.raw(a1, 3, Object.class, 0, v501, v494);
            v513[0] = v1163;
            v514 = &aBxes[3];
            v513[1] = v514;
            v513[2] = v511;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v1162 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v1162 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v519 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49370, v519);
            // goto LABEL_110;
            // goto LABEL_456;
            // goto LABEL_458;
            // label LABEL_456:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_69;
            // label LABEL_458:
            v46 = NativeSupport.raw(a1);
            // label LABEL_69:
            v90 = env;
            if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                // goto LABEL_1019;
            }
            // goto LABEL_129;
            // goto LABEL_1018;
            // label LABEL_457:
            v46 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        // label LABEL_110:
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v140 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
        v140[0] = v136;
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_125;
        }
        v146 = Long.valueOf();
        v140[1] = v146;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v147 = Long.valueOf();
        v140[2] = v147;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_125;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_125;
        }
        v151 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_68:
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
        }
        // label LABEL_125:
        v154 = NativeSupport.exceptionOccurred();
        // label LABEL_127:
        v156 = env;
        if (Pl.class == 0) {
            // goto LABEL_925;
        }
        if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
            // goto LABEL_926;
        }
        // label LABEL_129:
        if (((int)(NativeSupport.raw(49376, v1162))) != 0) {
            // goto LABEL_130;
        }
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        if (lookup == 0) {
            // goto LABEL_144;
        }
        v175 = Object.lookup();
        // goto LABEL_144;
        v158 = env;
        if (Class.class == 0) {
            // goto LABEL_164;
        }
        v177 = NativeSupport.raw(a1, 3, Class.class, 0);
        v158 = env;
        // label LABEL_164:
        v173 = NativeSupport.raw(a1);
        // goto LABEL_165;
        NativeSupport.raw(a1, v177, 2, v180);
        if (methodType == 0) {
            // goto LABEL_144;
        }
        v184 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        // goto LABEL_144;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_144;
        }
        v186 = env;
        if (self.findStatic == 0) {
            v173 = NativeSupport.raw(a1);
            // goto LABEL_165;
        }
        v1122 = NativeSupport.raw(a1, "c");
        v175.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (Pl.class == 0) {
            // goto LABEL_365;
        }
        v191 = env;
        v192 = NativeSupport.raw(a1, 3, Class.class, 0, v1122, v184);
        v191 = env;
        NativeSupport.raw(a1, v192, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_163:
            v204 = NativeSupport.exceptionOccurred();
            // goto LABEL_390;
        }
        v197 = env;
        if (Long.TYPE == 0) {
            v204 = NativeSupport.raw(a1);
            // goto LABEL_390;
        }
        v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v192[1] = v199;
        v192[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_163;
        }
        v203 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v191 = env;
        v447 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
        v447[0] = v175;
        v447[1] = "P";
        v447[2] = v203;
        v1162 = InternalUtil.invokeMethodHandle();
        v1162 = InternalUtil.spreadOf();
        v453 = NewGlobalRef(v1162);
        v1162 = sub_46EF4360ED20(a1, 49376, v453);
        // label LABEL_130:
        v158 = env;
        v159 = NativeSupport.raw(a1, 3, Object.class, 0);
        v159[0] = v154;
        v165 = Long.valueOf();
        v159[1] = v165;
        v166 = Long.valueOf();
        v159[2] = v166;
        v170 = InternalUtil.invokeSpread();
        v172 = env;
        if (NativeSupport.hasException()) {
            v173 = NativeSupport.raw(a1);
            // label LABEL_165:
            v156 = env;
            if (Pl.class == 0) {
                // goto LABEL_925;
            }
            if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
                // goto LABEL_926;
            }
            // goto LABEL_167;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v170 != 0) {
                Throw(v170);
            } else {
                v436 = env;
                if (NullPointerException.class == 0) {
                    v173 = NativeSupport.raw(a1);
                    // goto LABEL_165;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_144:
        v173 = NativeSupport.exceptionOccurred();
        // goto LABEL_165;
        // goto LABEL_164;
        // goto LABEL_163;
        v204 = NativeSupport.raw(a1);
        // label LABEL_390:
        if ((v204 instanceof Pl) == 0) {
            // goto LABEL_926;
        }
        // goto LABEL_167;
        v153 = v151.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (v153 > 0.0) {
            return false;
        }
        if (v153 >= 0.0) {
            if (v29 == 0) {
                return false;
            }
        } else {
            if (v29 == 0) {
                return false;
            }
        }
        if (((int)(NativeSupport.raw(49380, v1162))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_552;
            }
            if (lookup == 0) {
                // goto LABEL_552;
            }
            v1163 = Object.lookup();
            // goto LABEL_552;
            v522 = env;
            if (Class.class == 0) {
                // goto LABEL_550;
            }
            v523 = NativeSupport.raw(a1, 3, Class.class, 0);
            v522 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v523, 0, MethodHandles.Lookup.class);
            v522 = env;
            if (String.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v523, 1, String.class);
            v522 = env;
            if (MethodType.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v523, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_552;
            }
            v529 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            // goto LABEL_552;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_552;
            }
            v531 = env;
            if (self.findStatic == 0) {
                // goto LABEL_548;
            }
            v1135 = NativeSupport.raw(a1, "c");
            v1163 = v1163.findStatic();
            // goto LABEL_552;
            v522 = env;
            if (Class.class == 0) {
                // goto LABEL_550;
            }
            v535 = NativeSupport.raw(a1, 2, Class.class, 0, v1135, v529);
            if (Long.class == 0) {
                // goto LABEL_552;
            }
            v539 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_549;
            }
            v541 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v535[0] = v541;
            v535[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_552;
            }
            v544 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            v522 = env;
            if (Object.class == 0) {
                // goto LABEL_550;
            }
            v546 = NativeSupport.raw(a1, 3, Object.class, 0, v535);
            v546[0] = v1163;
            v546[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v546[2] = v544;
            if (InternalUtil.class == 0) {
                // goto LABEL_552;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_552;
            }
            v1162 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_552;
            }
            v1162 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            v552 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49380, v552);
        }
        v554 = env;
        if (Object.class == 0) {
            // label LABEL_546:
            v618 = NativeSupport.raw(a1);
            // label LABEL_543:
            v620 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_926;
            }
            if ((NativeSupport.raw(a1, v618, Pl.class)) == 0) {
                v464 = env;
                // label LABEL_403:
                if ((NativeSupport.raw(a1, v618, Pl.class)) == 0) {
                    // goto LABEL_926;
                }
                // goto LABEL_205;
            }
            // label LABEL_167:
            if (((int)(NativeSupport.raw(49386, v1162))) != 0) {
                // goto LABEL_168;
            }
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v224 = Object.lookup();
            // goto LABEL_182;
            v207 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v226 = NativeSupport.raw(a1, 3, Class.class, 0);
            v207 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v226, 0, MethodHandles.Lookup.class);
            v207 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v226, 1, String.class);
            v207 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v226, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_182;
            }
            v233 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v235 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v1124 = NativeSupport.raw(a1, "c");
            v224.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_182:
                v222 = NativeSupport.exceptionOccurred();
                // goto LABEL_203;
            }
            if (Pl.class == 0) {
                // goto LABEL_365;
            }
            v240 = env;
            v241 = NativeSupport.raw(a1, 3, Class.class, 0, v1124, v233);
            v240 = env;
            NativeSupport.raw(a1, v241, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_201;
            }
            v246 = env;
            if (Long.TYPE == 0) {
                v253 = NativeSupport.raw(a1);
                // goto LABEL_402;
            }
            v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v241[1] = v248;
            v241[2] = Long.TYPE;
            // label LABEL_201:
            // label LABEL_402:
            v464 = env;
            // goto LABEL_403;
            v240 = env;
            v456 = NativeSupport.raw(a1, 3, Object.class, 0, v241);
            v456[0] = v224;
            v456[1] = "P";
            v456[2] = v252;
            v1162 = InternalUtil.invokeMethodHandle();
            v1162 = InternalUtil.spreadOf();
            v462 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49386, v462);
            // label LABEL_168:
            v207 = env;
            v208 = NativeSupport.raw(a1, 3, Object.class, 0);
            v208[0] = v253;
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_182;
            }
            v214 = Long.valueOf();
            v208[1] = v214;
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v215 = Long.valueOf();
            v208[2] = v215;
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_182;
            }
            v219 = InternalUtil.invokeSpread();
            v221 = env;
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_182;
            }
            if (v219 != 0) {
                Throw(v219);
                // goto LABEL_182;
            }
            v441 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_182;
            v222 = NativeSupport.raw(a1);
            // label LABEL_203:
            v156 = env;
            if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                // goto LABEL_926;
            }
            // goto LABEL_205;
            // label LABEL_925:
            NativeSupport.raw(a1);
            // goto LABEL_926;
            // label LABEL_202:
            v222 = NativeSupport.raw(a1);
            // goto LABEL_203;
            // goto LABEL_201;
            v253 = NativeSupport.raw(a1);
            // goto LABEL_402;
        }
        v555 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v561 = Long.valueOf();
        v555[0] = v561;
        if (NativeSupport.hasException()) {
            // goto LABEL_552;
        }
        v562 = Long.valueOf();
        v555[1] = v562;
        if (NativeSupport.hasException()) {
            // goto LABEL_552;
        }
        // label LABEL_542:
        v618 = NativeSupport.exceptionOccurred();
        // goto LABEL_543;
        v1163 = v564.method();
        v567 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_541:
            v617 = NativeSupport.raw(a1);
            // goto LABEL_553;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_552;
        }
        if (((int)(NativeSupport.raw(49383, v1162))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_552;
            }
            if (lookup == 0) {
                // goto LABEL_552;
            }
            v570 = Object.lookup();
            // goto LABEL_552;
            v522 = env;
            if (Class.class == 0) {
                // goto LABEL_550;
            }
            v572 = NativeSupport.raw(a1, 3, Class.class, 0);
            v522 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
            v522 = env;
            if (String.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v572, 1, String.class);
            v522 = env;
            if (MethodType.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v572, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_552;
            }
            v578 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            // goto LABEL_552;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_552;
            }
            v531 = env;
            v1138 = NativeSupport.raw(a1, "c");
            v1164 = v570.findStatic();
            // goto LABEL_552;
            v522 = env;
            if (Class.class == 0) {
                // goto LABEL_550;
            }
            v584 = NativeSupport.raw(a1, 3, Class.class, 0, v1138, v578);
            v522 = env;
            if (Object.class == 0) {
                // goto LABEL_550;
            }
            NativeSupport.raw(a1, v584, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_552;
            }
            v539 = env;
            v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v584[1] = v590;
            v584[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_552;
            }
            v593 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            v522 = env;
            v595 = NativeSupport.raw(a1, 3, Object.class, 0, v584);
            v595[0] = v570;
            v596 = &aBxes[3];
            v595[1] = v596;
            v595[2] = v593;
            if (InternalUtil.class == 0) {
                // goto LABEL_552;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_552;
            }
            v1162 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_552;
            }
            v1162 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_552;
            }
            v601 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49383, v601);
            // goto LABEL_531;
            // label LABEL_550:
            v617 = NativeSupport.raw(a1);
            // goto LABEL_553;
            // label LABEL_549:
            v617 = NativeSupport.raw(a1);
            // goto LABEL_553;
            // label LABEL_548:
            v617 = NativeSupport.raw(a1);
            // goto LABEL_553;
        }
        // label LABEL_531:
        v554 = env;
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        v604 = NativeSupport.raw(a1, 3, Object.class, 0, v555);
        v604[0] = v1163;
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v610 = Long.valueOf();
        v604[1] = v610;
        v611 = Long.valueOf();
        v604[2] = v611;
        v615 = InternalUtil.invokeSpread();
        v567 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_541;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_552;
        }
        if (v22 < 0xC5CCB4DC03970090) {
            // goto LABEL_716;
        }
        if (((int)(NativeSupport.raw(49389, v1162))) != 0) {
            // goto LABEL_590;
        }
        if (Object.class == 0) {
            // goto LABEL_603;
        }
        if (lookup == 0) {
            // goto LABEL_603;
        }
        v627 = Object.lookup();
        // goto LABEL_603;
        v629 = env;
        v630 = NativeSupport.raw(a1, 3, Class.class, 0);
        v629 = env;
        NativeSupport.raw(a1, v630, 0, MethodHandles.Lookup.class);
        v629 = env;
        NativeSupport.raw(a1, v630, 1, String.class);
        v629 = env;
        NativeSupport.raw(a1, v630, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_603;
        }
        v636 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_603;
        }
        // goto LABEL_603;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_603;
        }
        v638 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v1164 = v627.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            if (Boolean.class == 0) {
                // goto LABEL_603;
            }
            v644 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v629 = env;
            if (Class.class == 0) {
                // goto LABEL_604;
            }
            v646 = NativeSupport.raw(a1, 3, Class.class, 0);
            v629 = env;
            if (Object.class == 0) {
                // goto LABEL_604;
            }
            NativeSupport.raw(a1, v646, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_603:
                v679 = NativeSupport.exceptionOccurred();
                // goto LABEL_607;
            }
            v644 = env;
            v652 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v646[1] = v652;
            v646[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_603;
            }
            v655 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            v629 = env;
            v657 = NativeSupport.raw(a1, 3, Object.class, 0, v646, v636);
            v657[0] = v627;
            v658 = &aBxes[3];
            v657[1] = v658;
            v657[2] = v655;
            if (InternalUtil.class == 0) {
                // goto LABEL_603;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_603;
            }
            v1162 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_603;
            }
            v1162 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            v663 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49389, v663);
            // label LABEL_590:
            v629 = env;
            v665 = NativeSupport.raw(a1, 3, Object.class, 0, v604);
            v665[0] = v615;
            if (Long.class == 0) {
                // goto LABEL_603;
            }
            if (Long.class == 0) {
                // goto LABEL_603;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_603;
            }
            v671 = Long.valueOf();
            v665[1] = v671;
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            v672 = Long.valueOf();
            v665[2] = v672;
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_603;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_603;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_603;
            }
            v676 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            if (Boolean.class == 0) {
                // goto LABEL_603;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_603;
            }
            v678 = v676.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_603;
            }
            if (v678 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(49394, v1162))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_646;
                }
                if (lookup == 0) {
                    // goto LABEL_646;
                }
                v1163 = Object.lookup();
                // goto LABEL_646;
                v684 = env;
                if (Class.class == 0) {
                    // goto LABEL_649;
                }
                v685 = NativeSupport.raw(a1, 3, Class.class, 0);
                v684 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_649;
                }
                NativeSupport.raw(a1, v685, 0, MethodHandles.Lookup.class);
                v684 = env;
                if (String.class == 0) {
                    // goto LABEL_649;
                }
                NativeSupport.raw(a1, v685, 1, String.class);
                v684 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_649;
                }
                NativeSupport.raw(a1, v685, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_646;
                }
                v691 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_646;
                }
                // goto LABEL_646;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_646;
                }
                v693 = env;
                if (self.findStatic == 0) {
                    v724 = NativeSupport.raw(a1);
                    // goto LABEL_650;
                }
                v1142 = NativeSupport.raw(a1, "c");
                v1163 = v1163.findStatic();
                // goto LABEL_646;
                v684 = env;
                if (Class.class == 0) {
                    // goto LABEL_649;
                }
                v697 = NativeSupport.raw(a1, 2, Class.class, 0, v1142, v691);
                if (Long.class == 0) {
                    // label LABEL_646:
                    v724 = NativeSupport.exceptionOccurred();
                    // goto LABEL_650;
                }
                v701 = env;
                if (Long.TYPE == 0) {
                    v724 = NativeSupport.raw(a1);
                    // goto LABEL_650;
                }
                v703 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v697[0] = v703;
                v697[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_646;
                }
                v706 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_646;
                }
                v684 = env;
                if (Object.class == 0) {
                    // label LABEL_649:
                    v724 = NativeSupport.raw(a1);
                    // label LABEL_650:
                    v623 = env;
                    if ((NativeSupport.raw(a1, v724, Pl.class)) == 0) {
                        if ((v724 instanceof Pl) == 0) {
                            // goto LABEL_1019;
                        }
                        // goto LABEL_281;
                    }
                    // goto LABEL_243;
                    // goto LABEL_664;
                }
                v708 = NativeSupport.raw(a1, 3, Object.class, 0, v697);
                v708[0] = v1163;
                v708[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v708[2] = v706;
                if (InternalUtil.class == 0) {
                    // goto LABEL_646;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_646;
                }
                v1162 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_646;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_646;
                }
                v1162 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_646;
                }
                v714 = NewGlobalRef(v1162);
                v1162 = sub_46EF4360ED20(a1, 49394, v714);
            }
            v684 = env;
            v716 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_646;
            }
            if (Long.class == 0) {
                // goto LABEL_646;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_646;
            }
            v722 = Long.valueOf();
            v716[0] = v722;
            if (NativeSupport.hasException()) {
                // goto LABEL_646;
            }
            v723 = Long.valueOf();
            v716[1] = v723;
            if (NativeSupport.hasException()) {
                // goto LABEL_646;
            }
            v730 = InternalUtil.invokeSpread();
            v732 = env;
            if (NativeSupport.hasException()) {
                v733 = NativeSupport.raw(a1);
                // label LABEL_661:
                v623 = env;
                if (Pl.class == 0) {
                    // goto LABEL_664;
                }
                if ((NativeSupport.raw(a1, v733, Pl.class)) != 0) {
                    // goto LABEL_243;
                }
                v736 = v733 instanceof Pl;
                // goto LABEL_714;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v22 < 2) {
                    // goto LABEL_840;
                }
                if (((int)(NativeSupport.raw(49400, v1162))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_711;
                    }
                    if (lookup == 0) {
                        // goto LABEL_711;
                    }
                    v739 = Object.lookup();
                    // goto LABEL_711;
                    v741 = env;
                    if (Class.class == 0) {
                        // goto LABEL_709;
                    }
                    v742 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v741 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_709;
                    }
                    NativeSupport.raw(a1, v742, 0, MethodHandles.Lookup.class);
                    v741 = env;
                    if (String.class == 0) {
                        // goto LABEL_709;
                    }
                    NativeSupport.raw(a1, v742, 1, String.class);
                    v741 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_709;
                    }
                    NativeSupport.raw(a1, v742, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_711;
                    }
                    v748 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_711;
                    }
                    // goto LABEL_711;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_711;
                    }
                    v750 = env;
                    if (self.findStatic == 0) {
                        v786 = NativeSupport.raw(a1);
                        // goto LABEL_712;
                    }
                    v1145 = NativeSupport.raw(a1, "c");
                    v1164 = v739.findStatic();
                    // label LABEL_711:
                    v786 = NativeSupport.exceptionOccurred();
                    // goto LABEL_712;
                    v741 = env;
                    if (Class.class == 0) {
                        // goto LABEL_709;
                    }
                    v753 = NativeSupport.raw(a1, 3, Class.class, 0, v1145, v748);
                    v741 = env;
                    if (Object.class == 0) {
                        // goto LABEL_709;
                    }
                    NativeSupport.raw(a1, v753, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_711;
                    }
                    v758 = env;
                    if (Long.TYPE == 0) {
                        v786 = NativeSupport.raw(a1);
                        // goto LABEL_712;
                    }
                    v760 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v753[1] = v760;
                    v753[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_711;
                    }
                    v763 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_711;
                    }
                    v741 = env;
                    if (Object.class == 0) {
                        // label LABEL_709:
                        v786 = NativeSupport.raw(a1);
                        // goto LABEL_712;
                    }
                    v765 = NativeSupport.raw(a1, 3, Object.class, 0, v753);
                    v765[0] = v739;
                    v766 = &aBxes[3];
                    v765[1] = v766;
                    v765[2] = v763;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_711;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_711;
                    }
                    v1162 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_711;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_711;
                    }
                    v1162 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_711;
                    }
                    v771 = NewGlobalRef(v1162);
                    v1162 = sub_46EF4360ED20(a1, 49400, v771);
                }
                v741 = env;
                v773 = NativeSupport.raw(a1, 3, Object.class, 0, v716);
                v773[0] = v730;
                v779 = Long.valueOf();
                v773[1] = v779;
                v780 = Long.valueOf();
                v773[2] = v780;
                v625 = InternalUtil.invokeSpread();
                v785 = env;
                if (NativeSupport.hasException()) {
                    v786 = NativeSupport.raw(a1);
                    // label LABEL_712:
                    v90 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1018;
                    }
                    v736 = NativeSupport.raw(a1, v786, Pl.class);
                    // label LABEL_714:
                    if (v736 == 0) {
                        // goto LABEL_1019;
                    }
                    // goto LABEL_281;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // label LABEL_716:
                    if (((int)(NativeSupport.raw(49403, v1162))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_808;
                        }
                        if (lookup == 0) {
                            // goto LABEL_808;
                        }
                        v789 = Object.lookup();
                        // goto LABEL_808;
                        v791 = env;
                        if (Class.class == 0) {
                            // goto LABEL_801;
                        }
                        v792 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v791 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_801;
                        }
                        NativeSupport.raw(a1, v792, 0, MethodHandles.Lookup.class);
                        v791 = env;
                        if (String.class == 0) {
                            // goto LABEL_801;
                        }
                        NativeSupport.raw(a1, v792, 1, String.class);
                        v791 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_801;
                        }
                        NativeSupport.raw(a1, v792, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_808;
                        }
                        v798 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_808;
                        }
                        // goto LABEL_808;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_808;
                        }
                        v800 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_799;
                        }
                        NativeSupport.raw(a1, "c");
                        v1164 = v789.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_808;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_808;
                        }
                        v806 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_800;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v791 = env;
                        if (Class.class == 0) {
                            // goto LABEL_801;
                        }
                        v808 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v791 = env;
                        if (Object.class == 0) {
                            // goto LABEL_801;
                        }
                        NativeSupport.raw(a1, v808, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_808;
                        }
                        v806 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_800;
                        }
                        v814 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v808[1] = v814;
                        v808[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_808;
                        }
                        v817 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_808;
                        }
                        v791 = env;
                        if (Object.class == 0) {
                            // goto LABEL_801;
                        }
                        v819 = NativeSupport.raw(a1, 3, Object.class, 0, v808, v798);
                        v819[0] = v789;
                        v820 = &aBxes[3];
                        v819[1] = v820;
                        v819[2] = v817;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_808;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_808;
                        }
                        v1162 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_808;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_808;
                        }
                        v1162 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_808;
                        }
                        v825 = NewGlobalRef(v1162);
                        v1162 = sub_46EF4360ED20(a1, 49403, v825);
                    }
                    v827 = env;
                    if (Object.class == 0) {
                        // goto LABEL_802;
                    }
                    v828 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v828[0] = v625;
                    if (Long.class == 0) {
                        // goto LABEL_803;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_803;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_803;
                    }
                    v834 = Long.valueOf();
                    v828[1] = v834;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    v835 = Long.valueOf();
                    v828[2] = v835;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_803;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_803;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_803;
                    }
                    v839 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_803;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_803;
                    }
                    v841 = v839.booleanValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    if (v841 != 0) {
                        return false;
                    }
                    if (((int)(NativeSupport.raw(49408, v1162))) != 0) {
                        // label LABEL_788:
                        v827 = env;
                        v873 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v879 = Long.valueOf();
                        v873[0] = v879;
                        v880 = Long.valueOf();
                        v873[1] = v880;
                        v737 = InternalUtil.invokeSpread();
                        v885 = env;
                        if (NativeSupport.hasException()) {
                            v886 = NativeSupport.raw(a1);
                            // goto LABEL_809;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_808;
                        }
                        // label LABEL_840:
                        if (((int)(NativeSupport.raw(49413, v1162))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_972;
                            }
                            if (lookup == 0) {
                                // goto LABEL_972;
                            }
                            v926 = Object.lookup();
                            // goto LABEL_972;
                            v928 = env;
                            if (Class.class == 0) {
                                // goto LABEL_975;
                            }
                            v929 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v928 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v929, 0, MethodHandles.Lookup.class);
                            v928 = env;
                            if (String.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v929, 1, String.class);
                            v928 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v929, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_972;
                            }
                            v935 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            // goto LABEL_972;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_972;
                            }
                            v937 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_973;
                            }
                            v1150 = NativeSupport.raw(a1, "c");
                            v1164 = v926.findStatic();
                            // goto LABEL_972;
                            v928 = env;
                            if (Class.class == 0) {
                                // goto LABEL_975;
                            }
                            v941 = NativeSupport.raw(a1, 3, Class.class, 0, v1150, v935);
                            v928 = env;
                            if (Object.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v941, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_972;
                            }
                            v946 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_974;
                            }
                            v948 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v941[1] = v948;
                            v941[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_972;
                            }
                            v951 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            v928 = env;
                            if (Object.class == 0) {
                                // goto LABEL_975;
                            }
                            v953 = NativeSupport.raw(a1, 3, Object.class, 0, v941);
                            v953[0] = v926;
                            v954 = &aBxes[3];
                            v953[1] = v954;
                            v953[2] = v951;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_972;
                            }
                            v1162 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_972;
                            }
                            v1162 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            v959 = NewGlobalRef(v1162);
                            v1162 = sub_46EF4360ED20(a1, 49413, v959);
                        }
                        v961 = env;
                        if (Object.class != 0) {
                            v962 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v962[0] = v737;
                            if (Long.class == 0) {
                                // goto LABEL_972;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_972;
                            }
                            v968 = Long.valueOf();
                            v962[1] = v968;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            v969 = Long.valueOf();
                            v962[2] = v969;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_972;
                            }
                            v1163 = InternalUtil.invokeSpread();
                            v974 = env;
                            if (NativeSupport.hasException()) {
                                // label LABEL_919:
                                v1022 = NativeSupport.raw(a1);
                                // label LABEL_976:
                                v90 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1018;
                                }
                                if ((NativeSupport.raw(a1, v1022, Pl.class)) == 0) {
                                    // goto LABEL_1019;
                                }
                                // label LABEL_978:
                                if (((int)(NativeSupport.raw(49421, v1162))) == 0) {
                                    v1077 = Object.lookup();
                                    return false;
                                    v1079 = new Class[3];
                                    v1079[0] = MethodHandles.Lookup.class;
                                    v1079[1] = String.class;
                                    v1079[2] = MethodType.class;
                                    v1086 = MethodType.methodType();
                                    return false;
                                    v1164 = v1077.findStatic();
                                    return false;
                                    v1091 = new Class[3];
                                    v1091[0] = Object.class;
                                    v1091[1] = Long.TYPE;
                                    v1091[2] = Long.TYPE;
                                    v1100 = MethodType.methodType();
                                    v1102 = new Object[3];
                                    v1102[0] = v1077;
                                    v1102[1] = "P";
                                    v1102[2] = v1100;
                                    v1162 = InternalUtil.invokeMethodHandle();
                                    v1162 = InternalUtil.spreadOf();
                                    v922 = NewGlobalRef(v1162);
                                    // goto LABEL_1007;
                                }
                                // label LABEL_1008:
                                v1109 = new Object[3];
                                v1109[0] = v1022;
                                v1114 = Long.valueOf();
                                v1109[1] = v1114;
                                v1115 = Long.valueOf();
                                v1109[2] = v1115;
                                v365 = InternalUtil.invokeSpread();
                                // label LABEL_291:
                                if (v365 == 0) {
                                    // goto LABEL_292;
                                }
                                // goto LABEL_366;
                                return false;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_972;
                            }
                            if (((int)(NativeSupport.raw(49417, v1162))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_972;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_972;
                                }
                                v977 = Object.lookup();
                                // goto LABEL_972;
                                v928 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_975;
                                }
                                v979 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v928 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_975;
                                }
                                NativeSupport.raw(a1, v979, 0, MethodHandles.Lookup.class);
                                v928 = env;
                                if (String.class == 0) {
                                    // goto LABEL_975;
                                }
                                NativeSupport.raw(a1, v979, 1, String.class);
                                v928 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_975;
                                }
                                NativeSupport.raw(a1, v979, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_972;
                                }
                                v986 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_972;
                                }
                                // goto LABEL_972;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_972;
                                }
                                v937 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_973;
                                }
                                v1153 = NativeSupport.raw(a1, "c");
                                v1164 = v977.findStatic();
                                // goto LABEL_972;
                                v928 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_975;
                                }
                                v990 = NativeSupport.raw(a1, 3, Class.class, 0, v1153, v986);
                                v928 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_975;
                                }
                                NativeSupport.raw(a1, v990, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_972;
                                }
                                v946 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_974;
                                }
                                v996 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v990[1] = v996;
                                v990[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_972;
                                }
                                v999 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_972;
                                }
                                v928 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_975;
                                }
                                v1001 = NativeSupport.raw(a1, 3, Object.class, 0, v990);
                                v1001[0] = v977;
                                v1002 = &aBxes[3];
                                v1001[1] = v1002;
                                v1001[2] = v999;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_972;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_972;
                                }
                                v1162 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_972;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_972;
                                }
                                v1162 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_972;
                                }
                                v1007 = NewGlobalRef(v1162);
                                v1162 = sub_46EF4360ED20(a1, 49417, v1007);
                            }
                            v928 = env;
                            if (Object.class == 0) {
                                // goto LABEL_975;
                            }
                            v1010 = NativeSupport.raw(a1, 3, Object.class, 0, v962);
                            v1010[0] = v1022;
                            if (Long.class == 0) {
                                // goto LABEL_972;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_972;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_972;
                            }
                            v1016 = Long.valueOf();
                            v1010[1] = v1016;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            v1017 = Long.valueOf();
                            v1010[2] = v1017;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_972;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_972;
                            }
                            v1163 = InternalUtil.invokeSpread();
                            v974 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_919;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_972;
                            }
                            if (((int)(NativeSupport.raw(49419, v1162))) != 0) {
                                // goto LABEL_959;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_972;
                            }
                            if (lookup == 0) {
                                // goto LABEL_972;
                            }
                            v1026 = Object.lookup();
                            // goto LABEL_972;
                            v928 = env;
                            if (Class.class == 0) {
                                // goto LABEL_975;
                            }
                            v1028 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v928 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v1028, 0, MethodHandles.Lookup.class);
                            v928 = env;
                            if (String.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v1028, 1, String.class);
                            v928 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v1028, 2, MethodType.class);
                            // label LABEL_972:
                            v1022 = NativeSupport.exceptionOccurred();
                            // goto LABEL_976;
                            v937 = env;
                            NativeSupport.raw(a1, "c");
                            v1164 = v1026.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_972;
                            }
                            if (Double.class == 0) {
                                // goto LABEL_972;
                            }
                            v946 = env;
                            NativeSupport.raw(a1, Double.class, Double.TYPE);
                            v928 = env;
                            if (Class.class == 0) {
                                // goto LABEL_975;
                            }
                            v1042 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v928 = env;
                            if (Object.class == 0) {
                                // goto LABEL_975;
                            }
                            NativeSupport.raw(a1, v1042, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_972;
                            }
                            v946 = env;
                            v1048 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v1042[1] = v1048;
                            v1042[2] = Long.TYPE;
                            v1051 = MethodType.class.method();
                            v928 = env;
                            if (Object.class == 0) {
                                // goto LABEL_975;
                            }
                            v1053 = NativeSupport.raw(a1, 3, Object.class, 0, v1042, v1035);
                            v1053[0] = v1026;
                            v1053[1] = "\u00c9";
                            v1053[2] = v1051;
                            v1162 = InternalUtil.invokeMethodHandle();
                            v1162 = InternalUtil.spreadOf();
                            v1059 = NewGlobalRef(v1162);
                            v1162 = sub_46EF4360ED20(a1, 49419, v1059);
                            // label LABEL_959:
                            v928 = env;
                            v1062 = NativeSupport.raw(a1, 3, Object.class, 0, v1010);
                            v1062[0] = v1163;
                            v1068 = Long.valueOf();
                            v1062[1] = v1068;
                            v1069 = Long.valueOf();
                            v1062[2] = v1069;
                            v1073 = InternalUtil.invokeSpread();
                            v1073.doubleValue();
                            return false;
                            // goto LABEL_972;
                            // label LABEL_975:
                            v1022 = NativeSupport.raw(a1);
                            // goto LABEL_976;
                            // goto LABEL_972;
                            // label LABEL_974:
                            v1022 = NativeSupport.raw(a1);
                            // goto LABEL_976;
                            // label LABEL_973:
                            v1022 = NativeSupport.raw(a1);
                            // goto LABEL_976;
                            v1023 = NativeSupport.exceptionOccurred();
                        } else {
                            v1023 = NativeSupport.raw(a1);
                        }
                        v156 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_925;
                        }
                        if ((NativeSupport.raw(a1, v1023, Pl.class)) == 0) {
                            // goto LABEL_926;
                        }
                        // goto LABEL_978;
                        // goto LABEL_803;
                        // label LABEL_808:
                        v886 = NativeSupport.exceptionOccurred();
                        // label LABEL_809:
                        v90 = env;
                        if ((NativeSupport.raw(a1, v886, Pl.class)) == 0) {
                            // goto LABEL_1019;
                        }
                        // label LABEL_811:
                        if (((int)(NativeSupport.raw(49412, v1162))) == 0) {
                            v891 = Object.lookup();
                            return false;
                            v893 = new Class[3];
                            v893[0] = MethodHandles.Lookup.class;
                            v893[1] = String.class;
                            v893[2] = MethodType.class;
                            v900 = MethodType.methodType();
                            return false;
                            v1164 = v891.findStatic();
                            return false;
                            v905 = new Class[3];
                            v905[0] = Object.class;
                            v905[1] = Long.TYPE;
                            v905[2] = Long.TYPE;
                            v914 = MethodType.methodType();
                            v916 = new Object[3];
                            v916[0] = v891;
                            v916[1] = "P";
                            v916[2] = v914;
                            v1162 = InternalUtil.invokeMethodHandle();
                            v1162 = InternalUtil.spreadOf();
                            v922 = NewGlobalRef(v1162);
                            // label LABEL_1007:
                            v1162 = sub_46EF4360ED20(a1, 49412, v922);
                            // goto LABEL_1008;
                        }
                        // goto LABEL_1008;
                        // label LABEL_1018:
                        NativeSupport.raw(a1);
                        // goto LABEL_1019;
                        // label LABEL_803:
                        v887 = NativeSupport.exceptionOccurred();
                        // goto LABEL_804;
                        // label LABEL_802:
                        v887 = NativeSupport.raw(a1);
                        // label LABEL_804:
                        v156 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_925;
                        }
                        if ((NativeSupport.raw(a1, v887, Pl.class)) == 0) {
                            // goto LABEL_926;
                        }
                        // goto LABEL_811;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_808;
                    }
                    if (lookup == 0) {
                        // goto LABEL_808;
                    }
                    v1163 = Object.lookup();
                    // goto LABEL_808;
                    v791 = env;
                    if (Class.class == 0) {
                        // goto LABEL_801;
                    }
                    v844 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v791 = env;
                    // label LABEL_801:
                    v886 = NativeSupport.raw(a1);
                    // goto LABEL_809;
                    NativeSupport.raw(a1, v844, 2, v847);
                    if (methodType == 0) {
                        // goto LABEL_808;
                    }
                    v850 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    // goto LABEL_808;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_808;
                    }
                    v800 = env;
                    v1147 = NativeSupport.raw(a1, "c");
                    v1163 = v1163.findStatic();
                    // goto LABEL_808;
                    v791 = env;
                    if (Class.class == 0) {
                        // goto LABEL_801;
                    }
                    v855 = NativeSupport.raw(a1, 2, Class.class, 0, v1147, v850);
                    if (Long.class == 0) {
                        // goto LABEL_808;
                    }
                    v806 = env;
                    v860 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v855[0] = v860;
                    v855[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_808;
                    }
                    v863 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    v791 = env;
                    v865 = NativeSupport.raw(a1, 3, Object.class, 0, v855);
                    v865[0] = v1163;
                    v865[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v865[2] = v863;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_808;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_808;
                    }
                    v1162 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_808;
                    }
                    v1162 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_808;
                    }
                    v871 = NewGlobalRef(v1162);
                    v1162 = sub_46EF4360ED20(a1, 49408, v871);
                    // goto LABEL_788;
                    // goto LABEL_801;
                    // label LABEL_800:
                    v886 = NativeSupport.raw(a1);
                    // goto LABEL_809;
                    // label LABEL_799:
                    v886 = NativeSupport.raw(a1);
                    // goto LABEL_809;
                }
                // goto LABEL_711;
                // goto LABEL_709;
            }
            v733 = NativeSupport.exceptionOccurred();
            // goto LABEL_661;
            // goto LABEL_649;
            // goto LABEL_604;
            // goto LABEL_604;
            v679 = NativeSupport.raw(a1);
        } else {
            v679 = NativeSupport.raw(a1);
        }
        // label LABEL_607:
        v623 = env;
        if ((NativeSupport.raw(a1, v679, Pl.class)) == 0) {
            if ((v679 instanceof Pl) == 0) {
                // goto LABEL_1019;
            }
            // goto LABEL_243;
        }
        // goto LABEL_205;
        // goto LABEL_664;
        // label LABEL_604:
        v679 = NativeSupport.raw(a1);
        // goto LABEL_607;
        // goto LABEL_542;
        // label LABEL_552:
        v617 = NativeSupport.exceptionOccurred();
        // label LABEL_553:
        v623 = env;
        if ((NativeSupport.raw(a1, v617, Pl.class)) != 0) {
            // goto LABEL_167;
        }
        if ((v617 instanceof Pl) == 0) {
            // goto LABEL_1019;
        }
        // label LABEL_205:
        if (((int)(NativeSupport.raw(49391, v1162))) != 0) {
            // goto LABEL_206;
        }
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        if (lookup == 0) {
            // goto LABEL_220;
        }
        v273 = Object.lookup();
        // goto LABEL_220;
        v256 = env;
        if (Class.class == 0) {
            // goto LABEL_240;
        }
        v275 = NativeSupport.raw(a1, 3, Class.class, 0);
        v256 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
        v256 = env;
        if (String.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v275, 1, String.class);
        v256 = env;
        if (MethodType.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v275, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_220;
        }
        v282 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        // goto LABEL_220;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_220;
        }
        v284 = env;
        if (self.findStatic == 0) {
            v271 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v1126 = NativeSupport.raw(a1, "c");
        v273.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_220:
            v271 = NativeSupport.exceptionOccurred();
            // goto LABEL_241;
        }
        if (Pl.class == 0) {
            // goto LABEL_365;
        }
        v289 = env;
        if (Class.class == 0) {
            // goto LABEL_413;
        }
        v290 = NativeSupport.raw(a1, 3, Class.class, 0, v1126, v282);
        v289 = env;
        if (Object.class == 0) {
            // goto LABEL_413;
        }
        NativeSupport.raw(a1, v290, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_239:
            v302 = NativeSupport.exceptionOccurred();
            // goto LABEL_414;
        }
        v295 = env;
        if (Long.TYPE == 0) {
            v302 = NativeSupport.raw(a1);
            // goto LABEL_414;
        }
        v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v290[1] = v297;
        v290[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_239;
        }
        v301 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        v289 = env;
        if (Object.class == 0) {
            // label LABEL_413:
            v302 = NativeSupport.raw(a1);
            // label LABEL_414:
            if ((v302 instanceof Pl) == 0) {
                // goto LABEL_926;
            }
            // goto LABEL_243;
        }
        v469 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
        v469[0] = v273;
        v469[1] = "P";
        v469[2] = v301;
        if (InternalUtil.class == 0) {
            // goto LABEL_239;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_239;
        }
        v1162 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_239;
        }
        v1162 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        v475 = NewGlobalRef(v1162);
        v1162 = sub_46EF4360ED20(a1, 49391, v475);
        // label LABEL_206:
        v256 = env;
        if (Object.class == 0) {
            // label LABEL_240:
            v271 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v257 = NativeSupport.raw(a1, 3, Object.class, 0);
        v257[0] = v302;
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_220;
        }
        v263 = Long.valueOf();
        v257[1] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        v264 = Long.valueOf();
        v257[2] = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_220;
        }
        v268 = InternalUtil.invokeSpread();
        v270 = env;
        if (NativeSupport.hasException()) {
            v271 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_220;
        }
        if (v268 != 0) {
            Throw(v268);
            // goto LABEL_220;
        }
        v443 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_220;
        v271 = NativeSupport.raw(a1);
        // label LABEL_241:
        v156 = env;
        if (Pl.class == 0) {
            // goto LABEL_925;
        }
        if ((NativeSupport.raw(a1, v271, Pl.class)) == 0) {
            // goto LABEL_926;
        }
        // label LABEL_243:
        if (((int)(NativeSupport.raw(49397, v1162))) != 0) {
            // goto LABEL_244;
        }
        if (Object.class == 0) {
            // goto LABEL_258;
        }
        if (lookup == 0) {
            // goto LABEL_258;
        }
        v322 = Object.lookup();
        // goto LABEL_258;
        v305 = env;
        if (Class.class == 0) {
            // goto LABEL_278;
        }
        v324 = NativeSupport.raw(a1, 3, Class.class, 0);
        v305 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_278;
        }
        NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
        v305 = env;
        if (String.class == 0) {
            // goto LABEL_278;
        }
        NativeSupport.raw(a1, v324, 1, String.class);
        v305 = env;
        if (MethodType.class == 0) {
            // goto LABEL_278;
        }
        NativeSupport.raw(a1, v324, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_258;
        }
        v331 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        // goto LABEL_258;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_258;
        }
        v333 = env;
        if (self.findStatic == 0) {
            v320 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        v1128 = NativeSupport.raw(a1, "c");
        v322.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_258:
            v320 = NativeSupport.exceptionOccurred();
            // goto LABEL_279;
        }
        if (Pl.class == 0) {
            // label LABEL_365:
            v365 = NativeSupport.exceptionOccurred();
            // label LABEL_366:
            v437 = env;
            // label LABEL_927:
            NativeSupport.raw(a1, v365);
            return false;
        }
        v338 = env;
        if (Class.class == 0) {
            // goto LABEL_424;
        }
        v339 = NativeSupport.raw(a1, 3, Class.class, 0, v1128, v331);
        v338 = env;
        if (Object.class == 0) {
            // goto LABEL_424;
        }
        NativeSupport.raw(a1, v339, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_277:
            v351 = NativeSupport.exceptionOccurred();
            // goto LABEL_425;
        }
        v344 = env;
        if (Long.TYPE == 0) {
            v351 = NativeSupport.raw(a1);
            // goto LABEL_425;
        }
        v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v339[1] = v346;
        v339[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_277;
        }
        v350 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        v338 = env;
        if (Object.class == 0) {
            // label LABEL_424:
            v351 = NativeSupport.raw(a1);
            // label LABEL_425:
            if ((v351 instanceof Pl) != 0) {
                // goto LABEL_281;
            }
            // label LABEL_926:
            v437 = env;
            // goto LABEL_927;
        }
        v478 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
        v478[0] = v322;
        v478[1] = "P";
        v478[2] = v350;
        if (InternalUtil.class == 0) {
            // goto LABEL_277;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_277;
        }
        v1162 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_277;
        }
        v1162 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        v484 = NewGlobalRef(v1162);
        v1162 = sub_46EF4360ED20(a1, 49397, v484);
        // label LABEL_244:
        v305 = env;
        if (Object.class == 0) {
            // label LABEL_278:
            v320 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        v306 = NativeSupport.raw(a1, 3, Object.class, 0);
        v306[0] = v351;
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_258;
        }
        v312 = Long.valueOf();
        v306[1] = v312;
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        v313 = Long.valueOf();
        v306[2] = v313;
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_258;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_258;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_258;
        }
        v317 = InternalUtil.invokeSpread();
        v319 = env;
        if (NativeSupport.hasException()) {
            v320 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_258;
        }
        if (v317 != 0) {
            Throw(v317);
            // goto LABEL_258;
        }
        v445 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_258;
        v320 = NativeSupport.raw(a1);
        // label LABEL_279:
        v156 = env;
        if (Pl.class == 0) {
            // goto LABEL_925;
        }
        if ((NativeSupport.raw(a1, v320, Pl.class)) == 0) {
            // goto LABEL_926;
        }
        // label LABEL_281:
        if (((int)(NativeSupport.raw(49402, v1162))) == 0) {
            v368 = Object.lookup();
            return false;
            v370 = new Class[3];
            v370[0] = MethodHandles.Lookup.class;
            v370[1] = String.class;
            v370[2] = MethodType.class;
            v377 = MethodType.methodType();
            return false;
            v368.findStatic();
            return false;
            v382 = new Class[3];
            v385 = env;
            NativeSupport.raw(a1, v382, 0, Object.class);
            v382[1] = Long.TYPE;
            v382[2] = Long.TYPE;
            v393 = MethodType.methodType();
            v395 = new Object[3];
            v395[0] = v368;
            v395[1] = "P";
            v395[2] = v393;
            v1162 = InternalUtil.invokeMethodHandle();
            v1162 = InternalUtil.spreadOf();
            v401 = NewGlobalRef(v1162);
            v1162 = sub_46EF4360ED20(a1, 49402, v401);
        }
        v354 = new Object[3];
        v354[0] = v320;
        v360 = Long.valueOf();
        v354[1] = v360;
        v361 = Long.valueOf();
        v354[2] = v361;
        v365 = InternalUtil.invokeSpread();
        // goto LABEL_291;
    }

    // native EA: 0x46ef395387b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean M(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            int v26;
            long v28;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v43;
            long v48;
            long v50;
            long v57;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v86;
            long v93;
            long v95;
            long v99;
            long v103;
            long v106;
            long v109;
            long v111;
            long v117;
            long v119;
            long v124;
            long v125;
            long v129;
            long v132;
            long v133;
            long v139;
            long v140;
            long v141;
            long v143;
            long v145;
            long v151;
            long v157;
            long v162;
            long v166;
            long v168;
            long v169;
            long v174;
            long v177;
            long v179;
            long v180;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v206;
            long v208;
            long v213;
            long v214;
            long v219;
            long v221;
            long v225;
            long v226;
            long v228;
            long v229;
            long v231;
            long v237;
            long v239;
            byte v243;
            long v245;
            long v247;
            long v250;
            long v251;
            long v254;
            long v257;
            long v259;
            long v264;
            long v266;
            long v272;
            long v276;
            long v278;
            long v279;
            long v284;
            long v290;
            byte v292;
            long v295;
            long v301;
            long v308;
            long v313;
            long v316;
            long v318;
            long v324;
            long v326;
            long v332;
            long v333;
            long v339;
            long v341;
            long v347;
            long v353;
            long v359;
            long v362;
            long v364;
            long v365;
            long v370;
            long v373;
            long v379;
            long v380;
            long v387;
            long v388;
            long v394;
            long v395;
            long v399;
            long v403;
            long v409;
            long v410;
            long v414;
            long v418;
            long v420;
            long v427;
            long v432;
            long v435;
            long v443;
            long v445;
            long v451;
            long v453;
            long v454;
            long v456;
            long v462;
            long v464;
            long v470;
            long v472;
            long v478;
            long v481;
            long v483;
            long v484;
            long v489;
            long v492;
            long v498;
            long v499;
            long v505;
            long v507;
            long v513;
            long v518;
            long v527;
            long v529;
            long v535;
            long v537;
            long v539;
            long v541;
            long v544;
            long v547;
            long v556;
            long v557;
            long v558;
            long v559;
            long v561;

        if (arg0 == 0) {
            // goto LABEL_432;
        }
        if (arg0.length <= 0) {
            // goto LABEL_433;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_433;
        }
        if (arg0[0] == 0) {
            // goto LABEL_432;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(49414, v556))) == 0) {
            v48 = Object.lookup();
            return false;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "P";
            v76[2] = v74;
            v556 = InternalUtil.invokeMethodHandle();
            v556 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 49414, v82);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.intValue();
        if (((int)(NativeSupport.raw(49415, v556))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v84 = Object.lookup();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_143;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_184;
            }
            v537 = NativeSupport.raw(a1, "c");
            v557 = v84.findStatic();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_143;
            }
            v99 = NativeSupport.raw(a1, 2, Class.class, 0, v537, v93);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v103 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_188;
            }
            v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v99[0] = v106;
            v99[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            v111 = NativeSupport.raw(a1, 3, Object.class, 0, v99);
            v111[0] = v84;
            v111[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v556 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v556 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v117 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 49415, v117);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_143;
        }
        v29 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v34 = Long.valueOf();
        v29[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v35 = Long.valueOf();
        v29[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v39 = InternalUtil.invokeSpread();
        v41 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_35:
            v43 = NativeSupport.raw(a1);
            // label LABEL_144:
            v177 = env;
            if (Pl.class == 0) {
                // goto LABEL_436;
            }
            if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                // goto LABEL_437;
            }
            // goto LABEL_146;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_68:
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_144;
        }
        if (((int)(NativeSupport.raw(49418, v556))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v143 = Object.lookup();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_143;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v145, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v145, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v151 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (h0.class == 0) {
                // goto LABEL_68;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v95 = env;
            v539 = NativeSupport.raw(a1, "c");
            v143.findStatic();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_143;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v151);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, v157, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v103 = env;
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v157[1] = v162;
            v157[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v28 = env;
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v157);
            v168[0] = v143;
            v169 = &aBxes[3];
            v168[1] = v169;
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v556 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v556 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v174 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 49418, v174);
            // goto LABEL_95;
            // label LABEL_143:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_144;
            // label LABEL_188:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_144;
            // label LABEL_184:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        // label LABEL_95:
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_143;
        }
        v119 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
        v119[0] = v39;
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v124 = Long.valueOf();
        v119[1] = v124;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v125 = Long.valueOf();
        v119[2] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v129 = InternalUtil.invokeSpread();
        v41 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (v26 == 0) {
            // goto LABEL_327;
        }
        if (((int)(NativeSupport.raw(49420, v556))) != 0) {
            // label LABEL_108:
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
            v133[0] = v129;
            v139 = Long.valueOf();
            v133[1] = v139;
            v140 = Long.valueOf();
            v133[2] = v140;
            v290 = InternalUtil.invokeSpread();
            v292 = v290.booleanValue();
            if (v292 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(49423, v556))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_161;
                }
                if (lookup == 0) {
                    // goto LABEL_161;
                }
                v557 = Object.lookup();
                // goto LABEL_161;
                v179 = env;
                if (Class.class == 0) {
                    // goto LABEL_342;
                }
                v295 = NativeSupport.raw(a1, 3, Class.class, 0);
                v179 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
                v179 = env;
                if (String.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v295, 1, String.class);
                v179 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_342;
                }
                NativeSupport.raw(a1, v295, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_161;
                }
                v301 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                if (h0.class == 0) {
                    // goto LABEL_161;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_161;
                }
                v208 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_386;
                }
                v544 = NativeSupport.raw(a1, "c");
                v557 = v557.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                if (mx.class == 0) {
                    // goto LABEL_161;
                }
                v179 = env;
                if (Class.class == 0) {
                    // goto LABEL_342;
                }
                v308 = NativeSupport.raw(a1, 2, Class.class, 0, v544, v301);
                if (Long.class == 0) {
                    // goto LABEL_161;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_387;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v308[0] = v313;
                v308[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_161;
                }
                v316 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                v179 = env;
                if (Object.class == 0) {
                    // goto LABEL_342;
                }
                v318 = NativeSupport.raw(a1, 3, Object.class, 0, v308);
                v318[0] = v557;
                v318[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v318[2] = v316;
                if (InternalUtil.class == 0) {
                    // goto LABEL_161;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_161;
                }
                v556 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_161;
                }
                v556 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                v324 = NewGlobalRef(v556);
                v556 = sub_46EF4360ED20(a1, 49423, v324);
            }
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            v326 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_161;
            }
            v332 = Long.valueOf();
            v326[0] = v332;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v333 = Long.valueOf();
            v326[1] = v333;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_161;
            }
            v557 = InternalUtil.invokeSpread();
            v193 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_161;
            }
            if (((int)(NativeSupport.raw(49426, v556))) != 0) {
                // goto LABEL_316;
            }
            if (Object.class == 0) {
                // goto LABEL_161;
            }
            if (lookup == 0) {
                // goto LABEL_161;
            }
            v339 = Object.lookup();
            // goto LABEL_161;
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_342;
            }
            v341 = NativeSupport.raw(a1, 3, Class.class, 0);
            v179 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v341, 0, MethodHandles.Lookup.class);
            v179 = env;
            if (String.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v341, 1, String.class);
            v179 = env;
            if (MethodType.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v341, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_161;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            // goto LABEL_161;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_161;
            }
            v208 = env;
            if (self.findStatic == 0) {
                // goto LABEL_386;
            }
            v547 = NativeSupport.raw(a1, "c");
            v558 = v339.findStatic();
            // goto LABEL_161;
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_342;
            }
            v353 = NativeSupport.raw(a1, 3, Class.class, 0, v547, v347);
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v353, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            v228 = env;
            v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v353[1] = v359;
            v353[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_161;
            }
            v362 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            v364 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
            v364[0] = v339;
            v365 = &aBxes[3];
            v364[1] = v365;
            v364[2] = v362;
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_161;
            }
            v556 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_161;
            }
            v556 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v370 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 49426, v370);
            // label LABEL_316:
            v179 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            v373 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v373[0] = v557;
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_161;
            }
            v379 = Long.valueOf();
            v373[1] = v379;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v380 = Long.valueOf();
            v373[2] = v380;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_161;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_161;
            }
            v129 = InternalUtil.invokeSpread();
            v193 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_161;
            }
            // label LABEL_327:
            if (((int)(NativeSupport.raw(49431, v556))) != 0) {
                // goto LABEL_328;
            }
            v453 = Object.lookup();
            v387 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v456 = NativeSupport.raw(a1, 3, Class.class, 0);
            v387 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v456, 0, MethodHandles.Lookup.class);
            v387 = env;
            if (String.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v456, 1, String.class);
            v387 = env;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v456, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_391;
            }
            v462 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_391;
            }
            // goto LABEL_391;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_391;
            }
            v464 = env;
            if (self.findStatic == 0) {
                v454 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, "c");
            v558 = v453.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_391;
            }
            if (Double.class == 0) {
                // goto LABEL_391;
            }
            v470 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v387 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v472 = NativeSupport.raw(a1, 3, Class.class, 0);
            v387 = env;
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v472, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_391;
            }
            v470 = env;
            if (Long.TYPE == 0) {
                // label LABEL_470:
                v454 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            v478 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v472[1] = v478;
            v472[2] = Long.TYPE;
            v481 = MethodType.methodType();
            v387 = env;
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v483 = NativeSupport.raw(a1, 3, Object.class, 0, v472, v462);
            v483[0] = v453;
            v484 = &aBxes[3];
            v483[1] = v484;
            v483[2] = v481;
            v556 = InternalUtil.invokeMethodHandle();
            v556 = InternalUtil.spreadOf();
            v489 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 49431, v489);
            // label LABEL_328:
            v387 = env;
            v388 = NativeSupport.raw(a1, 3, Object.class, 0);
            v388[0] = v129;
            v394 = Long.valueOf();
            v388[1] = v394;
            v395 = Long.valueOf();
            v388[2] = v395;
            v399 = InternalUtil.invokeSpread();
            v399.doubleValue();
            return false;
            // goto LABEL_391;
            // label LABEL_418:
            v454 = NativeSupport.raw(a1);
            // goto LABEL_419;
            // label LABEL_391:
            v454 = NativeSupport.exceptionOccurred();
            // label LABEL_419:
            v177 = env;
            if (Pl.class == 0) {
                // goto LABEL_436;
            }
            if ((NativeSupport.raw(a1, v454, Pl.class)) == 0) {
                // goto LABEL_437;
            }
            if (((int)(NativeSupport.raw(49435, v556))) == 0) {
                v505 = Object.lookup();
                return false;
                v507 = new Class[3];
                v507[0] = MethodHandles.Lookup.class;
                v507[1] = String.class;
                v507[2] = MethodType.class;
                v513 = MethodType.methodType();
                return false;
                v557 = v505.findStatic();
                return false;
                v518 = new Class[3];
                v518[0] = Object.class;
                v518[1] = Long.TYPE;
                v518[2] = Long.TYPE;
                v527 = MethodType.methodType();
                v529 = new Object[3];
                v529[0] = v505;
                v529[1] = "P";
                v529[2] = v527;
                v556 = InternalUtil.invokeMethodHandle();
                v556 = InternalUtil.spreadOf();
                v535 = NewGlobalRef(v556);
                v556 = sub_46EF4360ED20(a1, 49435, v535);
            }
            v492 = new Object[3];
            v492[0] = v454;
            v498 = Long.valueOf();
            v492[1] = v498;
            v499 = Long.valueOf();
            v492[2] = v499;
            v229 = InternalUtil.invokeSpread();
            if (v229 != 0) {
                // goto LABEL_357;
            }
            // label LABEL_432:
            // label LABEL_433:
            return false;
            // label LABEL_387:
            v195 = NativeSupport.raw(a1);
            // label LABEL_343:
            v177 = env;
            v243 = NativeSupport.raw(a1, v195, Pl.class);
            // label LABEL_345:
            if (v243 != 0) {
                // goto LABEL_346;
            }
            // label LABEL_437:
            v414 = env;
            // goto LABEL_438;
            // label LABEL_436:
            NativeSupport.raw(a1);
            // goto LABEL_437;
            // goto LABEL_114;
            // goto LABEL_234;
        }
        if (Object.class == 0) {
            // goto LABEL_203;
        }
        if (lookup == 0) {
            // goto LABEL_203;
        }
        v557 = Object.lookup();
        // goto LABEL_203;
        v250 = env;
        if (Class.class == 0) {
            // goto LABEL_239;
        }
        v251 = NativeSupport.raw(a1, 3, Class.class, 0);
        v250 = env;
        // label LABEL_239:
        v245 = NativeSupport.raw(a1);
        // goto LABEL_204;
        NativeSupport.raw(a1, MethodType.methodType, 2, v254);
        // label LABEL_203:
        v245 = NativeSupport.exceptionOccurred();
        // goto LABEL_204;
        v259 = env;
        NativeSupport.raw(a1, "c");
        v559 = v557.findStatic();
        if (Boolean.class == 0) {
            // goto LABEL_114;
        }
        v264 = env;
        v561 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v132 = env;
        if (Class.class == 0) {
            // goto LABEL_234;
        }
        v266 = NativeSupport.raw(a1, 3, Class.class, 0);
        v132 = env;
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        NativeSupport.raw(a1, v266, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_114;
        }
        v264 = env;
        v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v266[1] = v272;
        v266[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_114;
        }
        v276 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_114;
        }
        v132 = env;
        v278 = NativeSupport.raw(a1, 3, Object.class, 0, v266, v257);
        v278[0] = v557;
        v279 = &aBxes[3];
        v278[1] = v279;
        v278[2] = v276;
        v556 = InternalUtil.invokeMethodHandle();
        v556 = InternalUtil.spreadOf();
        v284 = NewGlobalRef(v556);
        v556 = sub_46EF4360ED20(a1, 49420, v284);
        // goto LABEL_108;
        // label LABEL_114:
        v141 = NativeSupport.exceptionOccurred();
        // goto LABEL_235;
        // label LABEL_234:
        v141 = NativeSupport.raw(a1);
        // goto LABEL_235;
        v141 = NativeSupport.raw(a1);
        // label LABEL_235:
        v247 = env;
        if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
            v239 = env;
            // goto LABEL_199;
        }
        // label LABEL_146:
        if (((int)(NativeSupport.raw(49422, v556))) != 0) {
            // goto LABEL_147;
        }
        if (Object.class == 0) {
            // goto LABEL_161;
        }
        if (lookup == 0) {
            // goto LABEL_161;
        }
        v197 = Object.lookup();
        // goto LABEL_161;
        v179 = env;
        if (Class.class == 0) {
            // goto LABEL_342;
        }
        v199 = NativeSupport.raw(a1, 3, Class.class, 0);
        v179 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
        v179 = env;
        if (String.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v199, 1, String.class);
        v179 = env;
        if (MethodType.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v199, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_161;
        }
        v206 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        // goto LABEL_161;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_161;
        }
        v208 = env;
        v541 = NativeSupport.raw(a1, "c");
        v197.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_161:
            v195 = NativeSupport.exceptionOccurred();
            // goto LABEL_343;
        }
        if (Pl.class == 0) {
            v229 = NativeSupport.exceptionOccurred();
            // label LABEL_357:
            v414 = env;
            // label LABEL_438:
            NativeSupport.raw(a1, v229);
            return false;
        }
        v213 = env;
        v214 = NativeSupport.raw(a1, 3, Class.class, 0, v541, v206);
        v213 = env;
        NativeSupport.raw(a1, v214, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_180;
        }
        v219 = env;
        if (Long.TYPE == 0) {
            v226 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v214[1] = v221;
        v214[2] = Long.TYPE;
        // label LABEL_180:
        // label LABEL_198:
        v239 = env;
        // label LABEL_199:
        v243 = NativeSupport.raw(a1, v226, Pl.class);
        // goto LABEL_345;
        v213 = env;
        v231 = NativeSupport.raw(a1, 3, Object.class, 0, v214);
        v231[0] = v197;
        v231[1] = "P";
        v231[2] = v225;
        v556 = InternalUtil.invokeMethodHandle();
        v556 = InternalUtil.spreadOf();
        v237 = NewGlobalRef(v556);
        v556 = sub_46EF4360ED20(a1, 49422, v237);
        // label LABEL_147:
        v179 = env;
        v180 = NativeSupport.raw(a1, 3, Object.class, 0);
        v180[0] = v226;
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_161;
        }
        v186 = Long.valueOf();
        v180[1] = v186;
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        v187 = Long.valueOf();
        v180[2] = v187;
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_161;
        }
        v191 = InternalUtil.invokeSpread();
        v193 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_157:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_343;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_161;
        }
        if (v191 != 0) {
            Throw(v191);
            // goto LABEL_161;
        }
        v228 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_161;
        // goto LABEL_387;
        // label LABEL_342:
        v195 = NativeSupport.raw(a1);
        // goto LABEL_343;
        // goto LABEL_180;
        v226 = NativeSupport.raw(a1);
        // goto LABEL_198;
        // label LABEL_386:
        v195 = NativeSupport.raw(a1);
        // goto LABEL_343;
        // label LABEL_238:
        NativeSupport.raw(a1);
        // goto LABEL_437;
        // goto LABEL_203;
        v245 = NativeSupport.raw(a1);
        // label LABEL_204:
        v247 = env;
        if (Pl.class == 0) {
            // goto LABEL_238;
        }
        if ((NativeSupport.raw(a1, v245, Pl.class)) != 0) {
            // goto LABEL_146;
        }
        if ((v245 instanceof Pl) == 0) {
            // goto LABEL_437;
        }
        // label LABEL_346:
        if (((int)(NativeSupport.raw(49429, v556))) == 0) {
            v418 = Object.lookup();
            return false;
            v420 = new Class[3];
            v420[0] = MethodHandles.Lookup.class;
            v420[1] = String.class;
            v420[2] = MethodType.class;
            v427 = MethodType.methodType();
            return false;
            v418.findStatic();
            return false;
            v432 = new Class[3];
            v435 = env;
            NativeSupport.raw(a1, v432, 0, Object.class);
            v432[1] = Long.TYPE;
            v432[2] = Long.TYPE;
            v443 = MethodType.methodType();
            v445 = new Object[3];
            v445[0] = v418;
            v445[1] = "P";
            v445[2] = v443;
            v556 = InternalUtil.invokeMethodHandle();
            v556 = InternalUtil.spreadOf();
            v451 = NewGlobalRef(v556);
            v556 = sub_46EF4360ED20(a1, 49429, v451);
        }
        v403 = new Object[3];
        v403[0] = v245;
        v409 = Long.valueOf();
        v403[1] = v409;
        v410 = Long.valueOf();
        v403[2] = v410;
        v229 = InternalUtil.invokeSpread();
        if (v229 != 0) {
            // goto LABEL_357;
        }
        // goto LABEL_432;
    }

    // native EA: 0x46ef3953e550  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean b(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v55;
            long v57;
            long v62;
            long v63;
            long v67;
            long v70;
            long v75;
            long v76;
            long v80;
            long v82;
            long v88;
            long v96;
            long v105;
            long v107;
            long v108;
            long v111;
            long v114;
            long v119;
            long v120;
            long v124;
            long v129;
            long v131;
            long v133;
            long v139;
            long v147;
            long v155;
            long v157;
            long v163;
            long v165;
            long v170;
            long v171;
            long v175;
            int v177;
            long v180;
            long v181;
            long v182;
            long v187;
            long v188;
            long v191;
            long v193;
            long v194;
            long v197;
            long v201;
            long v203;
            long v209;
            long v213;
            long v215;
            long v218;
            long v221;
            long v222;
            long v227;
            long v230;
            long v236;
            long v237;
            long v241;
            long v242;
            long v245;
            byte v246;
            int v249;
            long v252;
            long v254;
            long v255;
            long v258;
            long v262;
            long v264;
            long v271;
            long v275;
            long v277;
            long v280;
            long v282;
            long v283;
            long v288;
            long v291;
            long v297;
            long v298;
            long v304;
            byte v305;
            long v308;
            long v309;
            long v312;
            long v314;
            long v321;
            long v329;
            long v337;
            long v338;
            long v339;
            long v344;
            long v347;
            long v352;
            long v353;
            long v357;
            byte v359;
            int v361;
            int v362;
            long v366;
            int v368;
            int v372;
            long v383;
            long v386;
            long v391;
            long v395;
            long v401;
            long v404;
            long v406;
            long v412;
            long v415;
            long v418;
            long v423;
            long v426;
            long v429;
            long v437;
            long v439;
            long v440;
            long v443;
            long v446;
            long v449;
            long v459;
            long v462;
            long v470;
            long v472;
            long v473;
            long v476;
            long v479;
            long v482;
            long v487;
            long v490;
            long v497;
            long v499;
            long v503;
            long v506;
            long v509;
            long v518;
            long v521;
            long v529;
            long v531;
            long v532;
            long v535;
            long v539;
            long v545;
            long v547;
            long v555;
            long v556;
            long v560;
            int v563;
            long v569;
            long v571;
            long v572;
            long v579;
            long v581;
            long v585;
            long v586;
            long v591;
            long v593;
            long v596;
            long v598;
            long v604;
            long v606;
            long v608;
            long v609;
            long v616;
            long v618;
            long v624;
            long v627;
            long v632;
            long v634;
            long v636;
            long v642;
            long v644;
            long v645;
            long v649;
            long v653;
            long v657;
            int v659;
            long v660;
            long v662;
            long v663;
            long v666;
            long v667;
            byte v669;
            long v670;
            long v672;
            long v677;
            long v678;
            long v682;
            long v684;
            long v686;
            long v688;
            long v695;
            long v704;
            long v711;
            long v713;
            long v719;
            long v721;
            long v725;
            long v729;
            long v733;
            int v735;
            long v738;
            int v739;
            long v748;
            long v750;
            long v757;
            long v761;
            long v770;
            long v772;
            long v778;
            long v780;
            long v785;
            long v786;
            long v792;
            long v795;
            long v797;
            long v798;
            long v805;
            long v807;
            long v812;
            long v813;
            long v818;
            long v820;
            long v823;
            long v825;
            long v831;
            long v832;
            byte v834;
            long v835;
            long v837;
            long v842;
            long v843;
            long v847;
            long v849;
            long v851;
            long v854;
            long v856;
            long v857;
            long v864;
            long v866;
            long v871;
            long v872;
            long v877;
            long v879;
            long v882;
            long v884;
            long v890;
            long v891;
            byte v893;
            long v894;
            long v896;
            long v901;
            long v902;
            long v906;
            long v908;
            long v910;
            long v913;
            long v915;
            long v922;
            long v926;
            long v935;
            long v937;
            long v943;
            long v945;
            long v950;
            long v951;
            int v959;
            long v960;
            int v961;
            long v965;
            long v967;
            long v974;
            long v983;
            long v990;
            long v992;
            long v998;
            long v1000;
            long v1004;
            long v1008;
            long v1012;
            int v1014;
            int v1015;
            int v1018;
            int v1021;
            long v1024;
            long v1026;
            long v1033;
            long v1041;
            long v1048;
            long v1050;
            long v1056;
            long v1058;
            long v1062;
            long v1066;
            long v1070;
            int v1072;
            long v1074;
            long v1076;
            long v1077;
            long v1084;
            long v1086;
            long v1091;
            long v1094;
            long v1099;
            long v1101;
            long v1103;
            long v1109;
            long v1111;
            long v1112;
            long v1116;
            long v1120;
            long v1124;
            int v1126;
            long v1128;
            long v1129;
            long v1133;
            long v1135;
            long v1142;
            long v1146;
            long v1155;
            long v1157;
            long v1163;
            long v1165;
            long v1170;
            long v1171;
            long v1180;
            long v1182;
            long v1193;
            long v1196;
            long v1198;
            long v1213;
            long v1214;
            long v1215;
            long v1216;
            long v1217;
            long v1218;
            long v1219;
            long v1220;
            int v1222;
            long v1225;
            long v1226;
            long v1227;
            long v1228;

        if (arg0 == 0) {
            // goto LABEL_870;
        }
        if (arg0.length <= 0) {
            // goto LABEL_871;
        }
        if (Long.class == 0) {
            // goto LABEL_873;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_871;
        }
        if (Long.class == 0) {
            // goto LABEL_873;
        }
        if (self.longValue == 0) {
            // goto LABEL_873;
        }
        if (arg0[0] == 0) {
            // goto LABEL_870;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(49442, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v1214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v383 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v386 = env;
            NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v383[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v383[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v391 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1214 = v1214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v395 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v401 = GetStaticObjectField(Long.class);
            v395[0] = v401;
            v395[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v404 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v406 = new Object[3];
            v406[0] = v1214;
            v406[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v406[2] = v404;
            if (InternalUtil.class == 0) {
                // goto LABEL_873;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v412 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49442, v412);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ h0.ab;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49444, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v1214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v415 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v418 = env;
            NativeSupport.raw(a1, v415, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v415[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v415[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v423 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1216 = v1214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v426 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v429 = env;
            NativeSupport.raw(a1, v426, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v426[1] = Long.TYPE;
            v426[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v437 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v439 = new Object[3];
            v439[0] = v1214;
            v440 = &aBxes[3];
            v439[1] = v440;
            v439[2] = v437;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v443 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49444, v443);
        }
        v30 = new Object[3];
        v30[0] = v28;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49445, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v1214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (CallSite.class == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v446 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v449 = env;
            NativeSupport.raw(a1, v446, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v446[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v446[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v1215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1215 = v1214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Double.class == 0) {
                // goto LABEL_873;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v459 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v462 = env;
            NativeSupport.raw(a1, v459, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v459[1] = Long.TYPE;
            v459[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v470 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v472 = new Object[3];
            v472[0] = v1214;
            v473 = &aBxes[3];
            v472[1] = v473;
            v472[2] = v470;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v476 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49445, v476);
        }
        v42 = new Object[3];
        v42[0] = v40;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        *v54.m128i_i64 = v52.doubleValue();
        v55 = (long)v54;
        if (((int)(NativeSupport.raw(49447, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v1214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v479 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v482 = env;
            NativeSupport.raw(a1, v479, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v479[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v479[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v487 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1216 = v1214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (mx.class == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v490 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v490[0] = Long.TYPE;
            v490[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v497 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v499 = new Object[3];
            v499[0] = v1214;
            v499[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v499[2] = v497;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v503 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49447, v503);
        }
        v57 = new Object[2];
        v62 = Long.valueOf();
        v57[0] = v62;
        v63 = Long.valueOf();
        v57[1] = v63;
        v67 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49448, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v1215 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (CallSite.class == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v506 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v509 = env;
            NativeSupport.raw(a1, v506, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v506[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v506[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v1214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (h0.class == 0) {
                // goto LABEL_873;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1215 = v1215.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (z1.class == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v518 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v521 = env;
            NativeSupport.raw(a1, v518, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v518[1] = Long.TYPE;
            v518[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v529 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v531 = new Object[3];
            v531[0] = v1215;
            v532 = &aBxes[3];
            v531[1] = v532;
            v531[2] = v529;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v535 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49448, v535);
        }
        v70 = new Object[3];
        v70[0] = v67;
        v75 = Long.valueOf();
        v70[1] = v75;
        v76 = Long.valueOf();
        v70[2] = v76;
        v1215 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49450, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v80 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v82 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v82[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v82[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v82[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1216 = v80.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Boolean.class == 0) {
                // goto LABEL_873;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v96 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v96[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v107 = new Object[3];
            v107[0] = v80;
            v108 = &aBxes[3];
            v107[1] = v108;
            v107[2] = v105;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v111 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49450, v111);
        }
        v114 = new Object[3];
        v114[0] = v1215;
        v119 = Long.valueOf();
        v114[1] = v119;
        v120 = Long.valueOf();
        v114[2] = v120;
        v124 = InternalUtil.invokeSpread();
        LOBYTE(v1216) = v124.booleanValue();
        if (self.a == 0) {
            // goto LABEL_870;
        }
        v129 = env;
        v1222 = NativeSupport.raw(a1, self.a);
        if (((int)(NativeSupport.raw(49452, v1213))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            if (lookup == 0) {
                // goto LABEL_873;
            }
            v131 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v133 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            v133[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_873;
            }
            v133[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v133[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_873;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            // goto LABEL_873;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_873;
            }
            if (self.findStatic == 0) {
                // goto LABEL_873;
            }
            v1215 = v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Integer.class == 0) {
                // goto LABEL_873;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_873;
            }
            if (Class.class == 0) {
                // goto LABEL_873;
            }
            v147 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_873;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_873;
            }
            v147[0] = Long.TYPE;
            v147[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_873;
            }
            v155 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (Object.class == 0) {
                // goto LABEL_873;
            }
            v157 = new Object[3];
            v157[0] = v131;
            v157[1] = "P";
            v157[2] = v155;
            if (InternalUtil.class == 0) {
                // goto LABEL_873;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_873;
            }
            v1213 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_873;
            }
            v163 = NewGlobalRef(v1213);
            v1213 = sub_46EF4360ED20(a1, 49452, v163);
        }
        if (Object.class == 0) {
            // goto LABEL_873;
        }
        v165 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_873;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_873;
        }
        v170 = Long.valueOf();
        v165[0] = v170;
        if (NativeSupport.hasException()) {
            // goto LABEL_873;
        }
        v171 = Long.valueOf();
        v165[1] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_873;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_873;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_873;
        }
        v175 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_873;
        }
        if (Integer.class == 0) {
            // goto LABEL_873;
        }
        if (self.intValue == 0) {
            // goto LABEL_873;
        }
        v1215 = v175.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_873;
        }
        v177 = (int)v1216;
        if (v1222 <= 0) {
            v181 = (int)v1216;
            // goto LABEL_491;
        }
        v1228 = v23 > 0;
        v181 = (int)v1216;
        while (1) {
            v1226 = v181;
            v1218 = 0;
            if (self.a == 0) {
                // goto LABEL_870;
            }
            if (0 >= self.a.length) {
                if (ArrayIndexOutOfBoundsException.class == 0) {
                    break;
                }
                // goto LABEL_872;
            }
            if (v23 < 0) {
                v241 = self.a[0];
                v242 = (int)(self.a[0] >>> 32);
            } else {
                v187 = self.a[0];
                v188 = (int)(self.a[0] >>> 32);
                if (((int)v1215) != 0) {
                    // goto LABEL_253;
                }
                if (vY.class == 0) {
                    // goto LABEL_473;
                }
                if (self.Za == 0) {
                    // goto LABEL_473;
                }
                if (self.a[0] == 0) {
                    v213 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_473:
                        v539 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_474:
                        v539 = NativeSupport.raw(a1);
                    }
                    // label LABEL_476:
                    v547 = env;
                    if ((NativeSupport.raw(a1, v539, Pl.class)) == 0) {
                        if ((v539 instanceof Pl) == 0) {
                            // goto LABEL_1090;
                        }
                        // label LABEL_717:
                        if (((int)(NativeSupport.raw(49461, v1213))) != 0) {
                            // goto LABEL_751;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_768;
                        }
                        if (lookup == 0) {
                            // goto LABEL_768;
                        }
                        v795 = Object.lookup();
                        // goto LABEL_768;
                        v797 = env;
                        if (Class.class == 0) {
                            // goto LABEL_762;
                        }
                        v798 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v797 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_762;
                        }
                        NativeSupport.raw(a1, v798, 0, MethodHandles.Lookup.class);
                        v797 = env;
                        if (String.class == 0) {
                            // goto LABEL_762;
                        }
                        NativeSupport.raw(a1, v798, 1, String.class);
                        v797 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_762;
                        }
                        NativeSupport.raw(a1, v798, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_768;
                        }
                        v805 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_768;
                        }
                        // goto LABEL_768;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_768;
                        }
                        v807 = env;
                        if (self.findStatic == 0) {
                            v832 = NativeSupport.raw(a1);
                            // goto LABEL_770;
                        }
                        v1196 = NativeSupport.raw(a1, "c");
                        v1215 = v795.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_768;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_589;
                        }
                        v812 = env;
                        if (Class.class == 0) {
                            // goto LABEL_746;
                        }
                        v813 = NativeSupport.raw(a1, 3, Class.class, 0, v1196, v805);
                        v812 = env;
                        if (Object.class == 0) {
                            // goto LABEL_746;
                        }
                        NativeSupport.raw(a1, v813, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_745;
                        }
                        v818 = env;
                        if (Long.TYPE != 0) {
                            v820 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v813[1] = v820;
                            v813[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v823 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_745:
                            } else {
                                v812 = env;
                                v825 = NativeSupport.raw(a1, 3, Object.class, 0, v813);
                                v825[0] = v795;
                                v825[1] = "P";
                                v825[2] = v823;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_745;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_745;
                                }
                                v1213 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_745;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_745;
                                }
                                v1213 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_745;
                                }
                                v835 = NewGlobalRef(v1213);
                                v1213 = sub_46EF4360ED20(a1, 49461, v835);
                                // label LABEL_751:
                                v797 = env;
                                v837 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v837[0] = v539;
                                v842 = Long.valueOf();
                                v837[1] = v842;
                                v843 = Long.valueOf();
                                v837[2] = v843;
                                v847 = InternalUtil.invokeSpread();
                                v849 = env;
                                if (NativeSupport.hasException()) {
                                    v832 = NativeSupport.raw(a1);
                                    // goto LABEL_770;
                                }
                                if ((NativeSupport.raw(a1)) == 0) {
                                    if (v847 != 0) {
                                        Throw(v847);
                                        // goto LABEL_768;
                                    }
                                    v851 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_768;
                                    v832 = NativeSupport.raw(a1);
                                    // label LABEL_770:
                                    v662 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1089;
                                    }
                                    v834 = NativeSupport.raw(a1, v832, Pl.class);
                                    // label LABEL_772:
                                    if (v834 == 0) {
                                        // goto LABEL_1090;
                                    }
                                    if (((int)(NativeSupport.raw(49464, v1213))) != 0) {
                                        // goto LABEL_808;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_825;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_825;
                                    }
                                    v854 = Object.lookup();
                                    // goto LABEL_825;
                                    v856 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_819;
                                    }
                                    v857 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v856 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_819;
                                    }
                                    NativeSupport.raw(a1, v857, 0, MethodHandles.Lookup.class);
                                    v856 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_819;
                                    }
                                    NativeSupport.raw(a1, v857, 1, String.class);
                                    v856 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_819;
                                    }
                                    NativeSupport.raw(a1, v857, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_825;
                                    }
                                    v864 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_825;
                                    }
                                    // goto LABEL_825;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_825;
                                    }
                                    v866 = env;
                                    if (self.findStatic == 0) {
                                        v891 = NativeSupport.raw(a1);
                                        // goto LABEL_827;
                                    }
                                    v1198 = NativeSupport.raw(a1, "c");
                                    v1215 = v854.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_825;
                                    }
                                    v871 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_805;
                                    }
                                    v872 = NativeSupport.raw(a1, 3, Class.class, 0, v1198, v864);
                                    v871 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_805;
                                    }
                                    NativeSupport.raw(a1, v872, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_801;
                                    }
                                    v877 = env;
                                    if (Long.TYPE != 0) {
                                        v879 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v872[1] = v879;
                                        v872[2] = Long.TYPE;
                                        if ((MethodType.class == 0) || (, v882 = MethodType.methodType(), NativeSupport.hasException())) {
                                            // label LABEL_801:
                                        } else {
                                            v871 = env;
                                            v884 = NativeSupport.raw(a1, 3, Object.class, 0, v872);
                                            v884[0] = v854;
                                            v884[1] = "P";
                                            v884[2] = v882;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_801;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_801;
                                            }
                                            v1213 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_801;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_801;
                                            }
                                            v1213 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_801;
                                            }
                                            v894 = NewGlobalRef(v1213);
                                            v1213 = sub_46EF4360ED20(a1, 49464, v894);
                                            // label LABEL_808:
                                            v856 = env;
                                            v896 = NativeSupport.raw(a1, 3, Object.class, 0);
                                            v896[0] = v832;
                                            v901 = Long.valueOf();
                                            v896[1] = v901;
                                            v902 = Long.valueOf();
                                            v896[2] = v902;
                                            v906 = InternalUtil.invokeSpread();
                                            v908 = env;
                                            if (NativeSupport.hasException()) {
                                                v891 = NativeSupport.raw(a1);
                                                // goto LABEL_827;
                                            }
                                            if ((NativeSupport.raw(a1)) == 0) {
                                                if (v906 != 0) {
                                                    Throw(v906);
                                                    // goto LABEL_825;
                                                }
                                                v910 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_825;
                                                v891 = NativeSupport.raw(a1);
                                                // label LABEL_827:
                                                v662 = env;
                                                v893 = NativeSupport.raw(a1, v891, Pl.class);
                                                // label LABEL_829:
                                                if (v893 != 0) {
                                                    // label LABEL_830:
                                                    if (((int)(NativeSupport.raw(49471, v1213))) == 0) {
                                                        v913 = Object.lookup();
                                                        v915 = new Class[3];
                                                        v915[0] = MethodHandles.Lookup.class;
                                                        v915[1] = String.class;
                                                        v915[2] = MethodType.class;
                                                        v922 = MethodType.methodType();
                                                        v1215 = v913.findStatic();
                                                        v926 = new Class[3];
                                                        v926[0] = Object.class;
                                                        v926[1] = Long.TYPE;
                                                        v926[2] = Long.TYPE;
                                                        v935 = MethodType.methodType();
                                                        v937 = new Object[3];
                                                        v937[0] = v913;
                                                        v937[1] = "P";
                                                        v937[2] = v935;
                                                        v1213 = InternalUtil.invokeMethodHandle();
                                                        v1213 = InternalUtil.spreadOf();
                                                        v943 = NewGlobalRef(v1213);
                                                        v1213 = sub_46EF4360ED20(a1, 49471, v943);
                                                        // goto LABEL_859;
                                                        break;
                                                    }
                                                    // label LABEL_859:
                                                    if (Object.class == 0) {
                                                        break;
                                                    }
                                                    v945 = new Object[3];
                                                    v945[0] = v891;
                                                    if (Long.class == 0) {
                                                        break;
                                                    }
                                                    if (Long.valueOf == 0) {
                                                        break;
                                                    }
                                                    v950 = Long.valueOf();
                                                    v945[1] = v950;
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v951 = Long.valueOf();
                                                    v945[2] = v951;
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (InternalUtil.class == 0) {
                                                        break;
                                                    }
                                                    if (InternalUtil.invokeSpread == 0) {
                                                        break;
                                                    }
                                                    v667 = InternalUtil.invokeSpread();
                                                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                                                        break;
                                                    }
                                                    if (v667 != 0) {
                                                        // label LABEL_869:
                                                        Throw(v667);
                                                        break;
                                                    }
                                                    // label LABEL_870:
                                                    // label LABEL_871:
                                                    if (NullPointerException.class == 0) {
                                                        break;
                                                    }
                                                    // label LABEL_872:
                                                    break;
                                                }
                                                // label LABEL_1090:
                                                Throw(v891);
                                                break;
                                                // label LABEL_1089:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_1090;
                                            }
                                            // label LABEL_825:
                                            v891 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_827;
                                            // label LABEL_819:
                                            v891 = NativeSupport.raw(a1);
                                            // goto LABEL_827;
                                            // label LABEL_805:
                                            v890 = NativeSupport.raw(a1);
                                        }
                                    } else {
                                        v890 = NativeSupport.raw(a1);
                                    }
                                    v893 = v890 instanceof Pl;
                                    // goto LABEL_829;
                                    // label LABEL_589:
                                    v667 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_869;
                                }
                                // label LABEL_768:
                                v832 = NativeSupport.exceptionOccurred();
                                // goto LABEL_770;
                                // label LABEL_762:
                                v832 = NativeSupport.raw(a1);
                                // goto LABEL_770;
                                // label LABEL_746:
                                v831 = NativeSupport.raw(a1);
                            }
                        } else {
                            v831 = NativeSupport.raw(a1);
                        }
                        v834 = v831 instanceof Pl;
                        // goto LABEL_772;
                    }
                    // label LABEL_505:
                    if (((int)(NativeSupport.raw(49458, v1213))) != 0) {
                        // goto LABEL_595;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_712;
                    }
                    if (lookup == 0) {
                        // goto LABEL_712;
                    }
                    v569 = Object.lookup();
                    // goto LABEL_712;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_704;
                    }
                    v572 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v571 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_704;
                    }
                    NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
                    v571 = env;
                    if (String.class == 0) {
                        // goto LABEL_704;
                    }
                    NativeSupport.raw(a1, v572, 1, String.class);
                    v571 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_704;
                    }
                    NativeSupport.raw(a1, v572, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_712;
                    }
                    v579 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_712;
                    }
                    // goto LABEL_712;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_712;
                    }
                    v581 = env;
                    if (self.findStatic == 0) {
                        v666 = NativeSupport.raw(a1);
                        // goto LABEL_714;
                    }
                    v1193 = NativeSupport.raw(a1, "c");
                    v1215 = v569.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_712;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_589;
                    }
                    v585 = env;
                    if (Class.class == 0) {
                        // goto LABEL_591;
                    }
                    v586 = NativeSupport.raw(a1, 3, Class.class, 0, v1193, v579);
                    v585 = env;
                    if (Object.class == 0) {
                        // goto LABEL_591;
                    }
                    NativeSupport.raw(a1, v586, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_533;
                    }
                    v591 = env;
                    if (Long.TYPE != 0) {
                        v593 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v586[1] = v593;
                        v586[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v596 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_533:
                        } else {
                            v585 = env;
                            v598 = NativeSupport.raw(a1, 3, Object.class, 0, v586);
                            v598[0] = v569;
                            v598[1] = "P";
                            v598[2] = v596;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_533;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_533;
                            }
                            v1213 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_533;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_533;
                            }
                            v1213 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_533;
                            }
                            v670 = NewGlobalRef(v1213);
                            v1213 = sub_46EF4360ED20(a1, 49458, v670);
                            // label LABEL_595:
                            v571 = env;
                            v672 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v672[0] = v831;
                            v677 = Long.valueOf();
                            v672[1] = v677;
                            v678 = Long.valueOf();
                            v672[2] = v678;
                            v682 = InternalUtil.invokeSpread();
                            v684 = env;
                            if (NativeSupport.hasException()) {
                                v666 = NativeSupport.raw(a1);
                                // goto LABEL_714;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v682 != 0) {
                                    Throw(v682);
                                    // goto LABEL_712;
                                }
                                v792 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_712;
                                v666 = NativeSupport.raw(a1);
                                // label LABEL_714:
                                v662 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_1089;
                                }
                                v669 = NativeSupport.raw(a1, v666, Pl.class);
                                // label LABEL_716:
                                if (v669 != 0) {
                                    // goto LABEL_717;
                                }
                                // goto LABEL_1090;
                            }
                            // label LABEL_712:
                            v666 = NativeSupport.exceptionOccurred();
                            // goto LABEL_714;
                            // label LABEL_704:
                            v666 = NativeSupport.raw(a1);
                            // goto LABEL_714;
                            // label LABEL_591:
                            v604 = NativeSupport.raw(a1);
                        }
                    } else {
                        v604 = NativeSupport.raw(a1);
                    }
                    v663 = env;
                    // label LABEL_593:
                    v669 = NativeSupport.raw(a1, v604, Pl.class);
                    // goto LABEL_716;
                    // goto LABEL_480;
                }
                v1225 = self.a[0].Za();
                if (NativeSupport.hasException()) {
                    // goto LABEL_473;
                }
                if (((int)(NativeSupport.raw(49455, v1213))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_473;
                    }
                    if (lookup == 0) {
                        // goto LABEL_473;
                    }
                    v191 = Object.lookup();
                    // goto LABEL_473;
                    v193 = env;
                    if (Class.class == 0) {
                        // goto LABEL_463;
                    }
                    v194 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v193 = env;
                    // label LABEL_463:
                    // label LABEL_464:
                    v539 = NativeSupport.raw(a1);
                    // goto LABEL_476;
                    NativeSupport.raw(a1, v194, 2, v197);
                    if (methodType == 0) {
                        // goto LABEL_473;
                    }
                    v201 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_473;
                    }
                    // goto LABEL_473;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_473;
                    }
                    v203 = env;
                    if (self.findStatic == 0) {
                        v539 = NativeSupport.raw(a1);
                        // goto LABEL_476;
                    }
                    v1180 = NativeSupport.raw(a1, "c");
                    v1227 = v191.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_473;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_473;
                    }
                    v193 = env;
                    if (Class.class == 0) {
                        // goto LABEL_463;
                    }
                    v209 = NativeSupport.raw(a1, 3, Class.class, 0, v1180, v201);
                    v209[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_473;
                    }
                    v213 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_474;
                    }
                    v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v209[1] = v215;
                    v209[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_473;
                    }
                    v218 = Object.methodType();
                    v193 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_464;
                    }
                    v221 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
                    v221[0] = v191;
                    v222 = &aBxes[3];
                    v221[1] = v222;
                    v221[2] = v218;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_473;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_473;
                    }
                    v1213 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_473;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_473;
                    }
                    v1213 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_473;
                    }
                    v227 = NewGlobalRef(v1213);
                    v1213 = sub_46EF4360ED20(a1, 49455, v227);
                }
                v193 = env;
                if (Object.class == 0) {
                    // goto LABEL_463;
                }
                v230 = NativeSupport.raw(a1, 3, Object.class, 0);
                v230[0] = v1225;
                if (Long.class == 0) {
                    // goto LABEL_473;
                }
                if (Long.class == 0) {
                    // goto LABEL_473;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_473;
                }
                v236 = Long.valueOf();
                v230[1] = v236;
                if (NativeSupport.hasException()) {
                    // goto LABEL_473;
                }
                v237 = Long.valueOf();
                v230[2] = v237;
                if (NativeSupport.hasException()) {
                    // goto LABEL_473;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_473;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_473;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_473;
                }
                v241 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_473;
                }
                v242 = (int)(v241 >>> 32);
            }
            if (Boolean.class == 0) {
                v545 = NativeSupport.exceptionOccurred();
                v547 = env;
                if ((NativeSupport.raw(a1, v545, Pl.class)) == 0) {
                    if ((v545 instanceof Pl) != 0) {
                        // goto LABEL_717;
                    }
                    // goto LABEL_1090;
                }
                // goto LABEL_505;
                // goto LABEL_480;
            }
            v245 = (v242 << 32) | ((int)v241);
            v246 = v245 instanceof Boolean;
            if (v246 == 0) {
                // label LABEL_487:
                v555 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_489:
                    v556 = NativeSupport.exceptionOccurred();
                } else {
                    v556 = NativeSupport.raw(a1);
                }
                v547 = env;
                if ((NativeSupport.raw(a1, v556, Pl.class)) != 0) {
                    // goto LABEL_505;
                }
                v663 = env;
                // goto LABEL_593;
                // label LABEL_480:
                NativeSupport.raw(a1);
                // goto LABEL_1090;
            }
            if (Boolean.class == 0) {
                // goto LABEL_489;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_489;
            }
            if (v245 == 0) {
                // goto LABEL_487;
            }
            v249 = v245.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_473;
            }
            if (v23 < 0xA01D753889034309) {
                // label LABEL_491:
                if (((int)v1215) != 0) {
                    // goto LABEL_701;
                }
                // label LABEL_536:
                v1217 = v1218;
                v1218 = v1215;
                if (v249 == 0) {
                    if (((int)(NativeSupport.raw(49481, v1213, v249))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v686 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v688 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v688[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v688[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v688[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v695 = MethodType.methodType();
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
                        v686.findStatic();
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
                        v704 = new Class[2];
                        v704[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v704[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v711 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v713 = new Object[3];
                        v713[0] = v686;
                        v713[1] = "t";
                        v713[2] = v711;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v1213 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v1213 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v719 = NewGlobalRef(v1213);
                        v1213 = sub_46EF4360ED20(a1, 49481, v719);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v721 = new Object[2];
                    if (Integer.class == 0) {
                        break;
                    }
                    if (Integer.valueOf == 0) {
                        break;
                    }
                    v725 = Integer.valueOf();
                    v721[0] = v725;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v729 = Long.valueOf();
                    v721[1] = v729;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v733 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Integer.class == 0) {
                        break;
                    }
                    if (self.intValue == 0) {
                        break;
                    }
                    v735 = v733.intValue();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    LOBYTE(v831) = 1;
                    v738 = v1218;
                    v739 = v1218 ^ v735;
                    v563 = v1218 ^ v735;
                    LOBYTE(self.a[0]) = 1;
                    if (v23 < 2) {
                        // goto LABEL_921;
                    }
                    // goto LABEL_877;
                }
                if (((int)(NativeSupport.raw(49483, v1213, v249))) != 0) {
                    // goto LABEL_566;
                }
                if (Object.class == 0) {
                    // goto LABEL_582;
                }
                if (lookup == 0) {
                    // goto LABEL_582;
                }
                v606 = Object.lookup();
                // goto LABEL_582;
                v608 = env;
                if (Class.class == 0) {
                    // goto LABEL_652;
                }
                v609 = NativeSupport.raw(a1, 3, Class.class, 0);
                v608 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_652;
                }
                NativeSupport.raw(a1, v609, 0, MethodHandles.Lookup.class);
                v608 = env;
                if (String.class == 0) {
                    // goto LABEL_652;
                }
                NativeSupport.raw(a1, v609, 1, String.class);
                v608 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_652;
                }
                NativeSupport.raw(a1, v609, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_582;
                }
                v616 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                // goto LABEL_582;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_582;
                }
                v618 = env;
                if (self.findStatic == 0) {
                    v660 = NativeSupport.raw(a1);
                    // goto LABEL_653;
                }
                NativeSupport.raw(a1, aBxes);
                v606.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (Integer.class == 0) {
                    // goto LABEL_582;
                }
                v624 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v608 = env;
                if (Class.class == 0) {
                    // goto LABEL_652;
                }
                v627 = NativeSupport.raw(a1, 2, Class.class, 0);
                v627[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_582;
                }
                v624 = env;
                v632 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v627[1] = v632;
                if (MethodType.class == 0) {
                    // goto LABEL_582;
                }
                v634 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                v608 = env;
                v636 = NativeSupport.raw(a1, 3, Object.class, 0, v627, v616);
                v636[0] = v606;
                v636[1] = "t";
                v636[2] = v634;
                v1213 = InternalUtil.invokeMethodHandle();
                v1213 = InternalUtil.spreadOf();
                v642 = NewGlobalRef(v1213);
                v1213 = sub_46EF4360ED20(a1, 49483, v642);
                // label LABEL_566:
                v644 = env;
                v645 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_582;
                }
                if (Integer.class == 0) {
                    // goto LABEL_582;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_582;
                }
                v649 = Integer.valueOf();
                v645[0] = v649;
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (Long.class == 0) {
                    // goto LABEL_582;
                }
                if (Long.class == 0) {
                    // goto LABEL_582;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_582;
                }
                v653 = Long.valueOf();
                v645[1] = v653;
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_582;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_582;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_582;
                }
                v657 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (Integer.class == 0) {
                    // goto LABEL_582;
                }
                if (self.intValue == 0) {
                    // goto LABEL_582;
                }
                v659 = v657.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                v362 = v1218 ^ v659;
                // label LABEL_701:
                if (v23 <= 0) {
                    LOBYTE(self.a[0]) = 1;
                    // goto LABEL_921;
                }
                if (1 == 0) {
                    // goto LABEL_925;
                }
                LOBYTE(v831) = 1;
                v738 = v1218;
                // label LABEL_877:
                v960 = v23 ^ 0x13FE55BB87BF6BA;
                v961 = v738 ^ v362;
                // label LABEL_878:
                v1216 = v1217;
                v1219 = v961;
                v1217 = v362;
                v1218 = v738;
                LOBYTE(0) = v831;
                if (((int)(NativeSupport.raw(49498, v1213))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v965 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v967 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v967[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v967[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v967[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v974 = MethodType.methodType();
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
                    v965.findStatic();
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
                    v983 = new Class[2];
                    v983[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v983[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v990 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v992 = new Object[3];
                    v992[0] = v965;
                    v992[1] = "t";
                    v992[2] = v990;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v1213 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v1213 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v998 = NewGlobalRef(v1213);
                    v1213 = sub_46EF4360ED20(a1, 49498, v998);
                }
                if (Object.class == 0) {
                    break;
                }
                v1000 = new Object[2];
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.valueOf == 0) {
                    break;
                }
                v1004 = Integer.valueOf();
                v1000[0] = v1004;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v1008 = Long.valueOf();
                v1000[1] = v1008;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v1012 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Integer.class == 0) {
                    break;
                }
                if (self.intValue == 0) {
                    break;
                }
                v1014 = v1012.intValue();
                if (NativeSupport.hasException()) {
                    break;
                }
                v1015 = v1219 ^ v1014;
                LOBYTE(v1219) = 0;
                // label LABEL_921:
                while (2) {
                    v1018 = v1216 + 1;
                    if (((int)(v1216 + 1)) < 0x100) {
        }
                    if (v1015 != 0) {
                        if (((v1015 - 2) >= 2) && (v1015 != 1)) {
                            // goto LABEL_1084;
                        }
                        // goto LABEL_1087;
                    }
                    // label LABEL_925:
                    v1217 = 0;
                    v738 = v1218;
                    LOBYTE(v1219) = v1219;
                    if (v55.m128d_f64[0] <= 0.0) {
                        if (v55.m128d_f64[0] >= 0.0) {
                            v1021 = (int)((_mm_cmpneq_sd((__m128d)0LL, v55).m128d_f64)[0]);
                        }
                    }
                    v1214 = v1021;
                    if ((v1219 & 1) != 0) {
                        if (v23 < 0x8373989E9B7E2EBB) {
                            // label LABEL_1029:
                            if (v23 >= 2) {
                                LOBYTE(v1214) = v1219;
                                if (v1214 == 0) {
                                    // goto LABEL_877;
                                }
                                // label LABEL_1087:
                                if (0 != 0) {
                                    // goto LABEL_874;
                                }
                                return false;
                            }
                            continue;
                        }
                        if (v23 >= 0) {
                            if (((int)v1214) > 0) {
                                if (v23 == 0) {
                                    // goto LABEL_878;
                                }
                                v1214 = v23 ^ 0x3DD507EAE53D56C6;
                                if (((int)(NativeSupport.raw(49491, v1213))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1024 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    // goto LABEL_873;
                                    if (Class.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1026 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1026[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1026[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1026[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1033 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    // goto LABEL_873;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1024.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1041 = new Class[2];
                                    v1041[0] = Integer.TYPE;
                                    if (Long.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1041[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1048 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1050 = new Object[3];
                                    v1050[0] = v1024;
                                    v1050[1] = "t";
                                    v1050[2] = v1048;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1213 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1213 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    v1056 = NewGlobalRef(v1213);
                                    v1213 = sub_46EF4360ED20(a1, 49491, v1056);
                                }
                                v1058 = new Object[2];
                                v1062 = Integer.valueOf();
                                v1058[0] = v1062;
                                v1066 = Long.valueOf();
                                v1058[1] = v1066;
                                v1070 = InternalUtil.invokeSpread();
                                v1072 = v1070.intValue();
                                LOBYTE(v1214) = 1;
                                v738 = 1;
                                v563 = v1072 ^ 1;
                                // goto LABEL_877;
                                // goto LABEL_873;
                            }
                            v1220 = v23 ^ 0x72B0C535B620B09F;
                            if (((int)(NativeSupport.raw(49493, v1213))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_1041;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_1041;
                                }
                                v1074 = Object.lookup();
                                // goto LABEL_1041;
                                v1076 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_1034;
                                }
                                v1077 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v1076 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_1034;
                                }
                                NativeSupport.raw(a1, v1077, 0, MethodHandles.Lookup.class);
                                v1076 = env;
                                if (String.class == 0) {
                                    // goto LABEL_1034;
                                }
                                NativeSupport.raw(a1, v1077, 1, String.class);
                                v1076 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_1034;
                                }
                                NativeSupport.raw(a1, v1077, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_1041;
                                }
                                v1084 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1041;
                                }
                                // goto LABEL_1041;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_1041;
                                }
                                v1086 = env;
                                if (self.findStatic == 0) {
                                    v1128 = NativeSupport.raw(a1);
                                    // label LABEL_1042:
                                    v662 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_1089;
                                    }
                                    if ((NativeSupport.raw(a1, v1128, Pl.class)) == 0) {
                                        // goto LABEL_1090;
                                    }
                                    // label LABEL_1044:
                                    if (((int)(NativeSupport.raw(49495, v1213))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1133 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_873;
                                        }
                                        // goto LABEL_873;
                                        if (Class.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1135 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1135[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1135[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1135[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1142 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_873;
                                        }
                                        // goto LABEL_873;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1215 = v1133.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_873;
                                        }
                                        // goto LABEL_873;
                                        if (Class.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1146 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1146[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1146[1] = Long.TYPE;
                                        v1146[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1155 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_873;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1157 = new Object[3];
                                        v1157[0] = v1133;
                                        v1157[1] = "P";
                                        v1157[2] = v1155;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_873;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1213 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_873;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_873;
                                        }
                                        v1213 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_873;
                                        }
                                        v1163 = NewGlobalRef(v1213);
                                        v1213 = sub_46EF4360ED20(a1, 49495, v1163);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1165 = new Object[3];
                                    v1165[0] = v1128;
                                    if (Long.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_873;
                                    }
                                    v1170 = Long.valueOf();
                                    v1165[1] = v1170;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    v1171 = Long.valueOf();
                                    v1165[2] = v1171;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_873;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_873;
                                    }
                                    v667 = InternalUtil.invokeSpread();
                                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                                        // goto LABEL_873;
                                    }
                                    if (v667 != 0) {
                                        // goto LABEL_869;
                                    }
                                    // label LABEL_1084:
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_873;
                                    }
                                    // goto LABEL_872;
                                }
                                NativeSupport.raw(a1, aBxes);
                                v1074.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1041;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_1041;
                                }
                                v1091 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_1033;
                                }
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v1076 = env;
                                if (Class.class == 0) {
                                    // label LABEL_1034:
                                    v1128 = NativeSupport.raw(a1);
                                    // goto LABEL_1042;
                                }
                                v1094 = NativeSupport.raw(a1, 2, Class.class, 0);
                                v1094[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_1041;
                                }
                                v1091 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_1033:
                                    v1128 = NativeSupport.raw(a1);
                                    // goto LABEL_1042;
                                }
                                v1099 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v1094[1] = v1099;
                                if (MethodType.class == 0) {
                                    // goto LABEL_1041;
                                }
                                v1101 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_1041;
                                }
                                v1076 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_1034;
                                }
                                v1103 = NativeSupport.raw(a1, 3, Object.class, 0, v1094, v1084);
                                v1103[0] = v1074;
                                v1103[1] = "t";
                                v1103[2] = v1101;
                                // label LABEL_1041:
                                v1128 = NativeSupport.exceptionOccurred();
                                // goto LABEL_1042;
                                v1109 = NewGlobalRef(v1213);
                                v1213 = sub_46EF4360ED20(a1, 49493, v1109);
                            }
                            v1111 = env;
                            if (Object.class == 0) {
                                v1129 = NativeSupport.raw(a1);
                                // goto LABEL_1037;
                            }
                            v1112 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Integer.class == 0) {
                                // goto LABEL_1036;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_1036;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_1036;
                            }
                            v1116 = Integer.valueOf();
                            v1112[0] = v1116;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1041;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_1036;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_1036;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_1036;
                            }
                            v1120 = Long.valueOf();
                            v1112[1] = v1120;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1041;
                            }
                            // label LABEL_1036:
                            v1129 = NativeSupport.exceptionOccurred();
                            // label LABEL_1037:
                            v662 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1089;
                            }
                            if ((NativeSupport.raw(a1, v1129, Pl.class)) == 0) {
                                // goto LABEL_1090;
                            }
                            // goto LABEL_1044;
                            if (Long.invokeSpread == 0) {
                                // goto LABEL_1041;
                            }
                            v1124 = Long.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1041;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_1041;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_1041;
                            }
                            v1126 = v1124.intValue();
                            v738 = (int)v1128;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_1041;
                            }
                        }
                        v959 = v1128 ^ v1126;
        }
                    break;
                }
                // goto LABEL_1029;
                v545 = NativeSupport.raw(a1);
                v662 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1089;
                }
                if ((NativeSupport.raw(a1, v545, Pl.class)) == 0) {
                    // goto LABEL_1090;
                }
                // label LABEL_659:
                if (((int)(NativeSupport.raw(49487, v1213))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v748 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v750 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v750[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v750[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v750[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v757 = MethodType.methodType();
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
                    v1215 = v748.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v761 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v761[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v761[1] = Long.TYPE;
                    v761[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v770 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v772 = new Object[3];
                    v772[0] = v748;
                    v772[1] = "P";
                    v772[2] = v770;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v1213 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v1213 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v778 = NewGlobalRef(v1213);
                    v1213 = sub_46EF4360ED20(a1, 49487, v778);
                }
                if (Object.class == 0) {
                    break;
                }
                v780 = new Object[3];
                v780[0] = v545;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v785 = Long.valueOf();
                v780[1] = v785;
                if (NativeSupport.hasException()) {
                    break;
                }
                v786 = Long.valueOf();
                v780[2] = v786;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v667 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    break;
                }
                if (v667 != 0) {
                    // goto LABEL_869;
                }
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_872;
                // label LABEL_582:
                v660 = NativeSupport.exceptionOccurred();
                // label LABEL_653:
                v662 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1089;
                }
                if ((NativeSupport.raw(a1, v660, Pl.class)) == 0) {
                    // goto LABEL_1090;
                }
                // goto LABEL_659;
                // label LABEL_652:
                v660 = NativeSupport.raw(a1);
                // goto LABEL_653;
                v660 = NativeSupport.raw(a1);
                // goto LABEL_653;
            }
            if (((int)v1215) != 0) {
                // goto LABEL_701;
            }
            if (v249 == 0) {
                // goto LABEL_321;
            }
            if (vY.class == 0) {
                // goto LABEL_496;
            }
            if (self.JQ == 0) {
                // goto LABEL_496;
            }
            if (v1220 == 0) {
                v275 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_496:
                    v560 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_583:
                    v560 = NativeSupport.raw(a1);
                }
                // label LABEL_584:
                v662 = env;
                if ((NativeSupport.raw(a1, v560, Pl.class)) != 0) {
                    // goto LABEL_830;
                }
                // goto LABEL_1090;
                // goto LABEL_1089;
            }
            v1225 = v1219.JQ();
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (((int)(NativeSupport.raw(49468, v1213))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_496;
                }
                if (lookup == 0) {
                    // goto LABEL_496;
                }
                v252 = Object.lookup();
                // goto LABEL_496;
                v254 = env;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v255 = NativeSupport.raw(a1, 3, Class.class, 0);
                v254 = env;
                // label LABEL_498:
                v560 = NativeSupport.raw(a1);
                // goto LABEL_584;
                NativeSupport.raw(a1, v255, 2, v258);
                if (methodType == 0) {
                    // goto LABEL_496;
                }
                v262 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                // goto LABEL_496;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_496;
                }
                v264 = env;
                if (self.findStatic == 0) {
                    v560 = NativeSupport.raw(a1);
                    // goto LABEL_584;
                }
                v1182 = NativeSupport.raw(a1, "c");
                v1227 = v252.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                if (Object.class == 0) {
                    // goto LABEL_496;
                }
                v254 = env;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v271 = NativeSupport.raw(a1, 3, Class.class, 0, v1182, v262);
                v271[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_496;
                }
                v275 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_583;
                }
                v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v271[1] = v277;
                v271[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_496;
                }
                v280 = Object.methodType();
                v254 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v282 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
                v282[0] = v252;
                v283 = &aBxes[3];
                v282[1] = v283;
                v282[2] = v280;
                if (InternalUtil.class == 0) {
                    // goto LABEL_496;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_496;
                }
                v1213 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_496;
                }
                v1213 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                v288 = NewGlobalRef(v1213);
                v1213 = sub_46EF4360ED20(a1, 49468, v288);
            }
            v254 = env;
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v291 = NativeSupport.raw(a1, 3, Object.class, 0);
            v291[0] = v1225;
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            if (Long.class == 0) {
                // goto LABEL_496;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_496;
            }
            v297 = Long.valueOf();
            v291[1] = v297;
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v298 = Long.valueOf();
            v291[2] = v298;
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_496;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_496;
            }
            v187 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_496;
            }
            v188 = (int)(v187 >>> 32);
            // label LABEL_253:
            if (Double.class == 0) {
                break;
            }
            v304 = (v188 << 32) | ((int)v187);
            v305 = v304 instanceof Double;
            if (v305 == 0) {
                // label LABEL_465:
                // label LABEL_466:
                if (ClassCastException.class == 0) {
                    break;
                }
                // goto LABEL_872;
            }
            if (Double.class == 0) {
                break;
            }
            if (self.doubleValue == 0) {
                break;
            }
            if (v304 == 0) {
                // goto LABEL_462;
            }
            *v308.m128i_i64 = v304.doubleValue();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v23 <= 0) {
            } else {
                if (vY.class == 0) {
                    break;
                }
                if (self.Z3 == 0) {
                    break;
                }
                if (v1220 == 0) {
                    // goto LABEL_462;
                }
                v1220 = v1219.Z3();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(49473, v1213))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v312 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v314 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v314[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v314[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v314[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v321 = MethodType.methodType();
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
                    v1225 = v312.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v329 = new Class[3];
                    v329[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v329[1] = Long.TYPE;
                    v329[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v337 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v338 = new Object[3];
                    v338[0] = v312;
                    v339 = &aBxes[3];
                    v338[1] = v339;
                    v338[2] = v337;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v1213 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v1213 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v344 = NewGlobalRef(v1213);
                    v1213 = sub_46EF4360ED20(a1, 49473, v344);
                }
                if (Object.class == 0) {
                    break;
                }
                v347 = new Object[3];
                v347[0] = v1220;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v352 = Long.valueOf();
                v347[1] = v352;
                if (NativeSupport.hasException()) {
                    break;
                }
                v353 = Long.valueOf();
                v347[2] = v353;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v357 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Boolean.class == 0) {
                    break;
                }
                v359 = v357 instanceof Boolean;
                if (v359 == 0) {
                    // goto LABEL_465;
                }
                if (Boolean.class == 0) {
                    break;
                }
                if (self.booleanValue == 0) {
                    break;
                }
                if (v357 == 0) {
                    // label LABEL_462:
                    // goto LABEL_466;
                }
                v361 = v357.booleanValue();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v1215) != 0) {
                    // goto LABEL_925;
                }
            }
            if (v361 != 0) {
                if (v23 < 0) {
                    // goto LABEL_316;
                }
                if (((int)v1215) == 0) {
                    // goto LABEL_321;
                }
            }
            v366 = v309.m128i_i64[0] & 0xFFFFFFFF00000000;
            // label LABEL_316:
            if (((int)v1215) != 0) {
                // goto LABEL_701;
            }
            if ((*v180.m128i_i64) <= (COERCE_DOUBLE(v366 | v309.m128i_i32[0]))) {
            } else {
                0 = v180.m128i_i64[1];
                v55.m128d_f64[0] = ((*v180.m128i_i64) - (*v309.m128i_i64)) + v182.m128d_f64[0];
            }
            // label LABEL_321:
            if (((int)v831) >= 0xFF) {
            } else {
                v368 = v831 + 1;
            }
            v372 = 1 + 0;
            if (v372 >= 10828) {
                // goto LABEL_536;
            }
        }
        // label LABEL_873:
        if (0 != 0) {
            // label LABEL_874:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3954b470  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement
        return;
    }

    // native EA: 0x46ef39563380  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v32;
            long v37;
            long v38;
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
            long v89;
            long v90;
            long v94;
            byte v96;
            long v98;
            long v99;
            long v101;
            long v102;
            long v106;
            long v107;
            long v108;
            long v110;
            long v114;
            byte v118;
            long v122;
            long v123;
            long v129;
            long v130;
            long v134;
            long v136;
            long v137;
            long v139;
            long v141;
            long v143;
            long v150;
            long v158;
            long v161;
            long v170;
            long v172;
            long v173;
            long v178;
            long v180;
            long v181;
            long v188;
            long v190;
            long v196;
            long v198;
            long v199;
            long v204;
            long v208;
            long v210;
            long v211;
            long v216;
            long v218;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v238;
            long v240;
            long v244;
            long v245;
            long v247;
            long v249;
            long v250;
            long v256;
            long v257;
            long v261;
            long v263;
            long v264;
            long v266;
            long v267;
            long v269;
            long v270;
            long v273;
            long v277;
            long v279;
            long v284;
            long v285;
            long v290;
            long v292;
            long v296;
            long v297;
            long v300;
            long v301;
            long v306;
            long v308;
            long v410;
            long v411;
            long v413;
            long v436;
            byte v441;
            long v485;
            long v491;
            long v494;
            long v500;
            long v565;
            long v567;
            long v581;
            long v582;

        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_42:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_334;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(49441, v582))) == 0) {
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
            v74[1] = "P";
            v74[2] = v72;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 49441, v80);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (v27 != 0) {
            // goto LABEL_25;
        }
        if (((int)(NativeSupport.raw(49443, v582))) != 0) {
            // goto LABEL_72;
        }
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        if (lookup == 0) {
            // goto LABEL_106;
        }
        v106 = Object.lookup();
        // goto LABEL_106;
        v180 = env;
        if (Class.class == 0) {
            // goto LABEL_191;
        }
        v181 = NativeSupport.raw(a1, 3, Class.class, 0);
        v180 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
        v180 = env;
        if (String.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v181, 1, String.class);
        v180 = env;
        if (MethodType.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v181, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_106;
        }
        v188 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_106;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v190 = env;
        if (self.findStatic == 0) {
            v107 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, "c");
        v106.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        v196 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_370;
        }
        v581 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v180 = env;
        // label LABEL_191:
        v107 = NativeSupport.raw(a1);
        // goto LABEL_107;
        NativeSupport.raw(a1, v198, 0, v199);
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        v196 = env;
        if (Long.TYPE == 0) {
            // label LABEL_370:
            v107 = NativeSupport.raw(a1);
            // label LABEL_107:
            v110 = env;
            if (Pl.class == 0) {
                // goto LABEL_188;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                if ((v107 instanceof Pl) == 0) {
                    // goto LABEL_338;
                }
                // goto LABEL_215;
            }
            // goto LABEL_117;
        }
        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v204;
        v198[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        v208 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v180 = env;
        if (Object.class == 0) {
            // goto LABEL_191;
        }
        v210 = NativeSupport.raw(a1, 3, Object.class, 0, v198, v188);
        v210[0] = v106;
        v211 = &aBxes[3];
        v210[1] = v211;
        v210[2] = v208;
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_106;
        }
        v582 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_106;
        }
        v582 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v216 = NewGlobalRef(v582);
        v582 = sub_46EF4360ED20(a1, 49443, v216);
        // label LABEL_72:
        v82 = env;
        if (Object.class == 0) {
            v108 = NativeSupport.raw(a1);
            v110 = env;
            if (Pl.class == 0) {
                // goto LABEL_188;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                if ((v108 instanceof Pl) == 0) {
                    // goto LABEL_338;
                }
                // goto LABEL_215;
            }
            // goto LABEL_117;
        }
        v83 = NativeSupport.raw(a1, 3, Object.class, 0);
        v83[0] = self;
        if (Long.class == 0) {
            // goto LABEL_111;
        }
        if (Long.class == 0) {
            // goto LABEL_111;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_111;
        }
        v89 = Long.valueOf();
        v83[1] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v90 = Long.valueOf();
        v83[2] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_111;
        }
        v94 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_106:
            v107 = NativeSupport.exceptionOccurred();
            // goto LABEL_107;
        }
        // label LABEL_111:
        v108 = NativeSupport.exceptionOccurred();
        v110 = env;
        if (Pl.class == 0) {
            // goto LABEL_188;
        }
        if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
            v114 = env;
            // label LABEL_114:
            v118 = NativeSupport.raw(a1, v108, Pl.class);
            // label LABEL_214:
            if (v118 == 0) {
                // goto LABEL_338;
            }
            // label LABEL_215:
            if (((int)(NativeSupport.raw(49453, v582))) != 0) {
                // label LABEL_216:
                v249 = env;
                if (Object.class == 0) {
                    v264 = NativeSupport.raw(a1);
                    // goto LABEL_282;
                }
                v250 = NativeSupport.raw(a1, 3, Object.class, 0);
                v250[0] = v108;
                v256 = Long.valueOf();
                v250[1] = v256;
                v257 = Long.valueOf();
                v250[2] = v257;
                v261 = InternalUtil.invokeSpread();
                v263 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v261 != 0) {
                        Throw(v261);
                    } else {
                        v308 = env;
                        if (NullPointerException.class == 0) {
                            v264 = NativeSupport.raw(a1);
                            // goto LABEL_282;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_281:
                v264 = NativeSupport.exceptionOccurred();
                // goto LABEL_282;
            }
            if (Object.class == 0) {
                // goto LABEL_281;
            }
            if (lookup == 0) {
                // goto LABEL_281;
            }
            v266 = Object.lookup();
            // goto LABEL_281;
            v269 = env;
            if (Class.class == 0) {
                // goto LABEL_251;
            }
            v270 = NativeSupport.raw(a1, 3, Class.class, 0);
            v269 = env;
            // label LABEL_251:
            v267 = NativeSupport.raw(a1);
            // goto LABEL_252;
            NativeSupport.raw(a1, v270, 2, v273);
            v277 = Object.methodType();
            v279 = env;
            if (self.findStatic == 0) {
                v267 = NativeSupport.raw(a1);
                // goto LABEL_252;
            }
            v567 = NativeSupport.raw(a1, "c");
            v266.findStatic();
            if (Pl.class == 0) {
                // goto LABEL_371;
            }
            v284 = env;
            v285 = NativeSupport.raw(a1, 3, Class.class, 0, v567, v277);
            v284 = env;
            NativeSupport.raw(a1, v285, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_250:
                v297 = NativeSupport.exceptionOccurred();
                // goto LABEL_467;
            }
            v290 = env;
            if (Long.TYPE == 0) {
                v297 = NativeSupport.raw(a1);
                // goto LABEL_467;
            }
            v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v285[1] = v292;
            v285[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_250;
            }
            v296 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_250;
            }
            v284 = env;
            v494 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
            v494[0] = v266;
            v494[1] = "P";
            v494[2] = v296;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v500 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 49453, v500);
            // goto LABEL_216;
            // goto LABEL_250;
            v297 = NativeSupport.raw(a1);
            // label LABEL_467:
            if ((v297 instanceof Pl) == 0) {
                // goto LABEL_338;
            }
            // goto LABEL_284;
            v267 = NativeSupport.exceptionOccurred();
            // label LABEL_252:
            v247 = env;
            if (Pl.class == 0) {
                // goto LABEL_502;
            }
            if ((NativeSupport.raw(a1, v267, Pl.class)) == 0) {
                // goto LABEL_338;
            }
            // goto LABEL_284;
        }
        // label LABEL_117:
        if (((int)(NativeSupport.raw(49449, v582))) != 0) {
            // goto LABEL_118;
        }
        if (Object.class == 0) {
            // goto LABEL_132;
        }
        if (lookup == 0) {
            // goto LABEL_132;
        }
        v139 = Object.lookup();
        // goto LABEL_132;
        v122 = env;
        if (Class.class == 0) {
            // goto LABEL_211;
        }
        v218 = NativeSupport.raw(a1, 3, Class.class, 0);
        v122 = env;
        // label LABEL_211:
        v137 = NativeSupport.raw(a1);
        // goto LABEL_212;
        NativeSupport.raw(a1, v218, 2, v221);
        if (methodType == 0) {
            // goto LABEL_132;
        }
        v225 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        // goto LABEL_132;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        v227 = env;
        if (self.findStatic == 0) {
            v137 = NativeSupport.raw(a1);
            // goto LABEL_212;
        }
        v565 = NativeSupport.raw(a1, "c");
        v139.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Pl.class == 0) {
            // goto LABEL_371;
        }
        v232 = env;
        v233 = NativeSupport.raw(a1, 3, Class.class, 0, v565, v225);
        v232 = env;
        NativeSupport.raw(a1, v233, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        v238 = env;
        if (Long.TYPE == 0) {
            v245 = NativeSupport.raw(a1);
            // goto LABEL_458;
        }
        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[1] = v240;
        v233[2] = Long.TYPE;
        // label LABEL_210:
        // label LABEL_458:
        v114 = env;
        // goto LABEL_114;
        v232 = env;
        v485 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
        v485[0] = v139;
        v485[1] = "P";
        v485[2] = v244;
        v582 = InternalUtil.invokeMethodHandle();
        v582 = InternalUtil.spreadOf();
        v491 = NewGlobalRef(v582);
        v582 = sub_46EF4360ED20(a1, 49449, v491);
        // label LABEL_118:
        v122 = env;
        v123 = NativeSupport.raw(a1, 3, Object.class, 0);
        v123[0] = v245;
        v129 = Long.valueOf();
        v123[1] = v129;
        v130 = Long.valueOf();
        v123[2] = v130;
        v134 = InternalUtil.invokeSpread();
        v136 = env;
        if (NativeSupport.hasException()) {
            v137 = NativeSupport.raw(a1);
            // label LABEL_212:
            v247 = env;
            if (Pl.class == 0) {
                // goto LABEL_502;
            }
            v118 = NativeSupport.raw(a1, v137, Pl.class);
            // goto LABEL_214;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v134 != 0) {
                Throw(v134);
            } else {
                v306 = env;
                if (NullPointerException.class == 0) {
                    v137 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_132:
        v137 = NativeSupport.exceptionOccurred();
        // goto LABEL_212;
        // goto LABEL_211;
        // goto LABEL_210;
        v245 = NativeSupport.raw(a1);
        // goto LABEL_458;
        v96 = v94.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (v96 == 0) {
            // goto LABEL_265;
            v300 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_265:
            v300 = env;
            v301 = NativeSupport.raw(a1, self, self.w);
            if (v301 == 0) {
                return;
            }
            if (self == 0) {
            }
            if (self.w != 0) {
                self.w.j();
                // label LABEL_38:
                return;
            }
            // goto LABEL_500;
            // goto LABEL_379;
            // label LABEL_381:
            v413 = NativeSupport.raw(a1);
            // label LABEL_382:
            v110 = env;
            if (Pl.class == 0) {
                // goto LABEL_188;
            }
            if ((NativeSupport.raw(a1, v413, Pl.class)) == 0) {
                if ((v413 instanceof Pl) == 0) {
                    // goto LABEL_338;
                }
                // goto LABEL_322;
            }
            // goto LABEL_284;
            // label LABEL_379:
            v413 = NativeSupport.exceptionOccurred();
            // goto LABEL_382;
        }
        if (self == 0) {
            v410 = env;
            if (NullPointerException.class == 0) {
                v108 = NativeSupport.raw(a1);
                v110 = env;
                if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                    v441 = v108 instanceof Pl;
                    // goto LABEL_488;
                }
                // goto LABEL_392;
                // label LABEL_188:
                NativeSupport.raw(a1);
                // goto LABEL_338;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_375;
        }
        v98 = env;
        v99 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // label LABEL_375:
            v411 = NativeSupport.exceptionOccurred();
            // goto LABEL_390;
        }
        if (v99 == 0) {
            // goto LABEL_25;
        }
        if (self == 0) {
            v101 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_485:
                v436 = NativeSupport.raw(a1);
                // goto LABEL_486;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_409;
            }
        }
        if (h0.class == 0) {
            // label LABEL_409:
            v436 = NativeSupport.exceptionOccurred();
            // goto LABEL_486;
        }
        v101 = env;
        if (self.w == 0) {
            // goto LABEL_485;
        }
        v102 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_409;
        }
        if (nI.class == 0) {
            // goto LABEL_409;
        }
        if (self.D == 0) {
            // goto LABEL_409;
        }
        if (v102 == 0) {
            // label LABEL_483:
            v101 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_409;
            // goto LABEL_485;
        }
        v102.D();
        if (NativeSupport.hasException()) {
            // goto LABEL_409;
        }
        // label LABEL_25:
        if (((int)(NativeSupport.raw(49467, v582))) == 0) {
            v141 = Object.lookup();
            return;
            v143 = new Class[3];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v150 = MethodType.methodType();
            return;
            v141.findStatic();
            v158 = new Class[3];
            v161 = env;
            NativeSupport.raw(a1, v158, 0, Object.class);
            v158[1] = Long.TYPE;
            v158[2] = Long.TYPE;
            v170 = MethodType.methodType();
            v172 = new Object[3];
            v172[0] = v141;
            v173 = &aBxes[3];
            v172[1] = v173;
            v172[2] = v170;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 49467, v178);
        }
        v32 = new Object[3];
        v32[0] = self.p;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        // goto LABEL_38;
    }

    // native EA: 0x46ef39569350  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void C(Object[] arg0) {
            byte v8;
            long v15;
            long v16;
            int v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v52;
            long v57;
            long v58;
            long v62;
            long v67;
            long v72;
            long v73;
            long v77;
            long v86;
            long v88;
            long v91;
            long v96;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v144;
            long v151;
            long v157;
            long v163;
            long v166;
            long v168;
            long v174;
            byte v175;
            long v177;
            long v178;
            long v182;
            long v185;
            long v189;
            long v191;
            long v197;
            long v198;
            long v203;
            long v205;
            long v208;
            long v209;
            long v211;
            long v213;
            long v214;
            long v220;
            long v221;
            long v225;
            long v227;
            long v228;
            long v230;
            long v231;
            byte v234;
            long v236;
            long v243;
            long v245;
            long v251;
            long v252;
            long v257;
            long v259;
            long v262;
            long v263;
            long v266;
            long v267;
            long v273;
            long v274;
            long v278;
            long v280;
            long v283;
            long v286;
            long v290;
            long v292;
            long v298;
            long v299;
            long v304;
            long v306;
            long v309;
            long v310;
            long v311;
            long v314;
            long v320;
            long v332;
            long v337;
            long v348;
            long v353;
            long v356;
            long v364;
            long v369;
            long v381;
            long v386;
            long v390;
            long v392;
            long v394;
            long v396;
            long v399;
            long v404;
            long v405;
            long v409;
            long v411;
            long v413;
            long v420;
            long v425;
            long v434;
            long v436;
            long v442;
            long v445;
            long v451;
            long v455;
            long v461;
            long v464;
            long v470;
            long v473;
            long v475;
            long v482;
            long v487;
            long v495;
            long v497;
            long v503;
            long v506;
            long v508;
            long v510;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v530;
            long v531;

        v522 = 0;
        if (arg0 == 0) {
            // goto LABEL_89;
        }
        if (arg0.length <= 0) {
            // goto LABEL_89;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_89:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_91:
            return;
        }
        v521 = arg0[0].longValue();
        v15 = h0.ab ^ v521;
        v16 = v15 ^ 0x6AE4BA9B0351;
        v523 = 40;
        v17 = (v15 ^ 0xBA9B0351) & 0xFFFFFF;
        if (((int)(NativeSupport.raw(49470, v519))) == 0) {
            v86 = Object.lookup();
            return;
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v96 = MethodType.methodType();
            v86.findStatic();
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v86;
            v114[1] = "P";
            v114[2] = v112;
            v519 = InternalUtil.invokeMethodHandle();
            v519 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v519);
            v519 = sub_46EF4360ED20(a1, 49470, v120);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v520 = v29.intValue();
        v521 = v520;
        if (v520 == 0) {
            // label LABEL_40:
            if (((int)(NativeSupport.raw(49486, v519))) == 0) {
                v142 = Object.lookup();
                return;
                v144 = new Class[3];
                v144[0] = MethodHandles.Lookup.class;
                v144[1] = String.class;
                v144[2] = MethodType.class;
                v151 = MethodType.methodType();
                v527 = v142.findStatic();
                return;
                v157 = new Class[2];
                v163 = GetStaticObjectField(Long.class);
                v157[0] = v163;
                v157[1] = Long.TYPE;
                v166 = MethodType.methodType();
                v168 = new Object[3];
                v168[0] = v142;
                v168[1] = "P";
                v168[2] = v166;
                v519 = InternalUtil.invokeMethodHandle();
                v519 = InternalUtil.spreadOf();
                v174 = NewGlobalRef(v519);
                v519 = sub_46EF4360ED20(a1, 49486, v174);
            }
            v36 = new Object[2];
            v41 = Long.valueOf();
            v36[0] = v41;
            v42 = Long.valueOf();
            v36[1] = v42;
            v46 = InternalUtil.invokeSpread();
            v524 = v15 >> 56;
            v525 = v16 >> 24;
            v526 = v17;
            if (((int)(NativeSupport.raw(49488, v519))) == 0) {
                v314 = Object.lookup();
                v320 = new Class[1];
                v320[0] = Object.class;
                v527 = MethodType.methodType();
                v332 = new Class[4];
                v337 = env;
                NativeSupport.raw(a1, v332, 0, Byte.TYPE);
                v332[1] = Integer.TYPE;
                v332[2] = Integer.TYPE;
                v332[3] = YW.class;
                v348 = MethodType.methodType();
                v528 = MethodHandleNatives.linkMethodHandleConstant();
                v353 = new Class[1];
                v353[0] = YW.class;
                v531 = MethodType.methodType();
                return;
                v356 = new Class[6];
                v356[0] = MethodHandles.Lookup.class;
                v356[1] = String.class;
                v356[2] = MethodType.class;
                v356[3] = MethodType.class;
                v356[4] = MethodHandle.class;
                v356[5] = MethodType.class;
                v364 = MethodType.methodType();
                return;
                v530 = v314.findStatic();
                return;
                v369 = new Class[4];
                v369[0] = h0.class;
                v369[1] = Byte.TYPE;
                v369[2] = Integer.TYPE;
                v369[3] = Integer.TYPE;
                v381 = MethodType.methodType();
                v386 = new Object[6];
                v386[0] = v314;
                v386[1] = "test";
                v386[2] = v381;
                v386[3] = v527;
                v386[4] = v528;
                v386[5] = v531;
                v519 = InternalUtil.invokeMethodHandle();
                v519 = InternalUtil.spreadOf();
                v390 = NewGlobalRef(v519);
                v519 = sub_46EF4360ED20(a1, 49488, v390);
            }
            v48 = new Object[4];
            v48[0] = self;
            v52 = Byte.valueOf();
            v48[1] = v52;
            v57 = Integer.valueOf();
            v48[2] = v57;
            v58 = Integer.valueOf();
            v48[3] = v58;
            v62 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(49492, v519))) == 0) {
                v473 = Object.lookup();
                return;
                v475 = new Class[3];
                v475[0] = MethodHandles.Lookup.class;
                v475[1] = String.class;
                v475[2] = MethodType.class;
                v482 = MethodType.methodType();
                return;
                v473.findStatic();
                return;
                v487 = new Class[2];
                v487[0] = Long.TYPE;
                v487[1] = Long.TYPE;
                v495 = MethodType.methodType();
                v497 = new Object[3];
                v497[0] = v473;
                v497[1] = "BH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v497[2] = v495;
                v519 = InternalUtil.invokeMethodHandle();
                v519 = InternalUtil.spreadOf();
                v503 = NewGlobalRef(v519);
                v519 = sub_46EF4360ED20(a1, 49492, v503);
            }
            v67 = new Object[2];
            v72 = Long.valueOf();
            v67[0] = v72;
            v73 = Long.valueOf();
            v67[1] = v73;
            v77 = InternalUtil.invokeSpread();
            if (v46 != 0) {
                v521 = v46.u(self);
                self.w = v521;
                return;
            }
            // goto LABEL_91;
        }
        // goto LABEL_26;
        v122 = env;
        if (NullPointerException.class == 0) {
            v123 = NativeSupport.raw(a1);
            v125 = env;
            if (Pl.class == 0) {
                // goto LABEL_223;
            }
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                if ((v123 instanceof Pl) == 0) {
                    // goto LABEL_373;
                }
                // label LABEL_198:
                // goto LABEL_199;
            }
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_26:
        if (v123.w == 0) {
            // label LABEL_39:
            // goto LABEL_40;
        }
        v521 = v520;
        if (self == 0) {
            v230 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_219:
                v231 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
        }
        if (h0.class == 0) {
            // goto LABEL_219;
        }
        if (self.w == 0) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (nI.class == 0) {
            // goto LABEL_219;
        }
        if (self.h == 0) {
            // goto LABEL_219;
        }
        if (self.w != 0) {
            v520 = (int)(self.w.h());
            if (((int)v520) == 0) {
                return;
            }
            // goto LABEL_39;
            // goto LABEL_219;
        }
        v230 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_219;
        // label LABEL_291:
        v231 = NativeSupport.raw(a1);
        // label LABEL_220:
        v125 = env;
        if ((NativeSupport.raw(a1, v231, Pl.class)) == 0) {
            v234 = v231 instanceof Pl;
            // goto LABEL_267;
        }
        // label LABEL_247:
        // goto LABEL_248;
        // label LABEL_223:
        NativeSupport.raw(a1);
        // label LABEL_224:
        // goto LABEL_373;
        v123 = NativeSupport.exceptionOccurred();
        v125 = env;
        if (Pl.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            v175 = v123 instanceof Pl;
            // label LABEL_197:
            if (v175 == 0) {
                // label LABEL_373:
                Throw(v123);
                return;
            }
            // goto LABEL_198;
        }
        // label LABEL_125:
        if (((int)(NativeSupport.raw(49474, v519))) != 0) {
            // goto LABEL_126;
        }
        // label LABEL_170:
        v178 = NativeSupport.exceptionOccurred();
        // label LABEL_195:
        v211 = env;
        if (Pl.class == 0) {
            // goto LABEL_372;
        }
        v175 = NativeSupport.raw(a1, v178, Pl.class);
        // goto LABEL_197;
        v128 = env;
        if (Class.class == 0) {
            // goto LABEL_194;
        }
        v182 = NativeSupport.raw(a1, 3, Class.class, 0);
        v128 = env;
        // label LABEL_194:
        v178 = NativeSupport.raw(a1);
        // goto LABEL_195;
        NativeSupport.raw(a1, v182, 2, v185);
        if (methodType == 0) {
            // goto LABEL_170;
        }
        v189 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        // goto LABEL_170;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        v191 = env;
        if (self.findStatic == 0) {
            v178 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        v506 = NativeSupport.raw(a1, "c");
        v177.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        v197 = env;
        if (Class.class == 0) {
            // goto LABEL_415;
        }
        v198 = NativeSupport.raw(a1, 3, Class.class, 0, v506, v189);
        v197 = env;
        if (Object.class == 0) {
            // goto LABEL_415;
        }
        NativeSupport.raw(a1, v198, 0, Object.class);
        v203 = env;
        if (Long.TYPE == 0) {
            v209 = NativeSupport.raw(a1);
            // goto LABEL_416;
        }
        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v205;
        v198[2] = Long.TYPE;
        v208 = Object.methodType();
        v197 = env;
        v445 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
        v445[0] = v177;
        v445[1] = "P";
        v445[2] = v208;
        v519 = InternalUtil.invokeMethodHandle();
        v519 = InternalUtil.spreadOf();
        v451 = NewGlobalRef(v519);
        v519 = sub_46EF4360ED20(a1, 49474, v451);
        // label LABEL_126:
        v128 = env;
        v129 = NativeSupport.raw(a1, 3, Object.class, 0);
        v129[0] = v123;
        v135 = Long.valueOf();
        v129[1] = v135;
        v136 = Long.valueOf();
        v129[2] = v136;
        v140 = InternalUtil.invokeSpread();
        if (v140 != 0) {
            Throw();
        } else {
            v392 = env;
            if (NullPointerException.class == 0) {
                v178 = NativeSupport.raw(a1);
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_170;
        // goto LABEL_194;
        // goto LABEL_193;
        // label LABEL_415:
        v209 = NativeSupport.raw(a1);
        // goto LABEL_416;
        // label LABEL_193:
        v209 = NativeSupport.exceptionOccurred();
        // label LABEL_416:
        if ((v209 instanceof Pl) == 0) {
            // goto LABEL_439;
        }
        // label LABEL_199:
        if (((int)(NativeSupport.raw(49477, v519))) != 0) {
            // goto LABEL_200;
        }
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        if (lookup == 0) {
            // goto LABEL_216;
        }
        v227 = Object.lookup();
        // goto LABEL_216;
        v213 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v236 = NativeSupport.raw(a1, 3, Class.class, 0);
        v213 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
        v213 = env;
        if (String.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v236, 1, String.class);
        v213 = env;
        if (MethodType.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v236, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_216;
        }
        v243 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        // goto LABEL_216;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_216;
        }
        v245 = env;
        if (self.findStatic == 0) {
            v228 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v508 = NativeSupport.raw(a1, "c");
        v227.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (Pl.class == 0) {
            // label LABEL_349:
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_224;
        }
        v251 = env;
        if (Class.class == 0) {
            // goto LABEL_426;
        }
        v252 = NativeSupport.raw(a1, 3, Class.class, 0, v508, v243);
        v251 = env;
        if (Object.class == 0) {
            // goto LABEL_426;
        }
        NativeSupport.raw(a1, v252, 0, Object.class);
        v257 = env;
        if (Long.TYPE == 0) {
            v263 = NativeSupport.raw(a1);
            // goto LABEL_427;
        }
        v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v252[1] = v259;
        v252[2] = Long.TYPE;
        v262 = MethodType.methodType();
        v251 = env;
        v455 = NativeSupport.raw(a1, 3, Object.class, 0, v252);
        v455[0] = v227;
        v455[1] = "P";
        v455[2] = v262;
        v519 = InternalUtil.invokeMethodHandle();
        v519 = InternalUtil.spreadOf();
        v461 = NewGlobalRef(v519);
        v519 = sub_46EF4360ED20(a1, 49477, v461);
        // label LABEL_200:
        v213 = env;
        v214 = NativeSupport.raw(a1, 3, Object.class, 0);
        v214[0] = v209;
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_216;
        }
        v220 = Long.valueOf();
        v214[1] = v220;
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        v221 = Long.valueOf();
        v214[2] = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_216;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_216;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_216;
        }
        v225 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_216;
        }
        if (v225 != 0) {
            Throw();
            // label LABEL_216:
            v228 = NativeSupport.exceptionOccurred();
            // goto LABEL_245;
        }
        v394 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_216;
        v228 = NativeSupport.raw(a1);
        // label LABEL_245:
        v211 = env;
        if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
            // goto LABEL_373;
        }
        // goto LABEL_247;
        // label LABEL_372:
        NativeSupport.raw(a1);
        // goto LABEL_373;
        // label LABEL_244:
        v228 = NativeSupport.raw(a1);
        // goto LABEL_245;
        // goto LABEL_243;
        // label LABEL_426:
        v263 = NativeSupport.raw(a1);
        // goto LABEL_427;
        // label LABEL_243:
        v263 = NativeSupport.exceptionOccurred();
        // label LABEL_427:
        if ((v263 instanceof Pl) == 0) {
            // goto LABEL_439;
        }
        // label LABEL_248:
        if (((int)(NativeSupport.raw(49482, v519))) != 0) {
            // goto LABEL_249;
        }
        if (Object.class == 0) {
            // goto LABEL_356;
        }
        if (lookup == 0) {
            // goto LABEL_356;
        }
        v280 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        // goto LABEL_356;
        v266 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v283 = NativeSupport.raw(a1, 3, Class.class, 0);
        v266 = env;
        // label LABEL_288:
        v311 = NativeSupport.raw(a1);
        // goto LABEL_357;
        NativeSupport.raw(a1, v283, 2, v286);
        if (methodType == 0) {
            // goto LABEL_356;
        }
        v290 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        // goto LABEL_356;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_356;
        }
        v292 = env;
        if (self.findStatic == 0) {
            v311 = NativeSupport.raw(a1);
            // goto LABEL_357;
        }
        v510 = NativeSupport.raw(a1, "c");
        v280.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_265:
            v123 = NativeSupport.exceptionOccurred();
            v211 = env;
            v234 = NativeSupport.raw(a1, v123, Pl.class);
            // label LABEL_267:
            if (v234 == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_359;
            // goto LABEL_372;
        }
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        v298 = env;
        if (Class.class == 0) {
            // goto LABEL_436;
        }
        v299 = NativeSupport.raw(a1, 3, Class.class, 0, v510, v290);
        v298 = env;
        if (Object.class == 0) {
            // goto LABEL_436;
        }
        NativeSupport.raw(a1, v299, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_287:
            v310 = NativeSupport.exceptionOccurred();
            // goto LABEL_437;
        }
        v304 = env;
        if (Long.TYPE == 0) {
            v310 = NativeSupport.raw(a1);
            // goto LABEL_437;
        }
        v306 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v299[1] = v306;
        v299[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        v309 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v298 = env;
        if (Object.class == 0) {
            // label LABEL_436:
            v310 = NativeSupport.raw(a1);
            // label LABEL_437:
            if ((v310 instanceof Pl) != 0) {
                // goto LABEL_360;
            }
            // label LABEL_439:
            Throw(v310);
            return;
        }
        v464 = NativeSupport.raw(a1, 3, Object.class, 0, v299);
        v464[0] = v280;
        v464[1] = "P";
        v464[2] = v309;
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_287;
        }
        v519 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_287;
        }
        v519 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v470 = NewGlobalRef(v519);
        v519 = sub_46EF4360ED20(a1, 49482, v470);
        // label LABEL_249:
        v266 = env;
        if (Object.class == 0) {
            // goto LABEL_288;
        }
        v267 = NativeSupport.raw(a1, 3, Object.class, 0);
        v267[0] = v310;
        if (Long.class == 0) {
            // goto LABEL_356;
        }
        if (Long.class == 0) {
            // goto LABEL_356;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_356;
        }
        v273 = Long.valueOf();
        v267[1] = v273;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        v274 = Long.valueOf();
        v267[2] = v274;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_356;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_356;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_356;
        }
        v278 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (v278 != 0) {
            Throw();
            // label LABEL_356:
            v311 = NativeSupport.exceptionOccurred();
            // goto LABEL_357;
        }
        v396 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_356;
        v311 = NativeSupport.raw(a1);
        // label LABEL_357:
        v211 = env;
        if (Pl.class == 0) {
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1, v311, Pl.class)) == 0) {
            // goto LABEL_373;
        }
        // label LABEL_359:
        // label LABEL_360:
        if (((int)(NativeSupport.raw(49485, v519))) == 0) {
            v411 = Object.lookup();
            return;
            v413 = new Class[3];
            v413[0] = MethodHandles.Lookup.class;
            v413[1] = String.class;
            v413[2] = MethodType.class;
            v420 = MethodType.methodType();
            return;
            v411.findStatic();
            return;
            v425 = new Class[3];
            v425[0] = Object.class;
            v425[1] = Long.TYPE;
            v425[2] = Long.TYPE;
            v434 = MethodType.methodType();
            v436 = new Object[3];
            v436[0] = v411;
            v436[1] = "P";
            v436[2] = v434;
            v519 = InternalUtil.invokeMethodHandle();
            v519 = InternalUtil.spreadOf();
            v442 = NewGlobalRef(v519);
            v519 = sub_46EF4360ED20(a1, 49485, v442);
        }
        v399 = new Object[3];
        v399[0] = v311;
        v404 = Long.valueOf();
        v399[1] = v404;
        v405 = Long.valueOf();
        v399[2] = v405;
        v409 = InternalUtil.invokeSpread();
        if (v409 != 0) {
            Throw();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3956ed00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3956ed10  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3956f4a0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6DF3;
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
        if (h0.class == 0) {
            // goto LABEL_186;
        }
        if (h0.db == 0) {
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
        if (h0.db == 0) {
            // goto LABEL_183;
        }
        v129 = h0.db.get(v9);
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
        if (h0.class == 0) {
            // goto LABEL_23;
        }
        if (h0.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (h0.fb == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, h0.class, h0.fb);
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
        if (((int)(NativeSupport.raw(49501, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 49501, v84);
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
        if (((int)(NativeSupport.raw(49503, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 49503, v108);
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
                    v129 = NativeSupport.raw(a1, h0.class, h0.fb);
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
                                    if (h0.cb == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= h0.cb.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(49506, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 49506, v112);
                                    }
                                    if (h0.cb[0] == 0) {
                                        break;
                                    }
                                    v129 = h0.cb[0].getBytes(v106);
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
                                    v129 = h0.a(v129);
                                    if (h0.db == 0) {
                                        break;
                                    }
                                    v129 = h0.db.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(49504, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x300068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 49504, v58);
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

    // native EA: 0x46ef395711a0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef39571270  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = h0.a(v67);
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

    // native EA: 0x46ef39571db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h0.class == 0) {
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
        if (h0.class == 0) {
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
        if (((int)(NativeSupport.raw(49505, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 49505, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(49507, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 49507, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(49508, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 49508, v82);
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
            super.<init>(v89, h0.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef39572f60  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x62E6;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (h0.hb == 0) {
            // goto LABEL_206;
        }
        v158 = h0.hb.get(v9);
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
        if (h0.gb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= h0.gb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(h0.gb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(h0.gb, v40, 2);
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
        if (h0.ib == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = h0.ib.get(v158);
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
            if (((int)(NativeSupport.raw(49509, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 49509, v119);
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
            if (((int)(NativeSupport.raw(49510, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 49510, v125);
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
                        if (((int)(NativeSupport.raw(49515, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 49515, v155);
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
            if (h0.class == 0) {
                // goto LABEL_185;
            }
            if (h0.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (h0.ib == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, h0.class, h0.ib);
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
        if (h0.hb == 0) {
            // goto LABEL_206;
        }
        v158 = h0.hb.putIfAbsent(v9);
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

    // native EA: 0x46ef39575240  ((IJIIJ)I)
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

    // native EA: 0x46ef39575310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = h0.b(v73);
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

    // native EA: 0x46ef39575f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h0.class == 0) {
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
        if (((int)(NativeSupport.raw(49511, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 49511, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(49512, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 49512, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(49513, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 49513, v86);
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

    // native EA: 0x46ef39577180  ((JJ)I)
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
        if (h0.class == 0) {
            // goto LABEL_138;
        }
        if (h0.lb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h0.lb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= h0.lb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (h0.lb[0] != 0) {
            // goto LABEL_7;
        }
        if (h0.class == 0) {
            // goto LABEL_138;
        }
        if (h0.kb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (h0.kb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= h0.kb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((h0.kb[0] != 0) && ((h0.kb[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = h0.kb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (h0.kb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = h0.kb[0].toCharArray();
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
                        if (h0.class == 0) {
                            break;
                        }
                        if (h0.lb == 0) {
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
                        if (h0.lb == 0) {
                            // goto LABEL_135;
                        }
                        h0.lb[(int)v6] = v50;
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

    // native EA: 0x46ef39578040  (()V)
    // lift confidence: low
    private static void a() {
            long v43;
            long v45;
            long v47;
            long v49;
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
            long v79;
            long v81;
            long v83;
            long v85;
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
            long v132;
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
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            long v405;
            long v407;
            long v409;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            long v421;
            long v423;
            long v425;
            long v427;
            long v429;
            long v431;
            long v433;
            long v435;
            long v437;
            long v439;
            long v441;
            long v443;
            long v445;
            long v447;
            long v449;
            long v451;
            long v453;
            long v455;
            long v457;
            long v459;
            long v461;
            long v462;
            long v463;
            long v464;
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
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            Object[] v703 = new Object[2];
            Object[] v705 = new Object[3];
            Object[] v708 = new Object[3];
            Object[] v710 = new Object[3];
            Object[] v712 = new Object[4];
            Object[] v714 = new Object[4];
            Object[] v716 = new Object[5];
            Object[] v719 = new Object[5];
            Object[] v722 = new Object[5];
            Object[] v725 = new Object[6];
            Object[] v728 = new Object[5];
            Object[] v730 = new Object[8];
            Object[] v733 = new Object[8];
            Object[] v736 = new Object[8];
            Object[] v739 = new Object[8];
            Object[] v782 = new Object[8];
            Object[] v785 = new Object[8];
            Object[] v848 = new Object[8];
            Object[] v851 = new Object[8];
            Object[] v864 = new Object[8];
            Object[] v867 = new Object[4];
            Object[] v868 = new Object[4];
            Object[] v869 = new Object[4];
            Object[] v870 = new Object[8];
            Object[] v872 = new Object[6];
            Object[] v873 = new Object[6];
            Object[] v874 = new Object[6];
            Object[] v875 = new Object[6];
            Object[] v876 = new Object[6];
            Object[] v877 = new Object[6];
            Object[] v878 = new Object[6];
            Object[] v879 = new Object[6];
            Object[] v880 = new Object[6];
            Object[] v881 = new Object[6];
            Object[] v882 = new Object[6];
            Object[] v883 = new Object[6];
            Object[] v884 = new Object[6];
            Object[] v885 = new Object[6];
            Object[] v886 = new Object[6];
            Object[] v887 = new Object[6];
            Object[] v888 = new Object[6];
            Object[] v889 = new Object[6];
            Object[] v890 = new Object[6];
            Object[] v891 = new Object[6];
            Object[] v892 = new Object[6];
            Object[] v893 = new Object[6];
            Object[] v894 = new Object[6];
            Object[] v895 = new Object[6];
            Object[] v896 = new Object[6];
            Object[] v897 = new Object[6];
            Object[] v898 = new Object[6];
            Object[] v899 = new Object[6];
            Object[] v900 = new Object[6];
            Object[] v901 = new Object[6];
            Object[] v902 = new Object[8];
            Object[] v903 = new Object[11];
            Object[] v905 = new Object[11];
            Object[] v907 = new Object[11];
            Object[] v909 = new Object[14];
            Object[] v911 = new Object[19];

        if (((int)(NativeSupport.raw(49514, v563))) != 0) {
            if (h0.kb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x550067003F0012);
            v563 = v47.intern();
            v49 = NewGlobalRef(v563);
            v563 = sub_46EF4360ED20(env, 49514, v49);
            if (h0.kb != 0) {
                // label LABEL_7:
                h0.kb[0] = v563;
                h0.kb[1] = Long.TYPE;
                if (((int)(NativeSupport.raw(49516, v562))) != 0) {
                    if (h0.lb != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v562 = v51.intern();
                    v53 = NewGlobalRef(v562);
                    v562 = sub_46EF4360ED20(env, 49516, v53);
                    if (h0.lb != 0) {
                        // label LABEL_17:
                        h0.lb[1] = v562;
                        h0.kb[2] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(49517, v561))) != 0) {
                            if (h0.lb != 0) {
                                // goto LABEL_27;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v561 = v54.intern();
                            v56 = NewGlobalRef(v561);
                            v561 = sub_46EF4360ED20(env, 49517, v56);
                            if (h0.lb != 0) {
                                // label LABEL_27:
                                h0.lb[2] = v561;
                                if (((int)(NativeSupport.raw(49518, v560))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x2A0034005C0057);
                                    v560 = v57.intern();
                                    v59 = NewGlobalRef(v560);
                                    v560 = sub_46EF4360ED20(env, 49518, v59);
                                }
                                h0.kb[3] = v560;
                                if (((int)(NativeSupport.raw(49519, v559))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x6A0013004D0065);
                                    v559 = v60.intern();
                                    v62 = NewGlobalRef(v559);
                                    v559 = sub_46EF4360ED20(env, 49519, v62);
                                }
                                h0.kb[4] = v559;
                                h0.kb[5] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(49520, v558))) != 0) {
                                    if (h0.lb != 0) {
                                        // label LABEL_43:
                                        h0.lb[5] = v558;
                                        if (((int)(NativeSupport.raw(49521, v557))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x1E002E0038005F);
                                            v557 = v66.intern();
                                            v68 = NewGlobalRef(v557);
                                            v557 = sub_46EF4360ED20(env, 49521, v68);
                                        }
                                        h0.kb[6] = v557;
                                        if (((int)(NativeSupport.raw(49522, v556))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x7E005900010020);
                                            v556 = v69.intern();
                                            v71 = NewGlobalRef(v556);
                                            v556 = sub_46EF4360ED20(env, 49522, v71);
                                        }
                                        h0.kb[7] = v556;
                                        if (((int)(NativeSupport.raw(49523, v555))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x79002300180058);
                                            v555 = v72.intern();
                                            v74 = NewGlobalRef(v555);
                                            v555 = sub_46EF4360ED20(env, 49523, v74);
                                        }
                                        h0.kb[8] = v555;
                                        h0.kb[9] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(49524, v554))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v43 = NativeSupport.newString(stack);
                                            v554 = v43.intern();
                                            v45 = NewGlobalRef(v554);
                                            v554 = sub_46EF4360ED20(env, 49524, v45);
                                        }
                                        if (h0.lb != 0) {
                                            h0.lb[9] = v554;
                                            if (((int)(NativeSupport.raw(49525, v553))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v75 = NativeSupport.newString(&0x510073001C0048);
                                                v553 = v75.intern();
                                                v77 = NewGlobalRef(v553);
                                                v553 = sub_46EF4360ED20(env, 49525, v77);
                                            }
                                            h0.kb[10] = v553;
                                            if (((int)(NativeSupport.raw(49526, v552))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x6C003000170021);
                                                v552 = v79.intern();
                                                v81 = NewGlobalRef(v552);
                                                v552 = sub_46EF4360ED20(env, 49526, v81);
                                            }
                                            h0.kb[11] = v552;
                                            if (((int)(NativeSupport.raw(49527, v551))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x45004400100031);
                                                v551 = v83.intern();
                                                v85 = NewGlobalRef(v551);
                                                v551 = sub_46EF4360ED20(env, 49527, v85);
                                            }
                                            h0.kb[12] = v551;
                                            h0.kb[13] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(49528, v550))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v94 = NativeSupport.newString(stack);
                                                v550 = v94.intern();
                                                v96 = NewGlobalRef(v550);
                                                v550 = sub_46EF4360ED20(env, 49528, v96);
                                            }
                                            if (h0.lb != 0) {
                                                h0.lb[13] = v550;
                                                if (((int)(NativeSupport.raw(49529, v549))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v98 = NativeSupport.newString(&0x1500210061002A);
                                                    v549 = v98.intern();
                                                    v100 = NewGlobalRef(v549);
                                                    v549 = sub_46EF4360ED20(env, 49529, v100);
                                                }
                                                h0.kb[14] = v549;
                                                if (((int)(NativeSupport.raw(49531, v548))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(&0x15003D007C0054);
                                                    v548 = v102.intern();
                                                    v104 = NewGlobalRef(v548);
                                                    v548 = sub_46EF4360ED20(env, 49531, v104);
                                                }
                                                h0.kb[15] = v548;
                                                if (((int)(NativeSupport.raw(49532, v547))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x670067000B006A);
                                                    v547 = v106.intern();
                                                    v108 = NewGlobalRef(v547);
                                                    v547 = sub_46EF4360ED20(env, 49532, v108);
                                                }
                                                h0.kb[16] = v547;
                                                if (((int)(NativeSupport.raw(49533, v546))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(&0x2E002F00490052);
                                                    v546 = v110.intern();
                                                    v112 = NewGlobalRef(v546);
                                                    v546 = sub_46EF4360ED20(env, 49533, v112);
                                                }
                                                h0.kb[17] = v546;
                                                if (((int)(NativeSupport.raw(49535, v545))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(stack);
                                                    v545 = v114.intern();
                                                    v116 = NewGlobalRef(v545);
                                                    v545 = sub_46EF4360ED20(env, 49535, v116);
                                                }
                                                h0.kb[18] = v545;
                                                if (((int)(NativeSupport.raw(49536, v544))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0x60003300660052);
                                                    v544 = v118.intern();
                                                    v120 = NewGlobalRef(v544);
                                                    v544 = sub_46EF4360ED20(env, 49536, v120);
                                                }
                                                h0.kb[19] = v544;
                                                if (((int)(NativeSupport.raw(49537, v543))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x550005005E004F);
                                                    v543 = v122.intern();
                                                    v124 = NewGlobalRef(v543);
                                                    v543 = sub_46EF4360ED20(env, 49537, v124);
                                                }
                                                h0.kb[20] = v543;
                                                if (((int)(NativeSupport.raw(49538, v542))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x5E00390062005A);
                                                    v542 = v126.intern();
                                                    v128 = NewGlobalRef(v542);
                                                    v542 = sub_46EF4360ED20(env, 49538, v128);
                                                }
                                                h0.kb[21] = v542;
                                                if (((int)(NativeSupport.raw(49539, v541))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0xE00610015004D);
                                                    v541 = v130.intern();
                                                    v132 = NewGlobalRef(v541);
                                                    v541 = sub_46EF4360ED20(env, 49539, v132);
                                                }
                                                h0.kb[22] = v541;
                                                h0.kb[23] = Float.TYPE;
                                                if (((int)(NativeSupport.raw(49540, v540))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v141 = NativeSupport.newString(stack);
                                                    v540 = v141.intern();
                                                    v143 = NewGlobalRef(v540);
                                                    v540 = sub_46EF4360ED20(env, 49540, v143);
                                                }
                                                if (h0.lb != 0) {
                                                    h0.lb[23] = v540;
                                                    if (((int)(NativeSupport.raw(49541, v539))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v145 = NativeSupport.newString(&0x7C002600440020);
                                                        v539 = v145.intern();
                                                        v147 = NewGlobalRef(v539);
                                                        v539 = sub_46EF4360ED20(env, 49541, v147);
                                                    }
                                                    h0.kb[24] = v539;
                                                    if (((int)(NativeSupport.raw(49542, v538))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v149 = NativeSupport.newString(&0x14001E001B0048);
                                                        v538 = v149.intern();
                                                        v151 = NewGlobalRef(v538);
                                                        v538 = sub_46EF4360ED20(env, 49542, v151);
                                                    }
                                                    h0.kb[25] = v538;
                                                    if (((int)(NativeSupport.raw(49543, v537))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v153 = NativeSupport.newString(&0x290051003F007C);
                                                        v537 = v153.intern();
                                                        v155 = NewGlobalRef(v537);
                                                        v537 = sub_46EF4360ED20(env, 49543, v155);
                                                    }
                                                    h0.kb[26] = v537;
                                                    if (((int)(NativeSupport.raw(49544, v536))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v157 = NativeSupport.newString(&0x9003B0019001E);
                                                        v536 = v157.intern();
                                                        v159 = NewGlobalRef(v536);
                                                        v536 = sub_46EF4360ED20(env, 49544, v159);
                                                    }
                                                    h0.kb[27] = v536;
                                                    if (((int)(NativeSupport.raw(49546, v535))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v161 = NativeSupport.newString(&4980863);
                                                        v535 = v161.intern();
                                                        v163 = NewGlobalRef(v535);
                                                        v535 = sub_46EF4360ED20(env, 49546, v163);
                                                    }
                                                    h0.kb[28] = v535;
                                                    if (((int)(NativeSupport.raw(49547, v534))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v165 = NativeSupport.newString(&0x75005A002F0070);
                                                        v534 = v165.intern();
                                                        v167 = NewGlobalRef(v534);
                                                        v534 = sub_46EF4360ED20(env, 49547, v167);
                                                    }
                                                    h0.kb[29] = v534;
                                                    if (((int)(NativeSupport.raw(49548, v533))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(&0x2D00250001000C);
                                                        v533 = v169.intern();
                                                        v171 = NewGlobalRef(v533);
                                                        v533 = sub_46EF4360ED20(env, 49548, v171);
                                                    }
                                                    h0.kb[30] = v533;
                                                    if (((int)(NativeSupport.raw(49549, v532))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v173 = NativeSupport.newString(stack);
                                                        v532 = v173.intern();
                                                        v175 = NewGlobalRef(v532);
                                                        v532 = sub_46EF4360ED20(env, 49549, v175);
                                                    }
                                                    h0.kb[31] = v532;
                                                    if (((int)(NativeSupport.raw(49551, v531))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(&0x1F003D0043004A);
                                                        v531 = v177.intern();
                                                        v179 = NewGlobalRef(v531);
                                                        v531 = sub_46EF4360ED20(env, 49551, v179);
                                                    }
                                                    h0.kb[32] = v531;
                                                    if (((int)(NativeSupport.raw(49552, v530))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v181 = NativeSupport.newString(&0x34006900230065);
                                                        v530 = v181.intern();
                                                        v183 = NewGlobalRef(v530);
                                                        v530 = sub_46EF4360ED20(env, 49552, v183);
                                                    }
                                                    h0.kb[33] = v530;
                                                    if (((int)(NativeSupport.raw(49553, v529))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v185 = NativeSupport.newString(&0x1500010077005B);
                                                        v529 = v185.intern();
                                                        v187 = NewGlobalRef(v529);
                                                        v529 = sub_46EF4360ED20(env, 49553, v187);
                                                    }
                                                    h0.kb[34] = v529;
                                                    if (((int)(NativeSupport.raw(49555, v528))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v189 = NativeSupport.newString(stack);
                                                        v528 = v189.intern();
                                                        v191 = NewGlobalRef(v528);
                                                        v528 = sub_46EF4360ED20(env, 49555, v191);
                                                    }
                                                    h0.kb[35] = v528;
                                                    if (((int)(NativeSupport.raw(49556, v527))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v193 = NativeSupport.newString(&0x10004600430065);
                                                        v527 = v193.intern();
                                                        v195 = NewGlobalRef(v527);
                                                        v527 = sub_46EF4360ED20(env, 49556, v195);
                                                    }
                                                    h0.kb[36] = v527;
                                                    if (((int)(NativeSupport.raw(49557, v526))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v197 = NativeSupport.newString(&4128788);
                                                        v526 = v197.intern();
                                                        v199 = NewGlobalRef(v526);
                                                        v526 = sub_46EF4360ED20(env, 49557, v199);
                                                    }
                                                    h0.kb[37] = v526;
                                                    if (((int)(NativeSupport.raw(49558, v525))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v201 = NativeSupport.newString(&0x1A0023003D0045);
                                                        v525 = v201.intern();
                                                        v203 = NewGlobalRef(v525);
                                                        v525 = sub_46EF4360ED20(env, 49558, v203);
                                                    }
                                                    h0.kb[38] = v525;
                                                    if (((int)(NativeSupport.raw(49559, v524))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v205 = NativeSupport.newString(&0x8003F00020070);
                                                        v524 = v205.intern();
                                                        v207 = NewGlobalRef(v524);
                                                        v524 = sub_46EF4360ED20(env, 49559, v207);
                                                    }
                                                    h0.kb[39] = v524;
                                                    if (((int)(NativeSupport.raw(49561, v523))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v209 = NativeSupport.newString(&0x7B003F00470012);
                                                        v523 = v209.intern();
                                                        v211 = NewGlobalRef(v523);
                                                        v523 = sub_46EF4360ED20(env, 49561, v211);
                                                    }
                                                    h0.kb[40] = v523;
                                                    if (((int)(NativeSupport.raw(49562, v522))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v213 = NativeSupport.newString(stack);
                                                        v522 = v213.intern();
                                                        v215 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(env, 49562, v215);
                                                    }
                                                    h0.kb[41] = v522;
                                                    if (((int)(NativeSupport.raw(49563, v521))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v217 = NativeSupport.newString(stack);
                                                        v521 = v217.intern();
                                                        v219 = NewGlobalRef(v521);
                                                        v521 = sub_46EF4360ED20(env, 49563, v219);
                                                    }
                                                    h0.kb[42] = v521;
                                                    if (((int)(NativeSupport.raw(49564, v520))) != 0) {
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
                                                        v221 = NativeSupport.newString(stack);
                                                        v520 = v221.intern();
                                                        v223 = NewGlobalRef(v520);
                                                        v520 = sub_46EF4360ED20(env, 49564, v223);
                                                    }
                                                    h0.kb[43] = v520;
                                                    if (((int)(NativeSupport.raw(49565, v519))) != 0) {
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
                                                        v225 = NativeSupport.newString(stack);
                                                        v519 = v225.intern();
                                                        v227 = NewGlobalRef(v519);
                                                        v519 = sub_46EF4360ED20(env, 49565, v227);
                                                    }
                                                    h0.kb[44] = v519;
                                                    if (((int)(NativeSupport.raw(49566, v518))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v229 = NativeSupport.newString(stack);
                                                        v518 = v229.intern();
                                                        v231 = NewGlobalRef(v518);
                                                        v518 = sub_46EF4360ED20(env, 49566, v231);
                                                    }
                                                    h0.kb[45] = v518;
                                                    if (((int)(NativeSupport.raw(49569, v517))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v233 = NativeSupport.newString(stack);
                                                        v517 = v233.intern();
                                                        v235 = NewGlobalRef(v517);
                                                        v517 = sub_46EF4360ED20(env, 49569, v235);
                                                    }
                                                    h0.kb[46] = v517;
                                                    if (((int)(NativeSupport.raw(49574, v516))) != 0) {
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
                                                        v237 = NativeSupport.newString(&0x4005900220019);
                                                        v516 = v237.intern();
                                                        v239 = NewGlobalRef(v516);
                                                        v516 = sub_46EF4360ED20(env, 49574, v239);
                                                    }
                                                    h0.kb[47] = v516;
                                                    if (((int)(NativeSupport.raw(49575, v515))) != 0) {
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
                                                        v241 = NativeSupport.newString(stack);
                                                        v515 = v241.intern();
                                                        v243 = NewGlobalRef(v515);
                                                        v515 = sub_46EF4360ED20(env, 49575, v243);
                                                    }
                                                    h0.kb[48] = v515;
                                                    if (((int)(NativeSupport.raw(49576, v514))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v245 = NativeSupport.newString(stack);
                                                        v514 = v245.intern();
                                                        v247 = NewGlobalRef(v514);
                                                        v514 = sub_46EF4360ED20(env, 49576, v247);
                                                    }
                                                    h0.kb[49] = v514;
                                                    if (((int)(NativeSupport.raw(49577, v513))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v249 = NativeSupport.newString(stack);
                                                        v513 = v249.intern();
                                                        v251 = NewGlobalRef(v513);
                                                        v513 = sub_46EF4360ED20(env, 49577, v251);
                                                    }
                                                    h0.kb[50] = v513;
                                                    if (((int)(NativeSupport.raw(49578, v512))) != 0) {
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
                                                        v253 = NativeSupport.newString(stack);
                                                        v512 = v253.intern();
                                                        v255 = NewGlobalRef(v512);
                                                        v512 = sub_46EF4360ED20(env, 49578, v255);
                                                    }
                                                    h0.kb[51] = v512;
                                                    if (((int)(NativeSupport.raw(49579, v511))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v257 = NativeSupport.newString(stack);
                                                        v511 = v257.intern();
                                                        v259 = NewGlobalRef(v511);
                                                        v511 = sub_46EF4360ED20(env, 49579, v259);
                                                    }
                                                    h0.kb[52] = v511;
                                                    if (((int)(NativeSupport.raw(49580, v510))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v261 = NativeSupport.newString(stack);
                                                        v510 = v261.intern();
                                                        v263 = NewGlobalRef(v510);
                                                        v510 = sub_46EF4360ED20(env, 49580, v263);
                                                    }
                                                    h0.kb[53] = v510;
                                                    if (((int)(NativeSupport.raw(49581, v509))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v265 = NativeSupport.newString(stack);
                                                        v509 = v265.intern();
                                                        v267 = NewGlobalRef(v509);
                                                        v509 = sub_46EF4360ED20(env, 49581, v267);
                                                    }
                                                    h0.kb[54] = v509;
                                                    if (((int)(NativeSupport.raw(49582, v508))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v269 = NativeSupport.newString(stack);
                                                        v508 = v269.intern();
                                                        v271 = NewGlobalRef(v508);
                                                        v508 = sub_46EF4360ED20(env, 49582, v271);
                                                    }
                                                    h0.kb[55] = v508;
                                                    if (((int)(NativeSupport.raw(49583, v507))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v273 = NativeSupport.newString(stack);
                                                        v507 = v273.intern();
                                                        v275 = NewGlobalRef(v507);
                                                        v507 = sub_46EF4360ED20(env, 49583, v275);
                                                    }
                                                    h0.kb[56] = v507;
                                                    if (((int)(NativeSupport.raw(49584, v506))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v277 = NativeSupport.newString(stack);
                                                        v506 = v277.intern();
                                                        v279 = NewGlobalRef(v506);
                                                        v506 = sub_46EF4360ED20(env, 49584, v279);
                                                    }
                                                    h0.kb[57] = v506;
                                                    if (((int)(NativeSupport.raw(49585, v505))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v281 = NativeSupport.newString(stack);
                                                        v505 = v281.intern();
                                                        v283 = NewGlobalRef(v505);
                                                        v505 = sub_46EF4360ED20(env, 49585, v283);
                                                    }
                                                    h0.kb[58] = v505;
                                                    if (((int)(NativeSupport.raw(49587, v504))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v285 = NativeSupport.newString(stack);
                                                        v504 = v285.intern();
                                                        v287 = NewGlobalRef(v504);
                                                        v504 = sub_46EF4360ED20(env, 49587, v287);
                                                    }
                                                    h0.kb[59] = v504;
                                                    if (((int)(NativeSupport.raw(49589, v503))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v289 = NativeSupport.newString(stack);
                                                        v503 = v289.intern();
                                                        v291 = NewGlobalRef(v503);
                                                        v503 = sub_46EF4360ED20(env, 49589, v291);
                                                    }
                                                    h0.kb[60] = v503;
                                                    if (((int)(NativeSupport.raw(49590, v502))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v293 = NativeSupport.newString(stack);
                                                        v502 = v293.intern();
                                                        v295 = NewGlobalRef(v502);
                                                        v502 = sub_46EF4360ED20(env, 49590, v295);
                                                    }
                                                    h0.kb[61] = v502;
                                                    if (((int)(NativeSupport.raw(49592, v501))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v297 = NativeSupport.newString(stack);
                                                        v501 = v297.intern();
                                                        v299 = NewGlobalRef(v501);
                                                        v501 = sub_46EF4360ED20(env, 49592, v299);
                                                    }
                                                    h0.kb[62] = v501;
                                                    if (((int)(NativeSupport.raw(49593, v500))) != 0) {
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
                                                        v301 = NativeSupport.newString(&0x12001900480009);
                                                        v500 = v301.intern();
                                                        v303 = NewGlobalRef(v500);
                                                        v500 = sub_46EF4360ED20(env, 49593, v303);
                                                    }
                                                    h0.kb[63] = v500;
                                                    if (((int)(NativeSupport.raw(49595, v499))) != 0) {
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
                                                        v305 = NativeSupport.newString(&0x280070000D0010);
                                                        v499 = v305.intern();
                                                        v307 = NewGlobalRef(v499);
                                                        v499 = sub_46EF4360ED20(env, 49595, v307);
                                                    }
                                                    h0.kb[64] = v499;
                                                    if (((int)(NativeSupport.raw(49596, v498))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v309 = NativeSupport.newString(stack);
                                                        v498 = v309.intern();
                                                        v311 = NewGlobalRef(v498);
                                                        v498 = sub_46EF4360ED20(env, 49596, v311);
                                                    }
                                                    h0.kb[65] = v498;
                                                    if (((int)(NativeSupport.raw(49598, v497))) != 0) {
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
                                                        v313 = NativeSupport.newString(&0x1D003F004D0068);
                                                        v497 = v313.intern();
                                                        v315 = NewGlobalRef(v497);
                                                        v497 = sub_46EF4360ED20(env, 49598, v315);
                                                    }
                                                    h0.kb[66] = v497;
                                                    if (((int)(NativeSupport.raw(49600, v496))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v317 = NativeSupport.newString(stack);
                                                        v496 = v317.intern();
                                                        v319 = NewGlobalRef(v496);
                                                        v496 = sub_46EF4360ED20(env, 49600, v319);
                                                    }
                                                    h0.kb[67] = v496;
                                                    if (((int)(NativeSupport.raw(49602, v495))) != 0) {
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
                                                        v321 = NativeSupport.newString(&0x470022007C0014);
                                                        v495 = v321.intern();
                                                        v323 = NewGlobalRef(v495);
                                                        v495 = sub_46EF4360ED20(env, 49602, v323);
                                                    }
                                                    h0.kb[68] = v495;
                                                    if (((int)(NativeSupport.raw(49604, v494))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v325 = NativeSupport.newString(stack);
                                                        v494 = v325.intern();
                                                        v327 = NewGlobalRef(v494);
                                                        v494 = sub_46EF4360ED20(env, 49604, v327);
                                                    }
                                                    h0.kb[69] = v494;
                                                    if (((int)(NativeSupport.raw(49605, v493))) != 0) {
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
                                                        v329 = NativeSupport.newString(&0xA003B00220011);
                                                        v493 = v329.intern();
                                                        v331 = NewGlobalRef(v493);
                                                        v493 = sub_46EF4360ED20(env, 49605, v331);
                                                    }
                                                    h0.kb[70] = v493;
                                                    if (((int)(NativeSupport.raw(49606, v492))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v333 = NativeSupport.newString(stack);
                                                        v492 = v333.intern();
                                                        v335 = NewGlobalRef(v492);
                                                        v492 = sub_46EF4360ED20(env, 49606, v335);
                                                    }
                                                    h0.kb[71] = v492;
                                                    if (((int)(NativeSupport.raw(49607, v491))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v337 = NativeSupport.newString(stack);
                                                        v491 = v337.intern();
                                                        v339 = NewGlobalRef(v491);
                                                        v491 = sub_46EF4360ED20(env, 49607, v339);
                                                    }
                                                    h0.kb[72] = v491;
                                                    if (((int)(NativeSupport.raw(49608, v490))) != 0) {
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
                                                        v341 = NativeSupport.newString(&0x60007300730017);
                                                        v490 = v341.intern();
                                                        v343 = NewGlobalRef(v490);
                                                        v490 = sub_46EF4360ED20(env, 49608, v343);
                                                    }
                                                    h0.kb[73] = v490;
                                                    if (((int)(NativeSupport.raw(49609, v489))) != 0) {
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
                                                        v345 = NativeSupport.newString(stack);
                                                        v489 = v345.intern();
                                                        v347 = NewGlobalRef(v489);
                                                        v489 = sub_46EF4360ED20(env, 49609, v347);
                                                    }
                                                    h0.kb[74] = v489;
                                                    if (((int)(NativeSupport.raw(49610, v488))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v349 = NativeSupport.newString(stack);
                                                        v488 = v349.intern();
                                                        v351 = NewGlobalRef(v488);
                                                        v488 = sub_46EF4360ED20(env, 49610, v351);
                                                    }
                                                    h0.kb[75] = v488;
                                                    if (((int)(NativeSupport.raw(49611, v487))) != 0) {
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
                                                        v353 = NativeSupport.newString(stack);
                                                        v487 = v353.intern();
                                                        v355 = NewGlobalRef(v487);
                                                        v487 = sub_46EF4360ED20(env, 49611, v355);
                                                    }
                                                    h0.kb[76] = v487;
                                                    if (((int)(NativeSupport.raw(49613, v486))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v357 = NativeSupport.newString(stack);
                                                        v486 = v357.intern();
                                                        v359 = NewGlobalRef(v486);
                                                        v486 = sub_46EF4360ED20(env, 49613, v359);
                                                    }
                                                    h0.kb[77] = v486;
                                                    if (((int)(NativeSupport.raw(49616, v485))) != 0) {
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
                                                        v361 = NativeSupport.newString(stack);
                                                        v485 = v361.intern();
                                                        v363 = NewGlobalRef(v485);
                                                        v485 = sub_46EF4360ED20(env, 49616, v363);
                                                    }
                                                    h0.kb[78] = v485;
                                                    if (((int)(NativeSupport.raw(49619, v484))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v365 = NativeSupport.newString(stack);
                                                        v484 = v365.intern();
                                                        v367 = NewGlobalRef(v484);
                                                        v484 = sub_46EF4360ED20(env, 49619, v367);
                                                    }
                                                    h0.kb[79] = v484;
                                                    if (((int)(NativeSupport.raw(49620, v483))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v369 = NativeSupport.newString(stack);
                                                        v483 = v369.intern();
                                                        v371 = NewGlobalRef(v483);
                                                        v483 = sub_46EF4360ED20(env, 49620, v371);
                                                    }
                                                    h0.kb[80] = v483;
                                                    if (((int)(NativeSupport.raw(49621, v482))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v373 = NativeSupport.newString(stack);
                                                        v482 = v373.intern();
                                                        v375 = NewGlobalRef(v482);
                                                        v482 = sub_46EF4360ED20(env, 49621, v375);
                                                    }
                                                    h0.kb[81] = v482;
                                                    if (((int)(NativeSupport.raw(49623, v481))) != 0) {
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
                                                        v377 = NativeSupport.newString(stack);
                                                        v481 = v377.intern();
                                                        v379 = NewGlobalRef(v481);
                                                        v481 = sub_46EF4360ED20(env, 49623, v379);
                                                    }
                                                    h0.kb[82] = v481;
                                                    if (((int)(NativeSupport.raw(49626, v480))) != 0) {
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
                                                        v381 = NativeSupport.newString(&0x3007800050057);
                                                        v480 = v381.intern();
                                                        v383 = NewGlobalRef(v480);
                                                        v480 = sub_46EF4360ED20(env, 49626, v383);
                                                    }
                                                    h0.kb[83] = v480;
                                                    if (((int)(NativeSupport.raw(49628, v479))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v385 = NativeSupport.newString(stack);
                                                        v479 = v385.intern();
                                                        v387 = NewGlobalRef(v479);
                                                        v479 = sub_46EF4360ED20(env, 49628, v387);
                                                    }
                                                    h0.kb[84] = v479;
                                                    if (((int)(NativeSupport.raw(49632, v478))) != 0) {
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
                                                        v389 = NativeSupport.newString(stack);
                                                        v478 = v389.intern();
                                                        v391 = NewGlobalRef(v478);
                                                        v478 = sub_46EF4360ED20(env, 49632, v391);
                                                    }
                                                    h0.kb[85] = v478;
                                                    if (((int)(NativeSupport.raw(49635, v477))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v393 = NativeSupport.newString(stack);
                                                        v477 = v393.intern();
                                                        v395 = NewGlobalRef(v477);
                                                        v477 = sub_46EF4360ED20(env, 49635, v395);
                                                    }
                                                    h0.kb[86] = v477;
                                                    if (((int)(NativeSupport.raw(49637, v476))) != 0) {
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
                                                        v397 = NativeSupport.newString(&0x74003000760004);
                                                        v476 = v397.intern();
                                                        v399 = NewGlobalRef(v476);
                                                        v476 = sub_46EF4360ED20(env, 49637, v399);
                                                    }
                                                    h0.kb[87] = v476;
                                                    if (((int)(NativeSupport.raw(49640, v475))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v401 = NativeSupport.newString(stack);
                                                        v475 = v401.intern();
                                                        v403 = NewGlobalRef(v475);
                                                        v475 = sub_46EF4360ED20(env, 49640, v403);
                                                    }
                                                    h0.kb[88] = v475;
                                                    if (((int)(NativeSupport.raw(49642, v474))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v405 = NativeSupport.newString(stack);
                                                        v474 = v405.intern();
                                                        v407 = NewGlobalRef(v474);
                                                        v474 = sub_46EF4360ED20(env, 49642, v407);
                                                    }
                                                    h0.kb[89] = v474;
                                                    if (((int)(NativeSupport.raw(49643, v473))) != 0) {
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
                                                        v409 = NativeSupport.newString(&0x680027006B006A);
                                                        v473 = v409.intern();
                                                        v411 = NewGlobalRef(v473);
                                                        v473 = sub_46EF4360ED20(env, 49643, v411);
                                                    }
                                                    h0.kb[90] = v473;
                                                    if (((int)(NativeSupport.raw(49644, v472))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v413 = NativeSupport.newString(stack);
                                                        v472 = v413.intern();
                                                        v415 = NewGlobalRef(v472);
                                                        v472 = sub_46EF4360ED20(env, 49644, v415);
                                                    }
                                                    h0.kb[91] = v472;
                                                    if (((int)(NativeSupport.raw(49647, v471))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v417 = NativeSupport.newString(stack);
                                                        v471 = v417.intern();
                                                        v419 = NewGlobalRef(v471);
                                                        v471 = sub_46EF4360ED20(env, 49647, v419);
                                                    }
                                                    h0.kb[92] = v471;
                                                    if (((int)(NativeSupport.raw(49649, v470))) != 0) {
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
                                                        v421 = NativeSupport.newString(&0x5900390028005E);
                                                        v470 = v421.intern();
                                                        v423 = NewGlobalRef(v470);
                                                        v470 = sub_46EF4360ED20(env, 49649, v423);
                                                    }
                                                    h0.kb[93] = v470;
                                                    if (((int)(NativeSupport.raw(49651, v469))) != 0) {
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
                                                        v425 = NativeSupport.newString(stack);
                                                        v469 = v425.intern();
                                                        v427 = NewGlobalRef(v469);
                                                        v469 = sub_46EF4360ED20(env, 49651, v427);
                                                    }
                                                    h0.kb[94] = v469;
                                                    if (((int)(NativeSupport.raw(49653, v468))) != 0) {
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
                                                        v429 = NativeSupport.newString(stack);
                                                        v468 = v429.intern();
                                                        v431 = NewGlobalRef(v468);
                                                        v468 = sub_46EF4360ED20(env, 49653, v431);
                                                    }
                                                    h0.kb[95] = v468;
                                                    if (((int)(NativeSupport.raw(49654, v467))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v433 = NativeSupport.newString(stack);
                                                        v467 = v433.intern();
                                                        v435 = NewGlobalRef(v467);
                                                        v467 = sub_46EF4360ED20(env, 49654, v435);
                                                    }
                                                    h0.kb[96] = v467;
                                                    if (((int)(NativeSupport.raw(49656, v466))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v437 = NativeSupport.newString(stack);
                                                        v466 = v437.intern();
                                                        v439 = NewGlobalRef(v466);
                                                        v466 = sub_46EF4360ED20(env, 49656, v439);
                                                    }
                                                    h0.kb[97] = v466;
                                                    if (((int)(NativeSupport.raw(49657, v465))) != 0) {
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
                                                        v441 = NativeSupport.newString(stack);
                                                        v465 = v441.intern();
                                                        v443 = NewGlobalRef(v465);
                                                        v465 = sub_46EF4360ED20(env, 49657, v443);
                                                    }
                                                    h0.kb[98] = v465;
                                                    if (((int)(NativeSupport.raw(49659, v464))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v445 = NativeSupport.newString(stack);
                                                        v464 = v445.intern();
                                                        v447 = NewGlobalRef(v464);
                                                        v464 = sub_46EF4360ED20(env, 49659, v447);
                                                    }
                                                    h0.kb[99] = v464;
                                                    if (((int)(NativeSupport.raw(49660, v463))) != 0) {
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
                                                        v449 = NativeSupport.newString(stack);
                                                        v463 = v449.intern();
                                                        v451 = NewGlobalRef(v463);
                                                        v463 = sub_46EF4360ED20(env, 49660, v451);
                                                    }
                                                    h0.kb[100] = v463;
                                                    if (((int)(NativeSupport.raw(49708, v462))) != 0) {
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
                                                        v453 = NativeSupport.newString(stack);
                                                        v462 = v453.intern();
                                                        v455 = NewGlobalRef(v462);
                                                        v462 = sub_46EF4360ED20(env, 49708, v455);
                                                    }
                                                    h0.kb[101] = v462;
                                                    if (((int)(NativeSupport.raw(49710, v461))) != 0) {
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
                                                        v457 = NativeSupport.newString(stack);
                                                        v461 = v457.intern();
                                                        v459 = NewGlobalRef(v461);
                                                        v461 = sub_46EF4360ED20(env, 49710, v459);
                                                    }
                                                    h0.kb[102] = v461;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_230:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v558 = v63.intern();
                                    v65 = NewGlobalRef(v558);
                                    v558 = sub_46EF4360ED20(env, 49520, v65);
                                    if (h0.lb != 0) {
                                        // goto LABEL_43;
                                    }
                                }
                                // goto LABEL_230;
                            }
                        }
                        // goto LABEL_230;
                    }
                }
                // goto LABEL_230;
            }
        }
        // goto LABEL_230;
    }

    // native EA: 0x46ef39582d70  ((JJ)Ljava/lang/Class;)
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

        v53 = h0.a(arg0);
        v54 = v53;
        if (h0.kb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= h0.kb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((h0.kb[0] == 0) || (v15 = h0.kb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((h0.kb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (h0.class == 0) {
            // goto LABEL_41;
        }
        if (h0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (h0.lb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, h0.class, h0.lb);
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
        if (h0.class == 0) {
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
        if (h0.class == 0) {
            // goto LABEL_41;
        }
        if (h0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, h0.class, h0.kb);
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

    // native EA: 0x46ef39583550  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef395839d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.a == 0) {
            // goto LABEL_4;
        }
        v30 = h0.a(arg0);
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
                if (h0.class == 0) {
                    // goto LABEL_4;
                }
                if (h0.b == 0) {
                    // goto LABEL_4;
                }
                v30 = h0.b(v30);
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

    // native EA: 0x46ef39583db0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.a == 0) {
            // goto LABEL_4;
        }
        v150 = h0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h0.kb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (h0.kb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= h0.kb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (h0.kb[0] != 0) {
            v16 = h0.kb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (h0.lb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (h0.lb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < h0.lb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (h0.lb[0] != 0) {
                        v150 = h0.lb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (h0.lb[0] != 0) {
                            v150 = h0.lb[0].substring(v151);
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
                            if (h0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h0.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = h0.b(v150);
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
                            if (h0.lb[0] != 0) {
                                v150 = h0.lb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (h0.lb[0] != 0) {
                                    v150 = h0.lb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (h0.lb[0] != 0) {
                                        v150 = h0.lb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = h0.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (h0.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = h0.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (h0.kb == 0) {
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
                                                if (h0.kb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                h0.kb[(int)v151] = v124;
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
                                                        if (h0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (h0.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = h0.b(v150);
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
                                            if (h0.lb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h0.lb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(49530, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 49530, v94);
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
                                                if (((int)(NativeSupport.raw(49534, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 49534, v148);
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
                                            if (h0.lb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h0.lb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = h0.lb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (h0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (h0.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = h0.b(&0x4AD43B3AB6680);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = h0.lb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (h0.class == 0) {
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
        v108 = h0.kb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (h0.kb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = h0.kb[0].getKey();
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

    // native EA: 0x46ef39585d90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39586510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.a == 0) {
            // goto LABEL_4;
        }
        v37 = h0.a(arg0);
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
                if (h0.class == 0) {
                    // goto LABEL_4;
                }
                if (h0.b == 0) {
                    // goto LABEL_4;
                }
                v37 = h0.b(v37);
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

    // native EA: 0x46ef39586970  ((JJ)Ljava/lang/reflect/Method;)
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

        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.a == 0) {
            // goto LABEL_4;
        }
        v315 = h0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h0.kb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (h0.kb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= h0.kb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((h0.kb[0] == 0) || (v16 = h0.kb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = h0.kb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (h0.kb[0] != 0) {
                v315 = h0.kb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.lb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.lb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.lb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].substring(v316);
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
        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.b == 0) {
            // goto LABEL_4;
        }
        v315 = h0.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.lb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.lb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.lb[0].substring(v316);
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
                if (h0.class == 0) {
                    // goto LABEL_4;
                }
                if (h0.b == 0) {
                    // goto LABEL_4;
                }
                v315 = h0.b(v315);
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
        if (h0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (h0.a == 0) {
                // goto LABEL_4;
            }
            v315 = h0.a(&AbstractMap.SimpleImmutableEntry.lb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.lb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(49545, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 49545, v105);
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
            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.lb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = h0.b(&0x4AD43B3AB6680);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.lb[0].getInterfaces();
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
                            if (h0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h0.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = h0.b(v315);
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
                        if (h0.kb == 0) {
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
                        if (h0.kb == 0) {
                            // goto LABEL_289;
                        }
                        h0.kb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(49550, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 49550, v172);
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
                        if (((int)(NativeSupport.raw(49554, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 49554, v197);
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
                        if (h0.kb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h0.kb[0].getName();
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
                        if (h0.kb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h0.kb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.lb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.lb[0][0];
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
                                if (((int)(NativeSupport.raw(49560, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 49560, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.lb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.lb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.lb[0].toString();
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
                        if (h0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (h0.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = h0.b(&0x4AD43B3AB6680);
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
            if (h0.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.kb == 0) {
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
        if (Class.kb == 0) {
            // goto LABEL_289;
        }
        Class.kb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39589e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 200) {
            if ((((int)v138) != 66) && (((int)v138) != 97)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 207) || (((int)v138) == 201)) {
            // label LABEL_11:
            if (h0.class == 0) {
                // goto LABEL_22;
            }
            if (h0.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (h0.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, h0.class, h0.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (h0.kb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, h0.class, h0.kb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (h0.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, h0.class, h0.a, arg4);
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
                        case 66:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 97:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 201:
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
        if (h0.class == 0) {
            // goto LABEL_22;
        }
        if (h0.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, h0.class, h0.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (h0.kb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, h0.class, h0.kb);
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
        if (h0.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, h0.class, h0.a, arg4);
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
                                if (v138 == 80) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 115) {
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
        if (((int)(NativeSupport.raw(49567, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 49567, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(49571, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 49571, v110);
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
        if (((int)(NativeSupport.raw(49573, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 49573, v113);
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

    // native EA: 0x46ef3958bca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = h0.a(arg0);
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

    // native EA: 0x46ef3958c320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h0.class == 0) {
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
        if (h0.class == 0) {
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
        if (((int)(NativeSupport.raw(49568, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 49568, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(49570, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 49570, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(49572, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 49572, v79);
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
            super.<init>(v86, h0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3958d4d0  (()V)
    // lift confidence: low
    private static void _0027eaad91e43ae19c16563b0f5045b5() {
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
            int v58;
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
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v190;
            long v191;
            long v193;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            int v229;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            int v245;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            int v274;
            long v278;
            long v285;
            long v287;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            int v316;
            int v320;
            long v329;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v361;
            int v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            int v434;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[8];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[113];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_351;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ky == 0) {
            // goto LABEL_4;
        }
        v336 = odd.Ky(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.ab == 0) {
            // goto LABEL_4;
        }
        h0.ab = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 103;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (h0.kb == 0) {
            // goto LABEL_4;
        }
        h0.kb = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 103;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (h0.lb == 0) {
            // goto LABEL_4;
        }
        h0.lb = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h0.a == 0) {
            // goto LABEL_4;
        }
        h0.a();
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
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h0.class == 0) {
            // goto LABEL_4;
        }
        if (h0.fb == 0) {
            // goto LABEL_4;
        }
        h0.fb = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h0.ab == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = h0.ab ^ 0x764D43856A31;
        if (((int)(NativeSupport.raw(49586, v372))) != 0) {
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
            v372 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v372);
            v31 = sub_46EF4360ED20(env, 49586, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(49588, v371))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v371);
            v36 = sub_46EF4360ED20(env, 49588, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(h0.ab);
            v339 = (int)(((int)(v42 >>> 32)) >>> 32);
            v348 = (byte)v42;
            v339 = (byte)v42;
            if ((v338.m256i_i32[6] >= v40.length) || (v338.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v339 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v58) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 >= 0xFF) {
                    v437 = *v338.m256i_i8;
                    *v338.m256i_i8 = v437;
                } else {
                    v56 = 0 + 1;
                }
                v338.m256i_i32[4] = ++v46;
                v338.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v338.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v65;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v336];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(49591, v370))) != 0) {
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
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v370);
                v74 = sub_46EF4360ED20(env, 49591, v77);
            }
            v336 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v336;
            while (1) {
                v344 = v56;
                v346 = 0;
                v83 = (-1) + 1;
                v337 = (-1) + 1;
                v84 = (int)(((int)(v337 >>> 32)) >>> 32);
                v338.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v338.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.substring(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = -1;
                if (((int)(NativeSupport.raw(49594, v369))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v369 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v369);
                    v87 = sub_46EF4360ED20(env, 49594, v90);
                }
                v338.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.getBytes(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338.m256i_i64[0] = v337;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.doFinal(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (h0.class == 0) {
                    // goto LABEL_4;
                }
                if (h0.a == 0) {
                    // goto LABEL_4;
                }
                v337 = h0.a(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v337 = v337.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) < 0xFF) {
                    v104 = v344 + 1;
        }
                v343 = 0;
                v338.m256i_i32[0] = v346;
                v338.m256i_i64[0] = v337;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v346] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v336 = 16 + v83;
                v337 = __PAIR64__((int)(v336 >>> 32), v361);
                if ((16 + v83) >= ((int)v361)) {
                    break;
                }
                v337 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.charAt(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v343) == 255) {
                } else {
                    v109 = v343 + 1;
                }
                v81 = v346 + 1;
            }
            if (h0.class == 0) {
                // goto LABEL_4;
            }
            if (h0.cb == 0) {
                // goto LABEL_4;
            }
            h0.cb = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (h0.class == 0) {
                // goto LABEL_4;
            }
            if (h0.db == 0) {
                // goto LABEL_4;
            }
            h0.db = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (h0.class == 0) {
                // goto LABEL_4;
            }
            if (h0.ib == 0) {
                // goto LABEL_4;
            }
            h0.ib = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(49597, v368))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v368);
                v128 = sub_46EF4360ED20(env, 49597, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v336 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
            v337 = 2;
            if (((int)(NativeSupport.raw(49599, v367))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v367);
                v136 = sub_46EF4360ED20(env, 49599, v139);
            }
            v338.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338.m256i_i32[2] = 8;
            v143 = new byte[8];
            v338.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v143;
            v338.m256i_i32[6] = 0;
            v339 = __PAIR64__((int)(v42 >>> 32), v348);
            if ((v338.m256i_i32[6] >= v143.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v343 = 1;
                v338.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v339 = (int)(((int)(v155 >>> 32)) >>> 32);
                v339 = (byte)v155;
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v156) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (v343 >= 0xFF) {
                    v434 = *v338.m256i_i8;
                    *v338.m256i_i8 = v434;
                } else {
                    ++v149;
                }
                v148 = v343 + 1;
                v338.m256i_i32[4] = v343 + 1;
                v338.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v338.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v166;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 54;
            v171 = new long[54];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(49601, v366))) != 0) {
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
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v366);
                v173 = sub_46EF4360ED20(env, 49601, v176);
            }
            v336 = sub_46EF4360F510(env, v173);
            v337 = 0;
            v338.m256i_i32[0] = 8;
            // label LABEL_212:
            v347 = v336;
            v343 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v336 = v173.substring(v337);
            if (((int)(NativeSupport.raw(49614, v365))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v365 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v365);
                v190 = sub_46EF4360ED20(env, 49614, v193);
            }
            if (v336 != 0) {
                v336 = v336.getBytes(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 0;
                v338.m256i_i64[0] = v336;
                v338.m256i_i32[2] = 0;
                if (v336 != 0) {
                    if ((v338.m256i_i32[2] < v336.length) && (v338.m256i_i32[2] >= 0)) {
                        v197 = GetPrimitiveArrayCritical(v336, 0);
                        v338.m256i_i32[0] = *(v197 + v338.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                        v338.m256i_i64[1] = v336;
                        v338.m256i_i32[4] = 1;
                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                            v199 = GetPrimitiveArrayCritical(v336, 0);
                            v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v336, v199, 2);
                            v338.m256i_i64[2] = 2;
                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                            v338.m256i_i64[1] = v336;
                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                v201 = GetPrimitiveArrayCritical(v336, 0);
                                v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v336, v201, 2);
                                v338.m256i_i64[2] = 3;
                                v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                v338.m256i_i64[1] = v336;
                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                    v203 = GetPrimitiveArrayCritical(v336, 0);
                                    v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v336, v203, 2);
                                    v338.m256i_i64[2] = 4;
                                    v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                    v338.m256i_i64[1] = v336;
                                    if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                        v338.m256i_i64[2] = 5;
                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                        v338.m256i_i64[1] = v336;
                                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                            v207 = GetPrimitiveArrayCritical(v336, 0);
                                            v338.m256i_i32[2] = *(v207 + v338.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v336, v207, 2);
                                            v338.m256i_i64[2] = 6;
                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                            v338.m256i_i64[1] = v336;
                                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                v209 = GetPrimitiveArrayCritical(v336, 0);
                                                v338.m256i_i32[2] = *(v209 + v338.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v336, v209, 2);
                                                v338.m256i_i64[2] = 7;
                                                v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                v338.m256i_i64[1] = v336;
                                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                    v211 = GetPrimitiveArrayCritical(v336, 0);
                                                    v338.m256i_i32[2] = *(v211 + v338.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v336, v211, 2);
                                                    v338.m256i_i64[0] = v338.m256i_u8[8];
                                                    v338.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                    v338.m256i_i64[0] = v338.m256i_i64[2];
                                                    v338.m256i_i32[2] = 8;
                                                    v213 = new byte[8];
                                                    v338.m256i_i64[1] = v213;
                                                    if (v213 != 0) {
                                                        v362 = 0 + 1;
                                                        while (1) {
                                                            v348 = v343;
                                                            v347 = v347;
                                                            v338.m256i_i64[2] = v213;
                                                            v338.m256i_i32[6] = 0;
                                                            v339 = (int)(SHIBYTE(v338.m256i_i64[1]));
                                                            if (v338.m256i_i32[6] >= v213.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v213, v338.m256i_u32[6], 1, v339, String.class);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v339 = (int)(SBYTE6(v338.m256i_i64[1]));
                                                            v229 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v229) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 2;
                                                            v339 = (int)(SBYTE5(v338.m256i_i64[1]));
                                                            v231 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 3;
                                                            v233 = (int)(v338.m256i_i64[1] >>> 32);
                                                            v233 = SBYTE4(v338.m256i_i64[1]);
                                                            v234 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v233);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 4;
                                                            v236 = v338.m256i_i64[1] >> 24;
                                                            v236 = SBYTE3(v338.m256i_i64[1]);
                                                            v237 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v236);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 5;
                                                            v239 = v338.m256i_i64[1] >> 16;
                                                            v239 = SBYTE2(v338.m256i_i64[1]);
                                                            v240 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v239);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 6;
                                                            v242 = v338.m256i_i64[1] >> 8;
                                                            v242 = SBYTE1(v338.m256i_i64[1]);
                                                            v243 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v242);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 7;
                                                            v339 = (int)(((int)(v338.m256i_i64[1] >>> 32)) >>> 32);
                                                            v339 = (byte)v338.m256i_i64[1];
                                                            v245 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338.m256i_i32[4] = 0;
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v249 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[4] >= v249) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[2] = *(v250 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v250, 2);
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v251 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v251) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v252 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v252, 2);
                                                            v338.m256i_i64[3] = 2;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v253 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v254 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v254, 2);
                                                            v338.m256i_i64[3] = 3;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v255 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v256 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v256, 2);
                                                            v338.m256i_i64[3] = 4;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v257 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v258 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v258, 2);
                                                            v338.m256i_i64[3] = 5;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v259 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v260 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v260, 2);
                                                            v338.m256i_i64[3] = 6;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v261 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v262 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v262, 2);
                                                            v338.m256i_i64[3] = 7;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v263 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v263) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v264 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v264, 2);
                                                            v338.m256i_i64[3] = 255;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16];
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            if (v338.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v337) >= v171.length) || (((int)v337) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v337, 1, v338.m256i_i64[0], Cipher.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) < ((int)v347)) {
                                                                    if (v265 == 255) {
                                                                    } else {
                                                                        v316 = v265 + 1;
                                                                    }
                                                                    v337 = v348;
                                                                    v320 = v348 + 8;
                                                                    v338.m256i_i32[0] = v348 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(49617, v364))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v285 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v364 = v285.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = NewGlobalRef(v364);
                                                                    v278 = sub_46EF4360ED20(env, 49617, v287);
                                                                }
                                                                v336 = sub_46EF4360F510(env, v278);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v336 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v278) >= v336.length) || (((int)v278) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v278, 1, v338.m256i_i64[0], String.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) >= ((int)v347)) {
                                                                    h0.gb = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        h0.hb = v329;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v265 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v274;
                                                            }
                                                            // label LABEL_303:
                                                            v344 = 0;
                                                            v348 = v347;
                                                            v337 = v348;
                                                            v346 = v348 + 8;
                                                            v338.m256i_i32[0] = v348 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v173.substring(v337);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(49618, v363))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v290 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v363 = v290.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = NewGlobalRef(v363);
                                                                v289 = sub_46EF4360ED20(env, 49618, v292);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v336.getBytes(v289);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v337 = v362;
                                                            v338.m256i_i64[0] = v336;
                                                            v338.m256i_i32[2] = 0;
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v338.m256i_i32[2] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v295 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[0] = *(v295 + v338.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v336, v295, 2);
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i32[4] = 1;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v297 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v297 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v297, 2);
                                                            v338.m256i_i64[2] = 2;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v299 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v299, 2);
                                                            v338.m256i_i64[2] = 3;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v301 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v301, 2);
                                                            v338.m256i_i64[2] = 4;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v303 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v303, 2);
                                                            v338.m256i_i64[2] = 5;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v305 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v305, 2);
                                                            v338.m256i_i64[2] = 6;
                                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v307 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v307, 2);
                                                            v338.m256i_i64[2] = 7;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                            v338.m256i_i64[1] = v336;
                                                            if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v309 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v309, 2);
                                                            *v338.m256i_i8 = v338.m256i_u8[8] | ((int)v338.m256i_u64[0]);
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            v338.m256i_i32[2] = 8;
                                                            v338.m256i_i64[1] = new byte[8];
                                                            ++v362;
                                                            if (v338.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
