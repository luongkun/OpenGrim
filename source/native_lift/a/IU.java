package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/IU
public class IU {

    private tb v; // La/tb;
    private boolean R; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public IU(tb arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b468c50  (()La/tb;)
    // lift confidence: high
     tb C() {
            return self.v;
    }

    // native EA: 0x46ef3b468d50  ((La/y8;)Ljava/lang/Runnable;)
    // lift confidence: low
     Runnable t(y8 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v30;
            long v32;
            long v35;
            long v43;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v73;
            long v89;
            long v93;
            long v94;
            long v96;
            long v99;
            long v107;
            long v112;
            long v118;
            long v121;
            long v127;
            long v129;
            long v130;
            long v133;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            byte v149;
            long v151;
            long v152;
            long v154;
            long v157;
            long v161;
            long v163;
            long v168;
            long v169;
            long v174;
            long v176;
            long v179;
            long v180;
            long v182;
            long v184;
            long v189;
            long v190;
            long v194;
            long v195;
            long v198;
            long v200;
            long v207;
            long v212;
            long v221;
            long v223;
            long v229;
            long v233;
            long v235;
            long v241;
            long v244;
            long v247;
            long v254;
            long v255;
            long v256;
            long v257;
            long v259;
            long v260;

        v9 = IU.a ^ 0x49382D06200F;
        if (((int)(NativeSupport.raw(80591, v254))) == 0) {
            v32 = Object.lookup();
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v32.findStatic();
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v32;
            v62[1] = "X";
            v62[2] = v60;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 80591, v68);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v256 = (int)(v21.booleanValue());
        v257 = v256;
        if (v256 == 0) {
            // goto LABEL_53;
            v129 = env;
            if (NullPointerException.class == 0) {
                v130 = NativeSupport.raw(a1);
                // label LABEL_115:
                v133 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                        v149 = v130 instanceof Pl;
                        // label LABEL_161:
                        if (v149 != 0) {
                            // label LABEL_163:
                            if (((int)(NativeSupport.raw(80595, v254))) == 0) {
                                v198 = Object.lookup();
                                return null;
                                v200 = new Class[3];
                                v200[0] = MethodHandles.Lookup.class;
                                v200[1] = String.class;
                                v200[2] = MethodType.class;
                                v207 = MethodType.methodType();
                                return null;
                                v198.findStatic();
                                return null;
                                v212 = new Class[3];
                                v212[0] = Object.class;
                                v212[1] = Long.TYPE;
                                v212[2] = Long.TYPE;
                                v221 = MethodType.methodType();
                                v223 = new Object[3];
                                v223[0] = v198;
                                v223[1] = "X";
                                v223[2] = v221;
                                v254 = InternalUtil.invokeMethodHandle();
                                v254 = InternalUtil.spreadOf();
                                v229 = NewGlobalRef(v254);
                                v254 = sub_46EF4360ED20(a1, 80595, v229);
                            }
                            v184 = new Object[3];
                            v184[0] = v130;
                            v189 = Long.valueOf();
                            v184[1] = v189;
                            v190 = Long.valueOf();
                            v184[2] = v190;
                            v194 = InternalUtil.invokeSpread();
                            if (v194 == 0) {
                                // goto LABEL_209;
                            }
                            v195 = env;
                            // label LABEL_205:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_204:
                        v195 = env;
                        // goto LABEL_205;
                    }
                    if (((int)(NativeSupport.raw(80592, v254))) != 0) {
                        // label LABEL_118:
                        v136 = env;
                        v137 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v137[0] = v130;
                        v143 = Long.valueOf();
                        v137[1] = v143;
                        v144 = Long.valueOf();
                        v137[2] = v144;
                        v148 = InternalUtil.invokeSpread();
                        if (v148 != 0) {
                            Throw();
                        } else {
                            v233 = env;
                            if (NullPointerException.class == 0) {
                                v152 = NativeSupport.raw(a1);
                                // goto LABEL_159;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_137;
                        // goto LABEL_158;
                    }
                    // label LABEL_137:
                    v152 = NativeSupport.exceptionOccurred();
                    // label LABEL_159:
                    v182 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                    v149 = NativeSupport.raw(a1, v152, Pl.class);
                    // goto LABEL_161;
                    v136 = env;
                    if (Class.class == 0) {
                        // goto LABEL_158;
                    }
                    v154 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v136 = env;
                    // label LABEL_158:
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_159;
                    NativeSupport.raw(a1, v154, 2, v157);
                    if (methodType == 0) {
                        // goto LABEL_137;
                    }
                    v161 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    // goto LABEL_137;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_137;
                    }
                    v163 = env;
                    if (self.findStatic == 0) {
                        v152 = NativeSupport.raw(a1);
                        // goto LABEL_159;
                    }
                    v247 = NativeSupport.raw(a1, aBxes);
                    v151.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    v168 = env;
                    v169 = NativeSupport.raw(a1, 3, Class.class, 0, v247, v161);
                    v168 = env;
                    NativeSupport.raw(a1, v169, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_157;
                    }
                    v174 = env;
                    if (Long.TYPE == 0) {
                        v180 = NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v169[1] = v176;
                    v169[2] = Long.TYPE;
                    // label LABEL_157:
                    // label LABEL_225:
                    if ((v180 instanceof Pl) == 0) {
                        v195 = env;
                        // goto LABEL_205;
                    }
                    // goto LABEL_163;
                    v168 = env;
                    v235 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
                    v235[0] = v151;
                    v235[1] = "X";
                    v235[2] = v179;
                    v254 = InternalUtil.invokeMethodHandle();
                    v254 = InternalUtil.spreadOf();
                    v241 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(a1, 80592, v241);
                    // goto LABEL_118;
                    // goto LABEL_157;
                    v180 = NativeSupport.raw(a1);
                    // goto LABEL_225;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_53:
            v256 = v180.R;
            if (((int)v256) == 0) {
                return null;
            }
            if (self == 0) {
            }
            if (self.v != 0) {
                v256 = self.v.v(arg0);
                if (v256 == 0) {
                    return null;
                }
                // goto LABEL_19;
            }
            // label LABEL_209:
            return null;
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_115;
        }
        // label LABEL_19:
        if (((int)(NativeSupport.raw(80598, v254))) == 0) {
            v73 = Object.lookup();
            new Class[0];
            v255 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = y8.class;
            v89[1] = Object.class;
            v244 = (int)(((int)(v89 >>> 32)) >>> 32);
            v93 = MethodType.methodType();
            v244 = 5;
            v94 = MethodHandleNatives.linkMethodHandleConstant();
            v96 = new Class[0];
            v259 = MethodType.methodType();
            return null;
            v99 = new Class[6];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v99[3] = MethodType.class;
            v99[4] = MethodHandle.class;
            v99[5] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v260 = v73.findStatic();
            return null;
            v112 = new Class[3];
            v112[0] = IU.class;
            v112[1] = y8.class;
            v112[2] = Object.class;
            v118 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v73;
            v121[1] = "run";
            v121[2] = v118;
            v121[3] = v255;
            v121[4] = v94;
            v121[5] = v259;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 80598, v127);
        }
        v26 = new Object[3];
        v26[0] = self;
        v26[1] = arg0;
        v26[2] = v256;
        v30 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b46b9e0  (()V)
    // lift confidence: medium
     void t() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v28;
            long v33;
            long v34;
            long v39;
            long v41;
            long v48;
            long v57;
            long v64;
            long v66;
            long v72;
            long v76;
            long v78;
            long v85;
            long v93;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;

        if (((int)(NativeSupport.raw(80600, v118))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v57 = new Class[2];
            v57[0] = Integer.TYPE;
            v57[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v39;
            v66[1] = "f";
            v66[2] = v64;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 80600, v72);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.R = v22;
        if (((int)(NativeSupport.raw(80603, v118))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            return;
            v76.findStatic();
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, Object.class);
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v76;
            v107[1] = "\u00e0";
            v107[2] = v105;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 80603, v113);
        }
        v28 = new Object[3];
        v28[0] = self.v;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b46ce00  ((La/y8;Ljava/lang/Object;)V)
    // lift confidence: low
    private void lambda$read$0(y8 arg0, Object arg1) {
            long v13;
            long v18;
            long v19;
            long v23;
            int v25;
            long v32;
            long v35;
            long v40;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            byte v67;
            long v70;
            long v73;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            long v90;
            long v91;
            long v92;
            byte v96;
            long v98;
            long v100;
            long v103;
            long v108;
            long v110;
            long v114;
            long v115;
            long v120;
            long v122;
            long v126;
            long v127;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v146;
            long v154;
            long v158;
            long v161;
            long v169;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v191;
            long v197;
            long v198;
            long v200;
            long v203;

        v203 = IU.a ^ 0x6A7748DBDA71;
        v200 = IU.a ^ 0x6A7748DBDA71;
        if (((int)(NativeSupport.raw(80605, v198))) == 0) {
            v197 = Object.lookup();
            return;
            v32 = new Class[3];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v40 = MethodType.methodType();
            v197.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v197;
            v58[1] = "X";
            v58[2] = v56;
            v198 = InternalUtil.invokeMethodHandle();
            v198 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v198);
            v198 = sub_46EF4360ED20(a1, 80605, v64);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = v23.booleanValue();
        v200 = v25;
        if (v25 != 0) {
            // label LABEL_19:
            v200 = arg0.y();
            if (self.v != 0) {
                self.v.B(v200);
                return;
            }
            // goto LABEL_156;
            // label LABEL_63:
            // goto LABEL_19;
        }
        // goto LABEL_58;
        v66 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_58:
        v66 = env;
        v67 = NativeSupport.raw(a1, self, self.R);
        if (v67 == 0) {
            return;
        }
        // goto LABEL_19;
        // goto LABEL_63;
        // goto LABEL_68;
        // label LABEL_69:
        v70 = NativeSupport.raw(a1);
        // label LABEL_70:
        v73 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
            v92 = env;
            // label LABEL_86:
            v96 = NativeSupport.raw(a1, v70, Pl.class);
            // label LABEL_113:
            if (v96 != 0) {
                if (((int)(NativeSupport.raw(80610, v198))) == 0) {
                    v144 = Object.lookup();
                    return;
                    v146 = new Class[3];
                    v146[0] = MethodHandles.Lookup.class;
                    v146[1] = String.class;
                    v146[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return;
                    v144.findStatic();
                    return;
                    v158 = new Class[3];
                    v161 = env;
                    NativeSupport.raw(a1, v158, 0, Object.class);
                    v158[1] = Long.TYPE;
                    v158[2] = Long.TYPE;
                    v169 = MethodType.methodType();
                    v171 = new Object[3];
                    v171[0] = v144;
                    v171[1] = "X";
                    v171[2] = v169;
                    v198 = InternalUtil.invokeMethodHandle();
                    v198 = InternalUtil.spreadOf();
                    v177 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(a1, 80610, v177);
                }
                v131 = new Object[3];
                v131[0] = v70;
                v137 = Long.valueOf();
                v131[1] = v137;
                v138 = Long.valueOf();
                v131[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (v142 == 0) {
                    // label LABEL_156:
                    return;
                }
                // label LABEL_125:
                Throw(v142);
                return;
            }
            // label LABEL_155:
            Throw(v70);
            return;
        }
        if (((int)(NativeSupport.raw(80608, v198))) != 0) {
            // goto LABEL_73;
        }
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        if (lookup == 0) {
            // goto LABEL_90;
        }
        v98 = Object.lookup();
        // goto LABEL_90;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_110;
        }
        v100 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        // label LABEL_110:
        v91 = NativeSupport.raw(a1);
        // goto LABEL_111;
        NativeSupport.raw(a1, v100, 2, v103);
        if (methodType == 0) {
            // goto LABEL_90;
        }
        v108 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        // goto LABEL_90;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_90;
        }
        v110 = env;
        if (self.findStatic == 0) {
            v91 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v191 = NativeSupport.raw(a1, aBxes);
        v98.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Pl.class == 0) {
            v142 = NativeSupport.exceptionOccurred();
            // goto LABEL_125;
        }
        v114 = env;
        v115 = NativeSupport.raw(a1, 3, Class.class, 0, v191, v108);
        v114 = env;
        NativeSupport.raw(a1, v115, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        v120 = env;
        if (Long.TYPE == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v115[1] = v122;
        v115[2] = Long.TYPE;
        // label LABEL_109:
        // label LABEL_175:
        v92 = env;
        // goto LABEL_86;
        v114 = env;
        v182 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
        v182[0] = v98;
        v182[1] = "X";
        v182[2] = v126;
        v198 = InternalUtil.invokeMethodHandle();
        v198 = InternalUtil.spreadOf();
        v188 = NewGlobalRef(v198);
        v198 = sub_46EF4360ED20(a1, 80608, v188);
        // label LABEL_73:
        v76 = env;
        v77 = NativeSupport.raw(a1, 3, Object.class, 0);
        v77[0] = v127;
        v83 = Long.valueOf();
        v77[1] = v83;
        v84 = Long.valueOf();
        v77[2] = v84;
        v88 = InternalUtil.invokeSpread();
        v90 = env;
        if (NativeSupport.hasException()) {
            v91 = NativeSupport.raw(a1);
            // label LABEL_111:
            v129 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_155;
            }
            v96 = NativeSupport.raw(a1, v91, Pl.class);
            // goto LABEL_113;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v88 != 0) {
                Throw(v88);
            } else {
                v180 = env;
                if (NullPointerException.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_111;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_90:
        v91 = NativeSupport.exceptionOccurred();
        // goto LABEL_111;
        // goto LABEL_110;
        // goto LABEL_109;
        v127 = NativeSupport.raw(a1);
        // goto LABEL_175;
        // label LABEL_68:
        v70 = NativeSupport.exceptionOccurred();
        // goto LABEL_70;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b46ee70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b46ee80  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x204B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (IU.c == 0) {
            // goto LABEL_206;
        }
        v158 = IU.c.get(v9);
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
        if (IU.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= IU.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(IU.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(IU.b, v40, 2);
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
        if (IU.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = IU.d.get(v158);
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
            if (((int)(NativeSupport.raw(80615, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 80615, v119);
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
            if (((int)(NativeSupport.raw(80616, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 80616, v125);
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
                        if (((int)(NativeSupport.raw(80617, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x550049002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 80617, v155);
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
            if (IU.class == 0) {
                // goto LABEL_185;
            }
            if (IU.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (IU.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, IU.class, IU.d);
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
        if (IU.c == 0) {
            // goto LABEL_206;
        }
        v158 = IU.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b4712f0  ((IJIIJ)I)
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

    // native EA: 0x46ef3b4713f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = IU.a(v73);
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

    // native EA: 0x46ef3b471ff0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (IU.class == 0) {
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
        if (((int)(NativeSupport.raw(80618, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 80618, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(80619, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 80619, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(80620, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 80620, v86);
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

    // native EA: 0x46ef3b473260  ((JJ)I)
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
        if (IU.class == 0) {
            // goto LABEL_138;
        }
        if (IU.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (IU.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= IU.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (IU.f[0] != 0) {
            // goto LABEL_7;
        }
        if (IU.class == 0) {
            // goto LABEL_138;
        }
        if (IU.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (IU.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= IU.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((IU.e[0] != 0) && ((IU.e[0] instanceof String) != 0)) {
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
                    v62 = ((-14) + ((v5 >> 35) & 0x7F)) + ((((-14) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = IU.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (IU.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = IU.e[0].toCharArray();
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
                        if (IU.class == 0) {
                            break;
                        }
                        if (IU.f == 0) {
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
                        if (IU.f == 0) {
                            // goto LABEL_135;
                        }
                        IU.f[(int)v6] = v50;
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

    // native EA: 0x46ef3b474120  (()V)
    // lift confidence: low
    private static void a() {
            long v29;
            long v31;
            long v33;
            long v35;
            long v36;
            long v38;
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
            long v61;
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            Object[] v85 = new Object[3];
            Object[] v87 = new Object[4];
            Object[] v89 = new Object[4];
            Object[] v90 = new Object[6];
            Object[] v91 = new Object[6];
            Object[] v92 = new Object[13];

        if (((int)(NativeSupport.raw(80621, v70))) != 0) {
            if (IU.e == 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            v29 = NativeSupport.newString(&0x400063000A002C);
            v70 = v29.intern();
            v31 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 80621, v31);
            if (IU.e == 0) {
                // goto LABEL_53;
            }
        }
        IU.e[0] = v70;
        if (((int)(NativeSupport.raw(80622, v69))) != 0) {
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x2E0032005C003F);
            v69 = v33.intern();
            v35 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 80622, v35);
        }
        IU.e[1] = v69;
        if (((int)(NativeSupport.raw(80623, v68))) != 0) {
        } else {
            __rdtsc();
            v36 = NativeSupport.newString(&0x130014001B004E);
            v68 = v36.intern();
            v38 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 80623, v38);
        }
        IU.e[2] = v68;
        IU.e[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(80624, v67))) != 0) {
            if (IU.f == 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v67 = v39.intern();
            v41 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 80624, v41);
            if (IU.f == 0) {
                // goto LABEL_53;
            }
        }
        IU.f[3] = v67;
        if (((int)(NativeSupport.raw(80625, v66))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x10008000D004B);
            v66 = v42.intern();
            v44 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 80625, v44);
        }
        IU.e[4] = v66;
        IU.e[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(80626, v65))) != 0) {
            if (IU.f != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v65 = v45.intern();
            v47 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 80626, v47);
            if (IU.f != 0) {
                // label LABEL_36:
                IU.f[5] = v65;
                if (((int)(NativeSupport.raw(80627, v64))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v64 = v48.intern();
                    v50 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 80627, v50);
                }
                IU.e[6] = v64;
                if (((int)(NativeSupport.raw(80628, v63))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v63 = v51.intern();
                    v53 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 80628, v53);
                }
                IU.e[7] = v63;
                if (((int)(NativeSupport.raw(80629, v62))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v62 = v54.intern();
                    v56 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 80629, v56);
                }
                IU.e[8] = v62;
                if (((int)(NativeSupport.raw(80630, v61))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v61 = v57.intern();
                    v59 = NewGlobalRef(v61);
                    v61 = sub_46EF4360ED20(env, 80630, v59);
                }
                IU.e[9] = v61;
                return;
            }
        }
        // label LABEL_53:
    }

    // native EA: 0x46ef3b4752f0  ((JJ)Ljava/lang/Class;)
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

        v53 = IU.a(arg0);
        v54 = v53;
        if (IU.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= IU.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((IU.e[0] == 0) || (v15 = IU.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((IU.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (IU.class == 0) {
            // goto LABEL_41;
        }
        if (IU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (IU.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, IU.class, IU.f);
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
        if (IU.class == 0) {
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
        if (IU.class == 0) {
            // goto LABEL_41;
        }
        if (IU.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, IU.class, IU.e);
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

    // native EA: 0x46ef3b475ad0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b475f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        v30 = IU.a(arg0);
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
                if (IU.class == 0) {
                    // goto LABEL_4;
                }
                if (IU.b == 0) {
                    // goto LABEL_4;
                }
                v30 = IU.b(v30);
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

    // native EA: 0x46ef3b476330  ((JJ)Ljava/lang/reflect/Field;)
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

        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        v150 = IU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IU.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (IU.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= IU.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (IU.e[0] != 0) {
            v16 = IU.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (IU.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (IU.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < IU.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (IU.f[0] != 0) {
                        v150 = IU.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (IU.f[0] != 0) {
                            v150 = IU.f[0].substring(v151);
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
                            if (IU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (IU.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = IU.b(v150);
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
                            if (IU.f[0] != 0) {
                                v150 = IU.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (IU.f[0] != 0) {
                                    v150 = IU.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (IU.f[0] != 0) {
                                        v150 = IU.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = IU.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (IU.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = IU.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (IU.e == 0) {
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
                                                if (IU.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                IU.e[(int)v151] = v124;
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
                                                        if (IU.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IU.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = IU.b(v150);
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
                                            if (IU.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = IU.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(80631, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 80631, v94);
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
                                                if (((int)(NativeSupport.raw(80632, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 80632, v148);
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
                                            if (IU.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = IU.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = IU.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (IU.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (IU.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = IU.b(&0x1854CED73603F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = IU.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (IU.class == 0) {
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
        v108 = IU.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (IU.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = IU.e[0].getKey();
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

    // native EA: 0x46ef3b478310  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b478a90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        v37 = IU.a(arg0);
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
                if (IU.class == 0) {
                    // goto LABEL_4;
                }
                if (IU.b == 0) {
                    // goto LABEL_4;
                }
                v37 = IU.b(v37);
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

    // native EA: 0x46ef3b478ef0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        v315 = IU.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IU.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (IU.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= IU.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((IU.e[0] == 0) || (v16 = IU.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = IU.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (IU.e[0] != 0) {
                v315 = IU.e[0].getKey();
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
        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.b == 0) {
            // goto LABEL_4;
        }
        v315 = IU.b(v315);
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
                if (IU.class == 0) {
                    // goto LABEL_4;
                }
                if (IU.b == 0) {
                    // goto LABEL_4;
                }
                v315 = IU.b(v315);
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
        if (IU.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (IU.a == 0) {
                // goto LABEL_4;
            }
            v315 = IU.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(80633, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 80633, v105);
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
                v315 = IU.b(&0x1854CED73603F);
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
                            if (IU.class == 0) {
                                // goto LABEL_4;
                            }
                            if (IU.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = IU.b(v315);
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
                        if (IU.e == 0) {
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
                        if (IU.e == 0) {
                            // goto LABEL_289;
                        }
                        IU.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(80634, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 80634, v172);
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
                        if (((int)(NativeSupport.raw(80635, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 80635, v197);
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
                        if (IU.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = IU.e[0].getName();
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
                        if (IU.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = IU.e[0].getName();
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
                                if (((int)(NativeSupport.raw(80636, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 80636, v223);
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
                        if (IU.class == 0) {
                            // goto LABEL_4;
                        }
                        if (IU.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = IU.b(&0x1854CED73603F);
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
            if (IU.class == 0) {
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

    // native EA: 0x46ef3b47c410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x22) || (, !(_bittest64(&0x400008001, (int)(v139 - 65))))) {
            if (((int)v139) != 243) {
                if (IU.class == 0) {
                    // goto LABEL_19;
                }
                if (IU.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (IU.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, IU.class, IU.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (IU.e == 0) {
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
                v139 = NativeSupport.raw(a1, IU.class, IU.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (IU.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, IU.class, IU.a, arg4);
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
                                    if (v139 == 88) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 224) {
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
        if (IU.class == 0) {
            // goto LABEL_19;
        }
        if (IU.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, IU.class, IU.c, arg4);
        v20 = env;
        if (IU.e == 0) {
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
        v139 = NativeSupport.raw(a1, IU.class, IU.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (IU.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, IU.class, IU.a, arg4);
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
                            case 65:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 243:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 80:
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
        if (((int)(NativeSupport.raw(80637, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 80637, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(80638, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 80638, v111);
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
        if (((int)(NativeSupport.raw(80639, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 80639, v114);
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

    // native EA: 0x46ef3b47e220  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = IU.a(arg0);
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

    // native EA: 0x46ef3b47e8a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (IU.class == 0) {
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
        if (IU.class == 0) {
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
        if (((int)(NativeSupport.raw(80640, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 80640, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(80641, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 80641, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(80642, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 80642, v79);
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
            super.<init>(v86, IU.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b47fa50  (()V)
    // lift confidence: low
    private static void _f0a4ba7b66f605b124bf6cd642369280() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v78;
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
            int v110;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            long v123;
            int v124;
            int v126;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            int v154;
            int v156;
            long v165;
            long v172;
            long v173;
            long v174;
            long v175;
            long v192;
            long v193;
            long v194;
            long v195;
            int v217;
            Object[] v218 = new Object[2];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v172 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v172 == 0) {
            // goto LABEL_186;
        }
        v172 = v172.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.zg == 0) {
            // goto LABEL_4;
        }
        v172 = odd.zg(v172);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        IU.a = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 10;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v172 = new Object[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (IU.e == 0) {
            // goto LABEL_4;
        }
        IU.e = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 10;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v172 = new String[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (IU.f == 0) {
            // goto LABEL_4;
        }
        IU.f = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        IU.a();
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
        v174.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_186;
        }
        super.<init>(v174);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IU.class == 0) {
            // goto LABEL_4;
        }
        if (IU.d == 0) {
            // goto LABEL_4;
        }
        IU.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IU.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = IU.a ^ 0x441533B249;
        if (((int)(NativeSupport.raw(80643, v195))) != 0) {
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
            v195 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v195);
            v31 = sub_46EF4360ED20(env, 80643, v51);
        }
        v172 = Cipher.getInstance(v31);
        v173 = (int)(((int)(v172 >>> 32)) >>> 32);
        v173 = 2;
        if (((int)(NativeSupport.raw(80644, v194))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v194 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v194);
            v36 = sub_46EF4360ED20(env, 80644, v54);
        }
        v174.m256i_i64[0] = v36;
        v174.m256i_i64[0] = SecretKeyFactory.getInstance(v174);
        v174.m256i_i32[2] = 8;
        v40 = new byte[8];
        v174.m256i_i64[1] = v40;
        if (v40 != 0) {
            v174.m256i_i64[2] = v40;
            v174.m256i_i32[6] = 0;
            v42 = HIBYTE(IU.a);
            v175 = (int)(((int)(v42 >>> 32)) >>> 32);
            v175 = (byte)v42;
            if ((v174.m256i_i32[6] >= v40.length) || (v174.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_187;
            }
            NativeSupport.setByteArrayRegion(v40, v174.m256i_u32[6], 1, v175);
            while (1) {
                v174.m256i_i64[2] = v174.m256i_i64[1];
                v174.m256i_i32[6] = 1;
                v175 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v174.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v174.m256i_i64[1].length;
                if ((v174.m256i_i32[6] >= v59) || (v174.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                if (0 >= 0xFF) {
                    v217 = *v174.m256i_i8;
                    *v174.m256i_i8 = v217;
                } else {
                    v56 = 0 + 1;
                }
                v174.m256i_i32[4] = ++v46;
                v174.m256i_i32[6] = 8;
                if (8 == 64) {
                    v174.m256i_i64[2] = new DESKeySpec();
                    if (v174.m256i_i64[2] != 0) {
                        *(v174.m256i_u64[2]) = *(v174.m256i_u64[1]);
                        v174.m256i_i64[1] = v174.m256i_i64[3];
                        v174.m256i_i64[2] = v174.m256i_i64[3];
                        v174.m256i_i64[3] = v174.m256i_i64[2];
                        if (v174.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v174.m256i_u64[3]);
                        if (v174.m256i_i64[0] == 0) {
                            break;
                        }
                        v174.m256i_i64[0] = v174.m256i_i64[0].generateSecret(v174.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v174.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v174.m256i_i64[2] = v66;
                            v174.m256i_i32[6] = 8;
                            v174.m256i_i64[3] = new byte[8];
                            if (v174.m256i_i64[3] != 0) {
                                if (v174.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v174.m256i_u64[3]);
                                if (v172 == 0) {
                                    break;
                                }
                                v172.init(v173);
                                v172 = 2;
                                v71 = new long[2];
                                if (v71 != 0) {
                                    v172 = 0;
                                    if (((int)(NativeSupport.raw(80645, v193))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v74 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v193 = v74.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v76 = NewGlobalRef(v193);
                                        v73 = sub_46EF4360ED20(env, 80645, v76);
                                    }
                                    v172 = sub_46EF4360F510(env, v73);
                                    v173 = 0;
                                    v174.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v73 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v73.substring(v173);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(80646, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v192 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v192);
                                            v83 = sub_46EF4360ED20(env, 80646, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v172.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v173 = 0;
                                        v174.m256i_i64[0] = v172;
                                        v174.m256i_i32[2] = 0;
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (v174.m256i_i32[2] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[0] = *(v90 + v174.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v172, v90, 2);
                                        v174.m256i_i64[0] = ((long)v174.m256i_u32[0]) << 56;
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i32[4] = 1;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v92 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v92, 2);
                                        v174.m256i_i64[2] = 2;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 48;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v94 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v94, 2);
                                        v174.m256i_i64[2] = 3;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 40;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v96 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v96, 2);
                                        v174.m256i_i64[2] = 4;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 32;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v98 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v98, 2);
                                        v174.m256i_i64[2] = 5;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i32[2] << 24);
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v100 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v100, 2);
                                        v174.m256i_i64[2] = 6;
                                        v174.m256i_i64[0] = v174.m256i_u8[8] << 16;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v102 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v102, 2);
                                        v174.m256i_i64[2] = 7;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i16[4] << 8);
                                        v174.m256i_i64[1] = v172;
                                        if ((v174.m256i_i32[4] >= v172.length) || (v174.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v104 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v104, 2);
                                        v174.m256i_i64[0] = v174.m256i_u8[8];
                                        v174.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v174.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v174.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v174.m256i_i64[2] = v106;
                                        v174.m256i_i32[6] = 0;
                                        v175 = (int)(SHIBYTE(v174.m256i_u64[1]));
                                        if (v174.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v174.m256i_u32[6], 1, v175, String.class);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v175 = (int)(SBYTE6(v174.m256i_u64[1]));
                                        v110 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 2;
                                        v175 = (int)(SBYTE5(v174.m256i_u64[1]));
                                        v112 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v112) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 3;
                                        v114 = (int)(v174.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v174.m256i_u64[1]);
                                        v115 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v115) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v114);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 4;
                                        v117 = v174.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v174.m256i_u64[1]);
                                        v118 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v118) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v117);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 5;
                                        v120 = v174.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v174.m256i_u64[1]);
                                        v121 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v121) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v120);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 6;
                                        v123 = v174.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v174.m256i_u64[1]);
                                        v124 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v124) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v123);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 7;
                                        v175 = (int)(((int)(v174.m256i_u64[1] >>> 32)) >>> 32);
                                        v175 = (byte)v174.m256i_u64[1];
                                        v126 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v126) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v174.m256i_i64[1] = v174.m256i_i64[1].doFinal(v174.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v174.m256i_i32[4] = 0;
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v130 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[4] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[2] = *(v131 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v131, 2);
                                        v174.m256i_i64[1] = ((long)v174.m256i_u32[2]) << 56;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v132 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v133 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v133, 2);
                                        v174.m256i_i64[3] = 2;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 48;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v134 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v135 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v135, 2);
                                        v174.m256i_i64[3] = 3;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 40;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v136 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v137 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v137, 2);
                                        v174.m256i_i64[3] = 4;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 32;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v138 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v139 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v139, 2);
                                        v174.m256i_i64[3] = 5;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i32[4] << 24);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v140 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v141 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v141, 2);
                                        v174.m256i_i64[3] = 6;
                                        v174.m256i_i64[1] = v174.m256i_u8[16] << 16;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v142 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v142) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v143 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v143, 2);
                                        v174.m256i_i64[3] = 7;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i16[8] << 8);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v144 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v144) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v145 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v145, 2);
                                        v174.m256i_i64[3] = 255;
                                        v174.m256i_i64[1] = v174.m256i_u8[16];
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v146 = v56 + 1;
                                        if ((v56 + 1) < 0x100) {
        }
                                        if (v71 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if ((((int)v173) >= v71.length) || (((int)v173) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v71, (int)v173, 1, v174.m256i_i64[0], Cipher.class);
                                        v172 = 8;
                                        v173 = v172;
                                        if (8 >= v172) {
                                            IU.b = v71;
                                            v165 = new ConcurrentHashMap();
                                            if (v165 != 0) {
                                                if (v165 == 0) {
                                                    // goto LABEL_186;
                                                }
                                                super.<init>();
                                                IU.c = v165;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v173 = 8;
                                        v156 = 8 + 8;
                                        v174.m256i_i32[0] = 8 + 8;
                                        v78 = 0 + 1;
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
            // label LABEL_186:
            // label LABEL_187:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
