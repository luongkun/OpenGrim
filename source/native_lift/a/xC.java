package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xC
public abstract class xC extends xr implements pV {

    protected int P; // I
    protected int K; // I
    protected vS H; // La/vS;
    protected List e; // Ljava/util/List;
    protected Set C; // Ljava/util/Set;
    protected boolean W; // Z
    protected boolean t; // Z
    protected boolean T; // Z
    protected boolean i; // Z
    protected String Y; // Ljava/lang/String;
    protected zO Q; // La/zO;
    protected iD B; // La/iD;
    private static int[] x; // [I
    private static long bb; // J
    private static long jb; // J
    private static Object[] ub; // [Ljava/lang/Object;
    private static String[] vb; // [Ljava/lang/String;

    public xC(eu arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42732ab0  (()Z)
    // lift confidence: medium
    public boolean G() {
        return true;
    }

    public vS w() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean g(byte arg0, long arg1, vS arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean r() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef42732ac0  (()La/vS;)
    // lift confidence: low
    public vS E() {
            long v4;
            long v7;
            long v16;
            long v17;
            long v20;
            long v24;
            long v29;

        if (xC.class == 0) {
            // goto LABEL_24;
        }
        if (self.K == 0) {
            // goto LABEL_24;
        }
        if (self == 0) {
            v16 = env;
            if (NullPointerException.class == 0) {
                v17 = NativeSupport.raw(a1);
                // label LABEL_25:
                v20 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v17, Pl.class)) != 0) {
                        v29 = xC.b(v17);
                        if (v29 == 0) {
                            // goto LABEL_37;
                        }
                        v24 = env;
                        // label LABEL_34:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v24 = env;
                // goto LABEL_34;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_24:
            v17 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
        }
        v29 = (int)(v29.K());
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (((int)v29) == 0) {
            return null;
        }
        v7 = new vS();
        if (v7 == 0) {
            return null;
        }
        if (v7 != 0) {
            super.<init>();
            if (self == 0) {
            }
            if (self.e != 0) {
                v29 = self.e.add(v7);
                v4.b();
                return null;
            }
        }
        // label LABEL_37:
    }

    // native EA: 0x46ef42733070  ((La/vS;)Z)
    // lift confidence: medium
    public boolean W(vS arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            byte v24;
            long v26;
            long v29;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v51;
            long v52;
            long v57;
            long v66;
            long v67;
            long v189;
            long v195;
            long v196;
            long v197;

        v10 = xC.bb ^ 0x4298D12C68DA;
        if (((int)(NativeSupport.raw(6389, v196))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v35 = env;
            NativeSupport.raw(a1, v29, 2, MethodType.class);
            v37 = MethodType.methodType();
            v189 = &aBxes[2];
            v195 = v26.findStatic();
            return false;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v52 = &aBxes[2];
            v51[1] = v52;
            v51[2] = v49;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 6389, v57);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        return false;
        if (v22 != 0) {
            if (self != 0) {
                v24 = self.K();
                if (v24 == 0) {
                    return false;
                }
                // goto LABEL_50;
            } else {
                v66 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v67 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        if (self == 0) {
        }
        // label LABEL_50:
        if (self.e != 0) {
            v197 = self.e.add(arg0);
            v4.b();
            return false;
        }
        // label LABEL_156:
    }

    // native EA: 0x46ef42735060  (()Z)
    // lift confidence: low
    public boolean K() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v26;
            long v27;
            long v30;
            long v32;
            byte v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v64;
            long v69;
            long v71;
            long v74;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v102;
            long v104;
            long v109;
            long v110;
            long v115;
            long v117;
            long v121;
            long v122;
            long v125;
            long v131;
            long v132;
            long v136;
            long v137;
            long v141;
            long v143;
            long v150;
            long v155;
            long v158;
            long v166;
            long v168;
            long v169;
            long v174;
            long v177;
            long v179;
            long v180;
            long v185;
            long v188;
            long v189;
            long v191;
            long v194;
            long v195;

        if (((int)(NativeSupport.raw(6393, v194))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v188 = &aBxes[2];
            v195 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v64 = &aBxes[2];
            v63[1] = v64;
            v63[2] = v61;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 6393, v69);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_64;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_16:
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.e);
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        if (List.class == 0) {
            // goto LABEL_61;
        }
        if (self.size == 0) {
            // goto LABEL_61;
        }
        if (v21 != 0) {
            v21.size();
            if (v18 == 0) {
                return false;
            }
            v26 = env;
            if (xC.jb == 0) {
                v27 = NativeSupport.raw(a1);
                // label LABEL_29:
                v30 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_119;
                }
                if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
                    v32 = env;
                    // label LABEL_32:
                    v36 = NativeSupport.raw(a1, v27, Pl.class);
                    // goto LABEL_105;
                }
                // goto LABEL_67;
            }
            NativeSupport.raw(a1, xC.class, xC.jb);
            return false;
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_29;
            // goto LABEL_61;
        }
        v20 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_61;
        // label LABEL_64:
        v71 = NativeSupport.raw(a1);
        // goto LABEL_65;
        // label LABEL_61:
        v71 = NativeSupport.exceptionOccurred();
        // label LABEL_65:
        v74 = env;
        if (Pl.class == 0) {
            // goto LABEL_118;
        }
        if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
            // goto LABEL_119;
        }
        // label LABEL_67:
        if (((int)(NativeSupport.raw(6394, v194))) != 0) {
            // goto LABEL_68;
        }
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        if (lookup == 0) {
            // goto LABEL_82;
        }
        v93 = Object.lookup();
        // goto LABEL_82;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_102;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
        v76 = env;
        if (String.class == 0) {
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, v95, 1, String.class);
        v76 = env;
        if (MethodType.class == 0) {
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, v95, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_82;
        }
        v102 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v104 = env;
        if (self.findStatic == 0) {
            v91 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v189 = NativeSupport.raw(a1, &aBxes[2]);
        v93.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_82:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        if (Pl.class == 0) {
            v136 = NativeSupport.exceptionOccurred();
            // label LABEL_117:
            v137 = env;
            // label LABEL_120:
            NativeSupport.raw(a1, v136);
            return false;
        }
        v109 = env;
        v110 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v102);
        v109 = env;
        NativeSupport.raw(a1, v110, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        v115 = env;
        if (Long.TYPE == 0) {
            v122 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v110[1] = v117;
        v110[2] = Long.TYPE;
        // label LABEL_101:
        // label LABEL_172:
        v32 = env;
        // goto LABEL_32;
        v109 = env;
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
        v179[0] = v93;
        v180 = &aBxes[2];
        v179[1] = v180;
        v179[2] = v121;
        v194 = InternalUtil.invokeMethodHandle();
        v194 = InternalUtil.spreadOf();
        v185 = NewGlobalRef(v194);
        v194 = sub_46EF4360ED20(a1, 6394, v185);
        // label LABEL_68:
        v76 = env;
        v77 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v77[0] = v122;
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_82;
        }
        v83 = Long.valueOf();
        v77[1] = v83;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v84 = Long.valueOf();
        v77[2] = v84;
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
        v88 = InternalUtil.invokeSpread();
        v90 = env;
        if (NativeSupport.hasException()) {
            v91 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_82;
        }
        if (v88 != 0) {
            Throw(v88);
            // goto LABEL_82;
        }
        v177 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_82;
        v91 = NativeSupport.raw(a1);
        // label LABEL_103:
        v74 = env;
        v36 = NativeSupport.raw(a1, v91, Pl.class);
        // label LABEL_105:
        if (v36 != 0) {
            if (((int)(NativeSupport.raw(6395, v194))) == 0) {
                v141 = Object.lookup();
                return false;
                v143 = new Class[3];
                v143[0] = MethodHandles.Lookup.class;
                v143[1] = String.class;
                v143[2] = MethodType.class;
                v150 = MethodType.methodType();
                return false;
                v191 = &aBxes[2];
                v141.findStatic();
                return false;
                v155 = new Class[3];
                v158 = env;
                NativeSupport.raw(a1, v155, 0, Object.class);
                v155[1] = Long.TYPE;
                v155[2] = Long.TYPE;
                v166 = MethodType.methodType();
                v168 = new Object[3];
                v168[0] = v141;
                v169 = &aBxes[2];
                v168[1] = v169;
                v168[2] = v166;
                v194 = InternalUtil.invokeMethodHandle();
                v194 = InternalUtil.spreadOf();
                v174 = NewGlobalRef(v194);
                v194 = sub_46EF4360ED20(a1, 6395, v174);
            }
            v125 = new Object[3];
            v125[0] = v91;
            v131 = Long.valueOf();
            v125[1] = v131;
            v132 = Long.valueOf();
            v125[2] = v132;
            v136 = InternalUtil.invokeSpread();
            if (v136 == 0) {
                return false;
            }
            // goto LABEL_117;
        }
        // label LABEL_119:
        v137 = env;
        // goto LABEL_120;
        // label LABEL_118:
        NativeSupport.raw(a1);
        // goto LABEL_119;
        // label LABEL_102:
        v91 = NativeSupport.raw(a1);
        // goto LABEL_103;
        // goto LABEL_101;
        v122 = NativeSupport.raw(a1);
        // goto LABEL_172;
    }

    // native EA: 0x46ef42736f50  ((La/vS;)V)
    // lift confidence: low
    public void D(vS arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v32;
            long v34;
            long v37;
            long v43;
            long v46;
            long v52;
            long v55;
            long v57;
            long v58;
            long v63;
            long v65;
            long v66;
            long v69;
            long v71;
            long v73;
            long v80;
            long v85;
            long v94;
            long v96;
            long v97;
            long v102;
            long v106;
            long v107;
            long v110;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            byte v126;
            long v128;
            long v129;
            long v132;
            long v139;
            long v141;
            long v146;
            long v147;
            long v152;
            long v154;
            long v157;
            long v158;
            long v161;
            long v166;
            long v167;
            long v171;
            long v172;
            long v175;
            long v177;
            long v184;
            long v189;
            long v198;
            long v200;
            long v201;
            long v208;
            long v212;
            long v213;
            long v218;
            long v222;
            long v223;
            long v224;
            long v226;
            long v228;
            long v229;
            long v232;

        v9 = xC.bb ^ 0x52681468F8F6;
        if (((int)(NativeSupport.raw(6396, v228))) == 0) {
            v32 = Object.lookup();
            return;
            v34 = new Class[3];
            v37 = env;
            NativeSupport.raw(a1, v34, 0, MethodHandles.Lookup.class);
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v43 = MethodType.methodType();
            v222 = &aBxes[2];
            v232 = v32.findStatic();
            return;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v32;
            v58 = &aBxes[2];
            v57[1] = v58;
            v57[2] = v55;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 6396, v63);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // label LABEL_29:
            if (self == 0) {
                v65 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_203;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_71:
                    v66 = NativeSupport.exceptionOccurred();
                    // goto LABEL_72;
                }
            }
            if (xC.class == 0) {
                // goto LABEL_71;
            }
            if (self.e == 0) {
                // goto LABEL_71;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (List.class == 0) {
                // goto LABEL_71;
            }
            if (self.remove == 0) {
                // goto LABEL_71;
            }
            if (self.e != 0) {
                v229 = self.e.remove(arg0);
                if (((int)v229) == 0) {
                    return;
                }
                v4.b();
                return;
                // goto LABEL_71;
            }
            v65 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_71;
            // label LABEL_203:
            v66 = NativeSupport.raw(a1);
            // label LABEL_72:
            v69 = env;
            if ((NativeSupport.raw(a1, v66, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(6399, v228))) != 0) {
                    // goto LABEL_158;
                }
                v71 = Object.lookup();
                return;
                v73 = new Class[3];
                v73[0] = MethodHandles.Lookup.class;
                v73[1] = String.class;
                v73[2] = MethodType.class;
                v80 = MethodType.methodType();
                return;
                v223 = &aBxes[2];
                v71.findStatic();
                return;
                v85 = new Class[3];
                v85[0] = Object.class;
                v85[1] = Long.TYPE;
                v85[2] = Long.TYPE;
                v94 = MethodType.methodType();
                v96 = new Object[3];
                v96[0] = v71;
                v97 = &aBxes[2];
                v96[1] = v97;
                v96[2] = v94;
                v228 = InternalUtil.invokeMethodHandle();
                v228 = InternalUtil.spreadOf();
                v102 = NewGlobalRef(v228);
                // goto LABEL_200;
            }
            // label LABEL_170:
            v172 = env;
            // goto LABEL_171;
            // label LABEL_169:
            NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        if (xC.class == 0) {
            // goto LABEL_105;
        }
        if (self.F == 0) {
            // goto LABEL_105;
        }
        if (v66 != 0) {
            v66.F(arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // label LABEL_21:
            if (self.H != arg0) {
                // label LABEL_28:
                // goto LABEL_29;
            }
            // goto LABEL_25;
            v208 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_25:
            self.H = 0;
            // goto LABEL_28;
            // label LABEL_128:
            v129 = NativeSupport.exceptionOccurred();
            // label LABEL_153:
            v69 = env;
            if (Pl.class == 0) {
                // goto LABEL_169;
            }
            v126 = NativeSupport.raw(a1, v129, Pl.class);
            // goto LABEL_155;
            // goto LABEL_212;
            // goto LABEL_105;
            v106 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_21;
            // label LABEL_105:
            v107 = NativeSupport.exceptionOccurred();
            // goto LABEL_106;
        } else {
            v106 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_105;
        }
        v107 = NativeSupport.raw(a1);
        // label LABEL_106:
        v110 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                v126 = v107 instanceof Pl;
                // label LABEL_155:
                if (v126 == 0) {
                    // goto LABEL_170;
                }
                // label LABEL_157:
                if (((int)(NativeSupport.raw(6398, v228))) == 0) {
                    v175 = Object.lookup();
                    return;
                    v177 = new Class[3];
                    v177[0] = MethodHandles.Lookup.class;
                    v177[1] = String.class;
                    v177[2] = MethodType.class;
                    v184 = MethodType.methodType();
                    return;
                    v226 = &aBxes[2];
                    v175.findStatic();
                    return;
                    v189 = new Class[3];
                    v189[0] = Object.class;
                    v189[1] = Long.TYPE;
                    v189[2] = Long.TYPE;
                    v198 = MethodType.methodType();
                    v200 = new Object[3];
                    v200[0] = v175;
                    v201 = &aBxes[2];
                    v200[1] = v201;
                    v200[2] = v198;
                    v228 = InternalUtil.invokeMethodHandle();
                    v228 = InternalUtil.spreadOf();
                    v102 = NewGlobalRef(v228);
                    // label LABEL_200:
                    v228 = sub_46EF4360ED20(a1, 6398, v102);
                }
                // label LABEL_158:
                v161 = new Object[3];
                v161[0] = v107;
                v166 = Long.valueOf();
                v161[1] = v166;
                v167 = Long.valueOf();
                v161[2] = v167;
                v171 = InternalUtil.invokeSpread();
                if (v171 == 0) {
                    return;
                }
                v172 = env;
                // label LABEL_171:
                NativeSupport.raw(a1);
                return;
            }
            if (((int)(NativeSupport.raw(6397, v228))) != 0) {
                // label LABEL_109:
                v113 = env;
                v114 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v114[0] = v107;
                if (Long.class == 0) {
                    // goto LABEL_128;
                }
                if (Long.class == 0) {
                    // goto LABEL_128;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_128;
                }
                v120 = Long.valueOf();
                v114[1] = v120;
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v121 = Long.valueOf();
                v114[2] = v121;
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
                v125 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (v125 != 0) {
                    Throw();
                    // goto LABEL_128;
                }
                v208 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_128;
                // label LABEL_212:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_153;
                // label LABEL_152:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v128 = Object.lookup();
            // goto LABEL_128;
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_152;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v113 = env;
            if (String.class == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v113 = env;
            if (MethodType.class == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_128;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v141 = env;
            if (self.findStatic == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            v224 = NativeSupport.raw(a1, &aBxes[2]);
            v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v139, MethodHandles.Lookup.class, v228);
            v146 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            v152 = env;
            if (Long.TYPE == 0) {
                v158 = NativeSupport.raw(a1);
                // goto LABEL_223;
            }
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v147[1] = v154;
            v147[2] = Long.TYPE;
            // label LABEL_151:
            // label LABEL_223:
            if ((v158 instanceof Pl) == 0) {
                v172 = env;
                // goto LABEL_171;
            }
            // goto LABEL_157;
            v146 = env;
            v212 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
            v212[0] = v128;
            v213 = &aBxes[2];
            v212[1] = v213;
            v212[2] = v157;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 6397, v218);
            // goto LABEL_109;
            // goto LABEL_151;
            v158 = NativeSupport.raw(a1);
            // goto LABEL_223;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_170;
    }

    // native EA: 0x46ef427397b0  (()V)
    // lift confidence: low
    public void D() {
            long v4;
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            int v27;
            long v34;
            long v36;
            long v43;
            long v48;
            long v54;
            long v57;
            long v59;
            long v60;
            long v65;
            long v67;
            long v79;
            long v80;
            long v81;
            long v83;
            long v85;
            long v90;
            long v91;
            long v95;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v124;
            long v129;
            long v131;
            long v132;
            long v135;
            long v140;
            long v141;
            long v145;
            long v146;
            long v148;
            long v151;
            long v153;
            long v160;
            long v165;
            long v174;
            long v176;
            long v177;
            long v182;
            long v185;
            long v188;
            long v193;
            long v194;
            long v198;
            long v200;
            long v202;
            long v209;
            long v214;
            long v223;
            long v225;
            long v226;
            long v231;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v239;
            long v240;
            long v241;
            long v244;

        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (xC.bb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = xC.bb ^ 0x7083A9E298EC;
        if (((int)(NativeSupport.raw(6400, v239))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v34 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v36 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v36[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v36[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v36[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v43 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v234 = &aBxes[2];
            v244 = v34.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v48 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v57 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v59 = new Object[3];
            v59[0] = v34;
            v60 = &aBxes[2];
            v59[1] = v60;
            v59[2] = v57;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v239 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v239 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v65 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 6400, v65);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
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
        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (self.C == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (List.copyOf == 0) {
            // goto LABEL_4;
        }
        v241 = List.copyOf(self.C);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v241 == 0) {
            // label LABEL_226:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_122:
            // goto LABEL_4;
        }
        v241 = v241.iterator();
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
            if (v241 == 0) {
                // goto LABEL_226;
            }
            v240 = (int)(v241.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v240) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v241 == 0) {
                // goto LABEL_120;
            }
            v240 = v241.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (vS.class == 0) {
                // goto LABEL_4;
            }
            if ((v240 instanceof vS) == 0) {
                // label LABEL_121:
                if (ClassCastException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_122;
            }
            if (v19 == 0) {
                // goto LABEL_82;
            }
            if (xC.class == 0) {
                // goto LABEL_106;
            }
            if (self.F == 0) {
                // goto LABEL_106;
            }
            if (self == 0) {
                v79 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_106:
                    v80 = NativeSupport.exceptionOccurred();
                } else {
                    v80 = NativeSupport.raw(a1);
                }
                v83 = env;
                if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(6401, v239))) != 0) {
                        // label LABEL_110:
                        v85 = new Object[3];
                        v85[0] = v80;
                        v90 = Long.valueOf();
                        v85[1] = v90;
                        v91 = Long.valueOf();
                        v85[2] = v91;
                        v95 = InternalUtil.invokeSpread();
                        if (v95 == 0) {
                            // label LABEL_120:
                            // goto LABEL_121;
                        }
                        // label LABEL_225:
                        Throw();
                        // goto LABEL_4;
                    } else {
                        v98 = Object.lookup();
                        v100 = new Class[3];
                        v100[0] = MethodHandles.Lookup.class;
                        v100[1] = String.class;
                        v100[2] = MethodType.class;
                        v107 = MethodType.methodType();
                        v235 = &aBxes[2];
                        v98.findStatic();
                        v112 = new Class[3];
                        v112[0] = Object.class;
                        v112[1] = Long.TYPE;
                        v112[2] = Long.TYPE;
                        v121 = MethodType.methodType();
                        v123 = new Object[3];
                        v123[0] = v98;
                        v124 = &aBxes[2];
                        v123[1] = v124;
                        v123[2] = v121;
                        v239 = InternalUtil.invokeMethodHandle();
                        v239 = InternalUtil.spreadOf();
                        v129 = NewGlobalRef(v239);
                        v239 = sub_46EF4360ED20(a1, 6401, v129);
                        // goto LABEL_110;
                    }
                    // goto LABEL_4;
                }
                // label LABEL_229:
                Throw(v80);
                // goto LABEL_4;
                // label LABEL_175:
                NativeSupport.raw(a1);
                // goto LABEL_229;
            }
            v95.F(&0xB78D652DC23558B7);
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (0 >= 0xFF) {
            } else {
                ++v27;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (v19 == 0) {
            // label LABEL_92:
            if (self.e == 0) {
                // goto LABEL_226;
            }
            self.e.clear();
            v4.b();
            // goto LABEL_4;
        }
        if (self == 0) {
            v148 = env;
            if (NullPointerException.class == 0) {
                v146 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
        }
        v146 = NativeSupport.exceptionOccurred();
        // label LABEL_212:
        v185 = env;
        if (Pl.class == 0) {
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1, v146, Pl.class)) == 0) {
            // goto LABEL_229;
        }
        // label LABEL_214:
        if (((int)(NativeSupport.raw(6402, v239))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v200 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v202 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v202[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v202[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v202[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v209 = MethodType.methodType();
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
            v237 = &aBxes[2];
            v200.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v214 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v214[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v214[1] = Long.TYPE;
            v214[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v225 = new Object[3];
            v225[0] = v200;
            v226 = &aBxes[2];
            v225[1] = v226;
            v225[2] = v223;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v239 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v239 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v231 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 6402, v231);
        }
        v188 = new Object[3];
        v188[0] = v146;
        v193 = Long.valueOf();
        v188[1] = v193;
        v194 = Long.valueOf();
        v188[2] = v194;
        v198 = InternalUtil.invokeSpread();
        if (v198 == 0) {
            // goto LABEL_226;
        }
        // goto LABEL_225;
        // goto LABEL_4;
        field(v67) = 0xB78D652DC23558B7;
        if (NativeSupport.hasException()) {
            // label LABEL_172:
            v81 = NativeSupport.exceptionOccurred();
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_175;
            }
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                // goto LABEL_229;
            }
            // goto LABEL_214;
        }
        // label LABEL_82:
        // label LABEL_83:
        if (self.e != 0) {
            v240 = (int)(self.e.isEmpty());
            if (((int)v240) != 0) {
                // goto LABEL_4;
            }
            // goto LABEL_92;
        } else {
            v233 = env;
            if (NullPointerException.class == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_153:
        v132 = NativeSupport.exceptionOccurred();
        // label LABEL_154:
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_175;
        }
        if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
            // goto LABEL_229;
        }
        // goto LABEL_156;
        v131 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        // goto LABEL_83;
        v81 = NativeSupport.raw(a1);
        v185 = env;
        if (Pl.class == 0) {
            // label LABEL_228:
            NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
            // goto LABEL_229;
        }
        // label LABEL_156:
        if (((int)(NativeSupport.raw(6403, v239))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v151 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v153 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v153[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v153[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v153[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v160 = MethodType.methodType();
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
            v236 = &aBxes[2];
            v151.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v165 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v165[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v165[1] = Long.TYPE;
            v165[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v176 = new Object[3];
            v176[0] = v151;
            v177 = &aBxes[2];
            v176[1] = v177;
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v239 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v239 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v182 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 6403, v182);
        }
        v135 = new Object[3];
        v135[0] = v81;
        v140 = Long.valueOf();
        v135[1] = v140;
        v141 = Long.valueOf();
        v135[2] = v141;
        v145 = InternalUtil.invokeSpread();
        if (v145 == 0) {
            // goto LABEL_226;
        }
        // goto LABEL_225;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef4273c690  ((La/vS;)Z)
    // lift confidence: low
    public boolean T(vS arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            byte v28;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v47;
            long v49;
            long v56;
            long v61;
            long v67;
            long v70;
            long v72;
            long v73;
            long v78;
            long v80;
            long v83;
            long v85;
            long v86;
            long v92;
            long v93;
            long v97;
            long v99;
            long v100;
            long v102;
            long v109;
            long v111;
            long v117;
            long v118;
            long v123;
            long v125;
            long v128;
            long v129;
            long v132;
            long v137;
            long v138;
            long v142;
            long v143;
            long v146;
            long v148;
            long v155;
            long v160;
            long v169;
            long v171;
            long v172;
            long v177;
            long v183;
            long v184;
            long v190;
            long v191;
            long v195;
            long v199;
            long v200;
            long v206;
            long v207;
            long v211;
            long v215;
            long v216;
            long v218;
            long v221;
            long v222;
            long v226;
            long v228;
            long v235;
            long v237;
            long v244;
            long v250;
            long v253;
            long v255;
            long v261;
            long v264;
            long v266;
            long v270;
            long v271;
            long v277;
            long v278;
            long v282;
            long v284;
            long v285;
            byte v286;
            long v288;
            long v291;
            long v295;
            long v297;
            long v303;
            long v304;
            long v309;
            long v311;
            long v314;
            long v315;
            long v318;
            long v323;
            long v324;
            long v328;
            long v330;
            long v332;
            long v339;
            long v344;
            long v353;
            long v355;
            long v356;
            long v361;
            long v363;
            long v364;
            long v368;
            long v369;
            long v374;
            long v378;
            long v382;
            long v388;
            long v389;
            long v393;
            long v395;
            long v396;
            byte v397;
            long v399;
            long v406;
            long v408;
            long v414;
            long v415;
            long v420;
            long v422;
            long v425;
            long v426;
            long v429;
            long v434;
            long v435;
            long v437;
            long v439;
            long v446;
            long v451;
            long v460;
            long v462;
            long v463;
            long v468;
            long v472;
            long v474;
            long v475;
            long v477;
            long v478;
            long v482;
            long v488;
            long v490;
            long v496;
            long v498;
            long v503;
            long v506;
            long v508;
            long v514;
            long v519;
            long v520;
            long v526;
            long v527;
            long v531;
            byte v532;
            long v534;
            long v535;
            long v537;
            long v538;
            long v544;
            long v548;
            long v553;
            long v555;
            long v560;
            long v563;
            long v565;
            long v571;
            long v573;
            long v574;
            long v579;
            long v583;
            long v590;
            long v592;
            long v598;
            long v599;
            long v604;
            long v606;
            long v609;
            long v611;
            long v612;
            long v617;
            long v620;
            long v622;
            long v629;
            long v634;
            long v643;
            long v645;
            long v646;
            long v652;
            long v654;
            long v655;
            long v660;
            long v665;
            long v670;
            long v671;
            long v672;
            long v674;
            long v675;
            long v677;
            long v678;
            long v680;
            long v683;
            long v685;
            long v689;
            long v690;
            long v693;
            long v695;
            long v696;

        v9 = xC.bb ^ 0x413B06E3FFD3;
        if (((int)(NativeSupport.raw(6404, v693))) == 0) {
            v47 = Object.lookup();
            return false;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v671 = &aBxes[2];
            v695 = v47.findStatic();
            return false;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v73 = &aBxes[2];
            v72[1] = v73;
            v72[2] = v70;
            v693 = InternalUtil.invokeMethodHandle();
            v693 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v693);
            v693 = sub_46EF4360ED20(a1, 6404, v78);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (vS.class == 0) {
            // goto LABEL_76;
        }
        if (self.E == 0) {
            // goto LABEL_76;
        }
        if (arg0 == 0) {
            v27 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_76;
            // label LABEL_97:
            v80 = NativeSupport.raw(a1);
            // goto LABEL_77;
        }
        v689 = arg0.E();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (vL.class == 0) {
            // goto LABEL_76;
        }
        if (vL.class == 0) {
            // goto LABEL_76;
        }
        v27 = env;
        if (vL.N == 0) {
            // goto LABEL_97;
        }
        v690 = NativeSupport.raw(a1, vL.class, vL.N);
        if (NativeSupport.hasException()) {
            // label LABEL_76:
            v80 = NativeSupport.exceptionOccurred();
            // label LABEL_77:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_628;
            }
            if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                // goto LABEL_629;
            }
            // label LABEL_79:
            if (((int)(NativeSupport.raw(6406, v693))) != 0) {
                // goto LABEL_80;
            }
            if (Object.class == 0) {
                // goto LABEL_96;
            }
            if (lookup == 0) {
                // goto LABEL_96;
            }
            v99 = Object.lookup();
            // goto LABEL_96;
            v85 = env;
            if (Class.class == 0) {
                // goto LABEL_117;
            }
            v102 = NativeSupport.raw(a1, 3, Class.class, 0);
            v85 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v85 = env;
            if (String.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v102, 1, String.class);
            v85 = env;
            if (MethodType.class == 0) {
                // goto LABEL_117;
            }
            NativeSupport.raw(a1, v102, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_96;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            // goto LABEL_96;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_96;
            }
            v111 = env;
            if (self.findStatic == 0) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_118;
            }
            v672 = NativeSupport.raw(a1, &aBxes[2]);
            v99.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v117 = env;
            v118 = NativeSupport.raw(a1, 3, Class.class, 0, v672, v109);
            v117 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_116:
                v129 = NativeSupport.exceptionOccurred();
                // goto LABEL_374;
            }
            v123 = env;
            if (Long.TYPE == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v118[1] = v125;
            v118[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v117 = env;
            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
            v368[0] = v99;
            v369 = &aBxes[2];
            v368[1] = v369;
            v368[2] = v128;
            v693 = InternalUtil.invokeMethodHandle();
            v693 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v693);
            v693 = sub_46EF4360ED20(a1, 6406, v374);
            // label LABEL_80:
            v85 = env;
            v86 = NativeSupport.raw(a1, 3, Object.class, 0);
            v86[0] = v80;
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_96;
            }
            v92 = Long.valueOf();
            v86[1] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v93 = Long.valueOf();
            v86[2] = v93;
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
            v97 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (v97 != 0) {
                Throw();
                // label LABEL_96:
                v100 = NativeSupport.exceptionOccurred();
                // goto LABEL_118;
            }
            v264 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_96;
            v100 = NativeSupport.raw(a1);
            // label LABEL_118:
            v83 = env;
            if ((NativeSupport.raw(a1, v100, Pl.class)) != 0) {
                // label LABEL_120:
                // label LABEL_121:
                if (((int)(NativeSupport.raw(6407, v693))) == 0) {
                    v146 = Object.lookup();
                    return false;
                    v148 = new Class[3];
                    v148[0] = MethodHandles.Lookup.class;
                    v148[1] = String.class;
                    v148[2] = MethodType.class;
                    v155 = MethodType.methodType();
                    return false;
                    v674 = &aBxes[2];
                    v146.findStatic();
                    return false;
                    v160 = new Class[3];
                    v160[0] = Object.class;
                    v160[1] = Long.TYPE;
                    v160[2] = Long.TYPE;
                    v169 = MethodType.methodType();
                    v171 = new Object[3];
                    v171[0] = v146;
                    v172 = &aBxes[2];
                    v171[1] = v172;
                    v171[2] = v169;
                    v693 = InternalUtil.invokeMethodHandle();
                    v693 = InternalUtil.spreadOf();
                    v177 = NewGlobalRef(v693);
                    v693 = sub_46EF4360ED20(a1, 6407, v177);
                }
                v132 = new Object[3];
                v132[0] = v100;
                v137 = Long.valueOf();
                v132[1] = v137;
                v138 = Long.valueOf();
                v132[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (v142 != 0) {
                    // label LABEL_132:
                    v143 = env;
                    // label LABEL_630:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_329:
                return false;
            }
            // label LABEL_629:
            v143 = env;
            // goto LABEL_630;
            // label LABEL_628:
            NativeSupport.raw(a1);
            // goto LABEL_629;
            // label LABEL_117:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_118;
            // goto LABEL_116;
            v129 = NativeSupport.raw(a1);
            // label LABEL_374:
            if ((v129 instanceof Pl) != 0) {
                // goto LABEL_121;
            }
            // label LABEL_668:
            v143 = env;
            // goto LABEL_630;
            // goto LABEL_592;
        }
        v28 = v129 == 0xD0B254956D343F88;
        if (v28 == 0) {
            if (v21 == 0) {
                // label LABEL_215:
                v690 = 1;
                self.m(v690);
                return false;
                // label LABEL_328:
                // goto LABEL_329;
            }
            if (self == 0) {
                v221 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
            }
            if (xC.class == 0) {
                // goto LABEL_270;
            }
            if (self.C == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
            if (Set.class == 0) {
                // goto LABEL_270;
            }
            if (self.add == 0) {
                // goto LABEL_270;
            }
            if (self.C != 0) {
                v689 = self.C.add(arg0);
                if (((int)v689) == 0) {
                    return false;
                }
                // goto LABEL_172;
                v363 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_172:
                if (xC.class == 0) {
                    // goto LABEL_379;
                }
                if (self.C == 0) {
                    // goto LABEL_379;
                }
                if (Set.class == 0) {
                    // goto LABEL_379;
                }
                if (self.size == 0) {
                    // goto LABEL_379;
                }
                if (self.C != 0) {
                    v689 = self.C.size();
                    if (((int)v689) != 1) {
                        // goto LABEL_198;
                    }
                    if (((int)(NativeSupport.raw(6411, v693))) != 0) {
                        // goto LABEL_181;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_472;
                    }
                    if (lookup == 0) {
                        // goto LABEL_472;
                    }
                    v477 = Object.lookup();
                    // goto LABEL_472;
                    v537 = env;
                    v538 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v537 = env;
                    NativeSupport.raw(a1, v538, 0, MethodHandles.Lookup.class);
                    v537 = env;
                    NativeSupport.raw(a1, v538, 1, String.class);
                    v537 = env;
                    NativeSupport.raw(a1, v538, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_472;
                    }
                    v544 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    if (xC.class == 0) {
                        // goto LABEL_472;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_472;
                    }
                    v548 = env;
                    if (self.findStatic == 0) {
                        v478 = NativeSupport.raw(a1);
                        // goto LABEL_473;
                    }
                    NativeSupport.raw(a1, &aBxes[2]);
                    v477.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_472;
                    }
                    v553 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_662;
                    }
                    v696 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v537 = env;
                    if (Class.class == 0) {
                        // goto LABEL_566;
                    }
                    v555 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v537 = env;
                    if (Object.class == 0) {
                        // goto LABEL_566;
                    }
                    NativeSupport.raw(a1, v555, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_472;
                    }
                    v553 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_662:
                        v478 = NativeSupport.raw(a1);
                        // goto LABEL_473;
                    }
                    v560 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v555[1] = v560;
                    v555[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_472;
                    }
                    v563 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    v537 = env;
                    v565 = NativeSupport.raw(a1, 3, Object.class, 0, v555, v544);
                    v565[0] = v477;
                    v565[1] = "f";
                    v565[2] = v563;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_472;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_472;
                    }
                    v693 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_472;
                    }
                    v693 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    v571 = NewGlobalRef(v693);
                    v693 = sub_46EF4360ED20(a1, 6411, v571);
                    // label LABEL_181:
                    v183 = env;
                    v184 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v184[0] = self;
                    v190 = Long.valueOf();
                    v184[1] = v190;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    v191 = Long.valueOf();
                    v184[2] = v191;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    v195 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    v690 = (int)(v195.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_472;
                    }
                    // label LABEL_195:
                    self.W = (int)v690;
                    // label LABEL_198:
                    if (((int)(NativeSupport.raw(6413, v693))) != 0) {
                        // goto LABEL_199;
                    }
                    // label LABEL_468:
                    v475 = NativeSupport.exceptionOccurred();
                    // goto LABEL_507;
                    v199 = env;
                    v482 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v199 = env;
                    NativeSupport.raw(a1, v482, 0, MethodHandles.Lookup.class);
                    v199 = env;
                    NativeSupport.raw(a1, v482, 1, String.class);
                    v199 = env;
                    NativeSupport.raw(a1, v482, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_468;
                    }
                    v488 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_468;
                    }
                    // goto LABEL_468;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_468;
                    }
                    v490 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, &aBxes[2]);
                        v474.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_468;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_468;
                        }
                        v496 = env;
                        v696 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v199 = env;
                        if (Class.class == 0) {
                            // goto LABEL_506;
                        }
                        v498 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v199 = env;
                        if (Object.class == 0) {
                            // goto LABEL_506;
                        }
                        NativeSupport.raw(a1, v498, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_468;
                        }
                        v496 = env;
                        v503 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v498[1] = v503;
                        v498[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_468;
                        }
                        v506 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_468;
                        }
                        v199 = env;
                        v508 = NativeSupport.raw(a1, 3, Object.class, 0, v498, v488);
                        v508[0] = v474;
                        v508[1] = "f";
                        v508[2] = v506;
                        v693 = InternalUtil.invokeMethodHandle();
                        v693 = InternalUtil.spreadOf();
                        v514 = NewGlobalRef(v693);
                        v693 = sub_46EF4360ED20(a1, 6413, v514);
                        // label LABEL_199:
                        v199 = env;
                        v200 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v200[0] = self;
                        v206 = Long.valueOf();
                        v200[1] = v206;
                        v207 = Long.valueOf();
                        v200[2] = v207;
                        v211 = InternalUtil.invokeSpread();
                        v689 = (int)(v211.booleanValue());
                        if (((int)v689) != 0) {
                            // label LABEL_213:
                            // goto LABEL_215;
                        }
                        // goto LABEL_655;
                        v665 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_655:
                        self.H = arg0;
                        // goto LABEL_213;
                        // label LABEL_529:
                        v535 = NativeSupport.exceptionOccurred();
                        // label LABEL_594:
                        v83 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_628;
                        }
                        v532 = NativeSupport.raw(a1, v535, Pl.class);
                        // goto LABEL_596;
                        // goto LABEL_664;
                        // goto LABEL_468;
                        // goto LABEL_506;
                        // goto LABEL_468;
                        // goto LABEL_506;
                        v475 = NativeSupport.raw(a1);
                    } else {
                        v475 = NativeSupport.raw(a1);
                    }
                    // label LABEL_507:
                    v218 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_523;
                    }
                    if ((NativeSupport.raw(a1, v475, Pl.class)) == 0) {
                        v532 = v475 instanceof Pl;
                        // label LABEL_596:
                        if (v532 == 0) {
                            // goto LABEL_629;
                        }
                        // goto LABEL_598;
                    }
                    if (((int)(NativeSupport.raw(6414, v693))) != 0) {
                        // label LABEL_510:
                        v519 = env;
                        v520 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v520[0] = v475;
                        if (Long.class == 0) {
                            // goto LABEL_529;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_529;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_529;
                        }
                        v526 = Long.valueOf();
                        v520[1] = v526;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_529;
                        }
                        v527 = Long.valueOf();
                        v520[2] = v527;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_529;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_529;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_529;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_529;
                        }
                        v531 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_529;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_529;
                        }
                        if (v531 != 0) {
                            Throw();
                            // goto LABEL_529;
                        }
                        v665 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_529;
                        // label LABEL_664:
                        v535 = NativeSupport.raw(a1);
                        // goto LABEL_594;
                        // label LABEL_593:
                        v535 = NativeSupport.raw(a1);
                        // goto LABEL_594;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_529;
                    }
                    if (lookup == 0) {
                        // goto LABEL_529;
                    }
                    v534 = Object.lookup();
                    // goto LABEL_529;
                    v519 = env;
                    if (Class.class == 0) {
                        // goto LABEL_593;
                    }
                    v583 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v519 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_593;
                    }
                    NativeSupport.raw(a1, v583, 0, MethodHandles.Lookup.class);
                    v519 = env;
                    if (String.class == 0) {
                        // goto LABEL_593;
                    }
                    NativeSupport.raw(a1, v583, 1, String.class);
                    v519 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_593;
                    }
                    NativeSupport.raw(a1, v583, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_529;
                    }
                    v590 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_529;
                    }
                    // goto LABEL_529;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_529;
                    }
                    v592 = env;
                    if (self.findStatic == 0) {
                        v535 = NativeSupport.raw(a1);
                        // goto LABEL_594;
                    }
                    v683 = NativeSupport.raw(a1, &aBxes[2]);
                    v534.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_529;
                    }
                    v598 = env;
                    v599 = NativeSupport.raw(a1, 3, Class.class, 0, v683, v590);
                    v598 = env;
                    NativeSupport.raw(a1, v599, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_591;
                    }
                    v604 = env;
                    if (Long.TYPE == 0) {
                        v617 = NativeSupport.raw(a1);
                        // goto LABEL_666;
                    }
                    v606 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v599[1] = v606;
                    v599[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_591;
                    }
                    v609 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_591;
                    }
                    v598 = env;
                    v611 = NativeSupport.raw(a1, 3, Object.class, 0, v599);
                    v611[0] = v534;
                    v612 = &aBxes[2];
                    v611[1] = v612;
                    v611[2] = v609;
                    v693 = InternalUtil.invokeMethodHandle();
                    v693 = InternalUtil.spreadOf();
                    v670 = NewGlobalRef(v693);
                    v693 = sub_46EF4360ED20(a1, 6414, v670);
                    // goto LABEL_510;
                    // label LABEL_591:
                    v617 = NativeSupport.exceptionOccurred();
                    // label LABEL_666:
                    if ((v617 instanceof Pl) == 0) {
                        // goto LABEL_668;
                    }
                    // label LABEL_598:
                    if (((int)(NativeSupport.raw(6415, v693))) == 0) {
                        v620 = Object.lookup();
                        return false;
                        v622 = new Class[3];
                        v622[0] = MethodHandles.Lookup.class;
                        v622[1] = String.class;
                        v622[2] = MethodType.class;
                        v629 = MethodType.methodType();
                        return false;
                        v685 = &aBxes[2];
                        v620.findStatic();
                        return false;
                        v634 = new Class[3];
                        v634[0] = Object.class;
                        v634[1] = Long.TYPE;
                        v634[2] = Long.TYPE;
                        v643 = MethodType.methodType();
                        v645 = new Object[3];
                        v645[0] = v620;
                        v646 = &aBxes[2];
                        v645[1] = v646;
                        v645[2] = v643;
                        v693 = InternalUtil.invokeMethodHandle();
                        v693 = InternalUtil.spreadOf();
                        v468 = NewGlobalRef(v693);
                        // label LABEL_627:
                        v693 = sub_46EF4360ED20(a1, 6415, v468);
                        // goto LABEL_427;
                    }
                    // goto LABEL_427;
                    v617 = NativeSupport.raw(a1);
                    // goto LABEL_666;
                    // label LABEL_592:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_524;
                    // label LABEL_506:
                    v475 = NativeSupport.raw(a1);
                    // goto LABEL_507;
                    // goto LABEL_472;
                    // goto LABEL_400;
                    v652 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_195;
                    // label LABEL_472:
                    v478 = NativeSupport.exceptionOccurred();
                    // label LABEL_473:
                    v83 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_628;
                    }
                    if ((NativeSupport.raw(a1, v478, Pl.class)) == 0) {
                        // goto LABEL_629;
                    }
                    // goto LABEL_425;
                    // label LABEL_651:
                    v396 = NativeSupport.raw(a1);
                    // goto LABEL_422;
                    // goto LABEL_400;
                    // goto LABEL_421;
                    // label LABEL_566:
                    v478 = NativeSupport.raw(a1);
                    // goto LABEL_473;
                    // goto LABEL_361;
                }
                v363 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_379:
                v378 = NativeSupport.exceptionOccurred();
                // goto LABEL_381;
                // label LABEL_380:
                v378 = NativeSupport.raw(a1);
                // label LABEL_381:
                v218 = env;
                if (Pl.class == 0) {
                    // goto LABEL_523;
                }
                if ((NativeSupport.raw(a1, v378, Pl.class)) == 0) {
                    v397 = v378 instanceof Pl;
                    // label LABEL_424:
                    if (v397 == 0) {
                        // goto LABEL_629;
                    }
                    // goto LABEL_425;
                }
                // label LABEL_383:
                if (((int)(NativeSupport.raw(6410, v693))) != 0) {
                    // goto LABEL_384;
                }
                if (Object.class == 0) {
                    // goto LABEL_400;
                }
                if (lookup == 0) {
                    // goto LABEL_400;
                }
                v395 = Object.lookup();
                // goto LABEL_400;
                v183 = env;
                if (Class.class == 0) {
                    // goto LABEL_421;
                }
                v399 = NativeSupport.raw(a1, 3, Class.class, 0);
                v183 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_421;
                }
                NativeSupport.raw(a1, v399, 0, MethodHandles.Lookup.class);
                v183 = env;
                if (String.class == 0) {
                    // goto LABEL_421;
                }
                NativeSupport.raw(a1, v399, 1, String.class);
                v183 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_421;
                }
                NativeSupport.raw(a1, v399, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_400;
                }
                v406 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                // goto LABEL_400;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_400;
                }
                v408 = env;
                if (self.findStatic == 0) {
                    v396 = NativeSupport.raw(a1);
                    // goto LABEL_422;
                }
                v678 = NativeSupport.raw(a1, &aBxes[2]);
                v395.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_400;
                }
                if (Pl.class == 0) {
                    // goto LABEL_592;
                }
                v414 = env;
                v415 = NativeSupport.raw(a1, 3, Class.class, 0, v678, v406);
                v414 = env;
                NativeSupport.raw(a1, v415, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_420;
                }
                v420 = env;
                if (Long.TYPE == 0) {
                    v426 = NativeSupport.raw(a1);
                    // goto LABEL_643;
                }
                v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v415[1] = v422;
                v415[2] = Long.TYPE;
                // label LABEL_420:
                // label LABEL_643:
                if ((v426 instanceof Pl) == 0) {
                    // goto LABEL_668;
                }
                // label LABEL_426:
                if (((int)(NativeSupport.raw(6412, v693))) == 0) {
                    v437 = Object.lookup();
                    return false;
                    v439 = new Class[3];
                    v439[0] = MethodHandles.Lookup.class;
                    v439[1] = String.class;
                    v439[2] = MethodType.class;
                    v446 = MethodType.methodType();
                    return false;
                    v680 = &aBxes[2];
                    v437.findStatic();
                    return false;
                    v451 = new Class[3];
                    v451[0] = Object.class;
                    v451[1] = Long.TYPE;
                    v451[2] = Long.TYPE;
                    v460 = MethodType.methodType();
                    v462 = new Object[3];
                    v462[0] = v437;
                    v463 = &aBxes[2];
                    v462[1] = v463;
                    v462[2] = v460;
                    v693 = InternalUtil.invokeMethodHandle();
                    v693 = InternalUtil.spreadOf();
                    v468 = NewGlobalRef(v693);
                    // goto LABEL_627;
                }
                // label LABEL_427:
                v429 = new Object[3];
                v429[0] = v426;
                v434 = Long.valueOf();
                v429[1] = v434;
                v435 = Long.valueOf();
                v429[2] = v435;
                // goto LABEL_323;
                v414 = env;
                v654 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                v654[0] = v395;
                v655 = &aBxes[2];
                v654[1] = v655;
                v654[2] = v425;
                v693 = InternalUtil.invokeMethodHandle();
                v693 = InternalUtil.spreadOf();
                v660 = NewGlobalRef(v693);
                v693 = sub_46EF4360ED20(a1, 6410, v660);
                // label LABEL_384:
                v183 = env;
                v382 = NativeSupport.raw(a1, 3, Object.class, 0);
                v382[0] = v426;
                v388 = Long.valueOf();
                v382[1] = v388;
                v389 = Long.valueOf();
                v382[2] = v389;
                v393 = InternalUtil.invokeSpread();
                if (v393 != 0) {
                    Throw();
                } else {
                    v652 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_651;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_400:
                v396 = NativeSupport.exceptionOccurred();
                // label LABEL_422:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_628;
                }
                v397 = NativeSupport.raw(a1, v396, Pl.class);
                // goto LABEL_424;
                // label LABEL_421:
                v396 = NativeSupport.raw(a1);
                // goto LABEL_422;
                // goto LABEL_420;
                v426 = NativeSupport.raw(a1);
                // goto LABEL_643;
                // label LABEL_361:
                v364 = NativeSupport.exceptionOccurred();
                v218 = env;
                if (Pl.class == 0) {
                    // goto LABEL_523;
                }
                if ((NativeSupport.raw(a1, v364, Pl.class)) == 0) {
                    if ((v364 instanceof Pl) == 0) {
                        // goto LABEL_629;
                    }
                    // label LABEL_425:
                    // goto LABEL_426;
                }
                // goto LABEL_383;
                // label LABEL_228:
                v222 = NativeSupport.exceptionOccurred();
                v218 = env;
                if (Pl.class == 0) {
                    // goto LABEL_523;
                }
                if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                    if ((v222 instanceof Pl) == 0) {
                        // goto LABEL_629;
                    }
                    // label LABEL_316:
                    // label LABEL_317:
                    if (((int)(NativeSupport.raw(6409, v693))) == 0) {
                        v330 = Object.lookup();
                        return false;
                        v332 = new Class[3];
                        v332[0] = MethodHandles.Lookup.class;
                        v332[1] = String.class;
                        v332[2] = MethodType.class;
                        v339 = MethodType.methodType();
                        return false;
                        v677 = &aBxes[2];
                        v330.findStatic();
                        return false;
                        v344 = new Class[3];
                        v344[0] = Object.class;
                        v344[1] = Long.TYPE;
                        v344[2] = Long.TYPE;
                        v353 = MethodType.methodType();
                        v355 = new Object[3];
                        v355[0] = v330;
                        v356 = &aBxes[2];
                        v355[1] = v356;
                        v355[2] = v353;
                        v693 = InternalUtil.invokeMethodHandle();
                        v693 = InternalUtil.spreadOf();
                        v361 = NewGlobalRef(v693);
                        v693 = sub_46EF4360ED20(a1, 6409, v361);
                    }
                    v318 = new Object[3];
                    v318[0] = v222;
                    v323 = Long.valueOf();
                    v318[1] = v323;
                    v324 = Long.valueOf();
                    v318[2] = v324;
                    // label LABEL_323:
                    v328 = InternalUtil.invokeSpread();
                    if (v328 != 0) {
                        // goto LABEL_132;
                    }
                    // goto LABEL_328;
                }
                // goto LABEL_274;
            }
            v221 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_270:
            v266 = NativeSupport.exceptionOccurred();
            // goto LABEL_272;
            // label LABEL_271:
            v266 = NativeSupport.raw(a1);
            // label LABEL_272:
            v218 = env;
            if (Pl.class == 0) {
                // goto LABEL_523;
            }
            if ((NativeSupport.raw(a1, v266, Pl.class)) == 0) {
                v286 = v266 instanceof Pl;
                // label LABEL_315:
                if (v286 == 0) {
                    // goto LABEL_629;
                }
                // goto LABEL_316;
            }
            // label LABEL_274:
            if (((int)(NativeSupport.raw(6408, v693))) != 0) {
                // goto LABEL_275;
            }
            // label LABEL_291:
            v285 = NativeSupport.exceptionOccurred();
            // label LABEL_313:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_628;
            }
            v286 = NativeSupport.raw(a1, v285, Pl.class);
            // goto LABEL_315;
            v270 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v270 = env;
            // label LABEL_312:
            v285 = NativeSupport.raw(a1);
            // goto LABEL_313;
            NativeSupport.raw(a1, v288, 2, v291);
            if (methodType == 0) {
                // goto LABEL_291;
            }
            v295 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            // goto LABEL_291;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_291;
            }
            v297 = env;
            if (self.findStatic == 0) {
                v285 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v675 = NativeSupport.raw(a1, &aBxes[2]);
            v284.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            if (Pl.class == 0) {
                // goto LABEL_592;
            }
            v303 = env;
            v304 = NativeSupport.raw(a1, 3, Class.class, 0, v675, v295);
            v303 = env;
            NativeSupport.raw(a1, v304, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v309 = env;
            if (Long.TYPE == 0) {
                v315 = NativeSupport.raw(a1);
                // goto LABEL_564;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v304[1] = v311;
            v304[2] = Long.TYPE;
            // label LABEL_311:
            // label LABEL_564:
            if ((v315 instanceof Pl) == 0) {
                // goto LABEL_668;
            }
            // goto LABEL_317;
            v303 = env;
            v573 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
            v573[0] = v284;
            v574 = &aBxes[2];
            v573[1] = v574;
            v573[2] = v314;
            v693 = InternalUtil.invokeMethodHandle();
            v693 = InternalUtil.spreadOf();
            v579 = NewGlobalRef(v693);
            v693 = sub_46EF4360ED20(a1, 6408, v579);
            // label LABEL_275:
            v270 = env;
            v271 = NativeSupport.raw(a1, 3, Object.class, 0);
            v271[0] = v315;
            v277 = Long.valueOf();
            v271[1] = v277;
            v278 = Long.valueOf();
            v271[2] = v278;
            v282 = InternalUtil.invokeSpread();
            if (v282 != 0) {
                Throw();
            } else {
                v472 = env;
                if (NullPointerException.class == 0) {
                    v285 = NativeSupport.raw(a1);
                    // goto LABEL_313;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_291;
            // goto LABEL_312;
            // goto LABEL_311;
            v315 = NativeSupport.raw(a1);
            // goto LABEL_564;
        }
        if (xC.class == 0) {
            // goto LABEL_221;
        }
        if (self.m == 0) {
            // goto LABEL_221;
        }
        if (v282 == 0) {
            v215 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_221;
            // goto LABEL_261;
        }
        v282.m();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (((int)(NativeSupport.raw(6405, v693))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        if (lookup == 0) {
            // goto LABEL_221;
        }
        v226 = Object.lookup();
        // goto LABEL_221;
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_262;
        }
        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_262;
        }
        NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
        v31 = env;
        if (String.class == 0) {
            // goto LABEL_262;
        }
        NativeSupport.raw(a1, v228, 1, String.class);
        v31 = env;
        if (MethodType.class == 0) {
            // goto LABEL_262;
        }
        NativeSupport.raw(a1, v228, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_221;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        // goto LABEL_221;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_221;
        }
        v237 = env;
        if (self.findStatic == 0) {
            v216 = NativeSupport.raw(a1);
            // label LABEL_222:
            v218 = env;
            if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                if ((v216 instanceof Pl) == 0) {
                    // goto LABEL_629;
                }
                // goto LABEL_120;
            }
            // goto LABEL_79;
            // label LABEL_523:
            NativeSupport.raw(a1);
            // label LABEL_524:
            // goto LABEL_629;
        }
        NativeSupport.raw(a1, &aBxes[2]);
        v226.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (Boolean.class == 0) {
            // goto LABEL_221;
        }
        v215 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_261:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v695 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_262;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_262;
        }
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_221:
            v216 = NativeSupport.exceptionOccurred();
            // goto LABEL_222;
        }
        v215 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_261;
        }
        v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v244[1] = v250;
        v244[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_221;
        }
        v253 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_262;
        }
        v255 = NativeSupport.raw(a1, 3, Object.class, 0, v244, v235);
        v255[0] = v226;
        v255[1] = "f";
        v255[2] = v253;
        if (InternalUtil.class == 0) {
            // goto LABEL_221;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_221;
        }
        v693 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_221;
        }
        v693 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v261 = NewGlobalRef(v693);
        v693 = sub_46EF4360ED20(a1, 6405, v261);
        // label LABEL_29:
        v31 = env;
        if (Object.class == 0) {
            // label LABEL_262:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v32 = NativeSupport.raw(a1, 3, Object.class, 0);
        v32[0] = self;
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_221;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v39 = Long.valueOf();
        v32[2] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_221;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_221;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_221;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (Boolean.class == 0) {
            // goto LABEL_221;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_221;
        }
        v690 = (int)(v43.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (((int)v690) == 0) {
        }
        self.H = 0;
    }

    // native EA: 0x46ef427441d0  ((La/vS;)V)
    // lift confidence: low
    public void F(vS arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            boolean v27;
            long v32;
            long v34;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v58;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v71;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v87;
            long v88;
            long v90;
            long v93;
            long v97;
            long v99;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v120;
            long v125;
            long v126;
            long v130;
            long v131;
            long v134;
            long v136;
            long v143;
            long v148;
            long v157;
            long v159;
            long v160;
            long v165;
            long v170;
            long v171;
            long v173;
            long v176;
            long v177;
            long v180;
            long v181;
            long v187;
            long v188;
            long v192;
            long v194;
            long v195;
            long v198;
            long v199;
            long v205;
            long v206;
            long v210;
            long v212;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v242;
            long v249;
            long v250;
            long v253;
            long v258;
            long v259;
            long v263;
            long v273;
            long v274;
            long v277;
            long v281;
            long v283;
            long v289;
            long v290;
            long v295;
            long v297;
            long v300;
            long v301;
            long v303;
            long v305;
            long v312;
            long v317;
            long v326;
            long v328;
            long v329;
            long v334;
            long v336;
            long v340;
            long v341;
            long v347;
            long v348;
            long v352;
            long v354;
            long v355;
            long v358;
            long v362;
            long v364;
            long v370;
            long v371;
            long v376;
            long v378;
            long v381;
            long v382;
            long v385;
            long v386;
            byte v389;
            long v391;
            long v392;
            long v398;
            long v400;
            long v407;
            long v409;
            long v415;
            long v416;
            long v421;
            long v423;
            long v426;
            long v427;
            long v430;
            long v435;
            long v436;
            long v440;
            long v442;
            long v444;
            long v451;
            long v456;
            long v465;
            long v467;
            long v468;
            long v473;
            long v478;
            long v480;
            long v482;
            long v483;
            long v488;
            long v492;
            long v496;
            long v497;
            long v502;
            long v506;
            long v507;
            long v512;
            long v515;
            long v516;
            long v521;
            long v524;
            long v525;
            long v527;
            long v528;
            long v529;
            long v531;
            long v532;
            long v534;
            long v536;
            long v538;
            long v539;
            long v541;
            long v543;

        v9 = xC.bb ^ 0x3D67650CF213;
        if (((int)(NativeSupport.raw(6416, v541))) == 0) {
            v32 = Object.lookup();
            return;
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v41 = MethodType.methodType();
            v524 = &aBxes[2];
            v543 = v32.findStatic();
            return;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v32;
            v58 = &aBxes[2];
            v57[1] = v58;
            v57[2] = v55;
            v541 = InternalUtil.invokeMethodHandle();
            v541 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v541);
            v541 = sub_46EF4360ED20(a1, 6416, v63);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self == 0) {
            v66 = env;
            if (NullPointerException.class == 0) {
                v64 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
        }
        v64 = NativeSupport.exceptionOccurred();
        // label LABEL_82:
        v71 = env;
        if (Pl.class == 0) {
            // goto LABEL_303;
        }
        if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
            // goto LABEL_304;
        }
        // goto LABEL_84;
        v538 = NativeSupport.getField(self, v23);
        if (NativeSupport.hasException()) {
            // label LABEL_78:
            v67 = NativeSupport.exceptionOccurred();
            v69 = env;
            if (Pl.class == 0) {
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                // goto LABEL_465;
            }
            // goto LABEL_84;
        }
        if (v21 == 0) {
            // goto LABEL_29;
        }
        if (Set.class == 0) {
            // goto LABEL_171;
        }
        if (self.remove == 0) {
            // goto LABEL_171;
        }
        if (v538 == 0) {
            v170 = env;
            if (NullPointerException.class == 0) {
                v171 = NativeSupport.raw(a1);
                // label LABEL_172:
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_415;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    if ((v171 instanceof Pl) == 0) {
                        // goto LABEL_465;
                    }
                    // label LABEL_124:
                    // label LABEL_125:
                    if (((int)(NativeSupport.raw(6418, v541))) != 0) {
                        // goto LABEL_126;
                    }
                    v134 = Object.lookup();
                    return;
                    v136 = new Class[3];
                    v136[0] = MethodHandles.Lookup.class;
                    v136[1] = String.class;
                    v136[2] = MethodType.class;
                    v143 = MethodType.methodType();
                    return;
                    v527 = &aBxes[2];
                    v134.findStatic();
                    return;
                    v148 = new Class[3];
                    v148[0] = Object.class;
                    v148[1] = Long.TYPE;
                    v148[2] = Long.TYPE;
                    v157 = MethodType.methodType();
                    v159 = new Object[3];
                    v159[0] = v134;
                    v160 = &aBxes[2];
                    v159[1] = v160;
                    v159[2] = v157;
                    v541 = InternalUtil.invokeMethodHandle();
                    v541 = InternalUtil.spreadOf();
                    v165 = NewGlobalRef(v541);
                    // goto LABEL_165;
                }
                // label LABEL_84:
                if (((int)(NativeSupport.raw(6417, v541))) != 0) {
                    // goto LABEL_85;
                }
                // label LABEL_101:
                v88 = NativeSupport.exceptionOccurred();
                // label LABEL_122:
                v71 = env;
                if (Pl.class == 0) {
                    // goto LABEL_303;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_124;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_121;
                }
                v90 = NativeSupport.raw(a1, 3, Class.class, 0);
                v73 = env;
                // label LABEL_121:
                v88 = NativeSupport.raw(a1);
                // goto LABEL_122;
                NativeSupport.raw(a1, v90, 2, v93);
                if (methodType == 0) {
                    // goto LABEL_101;
                }
                v97 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                // goto LABEL_101;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_101;
                }
                v99 = env;
                if (self.findStatic == 0) {
                    v88 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                }
                v525 = NativeSupport.raw(a1, &aBxes[2]);
                v87.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_304;
                }
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Class.class, 0, v525, v97);
                v105 = env;
                NativeSupport.raw(a1, v106, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_120;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_515;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v106[1] = v113;
                v106[2] = Long.TYPE;
                // label LABEL_120:
                // label LABEL_515:
                if ((v117 instanceof Pl) == 0) {
                    v131 = env;
                    // goto LABEL_305;
                }
                // goto LABEL_125;
                v105 = env;
                v482 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                v482[0] = v87;
                v483 = &aBxes[2];
                v482[1] = v483;
                v482[2] = v116;
                v541 = InternalUtil.invokeMethodHandle();
                v541 = InternalUtil.spreadOf();
                v488 = NewGlobalRef(v541);
                v541 = sub_46EF4360ED20(a1, 6417, v488);
                // label LABEL_85:
                v73 = env;
                v74 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v74[0] = v117;
                v80 = Long.valueOf();
                v74[1] = v80;
                v81 = Long.valueOf();
                v74[2] = v81;
                v85 = InternalUtil.invokeSpread();
                if (v85 != 0) {
                    Throw();
                } else {
                    v398 = env;
                    if (NullPointerException.class == 0) {
                        v88 = NativeSupport.raw(a1);
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_101;
                // goto LABEL_121;
                // goto LABEL_120;
                v117 = NativeSupport.raw(a1);
                // goto LABEL_515;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_171:
            v171 = NativeSupport.exceptionOccurred();
            // goto LABEL_172;
        }
        v538 = v85.remove(&0xDD7228C90EDB3248);
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (((int)v538) == 0) {
            return;
        }
        if (self == 0) {
            v249 = env;
            if (NullPointerException.class == 0) {
                v250 = NativeSupport.raw(a1);
                // label LABEL_260:
                v69 = env;
                if ((NativeSupport.raw(a1, v250, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(6419, v541))) == 0) {
                        v303 = Object.lookup();
                        return;
                        v305 = new Class[3];
                        v305[0] = MethodHandles.Lookup.class;
                        v305[1] = String.class;
                        v305[2] = MethodType.class;
                        v312 = MethodType.methodType();
                        return;
                        v531 = &aBxes[2];
                        v303.findStatic();
                        return;
                        v317 = new Class[3];
                        v317[0] = Object.class;
                        v317[1] = Long.TYPE;
                        v317[2] = Long.TYPE;
                        v326 = MethodType.methodType();
                        v328 = new Object[3];
                        v328[0] = v303;
                        v329 = &aBxes[2];
                        v328[1] = v329;
                        v328[2] = v326;
                        v541 = InternalUtil.invokeMethodHandle();
                        v541 = InternalUtil.spreadOf();
                        v334 = NewGlobalRef(v541);
                        v541 = sub_46EF4360ED20(a1, 6419, v334);
                    }
                    v253 = new Object[3];
                    v253[0] = v250;
                    v258 = Long.valueOf();
                    v253[1] = v258;
                    v259 = Long.valueOf();
                    v253[2] = v259;
                    v263 = InternalUtil.invokeSpread();
                    if (v263 == 0) {
                        // label LABEL_420:
                        return;
                    }
                    // label LABEL_463:
                    Throw();
                    return;
                }
                // goto LABEL_465;
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_259;
            }
        }
        // label LABEL_259:
        v250 = NativeSupport.exceptionOccurred();
        // goto LABEL_260;
        // label LABEL_29:
        if (Set.class == 0) {
            v67 = NativeSupport.exceptionOccurred();
            v71 = env;
            if (Pl.class == 0) {
                // goto LABEL_303;
            }
            if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                // goto LABEL_304;
            }
            // label LABEL_181:
            if (((int)(NativeSupport.raw(6420, v541))) != 0) {
                // goto LABEL_182;
            }
            if (Object.class == 0) {
                // goto LABEL_198;
            }
            if (lookup == 0) {
                // goto LABEL_198;
            }
            v194 = Object.lookup();
            // goto LABEL_198;
            v273 = env;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v274 = NativeSupport.raw(a1, 3, Class.class, 0);
            v273 = env;
            // label LABEL_353:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_199;
            NativeSupport.raw(a1, v274, 2, v277);
            if (methodType == 0) {
                // goto LABEL_198;
            }
            v281 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
            // goto LABEL_198;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_198;
            }
            v283 = env;
            if (self.findStatic == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            v529 = NativeSupport.raw(a1, &aBxes[2]);
            v194.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_198:
                v195 = NativeSupport.exceptionOccurred();
                // label LABEL_199:
                v69 = env;
                if (Pl.class == 0) {
                    // goto LABEL_464;
                }
                if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
                    // goto LABEL_465;
                }
                // label LABEL_201:
                // goto LABEL_202;
            }
            if (Pl.class == 0) {
                // goto LABEL_518;
            }
            v289 = env;
            v290 = NativeSupport.raw(a1, 3, Class.class, 0, v529, v281);
            v289 = env;
            NativeSupport.raw(a1, v290, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_324;
            }
            v295 = env;
            if (Long.TYPE == 0) {
                v301 = NativeSupport.raw(a1);
                // goto LABEL_541;
            }
            v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v290[1] = v297;
            v290[2] = Long.TYPE;
            // label LABEL_324:
            // label LABEL_541:
            if ((v301 instanceof Pl) == 0) {
                // goto LABEL_564;
            }
            // label LABEL_202:
            if (((int)(NativeSupport.raw(6421, v541))) != 0) {
                // goto LABEL_203;
            }
            if (Object.class == 0) {
                // goto LABEL_220;
            }
            if (lookup == 0) {
                // goto LABEL_220;
            }
            v212 = Object.lookup();
            // goto LABEL_220;
            v354 = env;
            if (Class.class == 0) {
                // goto LABEL_407;
            }
            v355 = NativeSupport.raw(a1, 3, Class.class, 0);
            v354 = env;
            // label LABEL_407:
            v213 = NativeSupport.raw(a1);
            // goto LABEL_221;
            NativeSupport.raw(a1, v355, 2, v358);
            if (methodType == 0) {
                // goto LABEL_220;
            }
            v362 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            // goto LABEL_220;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_220;
            }
            v364 = env;
            if (self.findStatic == 0) {
                v213 = NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            v532 = NativeSupport.raw(a1, &aBxes[2]);
            v212.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_220:
                v213 = NativeSupport.exceptionOccurred();
                // label LABEL_221:
                v69 = env;
                if (Pl.class == 0) {
                    // goto LABEL_464;
                }
                if ((NativeSupport.raw(a1, v213, Pl.class)) == 0) {
                    // goto LABEL_465;
                }
                // goto LABEL_223;
            }
            v370 = env;
            v371 = NativeSupport.raw(a1, 3, Class.class, 0, v532, v362);
            v370 = env;
            NativeSupport.raw(a1, v371, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_391;
            }
            v376 = env;
            if (Long.TYPE == 0) {
                v382 = NativeSupport.raw(a1);
                // goto LABEL_551;
            }
            v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v371[1] = v378;
            v371[2] = Long.TYPE;
            // label LABEL_391:
            // label LABEL_551:
            if ((v382 instanceof Pl) == 0) {
                // goto LABEL_564;
            }
            // goto LABEL_224;
            v370 = env;
            v506 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
            v506[0] = v212;
            v507 = &aBxes[2];
            v506[1] = v507;
            v506[2] = v381;
            v541 = InternalUtil.invokeMethodHandle();
            v541 = InternalUtil.spreadOf();
            v512 = NewGlobalRef(v541);
            v541 = sub_46EF4360ED20(a1, 6421, v512);
            // label LABEL_203:
            v198 = env;
            v199 = NativeSupport.raw(a1, 3, Object.class, 0);
            v199[0] = v382;
            v205 = Long.valueOf();
            v199[1] = v205;
            v206 = Long.valueOf();
            v199[2] = v206;
            v210 = InternalUtil.invokeSpread();
            if (v210 != 0) {
                Throw();
            } else {
                v492 = env;
                if (NullPointerException.class == 0) {
                    v213 = NativeSupport.raw(a1);
                    // goto LABEL_221;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_220;
            v67 = NativeSupport.raw(a1);
            v71 = env;
            if ((NativeSupport.raw(a1, v67, Pl.class)) != 0) {
                // label LABEL_223:
                // label LABEL_224:
                if (((int)(NativeSupport.raw(6422, v541))) != 0) {
                    // label LABEL_126:
                    v120 = new Object[3];
                    v120[0] = v67;
                    v125 = Long.valueOf();
                    v120[1] = v125;
                    v126 = Long.valueOf();
                    v120[2] = v126;
                    v130 = InternalUtil.invokeSpread();
                    if (v130 == 0) {
                        // goto LABEL_420;
                    }
                    v131 = env;
                    // label LABEL_305:
                    NativeSupport.raw(a1);
                    return;
                }
                v216 = Object.lookup();
                return;
                v218 = new Class[3];
                v218[0] = MethodHandles.Lookup.class;
                v218[1] = String.class;
                v218[2] = MethodType.class;
                v225 = MethodType.methodType();
                return;
                v528 = &aBxes[2];
                v216.findStatic();
                return;
                v230 = new Class[3];
                v230[0] = Object.class;
                v230[1] = Long.TYPE;
                v230[2] = Long.TYPE;
                v239 = MethodType.methodType();
                v241 = new Object[3];
                v241[0] = v216;
                v242 = &aBxes[2];
                v241[1] = v242;
                v241[2] = v239;
                v541 = InternalUtil.invokeMethodHandle();
                v541 = InternalUtil.spreadOf();
                v165 = NewGlobalRef(v541);
                // label LABEL_165:
                v541 = sub_46EF4360ED20(a1, 6422, v165);
                // goto LABEL_126;
            }
            // label LABEL_304:
            v131 = env;
            // goto LABEL_305;
            // label LABEL_303:
            NativeSupport.raw(a1);
            // goto LABEL_304;
            // goto LABEL_391;
            v382 = NativeSupport.raw(a1);
            // goto LABEL_551;
            // label LABEL_518:
            v67 = NativeSupport.exceptionOccurred();
            // goto LABEL_416;
            v289 = env;
            v496 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
            v496[0] = v194;
            v497 = &aBxes[2];
            v496[1] = v497;
            v496[2] = v300;
            v541 = InternalUtil.invokeMethodHandle();
            v541 = InternalUtil.spreadOf();
            v502 = NewGlobalRef(v541);
            v541 = sub_46EF4360ED20(a1, 6420, v502);
            // label LABEL_182:
            v180 = env;
            if (Object.class == 0) {
                v67 = NativeSupport.raw(a1);
                v71 = env;
                if (Pl.class == 0) {
                    // goto LABEL_303;
                }
                if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_201;
            }
            v181 = NativeSupport.raw(a1, 3, Object.class, 0);
            v181[0] = v130;
            v187 = Long.valueOf();
            v181[1] = v187;
            v188 = Long.valueOf();
            v181[2] = v188;
            v192 = InternalUtil.invokeSpread();
            if (v192 != 0) {
                Throw();
            } else {
                v480 = env;
                if (NullPointerException.class == 0) {
                    v195 = NativeSupport.raw(a1);
                    // goto LABEL_199;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_198;
            // goto LABEL_324;
            v301 = NativeSupport.raw(a1);
            // goto LABEL_541;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_178;
        }
        if (v192 == 0) {
            v176 = env;
            if (NullPointerException.class == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_178:
            v177 = NativeSupport.exceptionOccurred();
            // label LABEL_179:
            v69 = env;
            if (Pl.class == 0) {
                // goto LABEL_464;
            }
            if ((NativeSupport.raw(a1, v177, Pl.class)) == 0) {
                // goto LABEL_465;
            }
            // goto LABEL_181;
        }
        v538 = (int)(v192.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v27 = ((int)v538) == 0;
        if (v27) {
            if (v21 == 0) {
                // goto LABEL_282;
            }
            // goto LABEL_277;
            v385 = env;
            if (NullPointerException.class == 0) {
                v386 = NativeSupport.raw(a1);
                // label LABEL_398:
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_415;
                }
                if ((NativeSupport.raw(a1, v386, Pl.class)) == 0) {
                    if ((v386 instanceof Pl) == 0) {
                        // goto LABEL_465;
                    }
                    // goto LABEL_223;
                }
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_277:
            if (self.H != arg0) {
                return;
            }
            // label LABEL_282:
            if (self == 0) {
            }
            if (self.C != 0) {
                v539 = self.C.iterator();
                if (v539 != 0) {
                    v539 = v539.next();
                    if ((v539 instanceof vS) == 0) {
                        // label LABEL_495:
                        // goto LABEL_420;
                    }
                    self.H = v539;
                    // goto LABEL_48;
                    return;
                }
            }
            // goto LABEL_494;
            v386 = NativeSupport.exceptionOccurred();
            // goto LABEL_398;
        }
        if (v21 == 0) {
            // goto LABEL_41;
        }
        if (self == 0) {
            v336 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                v173 = env;
                if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                    if ((v67 instanceof Pl) != 0) {
                        // label LABEL_451:
                        // goto LABEL_452;
                    }
                    // label LABEL_465:
                    Throw(v67);
                    return;
                }
                // goto LABEL_358;
                // label LABEL_415:
                NativeSupport.raw(a1);
                // label LABEL_416:
                // goto LABEL_465;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
        }
        // label LABEL_356:
        v67 = NativeSupport.exceptionOccurred();
        v173 = env;
        if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
            v389 = v67 instanceof Pl;
            // goto LABEL_450;
        }
        // label LABEL_358:
        if (((int)(NativeSupport.raw(6423, v541))) != 0) {
            // goto LABEL_359;
        }
        if (Object.class == 0) {
            // goto LABEL_406;
        }
        if (lookup == 0) {
            // goto LABEL_406;
        }
        v391 = Object.lookup();
        // goto LABEL_406;
        v340 = env;
        if (Class.class == 0) {
            // goto LABEL_447;
        }
        v400 = NativeSupport.raw(a1, 3, Class.class, 0);
        v340 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_447;
        }
        NativeSupport.raw(a1, v400, 0, MethodHandles.Lookup.class);
        v340 = env;
        if (String.class == 0) {
            // goto LABEL_447;
        }
        NativeSupport.raw(a1, v400, 1, String.class);
        v340 = env;
        if (MethodType.class == 0) {
            // goto LABEL_447;
        }
        NativeSupport.raw(a1, v400, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_406;
        }
        v407 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        // goto LABEL_406;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_406;
        }
        v409 = env;
        if (self.findStatic == 0) {
            v392 = NativeSupport.raw(a1);
            // goto LABEL_448;
        }
        v534 = NativeSupport.raw(a1, &aBxes[2]);
        v391.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v415 = env;
        v416 = NativeSupport.raw(a1, 3, Class.class, 0, v534, v407);
        v415 = env;
        NativeSupport.raw(a1, v416, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_446:
            v427 = NativeSupport.exceptionOccurred();
            // goto LABEL_562;
        }
        v421 = env;
        if (Long.TYPE == 0) {
            v427 = NativeSupport.raw(a1);
            // goto LABEL_562;
        }
        v423 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v416[1] = v423;
        v416[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_446;
        }
        v426 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_446;
        }
        v415 = env;
        v515 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
        v515[0] = v391;
        v516 = &aBxes[2];
        v515[1] = v516;
        v515[2] = v426;
        v541 = InternalUtil.invokeMethodHandle();
        v541 = InternalUtil.spreadOf();
        v521 = NewGlobalRef(v541);
        v541 = sub_46EF4360ED20(a1, 6423, v521);
        // label LABEL_359:
        v340 = env;
        v341 = NativeSupport.raw(a1, 3, Object.class, 0);
        v341[0] = v67;
        if (Long.class == 0) {
            // goto LABEL_406;
        }
        if (Long.class == 0) {
            // goto LABEL_406;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_406;
        }
        v347 = Long.valueOf();
        v341[1] = v347;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v348 = Long.valueOf();
        v341[2] = v348;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_406;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_406;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_406;
        }
        v352 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (v352 != 0) {
            Throw();
            // goto LABEL_406;
        }
        v478 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_406;
        // goto LABEL_531;
        // label LABEL_447:
        v392 = NativeSupport.raw(a1);
        // goto LABEL_448;
        // goto LABEL_446;
        v427 = NativeSupport.raw(a1);
        // label LABEL_562:
        if ((v427 instanceof Pl) != 0) {
            // label LABEL_452:
            if (((int)(NativeSupport.raw(6424, v541))) == 0) {
                v442 = Object.lookup();
                return;
                v444 = new Class[3];
                v444[0] = MethodHandles.Lookup.class;
                v444[1] = String.class;
                v444[2] = MethodType.class;
                v451 = MethodType.methodType();
                return;
                v536 = &aBxes[2];
                v442.findStatic();
                return;
                v456 = new Class[3];
                v456[0] = Object.class;
                v456[1] = Long.TYPE;
                v456[2] = Long.TYPE;
                v465 = MethodType.methodType();
                v467 = new Object[3];
                v467[0] = v442;
                v468 = &aBxes[2];
                v467[1] = v468;
                v467[2] = v465;
                v541 = InternalUtil.invokeMethodHandle();
                v541 = InternalUtil.spreadOf();
                v473 = NewGlobalRef(v541);
                v541 = sub_46EF4360ED20(a1, 6424, v473);
            }
            v430 = new Object[3];
            v430[0] = v427;
            v435 = Long.valueOf();
            v430[1] = v435;
            v436 = Long.valueOf();
            v430[2] = v436;
            v440 = InternalUtil.invokeSpread();
            if (v440 != 0) {
                // goto LABEL_463;
            }
            // label LABEL_494:
            // goto LABEL_495;
        }
        // label LABEL_564:
        Throw(v427);
        return;
        // goto LABEL_518;
        // goto LABEL_415;
        if (((int)v440) == 0) {
            // label LABEL_422:
            self.H = 0;
            // goto LABEL_40;
            // goto LABEL_406;
            v478 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_422;
            // label LABEL_406:
            v392 = NativeSupport.exceptionOccurred();
            // goto LABEL_448;
            // label LABEL_531:
            v392 = NativeSupport.raw(a1);
            // label LABEL_448:
            v69 = env;
            v389 = NativeSupport.raw(a1, v392, Pl.class);
            // label LABEL_450:
            if (v389 != 0) {
                // goto LABEL_451;
            }
            // goto LABEL_465;
            // label LABEL_464:
            NativeSupport.raw(a1);
            // goto LABEL_465;
        }
        // label LABEL_40:
        // label LABEL_41:
        v539 = self.W;
        self.m(v539);
        // label LABEL_48:
        return;
        // goto LABEL_494;
    }

    // native EA: 0x46ef4274a370  (()V)
    // lift confidence: low
    public void m() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v43;
            long v46;
            long v52;
            long v53;
            long v57;
            long v59;
            long v61;
            long v67;
            long v69;
            long v75;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v102;
            long v103;
            long v108;
            long v109;
            long v111;
            long v113;
            long v120;
            long v125;
            long v131;
            long v134;
            long v136;
            long v137;
            long v142;
            long v145;
            long v146;
            long v147;
            long v149;
            long v152;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v175;
            long v176;
            long v183;
            long v185;
            long v191;
            long v193;
            long v199;
            long v203;
            long v205;
            long v211;
            long v213;
            long v216;
            long v220;
            long v222;
            long v227;
            long v228;
            long v233;
            long v235;
            long v238;
            long v239;
            long v240;
            long v242;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v260;
            long v262;
            long v269;
            long v271;
            long v276;
            long v277;
            long v282;
            long v284;
            long v287;
            long v288;
            long v291;
            long v296;
            long v297;
            long v301;
            long v304;
            long v306;
            long v313;
            long v318;
            long v327;
            long v329;
            long v330;
            long v335;
            long v337;
            long v342;
            long v343;
            long v348;
            long v352;
            long v353;
            long v358;
            long v362;
            long v364;
            long v371;
            long v376;
            long v381;
            long v384;
            long v386;
            long v387;
            long v392;
            long v397;
            long v402;
            long v403;
            long v407;
            long v409;
            long v414;
            long v415;
            long v422;
            long v423;
            long v427;
            long v428;
            long v434;
            long v435;
            long v439;
            long v441;
            long v442;
            byte v443;
            long v445;
            long v452;
            long v454;
            long v459;
            long v460;
            long v465;
            long v467;
            long v470;
            long v471;
            long v474;
            long v479;
            long v480;
            long v483;
            long v485;
            long v492;
            long v497;
            long v506;
            long v508;
            long v509;
            long v514;
            long v516;
            long v518;
            long v525;
            long v530;
            long v536;
            long v539;
            long v541;
            long v542;
            long v547;
            long v549;
            long v551;
            long v553;
            long v559;
            long v567;
            long v576;
            long v578;
            long v582;
            long v584;
            long v585;
            long v590;
            long v594;
            long v596;
            long v598;
            long v600;
            long v601;
            long v603;
            long v605;
            long v606;
            long v611;
            long v612;
            long v615;
            long v616;
            long v617;

        v7 = xC.bb ^ 0x5D8551172824;
        if (((int)(NativeSupport.raw(6425, v615))) == 0) {
            v111 = Object.lookup();
            return;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v120 = MethodType.methodType();
            v594 = &aBxes[2];
            v616 = v111.findStatic();
            return;
            v125 = new Class[2];
            v131 = GetStaticObjectField(Long.class);
            v125[0] = v131;
            v125[1] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v111;
            v137 = &aBxes[2];
            v136[1] = v137;
            v136[2] = v134;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 6425, v142);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        tv.s();
        if (v19 == 0) {
            // label LABEL_126:
            self.R();
            return;
            // label LABEL_275:
            return;
        }
        if (((int)(NativeSupport.raw(6426, v615))) != 0) {
            // label LABEL_20:
            v25 = env;
            if (Object.class == 0) {
                v147 = NativeSupport.raw(a1);
                v152 = env;
                if (Pl.class == 0) {
                    // goto LABEL_412;
                }
                if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                    if ((v147 instanceof Pl) == 0) {
                        // goto LABEL_436;
                    }
                    // label LABEL_220:
                    // goto LABEL_221;
                }
                // goto LABEL_144;
            }
            v26 = NativeSupport.raw(a1, 3, Object.class, 0);
            v26[0] = v147;
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_138;
            }
            v32 = Long.valueOf();
            v26[1] = v32;
            v33 = Long.valueOf();
            v26[2] = v33;
            if (InternalUtil.class == 0) {
                // goto LABEL_138;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_138;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_138;
            }
            v37 = InternalUtil.invokeSpread();
            v611 = (int)(v37.booleanValue());
            if (((int)v611) == 0) {
                // label LABEL_380:
                v612 = (int)(((int)(v19 >>> 32)) >>> 32);
                v612 = 0;
                v612 = new Object[(int)v612];
                if (v612 != 0) {
                    if (self != 0) {
                        v611 = self.g(v612);
                        if (((int)v611) == 0) {
                            return;
                        }
                        if (((int)(NativeSupport.raw(6434, v615))) == 0) {
                            v516 = Object.lookup();
                            return;
                            v518 = new Class[3];
                            v518[0] = MethodHandles.Lookup.class;
                            v518[1] = String.class;
                            v518[2] = MethodType.class;
                            v525 = MethodType.methodType();
                            return;
                            v606 = &aBxes[2];
                            v616 = v516.findStatic();
                            return;
                            v530 = new Class[2];
                            v536 = GetStaticObjectField(Long.class);
                            v530[0] = v536;
                            v530[1] = Long.TYPE;
                            v539 = MethodType.methodType();
                            v541 = new Object[3];
                            v541[0] = v516;
                            v542 = &aBxes[2];
                            v541[1] = v542;
                            v541[2] = v539;
                            v615 = InternalUtil.invokeMethodHandle();
                            v615 = InternalUtil.spreadOf();
                            v547 = NewGlobalRef(v615);
                            v615 = sub_46EF4360ED20(a1, 6434, v547);
                        }
                        v397 = new Object[2];
                        v402 = Long.valueOf();
                        v397[0] = v402;
                        v403 = Long.valueOf();
                        v397[1] = v403;
                        v407 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(6435, v615))) == 0) {
                            v551 = Object.lookup();
                            return;
                            v553 = new Class[3];
                            v553[0] = MethodHandles.Lookup.class;
                            v553[1] = String.class;
                            v553[2] = MethodType.class;
                            v559 = MethodType.methodType();
                            return;
                            &aBxes[2];
                            v616 = v551.findStatic();
                            v567 = new Class[3];
                            v567[0] = Object.class;
                            v567[1] = Long.TYPE;
                            v567[2] = Long.TYPE;
                            v576 = MethodType.methodType();
                            v578 = new Object[3];
                            v578[0] = v551;
                            v578[1] = "f";
                            v578[2] = v576;
                            v615 = InternalUtil.invokeMethodHandle();
                            v615 = InternalUtil.spreadOf();
                            v582 = NewGlobalRef(v615);
                            v615 = sub_46EF4360ED20(a1, 6435, v582);
                        }
                        v409 = new Object[3];
                        v409[0] = v407;
                        v414 = Long.valueOf();
                        v409[1] = v414;
                        v415 = Long.valueOf();
                        v409[2] = v415;
                        InternalUtil.invokeSpread();
                        // goto LABEL_126;
                    } else {
                        v422 = env;
                        if (NullPointerException.class == 0) {
                            v423 = NativeSupport.raw(a1);
                            // label LABEL_418:
                            v149 = env;
                            if ((NativeSupport.raw(a1, v423, Pl.class)) == 0) {
                                v443 = v423 instanceof Pl;
                                // goto LABEL_464;
                            }
                            // label LABEL_420:
                            if (((int)(NativeSupport.raw(6432, v615))) != 0) {
                                // goto LABEL_421;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_440;
                            }
                            if (lookup == 0) {
                                // goto LABEL_440;
                            }
                            v441 = Object.lookup();
                            // goto LABEL_440;
                            v427 = env;
                            if (Class.class == 0) {
                                // goto LABEL_461;
                            }
                            v445 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v427 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_461;
                            }
                            NativeSupport.raw(a1, v445, 0, MethodHandles.Lookup.class);
                            v427 = env;
                            if (String.class == 0) {
                                // goto LABEL_461;
                            }
                            NativeSupport.raw(a1, v445, 1, String.class);
                            v427 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_461;
                            }
                            NativeSupport.raw(a1, v445, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_440;
                            }
                            v452 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_440;
                            }
                            // goto LABEL_440;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_440;
                            }
                            v454 = env;
                            if (self.findStatic == 0) {
                                v442 = NativeSupport.raw(a1);
                                // goto LABEL_462;
                            }
                            v603 = NativeSupport.raw(a1, &aBxes[2]);
                            v441.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_440;
                            }
                            if (Pl.class == 0) {
                                v147 = NativeSupport.exceptionOccurred();
                                // goto LABEL_435;
                            }
                            v459 = env;
                            v460 = NativeSupport.raw(a1, 3, Class.class, 0, v603, v452);
                            v459 = env;
                            NativeSupport.raw(a1, v460, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_460;
                            }
                            v465 = env;
                            if (Long.TYPE == 0) {
                                v471 = NativeSupport.raw(a1);
                                // goto LABEL_574;
                            }
                            v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v460[1] = v467;
                            v460[2] = Long.TYPE;
                            // label LABEL_460:
                            // label LABEL_574:
                            if ((v471 instanceof Pl) == 0) {
                                // goto LABEL_576;
                            }
                            // label LABEL_466:
                            if (((int)(NativeSupport.raw(6433, v615))) == 0) {
                                v483 = Object.lookup();
                                return;
                                v485 = new Class[3];
                                v485[0] = MethodHandles.Lookup.class;
                                v485[1] = String.class;
                                v485[2] = MethodType.class;
                                v492 = MethodType.methodType();
                                return;
                                v605 = &aBxes[2];
                                v483.findStatic();
                                return;
                                v497 = new Class[3];
                                v497[0] = Object.class;
                                v497[1] = Long.TYPE;
                                v497[2] = Long.TYPE;
                                v506 = MethodType.methodType();
                                v508 = new Object[3];
                                v508[0] = v483;
                                v509 = &aBxes[2];
                                v508[1] = v509;
                                v508[2] = v506;
                                v615 = InternalUtil.invokeMethodHandle();
                                v615 = InternalUtil.spreadOf();
                                v514 = NewGlobalRef(v615);
                                v615 = sub_46EF4360ED20(a1, 6433, v514);
                            }
                            v474 = new Object[3];
                            v474[0] = v471;
                            v479 = Long.valueOf();
                            v474[1] = v479;
                            v480 = Long.valueOf();
                            v474[2] = v480;
                            // goto LABEL_270;
                            v459 = env;
                            v584 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
                            v584[0] = v441;
                            v585 = &aBxes[2];
                            v584[1] = v585;
                            v584[2] = v470;
                            v615 = InternalUtil.invokeMethodHandle();
                            v615 = InternalUtil.spreadOf();
                            v590 = NewGlobalRef(v615);
                            v615 = sub_46EF4360ED20(a1, 6432, v590);
                            // label LABEL_421:
                            v427 = env;
                            v428 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v428[0] = v471;
                            if (Long.class == 0) {
                                // goto LABEL_440;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_440;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_440;
                            }
                            v434 = Long.valueOf();
                            v428[1] = v434;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_440;
                            }
                            v435 = Long.valueOf();
                            v428[2] = v435;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_440;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_440;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_440;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_440;
                            }
                            v439 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_440;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_440;
                            }
                            if (v439 != 0) {
                                Throw();
                                // label LABEL_440:
                                v442 = NativeSupport.exceptionOccurred();
                                // goto LABEL_462;
                            }
                            v549 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_440;
                            v442 = NativeSupport.raw(a1);
                            // label LABEL_462:
                            v173 = env;
                            v443 = NativeSupport.raw(a1, v442, Pl.class);
                            // label LABEL_464:
                            if (v443 == 0) {
                                // goto LABEL_436;
                            }
                            // goto LABEL_465;
                            // label LABEL_503:
                            NativeSupport.raw(a1);
                            // goto LABEL_436;
                            // label LABEL_461:
                            v442 = NativeSupport.raw(a1);
                            // goto LABEL_462;
                            // goto LABEL_460;
                            v471 = NativeSupport.raw(a1);
                            // goto LABEL_574;
                            // label LABEL_434:
                            NativeSupport.raw(a1);
                            // label LABEL_435:
                            // label LABEL_436:
                            Throw(v442);
                            return;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                v423 = NativeSupport.exceptionOccurred();
                // goto LABEL_418;
                v147 = NativeSupport.exceptionOccurred();
                v152 = env;
                if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                    if ((v147 instanceof Pl) == 0) {
                        // goto LABEL_436;
                    }
                    // label LABEL_465:
                    // goto LABEL_466;
                }
                // goto LABEL_420;
                // label LABEL_412:
                NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            if (self == 0) {
                v75 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_579;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
            }
            if (xC.class == 0) {
                // goto LABEL_312;
            }
            if (self.K == 0) {
                // goto LABEL_312;
            }
            v611 = self.K;
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (fR.class == 0) {
                // goto LABEL_312;
            }
            if (fR.class == 0) {
                // goto LABEL_312;
            }
            v43 = env;
            if (fR.c == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, fR.class, fR.c, v611);
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (self == 0) {
                v75 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_579;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_312:
                    v109 = NativeSupport.exceptionOccurred();
                    // goto LABEL_313;
                }
            }
            if (xC.class == 0) {
                // goto LABEL_312;
            }
            if (self.H == 0) {
                // goto LABEL_312;
            }
            self.H = 0;
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (((int)(NativeSupport.raw(6428, v615))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                if (lookup == 0) {
                    // goto LABEL_312;
                }
                v362 = Object.lookup();
                // goto LABEL_312;
                v43 = env;
                if (Class.class == 0) {
                    // goto LABEL_372;
                }
                v364 = NativeSupport.raw(a1, 3, Class.class, 0);
                v43 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_372;
                }
                NativeSupport.raw(a1, v364, 0, MethodHandles.Lookup.class);
                v43 = env;
                if (String.class == 0) {
                    // goto LABEL_372;
                }
                NativeSupport.raw(a1, v364, 1, String.class);
                v43 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_372;
                }
                NativeSupport.raw(a1, v364, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_312;
                }
                v371 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                // goto LABEL_312;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_312;
                }
                v69 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_373;
                }
                v601 = NativeSupport.raw(a1, &aBxes[2]);
                v617 = v362.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                if (GR.class == 0) {
                    // goto LABEL_312;
                }
                v43 = env;
                if (Class.class == 0) {
                    // goto LABEL_372;
                }
                v376 = NativeSupport.raw(a1, 2, Class.class, 0, v601, v371);
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                v75 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_579;
                }
                v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v376[0] = v381;
                v376[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_312;
                }
                v384 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v43 = env;
                if (Object.class == 0) {
                    // goto LABEL_372;
                }
                v386 = NativeSupport.raw(a1, 3, Object.class, 0, v376);
                v386[0] = v362;
                v387 = &aBxes[2];
                v386[1] = v387;
                v386[2] = v384;
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_312;
                }
                v615 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_312;
                }
                v615 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v392 = NewGlobalRef(v615);
                v615 = sub_46EF4360ED20(a1, 6428, v392);
            }
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            v46 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_312;
            }
            if (Long.class == 0) {
                // goto LABEL_312;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_312;
            }
            v52 = Long.valueOf();
            v46[0] = v52;
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            v53 = Long.valueOf();
            v46[1] = v53;
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_312;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_312;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_312;
            }
            v57 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (((int)(NativeSupport.raw(6429, v615))) != 0) {
                // label LABEL_88:
                v43 = env;
                v96 = NativeSupport.raw(a1, 3, Object.class, 0, v46);
                v96[0] = v57;
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_312;
                }
                v102 = Long.valueOf();
                v96[1] = v102;
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v103 = Long.valueOf();
                v96[2] = v103;
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_312;
                }
                InternalUtil.invokeSpread();
                v108 = env;
                if (NativeSupport.hasException()) {
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_313;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_312;
                }
                if (xC.class == 0) {
                    // goto LABEL_312;
                }
                if (self.W == 0) {
                    // goto LABEL_312;
                }
                self.W();
                return;
                // goto LABEL_380;
                // goto LABEL_312;
                v75 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_312;
                // goto LABEL_579;
                // label LABEL_372:
                v109 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            if (Object.class == 0) {
                // goto LABEL_312;
            }
            if (lookup == 0) {
                // goto LABEL_312;
            }
            v59 = Object.lookup();
            // goto LABEL_312;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_372;
            }
            v61 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v43 = env;
            if (String.class == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, v61, 1, String.class);
            v43 = env;
            if (MethodType.class == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, v61, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_312;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            // goto LABEL_312;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_312;
            }
            v69 = env;
            NativeSupport.raw(a1, &aBxes[2]);
            v617 = v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (Void.class == 0) {
                // goto LABEL_312;
            }
            v75 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_579;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_372;
            }
            v77 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, v77, 0, Object.class);
            v75 = env;
            v83 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v77[1] = v83;
            v77[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_312;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            v88 = NativeSupport.raw(a1, 3, Object.class, 0, v77, v67);
            v88[0] = v59;
            v88[1] = "f";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_312;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_312;
            }
            v615 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_312;
            }
            v615 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            v94 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 6429, v94);
            // goto LABEL_88;
            // label LABEL_579:
            v109 = NativeSupport.raw(a1);
            // label LABEL_313:
            v149 = env;
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                if ((v109 instanceof Pl) == 0) {
                    // goto LABEL_436;
                }
                // goto LABEL_261;
            }
            // goto LABEL_163;
            // goto LABEL_434;
            // goto LABEL_312;
            // label LABEL_373:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_313;
            // goto LABEL_133;
            // label LABEL_138:
            v147 = NativeSupport.exceptionOccurred();
            v152 = env;
            if (Pl.class == 0) {
                // goto LABEL_412;
            }
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                if ((v147 instanceof Pl) == 0) {
                    // goto LABEL_436;
                }
                // goto LABEL_163;
            }
            // goto LABEL_144;
            // label LABEL_133:
            v146 = NativeSupport.exceptionOccurred();
            // label LABEL_134:
            v149 = env;
            if (Pl.class == 0) {
                // goto LABEL_434;
            }
            if ((NativeSupport.raw(a1, v146, Pl.class)) == 0) {
                if ((v146 instanceof Pl) == 0) {
                    // goto LABEL_436;
                }
                // goto LABEL_163;
            }
            // label LABEL_144:
            if (((int)(NativeSupport.raw(6427, v615))) != 0) {
                // goto LABEL_145;
            }
            v171 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v213 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            // label LABEL_212:
            v240 = NativeSupport.raw(a1);
            // label LABEL_218:
            v173 = env;
            if (Pl.class == 0) {
                // goto LABEL_503;
            }
            if ((NativeSupport.raw(a1, v240, Pl.class)) == 0) {
                // goto LABEL_436;
            }
            // goto LABEL_220;
            NativeSupport.raw(a1, v213, 2, v216);
            v220 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            v222 = env;
            if (self.findStatic == 0) {
                v240 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v596 = NativeSupport.raw(a1, &aBxes[2]);
            v171.findStatic();
            if (Pl.class == 0) {
                // label LABEL_309:
                v147 = NativeSupport.exceptionOccurred();
                // label LABEL_413:
                // goto LABEL_436;
            }
            v227 = env;
            v228 = NativeSupport.raw(a1, 3, Class.class, 0, v596, v220);
            v227 = env;
            NativeSupport.raw(a1, v228, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_211;
            }
            v233 = env;
            if (Long.TYPE == 0) {
                v239 = NativeSupport.raw(a1);
                // goto LABEL_329;
            }
            v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v228[1] = v235;
            v228[2] = Long.TYPE;
            // label LABEL_211:
            // label LABEL_329:
            if ((v239 instanceof Pl) == 0) {
                // goto LABEL_576;
            }
            // label LABEL_221:
            if (((int)(NativeSupport.raw(6430, v615))) != 0) {
                // goto LABEL_222;
            }
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            if (lookup == 0) {
                // goto LABEL_238;
            }
            v259 = Object.lookup();
            // goto LABEL_238;
            v245 = env;
            if (Class.class == 0) {
                // goto LABEL_258;
            }
            v262 = NativeSupport.raw(a1, 3, Class.class, 0);
            v245 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
            v245 = env;
            if (String.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, v262, 1, String.class);
            v245 = env;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, v262, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_238;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            // goto LABEL_238;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_238;
            }
            v271 = env;
            if (self.findStatic == 0) {
                v260 = NativeSupport.raw(a1);
                // goto LABEL_259;
            }
            v598 = NativeSupport.raw(a1, &aBxes[2]);
            v259.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v276 = env;
            v277 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v269);
            v276 = env;
            NativeSupport.raw(a1, v277, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_257:
                v288 = NativeSupport.exceptionOccurred();
                // goto LABEL_339;
            }
            v282 = env;
            if (Long.TYPE == 0) {
                v288 = NativeSupport.raw(a1);
                // goto LABEL_339;
            }
            v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v277[1] = v284;
            v277[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_257;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            v276 = env;
            v352 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
            v352[0] = v259;
            v353 = &aBxes[2];
            v352[1] = v353;
            v352[2] = v287;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v358 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 6430, v358);
            // label LABEL_222:
            v245 = env;
            v246 = NativeSupport.raw(a1, 3, Object.class, 0);
            v246[0] = v239;
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_238;
            }
            v252 = Long.valueOf();
            v246[1] = v252;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v253 = Long.valueOf();
            v246[2] = v253;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_238;
            }
            v257 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (v257 != 0) {
                Throw();
                // label LABEL_238:
                v260 = NativeSupport.exceptionOccurred();
                // goto LABEL_259;
            }
            v337 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_238;
            v260 = NativeSupport.raw(a1);
            // label LABEL_259:
            v173 = env;
            if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                // goto LABEL_436;
            }
            // label LABEL_261:
            // label LABEL_262:
            if (((int)(NativeSupport.raw(6431, v615))) == 0) {
                v304 = Object.lookup();
                return;
                v306 = new Class[3];
                v306[0] = MethodHandles.Lookup.class;
                v306[1] = String.class;
                v306[2] = MethodType.class;
                v313 = MethodType.methodType();
                return;
                v600 = &aBxes[2];
                v304.findStatic();
                return;
                v318 = new Class[3];
                v318[0] = Object.class;
                v318[1] = Long.TYPE;
                v318[2] = Long.TYPE;
                v327 = MethodType.methodType();
                v329 = new Object[3];
                v329[0] = v304;
                v330 = &aBxes[2];
                v329[1] = v330;
                v329[2] = v327;
                v615 = InternalUtil.invokeMethodHandle();
                v615 = InternalUtil.spreadOf();
                v335 = NewGlobalRef(v615);
                v615 = sub_46EF4360ED20(a1, 6431, v335);
            }
            v291 = new Object[3];
            v291[0] = v260;
            v296 = Long.valueOf();
            v291[1] = v296;
            v297 = Long.valueOf();
            v291[2] = v297;
            // label LABEL_270:
            v301 = InternalUtil.invokeSpread();
            if (v301 != 0) {
                Throw();
                return;
            }
            // goto LABEL_275;
            // goto LABEL_503;
            // label LABEL_258:
            v260 = NativeSupport.raw(a1);
            // goto LABEL_259;
            // goto LABEL_257;
            v288 = NativeSupport.raw(a1);
            // label LABEL_339:
            if ((v288 instanceof Pl) != 0) {
                // goto LABEL_262;
            }
            // label LABEL_576:
            Throw(v288);
            return;
            // goto LABEL_309;
            v227 = env;
            v342 = NativeSupport.raw(a1, 3, Object.class, 0, v228);
            v342[0] = v171;
            v343 = &aBxes[2];
            v342[1] = v343;
            v342[2] = v238;
            v615 = InternalUtil.invokeMethodHandle();
            v615 = InternalUtil.spreadOf();
            v348 = NewGlobalRef(v615);
            v615 = sub_46EF4360ED20(a1, 6427, v348);
            // label LABEL_145:
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Object.class, 0);
            v158[0] = v288;
            v164 = Long.valueOf();
            v158[1] = v164;
            v165 = Long.valueOf();
            v158[2] = v165;
            v169 = InternalUtil.invokeSpread();
            if (v169 != 0) {
                Throw();
            } else {
                v242 = env;
                if (NullPointerException.class == 0) {
                    v240 = NativeSupport.raw(a1);
                    // goto LABEL_218;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_217;
            // goto LABEL_212;
            // goto LABEL_211;
            v239 = NativeSupport.raw(a1);
            // goto LABEL_329;
            // label LABEL_161:
            v147 = NativeSupport.exceptionOccurred();
            v173 = env;
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                // goto LABEL_436;
            }
            // label LABEL_163:
            // goto LABEL_221;
            // goto LABEL_503;
            // label LABEL_217:
            v240 = NativeSupport.exceptionOccurred();
            // goto LABEL_218;
        }
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        if (lookup == 0) {
            // goto LABEL_133;
        }
        v145 = Object.lookup();
        // goto LABEL_133;
        v175 = env;
        v176 = NativeSupport.raw(a1, 3, Class.class, 0);
        v175 = env;
        NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
        v175 = env;
        NativeSupport.raw(a1, v176, 1, String.class);
        v175 = env;
        NativeSupport.raw(a1, v176, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_133;
        }
        v183 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        // goto LABEL_133;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        v185 = env;
        if (self.findStatic == 0) {
            v146 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        NativeSupport.raw(a1, &aBxes[2]);
        v145.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (Boolean.class == 0) {
            // goto LABEL_133;
        }
        v191 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_308;
        }
        v617 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v175 = env;
        if (Class.class == 0) {
            // goto LABEL_192;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0);
        v175 = env;
        if (Object.class == 0) {
            // goto LABEL_192;
        }
        NativeSupport.raw(a1, v193, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_133;
        }
        v191 = env;
        if (Long.TYPE == 0) {
            // label LABEL_308:
            v146 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v193[1] = v199;
        v193[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_133;
        }
        v203 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        v175 = env;
        v205 = NativeSupport.raw(a1, 3, Object.class, 0, v193, v183);
        v205[0] = v145;
        v205[1] = "f";
        v205[2] = v203;
        if (InternalUtil.class == 0) {
            // goto LABEL_133;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_133;
        }
        v615 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_133;
        }
        v615 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        v211 = NewGlobalRef(v615);
        v615 = sub_46EF4360ED20(a1, 6426, v211);
        // goto LABEL_20;
        // label LABEL_192:
        v146 = NativeSupport.raw(a1);
        // goto LABEL_134;
    }

    public boolean L() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public int[] U() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public int[] X() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean g(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef42751270  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void A(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v62;
            long v67;
            long v70;
            long v71;
            long v74;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            byte v90;
            long v92;
            long v93;
            long v95;
            long v98;
            long v102;
            long v104;
            long v109;
            long v110;
            long v115;
            long v117;
            long v120;
            long v121;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v136;
            long v140;
            long v142;
            long v149;
            long v154;
            long v163;
            long v165;
            long v166;
            long v171;
            long v175;
            long v176;
            long v181;
            long v182;
            long v188;
            long v189;
            long v193;
            byte v194;
            long v196;
            long v197;
            long v199;
            long v206;
            long v208;
            long v213;
            long v214;
            long v219;
            long v221;
            long v224;
            long v225;
            long v228;
            long v230;
            long v237;
            long v242;
            long v251;
            long v253;
            long v254;
            long v260;
            long v262;
            long v264;
            long v265;
            long v270;
            long v274;
            long v275;
            long v280;
            long v284;
            long v285;
            long v287;
            long v288;
            long v290;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;

        v295 = 0;
        if (arg0 == 0) {
            // goto LABEL_39;
        }
        if (arg0.length <= 0) {
            // goto LABEL_39;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_39:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_133;
        }
        v294 = arg0[0].longValue();
        v15 = xC.bb ^ v294;
        if (((int)(NativeSupport.raw(6436, v292))) == 0) {
            v36 = Object.lookup();
            return;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v284 = &aBxes[2];
            v296 = v36.findStatic();
            return;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v62 = &aBxes[2];
            v61[1] = v62;
            v61[2] = v59;
            v292 = InternalUtil.invokeMethodHandle();
            v292 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 6436, v67);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // goto LABEL_68;
        }
        if (self == 0) {
            v70 = env;
            if (NullPointerException.class == 0) {
                v71 = NativeSupport.raw(a1);
                // label LABEL_75:
                v74 = env;
                if (Pl.class == 0) {
                    // goto LABEL_184;
                }
                if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
                    v90 = v71 instanceof Pl;
                    // label LABEL_119:
                    if (v90 == 0) {
                        // goto LABEL_245;
                    }
                    // goto LABEL_121;
                }
                if (((int)(NativeSupport.raw(6437, v292))) != 0) {
                    // label LABEL_78:
                    v77 = env;
                    v78 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
                    v78[0] = v71;
                    v84 = Long.valueOf();
                    v78[1] = v84;
                    v85 = Long.valueOf();
                    v78[2] = v85;
                    v89 = InternalUtil.invokeSpread();
                    if (v89 != 0) {
                        Throw();
                    } else {
                        v260 = env;
                        if (NullPointerException.class == 0) {
                            v93 = NativeSupport.raw(a1);
                            // goto LABEL_117;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_95;
                    // goto LABEL_116;
                }
                // label LABEL_95:
                v93 = NativeSupport.exceptionOccurred();
                // label LABEL_117:
                v123 = env;
                if (Pl.class == 0) {
                    // goto LABEL_244;
                }
                v90 = NativeSupport.raw(a1, v93, Pl.class);
                // goto LABEL_119;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_116;
                }
                v95 = NativeSupport.raw(a1, 3, Class.class, 0);
                v77 = env;
                // label LABEL_116:
                v93 = NativeSupport.raw(a1);
                // goto LABEL_117;
                NativeSupport.raw(a1, v95, 2, v98);
                if (methodType == 0) {
                    // goto LABEL_95;
                }
                v102 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                // goto LABEL_95;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_95;
                }
                v104 = env;
                if (self.findStatic == 0) {
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_117;
                }
                v285 = NativeSupport.raw(a1, &aBxes[2]);
                v92.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                if (Pl.class == 0) {
                    // label LABEL_251:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_185;
                }
                v109 = env;
                v110 = NativeSupport.raw(a1, 3, Class.class, 0, v285, v102, MethodHandles.Lookup.class, v292);
                v109 = env;
                NativeSupport.raw(a1, v110, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                v115 = env;
                if (Long.TYPE == 0) {
                    v121 = NativeSupport.raw(a1);
                    // goto LABEL_266;
                }
                v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v110[1] = v117;
                v110[2] = Long.TYPE;
                // label LABEL_115:
                // label LABEL_266:
                if ((v121 instanceof Pl) == 0) {
                    // goto LABEL_279;
                }
                // label LABEL_121:
                if (((int)(NativeSupport.raw(6438, v292))) != 0) {
                    // label LABEL_122:
                    v125 = new Object[3];
                    v125[0] = v121;
                    v130 = Long.valueOf();
                    v125[1] = v130;
                    v131 = Long.valueOf();
                    v125[2] = v131;
                    v135 = InternalUtil.invokeSpread();
                    if (v135 != 0) {
                        v136 = env;
                        // label LABEL_246:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_133:
                    return;
                }
                v140 = Object.lookup();
                return;
                v142 = new Class[3];
                v142[0] = MethodHandles.Lookup.class;
                v142[1] = String.class;
                v142[2] = MethodType.class;
                v149 = MethodType.methodType();
                return;
                v287 = &aBxes[2];
                v140.findStatic();
                return;
                v154 = new Class[3];
                v154[0] = Object.class;
                v154[1] = Long.TYPE;
                v154[2] = Long.TYPE;
                v163 = MethodType.methodType();
                v165 = new Object[3];
                v165[0] = v140;
                v166 = &aBxes[2];
                v165[1] = v166;
                v165[2] = v163;
                v292 = InternalUtil.invokeMethodHandle();
                v292 = InternalUtil.spreadOf();
                v171 = NewGlobalRef(v292);
                // label LABEL_164:
                v292 = sub_46EF4360ED20(a1, 6438, v171);
                // goto LABEL_122;
                v109 = env;
                v264 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
                v264[0] = v92;
                v265 = &aBxes[2];
                v264[1] = v265;
                v264[2] = v120;
                v292 = InternalUtil.invokeMethodHandle();
                v292 = InternalUtil.spreadOf();
                v270 = NewGlobalRef(v292);
                v292 = sub_46EF4360ED20(a1, 6437, v270);
                // goto LABEL_78;
                // goto LABEL_115;
                v121 = NativeSupport.raw(a1);
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        // label LABEL_74:
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
        if (((int)v135) == 0) {
            return;
        }
        v294 = (int)(((int)(v27 >>> 32)) >>> 32);
        v294 = 0;
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        v294 = new Object[(int)v294];
        if (v294 == 0) {
            // goto LABEL_167;
        }
        if (xC.class == 0) {
            // goto LABEL_167;
        }
        if (self.g == 0) {
            // goto LABEL_167;
        }
        if (self == 0) {
            v175 = env;
            if (NullPointerException.class == 0) {
                v176 = NativeSupport.raw(a1);
                // label LABEL_168:
                v74 = env;
                if ((NativeSupport.raw(a1, v176, Pl.class)) == 0) {
                    v194 = v176 instanceof Pl;
                    // goto LABEL_213;
                }
                if (((int)(NativeSupport.raw(6439, v292))) != 0) {
                    // label LABEL_171:
                    v181 = env;
                    v182 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v182[0] = v176;
                    if (Long.class == 0) {
                        // goto LABEL_190;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_190;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_190;
                    }
                    v188 = Long.valueOf();
                    v182[1] = v188;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    v189 = Long.valueOf();
                    v182[2] = v189;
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
                    v193 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    if (v193 != 0) {
                        Throw();
                        // label LABEL_190:
                        v197 = NativeSupport.exceptionOccurred();
                        // goto LABEL_211;
                    }
                    v262 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_190;
                    v197 = NativeSupport.raw(a1);
                    // label LABEL_211:
                    v123 = env;
                    v194 = NativeSupport.raw(a1, v197, Pl.class);
                    // label LABEL_213:
                    if (v194 != 0) {
                        // label LABEL_215:
                        if (((int)(NativeSupport.raw(6440, v292))) != 0) {
                            // goto LABEL_122;
                        }
                        v228 = Object.lookup();
                        return;
                        v230 = new Class[3];
                        v230[0] = MethodHandles.Lookup.class;
                        v230[1] = String.class;
                        v230[2] = MethodType.class;
                        v237 = MethodType.methodType();
                        return;
                        v290 = &aBxes[2];
                        v228.findStatic();
                        return;
                        v242 = new Class[3];
                        v242[0] = Object.class;
                        v242[1] = Long.TYPE;
                        v242[2] = Long.TYPE;
                        v251 = MethodType.methodType();
                        v253 = new Object[3];
                        v253[0] = v228;
                        v254 = &aBxes[2];
                        v253[1] = v254;
                        v253[2] = v251;
                        v292 = InternalUtil.invokeMethodHandle();
                        v292 = InternalUtil.spreadOf();
                        v171 = NewGlobalRef(v292);
                        // goto LABEL_164;
                    }
                    // label LABEL_245:
                    v136 = env;
                    // goto LABEL_246;
                    // label LABEL_244:
                    NativeSupport.raw(a1);
                    // goto LABEL_245;
                    // label LABEL_210:
                    v197 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                if (lookup == 0) {
                    // goto LABEL_190;
                }
                v196 = Object.lookup();
                // goto LABEL_190;
                v181 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v199 = NativeSupport.raw(a1, 3, Class.class, 0);
                v181 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
                v181 = env;
                if (String.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v199, 1, String.class);
                v181 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v199, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_190;
                }
                v206 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                // goto LABEL_190;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                v208 = env;
                if (self.findStatic == 0) {
                    v197 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                v288 = NativeSupport.raw(a1, &aBxes[2]);
                v196.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v213 = env;
                v214 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v206, MethodHandles.Lookup.class, v292);
                v213 = env;
                NativeSupport.raw(a1, v214, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_209:
                    v225 = NativeSupport.exceptionOccurred();
                    // goto LABEL_277;
                }
                v219 = env;
                if (Long.TYPE == 0) {
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_277;
                }
                v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v214[1] = v221;
                v214[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_209;
                }
                v224 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                v213 = env;
                v274 = NativeSupport.raw(a1, 3, Object.class, 0, v214);
                v274[0] = v196;
                v275 = &aBxes[2];
                v274[1] = v275;
                v274[2] = v224;
                v292 = InternalUtil.invokeMethodHandle();
                v292 = InternalUtil.spreadOf();
                v280 = NewGlobalRef(v292);
                v292 = sub_46EF4360ED20(a1, 6439, v280);
                // goto LABEL_171;
                // goto LABEL_209;
                v225 = NativeSupport.raw(a1);
                // label LABEL_277:
                if ((v225 instanceof Pl) != 0) {
                    // goto LABEL_215;
                }
                // label LABEL_279:
                v136 = env;
                // goto LABEL_246;
                // goto LABEL_251;
                // label LABEL_184:
                NativeSupport.raw(a1);
                // label LABEL_185:
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_167:
            v176 = NativeSupport.exceptionOccurred();
            // goto LABEL_168;
        }
        v293 = v225.g(&0x8C7335C9FA826349);
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (((int)v293) == 0) {
            return;
        }
        // label LABEL_68:
        self.R();
        return;
        // goto LABEL_133;
    }

    // native EA: 0x46ef42754410  (()V)
    // lift confidence: low
    protected void R() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v28;
            long v30;
            long v35;
            long v36;
            long v41;
            long v43;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v67;
            long v72;
            long v74;
            long v76;
            long v83;
            long v91;
            long v100;
            long v102;
            long v103;
            long v108;
            long v110;
            long v111;
            long v114;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            byte v130;
            long v132;
            long v133;
            long v136;
            long v139;
            long v143;
            long v145;
            long v150;
            long v151;
            long v156;
            long v158;
            long v161;
            long v162;
            long v164;
            long v166;
            long v171;
            long v172;
            long v176;
            long v177;
            long v180;
            long v182;
            long v189;
            long v194;
            long v203;
            long v205;
            long v206;
            long v211;
            long v214;
            long v216;
            long v217;
            long v222;
            long v226;
            long v227;
            long v229;
            long v232;
            long v233;
            long v234;
            long v235;
            long v238;
            long v239;
            Object[] v240 = new Object[17];

        v7 = xC.bb ^ 0x3B54563405D0;
        if (((int)(NativeSupport.raw(6441, v232))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v226 = &aBxes[2];
            v239 = v41.findStatic();
            return;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v67 = &aBxes[2];
            v66[1] = v67;
            v66[2] = v64;
            v232 = InternalUtil.invokeMethodHandle();
            v232 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(a1, 6441, v72);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // goto LABEL_29;
        }
        v234 = 1;
        v235 = 1;
        v21 = new int[1];
        if (v21 == 0) {
            // goto LABEL_96;
        }
        if (self == 0) {
            v110 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_122:
                v111 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
        }
        if (xC.class == 0) {
            // goto LABEL_96;
        }
        if (self.K == 0) {
            // goto LABEL_96;
        }
        v238 = self.K;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if ((0 >= v21.length) || (0 < 0)) {
            v110 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_96;
            // goto LABEL_122;
        }
        NativeSupport.setIntArrayRegion(v21, 0, 1, stack);
        if (CP1.class == 0) {
            // goto LABEL_96;
        }
        if (CP1.class == 0) {
            // goto LABEL_96;
        }
        v28 = env;
        if (CP1.y == 0) {
            v111 = NativeSupport.raw(a1);
            // label LABEL_97:
            v114 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                    v130 = v111 instanceof Pl;
                    // label LABEL_145:
                    if (v130 != 0) {
                        // label LABEL_147:
                        if (((int)(NativeSupport.raw(6446, v232))) == 0) {
                            v180 = Object.lookup();
                            return;
                            v182 = new Class[3];
                            v182[0] = MethodHandles.Lookup.class;
                            v182[1] = String.class;
                            v182[2] = MethodType.class;
                            v189 = MethodType.methodType();
                            return;
                            v229 = &aBxes[2];
                            v180.findStatic();
                            return;
                            v194 = new Class[3];
                            v194[0] = Object.class;
                            v194[1] = Long.TYPE;
                            v194[2] = Long.TYPE;
                            v203 = MethodType.methodType();
                            v205 = new Object[3];
                            v205[0] = v180;
                            v206 = &aBxes[2];
                            v205[1] = v206;
                            v205[2] = v203;
                            v232 = InternalUtil.invokeMethodHandle();
                            v232 = InternalUtil.spreadOf();
                            v211 = NewGlobalRef(v232);
                            v232 = sub_46EF4360ED20(a1, 6446, v211);
                        }
                        v166 = new Object[3];
                        v166[0] = v111;
                        v171 = Long.valueOf();
                        v166[1] = v171;
                        v172 = Long.valueOf();
                        v166[2] = v172;
                        v176 = InternalUtil.invokeSpread();
                        if (v176 == 0) {
                            return;
                        }
                        v177 = env;
                        // label LABEL_189:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_188:
                    v177 = env;
                    // goto LABEL_189;
                }
                if (((int)(NativeSupport.raw(6443, v232))) != 0) {
                    // label LABEL_100:
                    v117 = env;
                    v118 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                    v118[0] = v111;
                    v124 = Long.valueOf();
                    v118[1] = v124;
                    v125 = Long.valueOf();
                    v118[2] = v125;
                    v129 = InternalUtil.invokeSpread();
                    if (v129 != 0) {
                        Throw();
                    } else {
                        v214 = env;
                        if (NullPointerException.class == 0) {
                            v133 = NativeSupport.raw(a1);
                            // goto LABEL_143;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_119;
                    // goto LABEL_142;
                }
                // label LABEL_119:
                v133 = NativeSupport.exceptionOccurred();
                // label LABEL_143:
                v164 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                v130 = NativeSupport.raw(a1, v133, Pl.class);
                // goto LABEL_145;
                v117 = env;
                if (Class.class == 0) {
                    // goto LABEL_142;
                }
                v136 = NativeSupport.raw(a1, 3, Class.class, 0);
                v117 = env;
                // label LABEL_142:
                v133 = NativeSupport.raw(a1);
                // goto LABEL_143;
                NativeSupport.raw(a1, v136, 2, v139);
                if (methodType == 0) {
                    // goto LABEL_119;
                }
                v143 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v145 = env;
                if (self.findStatic == 0) {
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_143;
                }
                v227 = NativeSupport.raw(a1, &aBxes[2]);
                v132.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v150 = env;
                v151 = NativeSupport.raw(a1, 3, Class.class, 0, v227, v143, MethodHandles.Lookup.class, v232);
                v150 = env;
                NativeSupport.raw(a1, v151, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_141;
                }
                v156 = env;
                if (Long.TYPE == 0) {
                    v162 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v151[1] = v158;
                v151[2] = Long.TYPE;
                // label LABEL_141:
                // label LABEL_207:
                if ((v162 instanceof Pl) == 0) {
                    v177 = env;
                    // goto LABEL_189;
                }
                // goto LABEL_147;
                v150 = env;
                v216 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                v216[0] = v132;
                v217 = &aBxes[2];
                v216[1] = v217;
                v216[2] = v161;
                v232 = InternalUtil.invokeMethodHandle();
                v232 = InternalUtil.spreadOf();
                v222 = NewGlobalRef(v232);
                v232 = sub_46EF4360ED20(a1, 6443, v222);
                // goto LABEL_100;
                // goto LABEL_141;
                v162 = NativeSupport.raw(a1);
                // goto LABEL_207;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_188;
        }
        v233 = NativeSupport.raw(a1, CP1.class, CP1.y, v162);
        if (NativeSupport.hasException()) {
            // label LABEL_96:
            v111 = NativeSupport.exceptionOccurred();
            // goto LABEL_97;
        }
        if (v233 == 0) {
            return;
        }
        // label LABEL_29:
        if (((int)(NativeSupport.raw(6447, v232))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            return;
            &aBxes[2];
            v74.findStatic();
            v91 = new Class[3];
            v91[0] = Object.class;
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v74;
            v103 = &aBxes[2];
            v102[1] = v103;
            v102[2] = v100;
            v232 = InternalUtil.invokeMethodHandle();
            v232 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(a1, 6447, v108);
        }
        v30 = new Object[3];
        v30[0] = self;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42756b80  (()V)
    // lift confidence: medium
    protected void W() {
            long v8;
            long v14;
            long v15;
            long v20;
            long v22;
            long v29;
            long v37;
            long v40;
            long v49;
            long v51;
            long v52;
            long v57;
            long v61;

        if (((int)(NativeSupport.raw(6442, v61))) == 0) {
            v20 = Object.lookup();
            return;
            v22 = new Class[3];
            v22[0] = MethodHandles.Lookup.class;
            v22[1] = String.class;
            v22[2] = MethodType.class;
            v29 = MethodType.methodType();
            &aBxes[2];
            v20.findStatic();
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, Object.class);
            v37[1] = Long.TYPE;
            v37[2] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v20;
            v52 = &aBxes[2];
            v51[1] = v52;
            v51[2] = v49;
            v61 = InternalUtil.invokeMethodHandle();
            v61 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v61);
            v61 = sub_46EF4360ED20(a1, 6442, v57);
        }
        v8 = new Object[3];
        v8[0] = self;
        v14 = Long.valueOf();
        v8[1] = v14;
        v15 = Long.valueOf();
        v8[2] = v15;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef427574b0  ((Z)V)
    // lift confidence: low
    public void m(boolean arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v45;
            long v47;
            long v54;
            long v58;
            long v66;
            long v68;
            long v69;
            long v74;
            long v76;
            long v77;
            long v79;
            long v85;
            long v87;
            long v92;
            long v94;
            long v100;
            long v104;
            long v106;
            long v112;
            long v115;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v134;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v154;
            long v156;
            long v160;
            long v161;
            long v165;
            long v170;
            long v171;
            long v175;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v205;
            long v210;
            long v219;
            long v221;
            long v223;
            long v228;
            long v229;
            long v233;
            long v234;
            long v240;
            long v241;
            long v245;
            long v247;
            long v248;
            byte v249;
            long v251;
            long v252;
            long v257;
            long v261;
            long v268;
            long v270;
            long v275;
            long v276;
            long v281;
            long v283;
            long v286;
            long v287;
            long v290;
            long v292;
            long v299;
            long v304;
            long v313;
            long v315;
            long v316;
            long v322;
            long v324;
            long v325;
            long v330;
            long v333;
            long v335;
            long v337;
            long v338;
            long v340;
            long v342;
            long v343;
            long v344;
            long v347;

        v9 = xC.bb ^ 0x1457D236FFC5;
        if (((int)(NativeSupport.raw(6444, v342))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v333 = &aBxes[2];
            v347 = v45.findStatic();
            return;
            v58 = new Class[2];
            v58[0] = Long.TYPE;
            v58[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v45;
            v69 = &aBxes[2];
            v68[1] = v69;
            v68[2] = v66;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(a1, 6444, v74);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        tv.s();
        if (((int)(NativeSupport.raw(6445, v342))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        if (lookup == 0) {
            // goto LABEL_73;
        }
        v76 = Object.lookup();
        // goto LABEL_73;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_100;
        }
        v79 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_100;
        }
        NativeSupport.raw(a1, v79, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        NativeSupport.raw(a1, v79, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_73;
        }
        v85 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // goto LABEL_73;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_73;
        }
        v87 = env;
        if (self.findStatic == 0) {
            v77 = NativeSupport.raw(a1);
            // goto LABEL_101;
        }
        NativeSupport.raw(a1, &aBxes[2]);
        v76.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Boolean.class == 0) {
            // goto LABEL_73;
        }
        v92 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_203;
        }
        v347 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_100;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        NativeSupport.raw(a1, v94, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_73:
            v77 = NativeSupport.exceptionOccurred();
            // goto LABEL_101;
        }
        v92 = env;
        if (Long.TYPE == 0) {
            // label LABEL_203:
            v77 = NativeSupport.raw(a1);
            // label LABEL_101:
            v115 = env;
            if (Pl.class == 0) {
                // goto LABEL_311;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            if (((int)(NativeSupport.raw(6448, v342))) != 0) {
                // label LABEL_104:
                v117 = env;
                v118 = NativeSupport.raw(a1, 3, Object.class, 0);
                v118[0] = v77;
                v124 = Long.valueOf();
                v118[1] = v124;
                v125 = Long.valueOf();
                v118[2] = v125;
                v129 = InternalUtil.invokeSpread();
                if (v129 != 0) {
                    Throw();
                } else {
                    v219 = env;
                    if (NullPointerException.class == 0) {
                        v132 = NativeSupport.raw(a1);
                        // goto LABEL_141;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_120;
                // goto LABEL_140;
            }
            // label LABEL_120:
            v132 = NativeSupport.exceptionOccurred();
            // label LABEL_141:
            v115 = env;
            if (Pl.class == 0) {
                // goto LABEL_311;
            }
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                // goto LABEL_312;
            }
            // goto LABEL_144;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_140;
            }
            v134 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            // label LABEL_140:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_141;
            NativeSupport.raw(a1, v134, 2, v137);
            if (methodType == 0) {
                // goto LABEL_120;
            }
            v141 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v143 = env;
            if (self.findStatic == 0) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_141;
            }
            v335 = NativeSupport.raw(a1, &aBxes[2]);
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (Pl.class == 0) {
                // label LABEL_275:
                NativeSupport.exceptionOccurred();
                // goto LABEL_276;
            }
            v148 = env;
            v149 = NativeSupport.raw(a1, 3, Class.class, 0, v335, v141, MethodHandles.Lookup.class);
            v148 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_139;
            }
            v154 = env;
            if (Long.TYPE == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_254;
            }
            v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v149[1] = v156;
            v149[2] = Long.TYPE;
            // label LABEL_139:
            // label LABEL_254:
            if ((v161 instanceof Pl) == 0) {
                // goto LABEL_330;
            }
            // label LABEL_144:
            if (((int)(NativeSupport.raw(6472, v342))) != 0) {
                // goto LABEL_145;
            }
            v179 = Object.lookup();
            return;
            v181 = new Class[3];
            v181[0] = MethodHandles.Lookup.class;
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v188 = MethodType.methodType();
            return;
            v337 = &aBxes[2];
            v179.findStatic();
            return;
            v193 = new Class[3];
            v193[0] = Object.class;
            v193[1] = Long.TYPE;
            v193[2] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v179;
            v205 = &aBxes[2];
            v204[1] = v205;
            v204[2] = v202;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v342);
            // goto LABEL_184;
            v148 = env;
            v251 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
            v251[0] = v131;
            v252 = &aBxes[2];
            v251[1] = v252;
            v251[2] = v160;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(a1, 6448, v257);
            // goto LABEL_104;
            // goto LABEL_139;
            v161 = NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v94[1] = v100;
        v94[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_73;
        }
        v104 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        v106 = NativeSupport.raw(a1, 3, Object.class, 0, v94, v85);
        v106[0] = v76;
        v106[1] = "f";
        v106[2] = v104;
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_73;
        }
        v342 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_73;
        }
        v342 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v112 = NewGlobalRef(v342);
        v342 = sub_46EF4360ED20(a1, 6445, v112);
        // label LABEL_19:
        v27 = env;
        if (Object.class == 0) {
            // label LABEL_100:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_101;
        }
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = v161;
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v35 = Long.valueOf();
        v28[2] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_73;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Boolean.class == 0) {
            // goto LABEL_73;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_73;
        }
        v343 = (int)(v39.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (v21 == 0) {
            // label LABEL_188:
            fR.c(v343);
            self.H = 0;
            // label LABEL_196:
            self.W();
            return;
            // goto LABEL_199;
            return;
        }
        if (((int)self) == arg0) {
            return;
        }
        v344 = 0;
        if (Object.class == 0) {
            v221 = NativeSupport.exceptionOccurred();
            v223 = env;
            if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                if ((v221 instanceof Pl) != 0) {
                    // label LABEL_281:
                    // label LABEL_282:
                    if (((int)(NativeSupport.raw(6478, v342))) != 0) {
                        // label LABEL_145:
                        v165 = new Object[3];
                        v165[0] = v221;
                        v170 = Long.valueOf();
                        v165[1] = v170;
                        v171 = Long.valueOf();
                        v165[2] = v171;
                        v175 = InternalUtil.invokeSpread();
                        if (v175 == 0) {
                            // label LABEL_199:
                            return;
                        }
                        v176 = env;
                        // label LABEL_313:
                        NativeSupport.raw(a1);
                        return;
                    }
                    v290 = Object.lookup();
                    return;
                    v292 = new Class[3];
                    v292[0] = MethodHandles.Lookup.class;
                    v292[1] = String.class;
                    v292[2] = MethodType.class;
                    v299 = MethodType.methodType();
                    return;
                    v340 = &aBxes[2];
                    v290.findStatic();
                    return;
                    v304 = new Class[3];
                    v304[0] = Object.class;
                    v304[1] = Long.TYPE;
                    v304[2] = Long.TYPE;
                    v313 = MethodType.methodType();
                    v315 = new Object[3];
                    v315[0] = v290;
                    v316 = &aBxes[2];
                    v315[1] = v316;
                    v315[2] = v313;
                    v342 = InternalUtil.invokeMethodHandle();
                    v342 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v342);
                    // label LABEL_184:
                    v342 = sub_46EF4360ED20(a1, 6478, v210);
                    // goto LABEL_145;
                }
                // label LABEL_312:
                v176 = env;
                // goto LABEL_313;
            }
            // goto LABEL_226;
            // label LABEL_240:
            NativeSupport.raw(a1);
            // label LABEL_276:
            // goto LABEL_312;
        }
        v344 = new Object[0xD0A401F9B9E13F9E];
        if (v344 != 0) {
            if (v175 != 0) {
                v343 = v175.g(v344);
                if (((int)v343) == 0) {
                    return;
                }
                // goto LABEL_196;
            } else {
                v228 = env;
                if (NullPointerException.class == 0) {
                    v229 = NativeSupport.raw(a1);
                    // label LABEL_224:
                    v223 = env;
                    if ((NativeSupport.raw(a1, v229, Pl.class)) == 0) {
                        v249 = v229 instanceof Pl;
                        // goto LABEL_280;
                    }
                    // label LABEL_226:
                    if (((int)(NativeSupport.raw(6475, v342))) != 0) {
                        // goto LABEL_227;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_244;
                    }
                    if (lookup == 0) {
                        // goto LABEL_244;
                    }
                    v247 = Object.lookup();
                    // goto LABEL_244;
                    v233 = env;
                    if (Class.class == 0) {
                        // goto LABEL_277;
                    }
                    v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v233 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_277;
                    }
                    NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                    v233 = env;
                    if (String.class == 0) {
                        // goto LABEL_277;
                    }
                    NativeSupport.raw(a1, v261, 1, String.class);
                    v233 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_277;
                    }
                    NativeSupport.raw(a1, v261, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_244;
                    }
                    v268 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    // goto LABEL_244;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_244;
                    }
                    v270 = env;
                    if (self.findStatic == 0) {
                        v248 = NativeSupport.raw(a1);
                        // goto LABEL_278;
                    }
                    v338 = NativeSupport.raw(a1, &aBxes[2]);
                    v247.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    v275 = env;
                    v276 = NativeSupport.raw(a1, 3, Class.class, 0, v338, v268, MethodHandles.Lookup.class, v342);
                    v275 = env;
                    NativeSupport.raw(a1, v276, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_274:
                        v287 = NativeSupport.exceptionOccurred();
                        // goto LABEL_328;
                    }
                    v281 = env;
                    if (Long.TYPE == 0) {
                        v287 = NativeSupport.raw(a1);
                        // goto LABEL_328;
                    }
                    v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v276[1] = v283;
                    v276[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_274;
                    }
                    v286 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_274;
                    }
                    v275 = env;
                    v324 = NativeSupport.raw(a1, 3, Object.class, 0, v276);
                    v324[0] = v247;
                    v325 = &aBxes[2];
                    v324[1] = v325;
                    v324[2] = v286;
                    v342 = InternalUtil.invokeMethodHandle();
                    v342 = InternalUtil.spreadOf();
                    v330 = NewGlobalRef(v342);
                    v342 = sub_46EF4360ED20(a1, 6475, v330);
                    // label LABEL_227:
                    v233 = env;
                    v234 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v234[0] = v229;
                    if (Long.class == 0) {
                        // goto LABEL_244;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_244;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_244;
                    }
                    v240 = Long.valueOf();
                    v234[1] = v240;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    v241 = Long.valueOf();
                    v234[2] = v241;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_244;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_244;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_244;
                    }
                    v245 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    if (v245 != 0) {
                        Throw();
                        // label LABEL_244:
                        v248 = NativeSupport.exceptionOccurred();
                        // goto LABEL_278;
                    }
                    v322 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_244;
                    v248 = NativeSupport.raw(a1);
                    // label LABEL_278:
                    v115 = env;
                    v249 = NativeSupport.raw(a1, v248, Pl.class);
                    // label LABEL_280:
                    if (v249 != 0) {
                        // goto LABEL_281;
                    }
                    // goto LABEL_312;
                    // label LABEL_311:
                    NativeSupport.raw(a1);
                    // goto LABEL_312;
                    // label LABEL_277:
                    v248 = NativeSupport.raw(a1);
                    // goto LABEL_278;
                    // goto LABEL_274;
                    v287 = NativeSupport.raw(a1);
                    // label LABEL_328:
                    if ((v287 instanceof Pl) != 0) {
                        // goto LABEL_282;
                    }
                    // label LABEL_330:
                    v176 = env;
                    // goto LABEL_313;
                    // goto LABEL_275;
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        v229 = NativeSupport.exceptionOccurred();
        // goto LABEL_224;
        v343 = v287.K;
        // goto LABEL_188;
    }

    // native EA: 0x46ef4275b110  (()V)
    // lift confidence: high
    public void b() {
        if (self != 0) {
            self.m(self.T);
        }
    }

    protected boolean k() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef4275b2a0  (()I)
    // lift confidence: high
    public int t() {
            return self.P;
    }

    // native EA: 0x46ef4275b3a0  (()I)
    // lift confidence: high
    public int O() {
            return self.K;
    }

    // native EA: 0x46ef4275b4a0  (()La/vS;)
    // lift confidence: high
    public vS G() {
            return self.H;
    }

    // native EA: 0x46ef4275b5a0  (()Ljava/util/List;)
    // lift confidence: high
    public List A() {
            return self.e;
    }

    // native EA: 0x46ef4275b6a0  (()Ljava/util/Set;)
    // lift confidence: high
    public Set Q() {
            return self.C;
    }

    // native EA: 0x46ef4275b7a0  (()Z)
    // lift confidence: high
    public boolean q() {
            return (self.W != 0);
    }

    // native EA: 0x46ef4275b8a0  (()Z)
    // lift confidence: high
    public boolean h() {
            return (self.t != 0);
    }

    // native EA: 0x46ef4275b9a0  (()Z)
    // lift confidence: high
    public boolean H() {
            return (self.T != 0);
    }

    // native EA: 0x46ef4275baa0  (()Z)
    // lift confidence: high
    public boolean u() {
            return (self.i != 0);
    }

    public String w() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef4275bba0  (()La/zO;)
    // lift confidence: high
    public zO s() {
            return self.Q;
    }

    // native EA: 0x46ef4275bca0  (()La/iD;)
    // lift confidence: high
    public iD H() {
            return self.B;
    }

    // native EA: 0x46ef4275bda0  ((La/vS;)La/xC;)
    // lift confidence: high
    public xC D(vS arg0) {
            return self.H = arg0;
    }

    public xC r(boolean arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef4275bea0  ((Z)La/xC;)
    // lift confidence: high
    public xC b(boolean arg0) {
            return self.t = arg0;
    }

    // native EA: 0x46ef4275bfa0  ((Z)La/xC;)
    // lift confidence: high
    public xC D(boolean arg0) {
            return self.i = arg0;
    }

    // native EA: 0x46ef4275c0a0  ((Ljava/lang/String;)La/xC;)
    // lift confidence: high
    public xC p(String arg0) {
            return self.Y = arg0;
    }

    // native EA: 0x46ef4275c1a0  ((La/zO;)La/xC;)
    // lift confidence: high
    public xC D(zO arg0) {
            return self.Q = arg0;
    }

    // native EA: 0x46ef4275c2a0  ((La/iD;)La/xC;)
    // lift confidence: high
    public xC O(iD arg0) {
            return self.B = arg0;
    }

    public static void y(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] P() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4275c3a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl b(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4275c3b0  ((JJ)I)
    // lift confidence: low
    private static int i(long arg0, long arg1) {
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
        if (xC.class == 0) {
            // goto LABEL_138;
        }
        if (xC.vb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xC.vb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xC.vb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xC.vb[0] != 0) {
            // goto LABEL_7;
        }
        if (xC.class == 0) {
            // goto LABEL_138;
        }
        if (xC.ub == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xC.ub == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xC.ub.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xC.ub[0] != 0) && ((xC.ub[0] instanceof String) != 0)) {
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
                    v62 = ((-63) + ((v5 >> 35) & 0x7F)) + ((((-63) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xC.ub[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xC.ub[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xC.ub[0].toCharArray();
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
                        if (xC.class == 0) {
                            break;
                        }
                        if (xC.vb == 0) {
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
                        if (xC.vb == 0) {
                            // goto LABEL_135;
                        }
                        xC.vb[(int)v6] = v50;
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

    // native EA: 0x46ef4275d270  (()V)
    // lift confidence: low
    private static void bb() {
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
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            Object[] v137 = new Object[24];
            Object[] v145 = new Object[3];
            Object[] v147 = new Object[4];
            Object[] v149 = new Object[5];
            Object[] v152 = new Object[5];
            Object[] v155 = new Object[8];
            Object[] v158 = new Object[8];
            Object[] v161 = new Object[4];
            Object[] v162 = new Object[6];
            Object[] v164 = new Object[8];
            Object[] v166 = new Object[8];
            Object[] v168 = new Object[6];
            Object[] v169 = new Object[6];
            Object[] v170 = new Object[6];
            Object[] v171 = new Object[11];

        if (((int)(NativeSupport.raw(6449, v135))) != 0) {
            if (xC.ub == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x12002600060026);
            v135 = v35.intern();
            v37 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 6449, v37);
            if (xC.ub == 0) {
                // goto LABEL_70;
            }
        }
        xC.ub[0] = v135;
        if (((int)(NativeSupport.raw(6450, v134))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v134 = v39.intern();
            v41 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 6450, v41);
        }
        xC.ub[1] = v134;
        if (((int)(NativeSupport.raw(6451, v133))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x69006F003C006B);
            v133 = v42.intern();
            v44 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 6451, v44);
        }
        xC.ub[2] = v133;
        if (((int)(NativeSupport.raw(6452, v132))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x6F002600210074);
            v132 = v45.intern();
            v47 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 6452, v47);
        }
        xC.ub[3] = v132;
        if (((int)(NativeSupport.raw(6453, v131))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v131 = v48.intern();
            v50 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 6453, v50);
        }
        xC.ub[4] = v131;
        xC.ub[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(6454, v130))) != 0) {
            if (xC.vb == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v130 = v51.intern();
            v53 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 6454, v53);
            if (xC.vb == 0) {
                // goto LABEL_70;
            }
        }
        xC.vb[5] = v130;
        if (((int)(NativeSupport.raw(6455, v129))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&2162811);
            v129 = v54.intern();
            v56 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 6455, v56);
        }
        xC.ub[6] = v129;
        if (((int)(NativeSupport.raw(6456, v128))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x69004E002A0062);
            v128 = v57.intern();
            v59 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 6456, v59);
        }
        xC.ub[7] = v128;
        if (((int)(NativeSupport.raw(6457, v127))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x46000100160054);
            v127 = v60.intern();
            v62 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 6457, v62);
        }
        xC.ub[8] = v127;
        xC.ub[9] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(6458, v126))) != 0) {
            if (xC.vb != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v126 = v63.intern();
            v65 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 6458, v65);
            if (xC.vb != 0) {
                // label LABEL_48:
                xC.vb[9] = v126;
                if (((int)(NativeSupport.raw(6459, v125))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x70001B00790069);
                    v125 = v66.intern();
                    v68 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 6459, v68);
                }
                xC.ub[10] = v125;
                if (((int)(NativeSupport.raw(6460, v124))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x450003006D0001);
                    v124 = v69.intern();
                    v71 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 6460, v71);
                }
                xC.ub[11] = v124;
                if (((int)(NativeSupport.raw(6461, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v123 = v72.intern();
                    v74 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 6461, v74);
                }
                xC.ub[12] = v123;
                if (((int)(NativeSupport.raw(6462, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v122 = v75.intern();
                    v77 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 6462, v77);
                }
                xC.ub[13] = v122;
                if (((int)(NativeSupport.raw(6463, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v121 = v78.intern();
                    v80 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 6463, v80);
                }
                xC.ub[14] = v121;
                if (((int)(NativeSupport.raw(6464, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v120 = v81.intern();
                    v83 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 6464, v83);
                }
                xC.ub[15] = v120;
                if (((int)(NativeSupport.raw(6465, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v119 = v85.intern();
                    v87 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 6465, v87);
                }
                xC.ub[16] = v119;
                if (((int)(NativeSupport.raw(6466, v118))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v118 = v89.intern();
                    v91 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 6466, v91);
                }
                xC.ub[17] = v118;
                if (((int)(NativeSupport.raw(6467, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v117 = v93.intern();
                    v95 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 6467, v95);
                }
                xC.ub[18] = v117;
                if (((int)(NativeSupport.raw(6468, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v116 = v97.intern();
                    v99 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 6468, v99);
                }
                xC.ub[19] = v116;
                if (((int)(NativeSupport.raw(6469, v115))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v115 = v101.intern();
                    v103 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 6469, v103);
                }
                xC.ub[20] = v115;
                if (((int)(NativeSupport.raw(6470, v114))) != 0) {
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
                    v105 = NativeSupport.newString(stack);
                    v114 = v105.intern();
                    v107 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 6470, v107);
                }
                xC.ub[21] = v114;
                if (((int)(NativeSupport.raw(6471, v113))) != 0) {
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
                    v109 = NativeSupport.newString(stack);
                    v113 = v109.intern();
                    v111 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 6471, v111);
                }
                xC.ub[22] = v113;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef42763e10  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class j(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = xC.i(arg0);
        v54 = v53;
        if (xC.ub == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xC.ub.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xC.ub[0] == 0) || (v15 = xC.ub[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xC.ub[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xC.class == 0) {
            // goto LABEL_41;
        }
        if (xC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xC.vb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xC.class, xC.vb);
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
        if (xC.class == 0) {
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
        if (xC.class == 0) {
            // goto LABEL_41;
        }
        if (xC.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xC.class, xC.ub);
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

    // native EA: 0x46ef4275f890  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field e(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef4276a4c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field f(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (xC.e == 0) {
            // goto LABEL_4;
        }
        v30 = xC.e(arg0);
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
                if (xC.class == 0) {
                    // goto LABEL_4;
                }
                if (xC.f == 0) {
                    // goto LABEL_4;
                }
                v30 = xC.f(v30);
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

    private static Field k(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef4275fd10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method e(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef42760490  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method f(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (xC.e == 0) {
            // goto LABEL_4;
        }
        v37 = xC.e(arg0);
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
                if (xC.class == 0) {
                    // goto LABEL_4;
                }
                if (xC.f == 0) {
                    // goto LABEL_4;
                }
                v37 = xC.f(v37);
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

    // native EA: 0x46ef427608f0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method l(long arg0, long arg1) {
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

        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (xC.i == 0) {
            // goto LABEL_4;
        }
        v315 = xC.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xC.ub == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xC.ub == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xC.ub.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xC.ub[0] == 0) || (v16 = xC.ub[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xC.ub[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xC.ub[0] != 0) {
                v315 = xC.ub[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.vb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.vb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.vb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.vb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.vb[0].substring(v316);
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
        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (xC.j == 0) {
            // goto LABEL_4;
        }
        v315 = xC.j(v315);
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
        if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.vb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.vb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.vb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.vb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.vb[0].substring(v316);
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
                if (xC.class == 0) {
                    // goto LABEL_4;
                }
                if (xC.j == 0) {
                    // goto LABEL_4;
                }
                v315 = xC.j(v315);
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
        if (xC.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xC.e == 0) {
                // goto LABEL_4;
            }
            v315 = xC.e(&AbstractMap.SimpleImmutableEntry.vb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.vb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(6518, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 6518, v105);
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
            if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.vb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xC.j(&0x1012B9B2745EB);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.vb[0].getInterfaces();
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
                            if (xC.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xC.f == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xC.f(v315);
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
                        if (xC.ub == 0) {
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
                        if (xC.ub == 0) {
                            // goto LABEL_289;
                        }
                        xC.ub[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(6519, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 6519, v172);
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
                        if (((int)(NativeSupport.raw(6520, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 6520, v197);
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
                        if (xC.ub[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xC.ub[0].getName();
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
                        if (xC.ub[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xC.ub[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.vb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.vb[0][0];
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
                                if (((int)(NativeSupport.raw(6521, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 6521, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.vb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.vb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.vb[0].toString();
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
                        if (xC.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xC.j == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xC.j(&0x1012B9B2745EB);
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
            if (xC.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.ub == 0) {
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
        if (Class.ub == 0) {
            // goto LABEL_289;
        }
        Class.ub[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef427645f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 197)) > 0x2D) || (, !(_bittest64(&0x282000000001, (int)(v139 + 59))))) {
            if (xC.class == 0) {
                // goto LABEL_18;
            }
            if (xC.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (xC.l == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, xC.class, xC.l, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (xC.ub == 0) {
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
            v139 = NativeSupport.raw(a1, xC.class, xC.ub);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (xC.i == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, xC.class, xC.i, arg4);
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
                                if (v139 == 101) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 102) {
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
        if (xC.class == 0) {
            // goto LABEL_18;
        }
        if (xC.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xC.class, xC.k, arg4);
        v20 = env;
        if (xC.ub == 0) {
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
        v139 = NativeSupport.raw(a1, xC.class, xC.ub);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (xC.i == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, xC.class, xC.i, arg4);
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
                            case 197:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 240:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 242:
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
        if (((int)(NativeSupport.raw(6525, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 6525, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(6526, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 6526, v111);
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
        if (((int)(NativeSupport.raw(6527, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 6527, v114);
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

    // native EA: 0x46ef42766400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = xC.c(arg0);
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

    // native EA: 0x46ef42766a80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite e(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (xC.class == 0) {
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
        if (xC.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(6522, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 6522, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(6523, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 6523, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(6524, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 6524, v79);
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
            super.<init>(v86, xC.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42767c30  (()V)
    // lift confidence: low
    private static void _d979516e6f06a5426d314022f956b4e3() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v40;
            long v44;
            long v46;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v80;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v99;
            long v101;
            long v103;
            long v110;
            long v118;
            long v125;
            long v128;
            long v130;
            long v131;
            long v136;
            long v137;
            long v139;
            int v141;
            long v151;
            long v157;
            long v165;
            long v168;
            long v171;
            long v174;
            long v180;
            int v181;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v205;
            long v209;
            byte v217;
            byte v218;
            byte v219;
            long v222;
            long v224;
            long v225;
            long v226;
            long v232;
            int v233;
            Object[] v235 = new Object[4];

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
            // goto LABEL_198;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Zx == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xC.class == 0) {
            // goto LABEL_4;
        }
        if (xC.bb == 0) {
            // goto LABEL_4;
        }
        xC.bb = odd.Zx(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = xC.bb ^ 0x7F8AB065A766;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (xC.ub == 0) {
            // goto LABEL_4;
        }
        xC.ub = new Object[(int)23];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (xC.vb == 0) {
            // goto LABEL_4;
        }
        xC.vb = new String[(int)23];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xC.bb == 0) {
            // goto LABEL_4;
        }
        xC.bb();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(6528, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v54 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v56[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v205 = &aBxes[2];
            v226 = v54.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Object[3];
            v79[0] = v54;
            v80 = &aBxes[2];
            v79[1] = v80;
            v79[2] = v77;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v85 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 6528, v85);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(6529, v222))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v101 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v103 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v103[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v103[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v103[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v110 = MethodType.methodType();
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
            &aBxes[2];
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v118 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v118[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v125 = GetStaticObjectField(Long.class);
            v118[1] = v125;
            v118[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v130 = new Object[3];
            v130[0] = v101;
            v131 = &aBxes[2];
            v130[1] = v131;
            v130[2] = v128;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v222 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(env, 6529, v136);
        }
        v87 = new Object[3];
        v87[0] = new int[3];
        v92 = Long.valueOf();
        v87[1] = v92;
        v93 = Long.valueOf();
        v87[2] = v93;
        InternalUtil.invokeSpread();
        // label LABEL_39:
        if (((int)(NativeSupport.raw(6530, v225))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v225 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v225);
            v35 = sub_46EF4360ED20(env, 6530, v99);
        }
        v39 = Cipher.getInstance(v35);
        if (((int)(NativeSupport.raw(6531, v224))) != 0) {
        } else {
            __rdtsc();
            v137 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v224 = v137.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v224);
            v40 = sub_46EF4360ED20(env, 6531, v139);
        }
        v44 = new byte[8];
        if (v44 != 0) {
            v46 = HIBYTE(xC.bb);
            v209 = (int)(((int)(v46 >>> 32)) >>> 32);
            v209 = (byte)v46;
            if ((((int)0) >= v44.length) || (((int)0) < 0)) {
                // label LABEL_201:
                // label LABEL_199:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v44, (int)0, 1, v209);
            while (1) {
                v209 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v44 == 0) {
                    break;
                }
                if ((((int)1) >= v44.length) || (((int)1) < 0)) {
                    // goto LABEL_201;
                }
                NativeSupport.setByteArrayRegion(v44, (int)1, 1, v209);
                if (0 >= 0xFF) {
                    v232 = Cipher.getInstance(v35);
                    v233 = SecretKeyFactory.getInstance(v40);
                    SecretKeyFactory.getInstance(v40) = v233;
                } else {
                    v141 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v44 == 0) {
                        break;
                    }
                    super.<init>(v44);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v40)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v151 = new IvParameterSpec();
                    if (v151 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v151 == 0) {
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
                    if (v232 == 0) {
                        break;
                    }
                    v232.init(2, SecretKeyFactory.getInstance(v40).generateSecret(v44), v151);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v157 = new byte[8];
                    if (v157 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_201;
                    }
                    v219 = (int)(SHIBYTE(0x19B7300FF415B47A));
                    NativeSupport.setByteArrayRegion(v157, (int)0, 1, v219);
                    if (((int)1) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_201;
                    }
                    v218 = (int)(SBYTE6(0x19B7300FF415B47A));
                    NativeSupport.setByteArrayRegion(v157, (int)1, 1, v218);
                    if (((int)2) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_201;
                    }
                    v217 = (int)(SBYTE5(0x19B7300FF415B47A));
                    NativeSupport.setByteArrayRegion(v157, (int)2, 1, v217);
                    v165 = (int)(0x19B7300FF415B47A >>> 32);
                    v165 = SBYTE4(0x19B7300FF415B47A);
                    if (((int)3) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)3, 1, v165);
                    v168 = 0x19B7300FF415B47A >> 24;
                    v168 = SBYTE3(0x19B7300FF415B47A);
                    if (((int)4) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)4, 1, v168);
                    v171 = 0x19B7300FF415B47A >> 16;
                    v171 = SBYTE2(0x19B7300FF415B47A);
                    if (((int)5) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)5, 1, v171);
                    v174 = 0x19B7300FF415B47A >> 8;
                    v174 = SBYTE1(0x19B7300FF415B47A);
                    if (((int)6) >= v157.length) {
                        // goto LABEL_201;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)6, 1, v174);
                    if ((((int)7) >= v157.length) || (((int)7) < 0)) {
                        // goto LABEL_201;
                    }
                    NativeSupport.setByteArrayRegion(v157, (int)7, 1, &0x19B7300FF415B47A);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v39 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v180 = v39.doFinal(v157);
                    if ((v39.doFinal(v157)) == 0) {
                        break;
                    }
                    v181 = v39.doFinal(v157).length;
                    if ((((int)0) < v181) && (((int)0) >= 0)) {
                        v182 = GetPrimitiveArrayCritical(v180, 0);
                        ReleasePrimitiveArrayCritical(v180, v182, 2);
                        if ((((int)1) < v180.length) && (((int)1) >= 0)) {
                            v184 = GetPrimitiveArrayCritical(v180, 0);
                            ReleasePrimitiveArrayCritical(v180, v184, 2);
                            if ((((int)2) < v180.length) && (((int)2) >= 0)) {
                                v186 = GetPrimitiveArrayCritical(v180, 0);
                                ReleasePrimitiveArrayCritical(v180, v186, 2);
                                if ((((int)3) < v180.length) && (((int)3) >= 0)) {
                                    v188 = GetPrimitiveArrayCritical(v180, 0);
                                    ReleasePrimitiveArrayCritical(v180, v188, 2);
                                    if ((((int)4) < v180.length) && (((int)4) >= 0)) {
                                        v190 = GetPrimitiveArrayCritical(v180, 0);
                                        ReleasePrimitiveArrayCritical(v180, v190, 2);
                                        if ((((int)5) < v180.length) && (((int)5) >= 0)) {
                                            v192 = GetPrimitiveArrayCritical(v180, 0);
                                            ReleasePrimitiveArrayCritical(v180, v192, 2);
                                            if ((((int)6) < v180.length) && (((int)6) >= 0)) {
                                                v194 = GetPrimitiveArrayCritical(v180, 0);
                                                ReleasePrimitiveArrayCritical(v180, v194, 2);
                                                if ((((int)7) < v180.length) && (((int)7) >= 0)) {
                                                    v196 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v196, 2);
                                                    if ((v141 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    xC.jb = 0x19B7300FF415B47A;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_201;
                }
            }
            // label LABEL_198:
            // goto LABEL_199;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
