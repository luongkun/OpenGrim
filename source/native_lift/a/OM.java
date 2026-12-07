package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/OM
public class OM {

    private h u; // La/h;
    private Mf v; // La/Mf;
    private th I; // La/th;
    private MO i; // La/MO;
    private C0A Z; // La/C0A;
    private static boolean Y; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public OM(th arg0, MO arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e384220  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture N() {
            long v8;
            long v12;
            long v16;
            long v20;
            long v23;
            long v27;
            long v31;
            long v35;
            long v43;
            long v59;
            long v65;
            long v66;
            long v71;
            long v76;
            long v79;
            long v86;
            long v92;
            long v98;
            long v102;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v129;
            long v135;
            long v137;
            long v141;
            long v150;
            long v152;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;

        v8 = OM.a ^ 0x6DD00723FE9D;
        v155 = OM.a ^ 0x6DD00723FE9D;
        if (self.I == 0) {
            // goto LABEL_47;
        }
        v154 = self.I.I();
        if (((int)(NativeSupport.raw(71703, v150))) == 0) {
            v43 = Object.lookup();
            new Class[0];
            v158 = MethodType.methodType();
            v59 = new Class[1];
            v59[0] = Long.TYPE;
            v65 = MethodType.methodType();
            v66 = MethodHandleNatives.linkMethodHandleConstant();
            v71 = new Class[0];
            v152 = MethodType.methodType();
            v76 = new Class[6];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v76[3] = MethodType.class;
            v76[4] = MethodHandle.class;
            v76[5] = MethodType.class;
            v86 = MethodType.methodType();
            v43.findStatic();
            return null;
            v92 = new Class[2];
            v92[0] = OM.class;
            v92[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v102 = new Object[6];
            v102[0] = v43;
            v102[1] = "run";
            v102[2] = v98;
            v102[3] = v158;
            v102[4] = v66;
            v102[5] = v152;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 71703, v108);
        }
        v12 = new Object[2];
        v12[0] = self;
        v16 = Long.valueOf();
        v12[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v154 == 0) {
            // label LABEL_47:
            return null;
        }
        v154 = v154.thenRun(v20);
        v155 = 2844;
        v157 = OM.a ^ 0x31C897FC7E81;
        v156 = OM.a ^ 0x4D015DE06B9C6822;
        if (((int)(NativeSupport.raw(71704, v150))) == 0) {
            v110 = Object.lookup();
            return null;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return null;
            v158 = v110.findStatic();
            return null;
            v124 = new Class[2];
            v129 = env;
            NativeSupport.raw(a1, v124, 0, Integer.TYPE);
            v124[1] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v110;
            v137[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v137[2] = v135;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 71704, v141);
        }
        v23 = new Object[2];
        v27 = Integer.valueOf();
        v23[0] = v27;
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v155 = ol.B(v35);
        if (v154 != 0) {
            v154 = v154.exceptionally(v155);
            return null;
        }
        // goto LABEL_47;
    }

    // native EA: 0x46ef3e385d00  ((J)V)
    // lift confidence: low
    private void j(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v82;
            long v83;
            long v86;
            long v88;
            long v93;
            long v94;
            long v98;
            long v99;
            long v103;
            long v105;
            long v112;
            long v117;
            long v126;
            long v128;
            long v134;
            long v139;
            long v140;
            long v141;
            long v142;

        v9 = OM.a ^ arg0;
        if (((int)(NativeSupport.raw(71702, v139))) == 0) {
            v40 = Object.lookup();
            return;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00d8";
            v68[2] = v66;
            v139 = InternalUtil.invokeMethodHandle();
            v139 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(a1, 71702, v74);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v140 = (int)(v21.booleanValue());
        if (self.i == 0) {
            // goto LABEL_110;
        }
        v141 = self.i.B();
        v141 = v140;
        if ((v140 != 0) || (v141 != 0)) {
            if (v141 == 0) {
                // goto LABEL_110;
            }
            v140 = v141.t();
            if (self.v != 0) {
                v141 = self.v.F();
                if (self == 0) {
                }
                if (self.v != 0) {
                    v142 = self.v.L();
                    v140 = Pb.l(v140);
                    if ((v140 instanceof h) == 0) {
                        // goto LABEL_111;
                    }
                    if (v9 <= 0) {
                        return;
                    }
                    if (v140 == 0) {
                        return;
                    }
                    // goto LABEL_52;
                    v82 = env;
                    if (NullPointerException.class == 0) {
                        v83 = NativeSupport.raw(a1);
                        // label LABEL_96:
                        v86 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v83, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(71710, v139))) == 0) {
                                    v103 = Object.lookup();
                                    return;
                                    v105 = new Class[3];
                                    v105[0] = MethodHandles.Lookup.class;
                                    v105[1] = String.class;
                                    v105[2] = MethodType.class;
                                    v112 = MethodType.methodType();
                                    return;
                                    v103.findStatic();
                                    return;
                                    v117 = new Class[3];
                                    v117[0] = Object.class;
                                    v117[1] = Long.TYPE;
                                    v117[2] = Long.TYPE;
                                    v126 = MethodType.methodType();
                                    v128 = new Object[3];
                                    v128[0] = v103;
                                    v128[1] = "\u00d8";
                                    v128[2] = v126;
                                    v139 = InternalUtil.invokeMethodHandle();
                                    v139 = InternalUtil.spreadOf();
                                    v134 = NewGlobalRef(v139);
                                    v139 = sub_46EF4360ED20(a1, 71710, v134);
                                }
                                v88 = new Object[3];
                                v88[0] = v83;
                                v93 = Long.valueOf();
                                v88[1] = v93;
                                v94 = Long.valueOf();
                                v88[2] = v94;
                                v98 = InternalUtil.invokeSpread();
                                if (v98 != 0) {
                                    v99 = env;
                                    // label LABEL_115:
                                    NativeSupport.raw(a1);
                                    return;
                                }
                                // goto LABEL_110;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        v99 = env;
                        // goto LABEL_115;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_52:
                    v98.u = 0xFE9BD3C024CB180C;
                    return;
                    v83 = NativeSupport.exceptionOccurred();
                    // goto LABEL_96;
                }
            }
            // label LABEL_110:
            // label LABEL_111:
        }
    }

    // native EA: 0x46ef3e387670  ((La/h;)V)
    // lift confidence: high
    public void V(h arg0) {
        self.u = arg0;
    }

    // native EA: 0x46ef3e387770  ((La/h;)Z)
    // lift confidence: low
    public boolean z(h arg0) {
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
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v92;
            long v99;
            long v101;
            long v106;
            long v107;
            long v112;
            long v114;
            long v117;
            long v118;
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
            long v169;
            long v170;
            long v172;
            long v175;
            long v178;
            long v184;
            long v187;
            long v192;
            long v193;
            long v195;

        v9 = OM.a ^ 0x7A801330F36F;
        if (((int)(NativeSupport.raw(71706, v195))) == 0) {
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
            v58[1] = "\u00d8";
            v58[2] = v56;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 71706, v64);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v192 = (int)(v21.booleanValue());
        return false;
        if (self == 0) {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // goto LABEL_61;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
        }
        // label LABEL_60:
        v67 = NativeSupport.exceptionOccurred();
        // label LABEL_61:
        v70 = env;
        if (Pl.class == 0) {
            // goto LABEL_131;
        }
        if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
            // goto LABEL_132;
        }
        // goto LABEL_63;
        v193 = v192;
        if (v192 != 0) {
            // label LABEL_23:
            v192 = self.L();
            if (v192 != 0) {
                v192 = v192.containsValue(arg0);
                return false;
            }
            // goto LABEL_162;
        }
        if (Mf.class == 0) {
            // goto LABEL_166;
        }
        if (self.F == 0) {
            // goto LABEL_166;
        }
        if (v192 == 0) {
            // goto LABEL_164;
        }
        v192 = v192.F();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (List.class == 0) {
            // goto LABEL_166;
        }
        if (self.contains == 0) {
            // goto LABEL_166;
        }
        if (v192 == 0) {
            // label LABEL_164:
            v169 = env;
            if (NullPointerException.class == 0) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_166:
            v170 = NativeSupport.exceptionOccurred();
            // label LABEL_167:
            v172 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_172;
            }
            if ((NativeSupport.raw(a1, v170, Pl.class)) == 0) {
                if ((v170 instanceof Pl) == 0) {
                    // goto LABEL_132;
                }
                // goto LABEL_118;
            }
            // label LABEL_63:
            if (((int)(NativeSupport.raw(71708, v195))) != 0) {
                // goto LABEL_64;
            }
            if (Object.class == 0) {
                // goto LABEL_80;
            }
            if (lookup == 0) {
                // goto LABEL_80;
            }
            v86 = Object.lookup();
            // goto LABEL_80;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v92 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
            v72 = env;
            if (String.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v92, 1, String.class);
            v72 = env;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v92, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_80;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v101 = env;
            if (self.findStatic == 0) {
                v87 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            v187 = NativeSupport.raw(a1, "c");
            v86.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v106 = env;
            v107 = NativeSupport.raw(a1, 3, Class.class, 0, v187, v99);
            v106 = env;
            NativeSupport.raw(a1, v107, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            v112 = env;
            if (Long.TYPE == 0) {
                v118 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v107[1] = v114;
            v107[2] = Long.TYPE;
            // label LABEL_114:
            // label LABEL_191:
            if ((v118 instanceof Pl) == 0) {
                v132 = env;
                // goto LABEL_133;
            }
            // goto LABEL_119;
            v106 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
            v178[0] = v86;
            v178[1] = "\u00d8";
            v178[2] = v117;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 71708, v184);
            // label LABEL_64:
            v72 = env;
            v73 = NativeSupport.raw(a1, 3, Object.class, 0);
            v73[0] = v118;
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_80;
            }
            v79 = Long.valueOf();
            v73[1] = v79;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v80 = Long.valueOf();
            v73[2] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_80;
            }
            v84 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (v84 != 0) {
                Throw();
                // label LABEL_80:
                v87 = NativeSupport.exceptionOccurred();
                // goto LABEL_116;
            }
            v175 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_80;
            v87 = NativeSupport.raw(a1);
            // label LABEL_116:
            v70 = env;
            if ((NativeSupport.raw(a1, v87, Pl.class)) != 0) {
                // label LABEL_118:
                // label LABEL_119:
                if (((int)(NativeSupport.raw(71709, v195))) == 0) {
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
                    v160[1] = "\u00d8";
                    v160[2] = v158;
                    v195 = InternalUtil.invokeMethodHandle();
                    v195 = InternalUtil.spreadOf();
                    v166 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(a1, 71709, v166);
                }
                v121 = new Object[3];
                v121[0] = v87;
                v126 = Long.valueOf();
                v121[1] = v126;
                v127 = Long.valueOf();
                v121[2] = v127;
                v131 = InternalUtil.invokeSpread();
                if (v131 == 0) {
                    // label LABEL_162:
                    return false;
                }
                v132 = env;
                // label LABEL_133:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_132:
            v132 = env;
            // goto LABEL_133;
            // label LABEL_131:
            NativeSupport.raw(a1);
            // goto LABEL_132;
            // label LABEL_115:
            v87 = NativeSupport.raw(a1);
            // goto LABEL_116;
            // goto LABEL_114;
            v118 = NativeSupport.raw(a1);
            // goto LABEL_191;
            NativeSupport.exceptionOccurred();
            // label LABEL_172:
            // goto LABEL_132;
        }
        v192 = v131.contains(&0xCD18D8D6D8E72B8F);
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (((int)v192) == 0) {
            // goto LABEL_23;
        }
    }

    // native EA: 0x46ef3e3899a0  ((La/h;)La/h;)
    // lift confidence: low
    public h o(h arg0) {
            long v10;
            long v12;
            long v13;
            long v20;
            long v22;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v38;
            long v41;
            long v43;
            long v50;
            long v55;
            long v64;
            long v66;
            long v72;
            double v79;
            long v88;
            long v89;
            long v90;
            long v98;
            long v99;
            long v107;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;

        v10 = OM.a ^ 0x689B57A1D1E;
        v109 = OM.a ^ 0x689B57A1D1E;
        v12 = env;
        if (h.class == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_27;
        }
        v13 = NativeSupport.raw(a1, h.class);
        if (v13 == 0) {
            // goto LABEL_26;
        }
        if (h.class == 0) {
            // goto LABEL_26;
        }
        if (self.F == 0) {
            // goto LABEL_26;
        }
        if (arg0 == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                v20 = NativeSupport.raw(a1);
                // label LABEL_27:
                v25 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v20, Pl.class)) != 0) {
                        v110 = OM.a ^ 0x20BFF649B41C;
                        if (((int)(NativeSupport.raw(71721, v107))) == 0) {
                            v41 = Object.lookup();
                            return null;
                            v43 = new Class[3];
                            v43[0] = MethodHandles.Lookup.class;
                            v43[1] = String.class;
                            v43[2] = MethodType.class;
                            v50 = MethodType.methodType();
                            return null;
                            v41.findStatic();
                            return null;
                            v55 = new Class[3];
                            v55[0] = Object.class;
                            v55[1] = Long.TYPE;
                            v55[2] = Long.TYPE;
                            v64 = MethodType.methodType();
                            v66 = new Object[3];
                            v66[0] = v41;
                            v66[1] = "\u00d8";
                            v66[2] = v64;
                            v107 = InternalUtil.invokeMethodHandle();
                            v107 = InternalUtil.spreadOf();
                            v72 = NewGlobalRef(v107);
                            v107 = sub_46EF4360ED20(a1, 71721, v72);
                        }
                        v27 = new Object[3];
                        v27[0] = v20;
                        v32 = Long.valueOf();
                        v27[1] = v32;
                        v33 = Long.valueOf();
                        v27[2] = v33;
                        v37 = InternalUtil.invokeSpread();
                        if (v37 == 0) {
                            // goto LABEL_141;
                        }
                        v38 = env;
                        // label LABEL_43:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v38 = env;
                // goto LABEL_43;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_27;
        }
        v110 = v110.F();
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (v110 == 0) {
            // goto LABEL_74;
        }
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v110 = arg0.F();
        v111 = arg0.F();
        if (v111 == 0) {
            // label LABEL_141:
            return null;
        }
        v111 = jni_558(a1);
        v110 = Arrays.copyOf(v110);
        // label LABEL_74:
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v111 = arg0.l();
        if (v111 == 0) {
            // goto LABEL_141;
        }
        v111 = v111.x();
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v112 = arg0.C();
        if (v112 == 0) {
            // goto LABEL_141;
        }
        v112 = v112.x();
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v113 = (int)(arg0.N());
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v79 = arg0.L();
        v114 = (int)v79;
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v115 = (int)(arg0.r());
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v116 = (int)(arg0.c());
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v117 = (int)(arg0.g());
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        return null;
        v88 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        v89 = arg0.W();
        v90 = arg0.W();
        if ((arg0.W()) == 0) {
            // goto LABEL_141;
        }
        v90[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_141;
        }
        v118 = self.M(arg0.W());
        if (arg0 == 0) {
            // goto LABEL_141;
        }
        v10[0] = /*value unresolved*/ null;
        v98 = arg0.T();
        v99 = arg0.T();
        if ((arg0.T()) == 0) {
            // goto LABEL_141;
        }
        v99[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_141;
        }
        if (0x8A6B82E93D9E6CFC != 0) {
            super.<init>(v110);
            return null;
        }
        // goto LABEL_141;
    }

    // native EA: 0x46ef3e38b420  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture Q(int[] arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v30;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v79;
            long v80;
            long v84;
            long v87;
            long v89;
            long v96;
            long v101;
            long v104;
            long v112;
            long v114;
            long v120;
            long v121;
            long v123;
            long v125;
            long v127;
            long v132;
            long v133;
            long v137;
            long v138;
            long v141;
            long v143;
            long v150;
            long v155;
            long v164;
            long v166;
            long v172;
            long v173;
            long v175;
            long v177;
            long v184;
            long v189;
            long v192;
            long v198;
            long v202;
            long v204;
            long v210;
            long v214;
            long v218;
            long v221;
            long v222;
            long v228;
            long v229;
            long v233;
            long v243;
            long v249;
            long v250;
            long v251;
            long v262;
            long v273;
            long v277;
            long v278;
            long v282;
            long v284;
            long v287;
            long v295;
            long v301;
            long v304;
            long v309;
            long v315;
            long v317;
            long v321;
            long v325;
            long v328;
            long v330;
            long v337;
            long v342;
            long v352;
            long v354;
            long v358;
            long v360;
            long v364;
            long v368;
            long v372;
            long v378;
            long v379;
            long v381;
            long v388;
            long v390;
            long v394;
            long v399;
            long v401;
            long v404;
            long v406;
            long v412;
            long v416;
            long v421;
            long v422;
            long v426;
            long v428;
            long v430;
            long v437;
            long v442;
            long v451;
            long v453;
            long v459;
            long v466;
            long v470;
            long v475;
            long v476;
            long v478;
            long v479;
            long v480;
            long v483;
            long v484;
            long v485;
            long v486;
            long v488;

        v10 = OM.a ^ 0x1AAC7259D4FE;
        if (((int)(NativeSupport.raw(71712, v475))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00d8";
            v66[2] = v64;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 71712, v72);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v476 = (int)(v22.booleanValue());
        if ((v476 == 0) && (arg0 == 0)) {
            if (((int)(NativeSupport.raw(71714, v483))) != 0) {
                // goto LABEL_21;
            }
            v121 = NativeSupport.newString(0);
            v483 = v121.intern();
            v173 = NewGlobalRef(v483);
            v25 = sub_46EF4360ED20(a1, 71714, v173);
            // goto LABEL_21;
            v123 = NativeSupport.exceptionOccurred();
            v125 = env;
            if (Pl.class == 0) {
                // goto LABEL_391;
            }
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                // goto LABEL_392;
            }
            if (((int)(NativeSupport.raw(71715, v475))) == 0) {
                v141 = Object.lookup();
                return null;
                v143 = new Class[3];
                v143[0] = MethodHandles.Lookup.class;
                v143[1] = String.class;
                v143[2] = MethodType.class;
                v150 = MethodType.methodType();
                return null;
                v141.findStatic();
                return null;
                v155 = new Class[3];
                v155[0] = Object.class;
                v155[1] = Long.TYPE;
                v155[2] = Long.TYPE;
                v164 = MethodType.methodType();
                v166 = new Object[3];
                v166[0] = v141;
                v166[1] = "\u00d8";
                v166[2] = v164;
                v475 = InternalUtil.invokeMethodHandle();
                v475 = InternalUtil.spreadOf();
                v172 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 71715, v172);
            }
            v127 = new Object[3];
            v127[0] = v123;
            v132 = Long.valueOf();
            v127[1] = v132;
            v133 = Long.valueOf();
            v127[2] = v133;
            v137 = InternalUtil.invokeSpread();
            if (v137 != 0) {
                // label LABEL_117:
                v138 = env;
                // label LABEL_393:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_184:
            // goto LABEL_185;
        }
        if (((int)(NativeSupport.raw(71716, v475))) == 0) {
            v87 = Object.lookup();
            return null;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v96 = MethodType.methodType();
            return null;
            v87.findStatic();
            return null;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            v101[1] = Long.TYPE;
            v101[2] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v87;
            v114[1] = "\u00d8";
            v114[2] = v112;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 71716, v120);
        }
        v74 = new Object[3];
        v74[0] = v137;
        v79 = Long.valueOf();
        v74[1] = v79;
        v80 = Long.valueOf();
        v74[2] = v80;
        v84 = InternalUtil.invokeSpread();
        if (v84 == 0) {
            // goto LABEL_184;
        }
        v476 = v84.trim();
        // label LABEL_21:
        v476 = v476;
        if (((int)(NativeSupport.raw(71717, v475))) == 0) {
            v175 = Object.lookup();
            return null;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            return null;
            v479 = v175.findStatic();
            return null;
            v189 = new Class[4];
            v189[0] = Object.class;
            v192 = env;
            NativeSupport.raw(a1, v189, 1, Object.class);
            v198 = GetStaticObjectField(Long.class);
            v189[2] = v198;
            v189[3] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v175;
            v204[1] = "\u00c2";
            v204[2] = v202;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 71717, v210);
        }
        v30 = new Object[4];
        v30[0] = Pb.a();
        v30[1] = v476;
        v35 = Long.valueOf();
        v30[2] = v35;
        v36 = Long.valueOf();
        v30[3] = v36;
        v214 = InternalUtil.invokeSpread();
        if (((int)v476) != 0) {
            // goto LABEL_180;
        }
        if (v214 != 0) {
            if (((int)(NativeSupport.raw(71719, v475))) != 0) {
                // goto LABEL_188;
            }
            if (Object.class == 0) {
                // goto LABEL_349;
            }
            if (lookup == 0) {
                // goto LABEL_349;
            }
            v378 = Object.lookup();
            // goto LABEL_349;
            v221 = env;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v381 = NativeSupport.raw(a1, 3, Class.class, 0);
            v221 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v381, 0, MethodHandles.Lookup.class);
            v221 = env;
            if (String.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v381, 1, String.class);
            v221 = env;
            if (MethodType.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v381, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_349;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            // goto LABEL_349;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_349;
            }
            v390 = env;
            if (self.findStatic != 0) {
                v470 = NativeSupport.raw(a1, "c");
                v378.findStatic();
                // goto LABEL_349;
                v221 = env;
                if (Class.class == 0) {
                    // goto LABEL_375;
                }
                v394 = NativeSupport.raw(a1, 3, Class.class, 0, v470, v388);
                v221 = env;
                if (Object.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v394, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                v399 = env;
                v401 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v394[1] = v401;
                v394[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_349;
                }
                v404 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                v221 = env;
                if (Object.class == 0) {
                    // goto LABEL_375;
                }
                v406 = NativeSupport.raw(a1, 3, Object.class, 0, v394);
                v406[0] = v378;
                v406[1] = "\u00d8";
                v406[2] = v404;
                if (InternalUtil.class == 0) {
                    // goto LABEL_349;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_349;
                }
                v475 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_349;
                }
                v475 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                v412 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 71719, v412);
                // label LABEL_188:
                v221 = env;
                v222 = NativeSupport.raw(a1, 3, Object.class, 0, v30);
                v222[0] = v214;
                v228 = Long.valueOf();
                v222[1] = v228;
                v229 = Long.valueOf();
                v222[2] = v229;
                v233 = InternalUtil.invokeSpread();
                v221 = env;
                NativeSupport.raw(a1, sm.class, sm.o, v233);
                // label LABEL_180:
                v218 = CompletableFuture.completedFuture(&0);
                // label LABEL_183:
                return null;
                // goto LABEL_349;
                // goto LABEL_375;
                // label LABEL_349:
                v379 = NativeSupport.exceptionOccurred();
                // goto LABEL_376;
                // label LABEL_375:
                v379 = NativeSupport.raw(a1);
                // goto LABEL_376;
                v379 = NativeSupport.raw(a1);
            } else {
                v379 = NativeSupport.raw(a1);
            }
            // label LABEL_376:
            v125 = env;
            if ((NativeSupport.raw(a1, v379, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(71720, v475))) == 0) {
                    v428 = Object.lookup();
                    return null;
                    v430 = new Class[3];
                    v430[0] = MethodHandles.Lookup.class;
                    v430[1] = String.class;
                    v430[2] = MethodType.class;
                    v437 = MethodType.methodType();
                    return null;
                    v428.findStatic();
                    return null;
                    v442 = new Class[3];
                    v442[0] = Object.class;
                    v442[1] = Long.TYPE;
                    v442[2] = Long.TYPE;
                    v451 = MethodType.methodType();
                    v453 = new Object[3];
                    v453[0] = v428;
                    v453[1] = "\u00d8";
                    v453[2] = v451;
                    v475 = InternalUtil.invokeMethodHandle();
                    v475 = InternalUtil.spreadOf();
                    v459 = NewGlobalRef(v475);
                    v475 = sub_46EF4360ED20(a1, 71720, v459);
                }
                v416 = new Object[3];
                v416[0] = v379;
                v421 = Long.valueOf();
                v416[1] = v421;
                v422 = Long.valueOf();
                v416[2] = v422;
                v426 = InternalUtil.invokeSpread();
                if (v426 == 0) {
                    // goto LABEL_389;
                }
                // goto LABEL_117;
            }
            // label LABEL_392:
            v138 = env;
            // goto LABEL_393;
            // label LABEL_391:
            NativeSupport.raw(a1);
            // goto LABEL_392;
        }
        return null;
        v478 = 1;
        if (v476 == 0) {
            // goto LABEL_389;
        }
        v476[0] = /*value unresolved*/ null;
        v243 = Long.valueOf(OM.a ^ 0x4377D0D6BB6B);
        // [invalid target] OM.a ^ 0x4377D0D6BB6B[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_389;
        }
        v249 = Long.valueOf(OM.a ^ 0x76D32D983CB1);
        // [invalid target] OM.a ^ 0x76D32D983CB1[0] = /*value unresolved*/ null;
        v250 = self.q(OM.a ^ 0x4377D0D6BB6B);
        v251 = self.q(OM.a ^ 0x4377D0D6BB6B);
        // [invalid target] if ((self.q(OM.a ^ 0x4377D0D6BB6B)) == 0) {
            // goto LABEL_389;
        }
        v251[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_389;
        }
        v476 = self.p(self.q(OM.a ^ 0x4377D0D6BB6B));
        if (v476 != 0) {
            if (self.I != 0) {
                v476 = self.I.p(v476.Z());
                if (((int)(NativeSupport.raw(71722, v475))) == 0) {
                    v484 = Object.lookup();
                    v262 = new Class[1];
                    v262[0] = Object.class;
                    v488 = MethodType.methodType();
                    return null;
                    v273 = new Class[2];
                    v277 = env;
                    v278 = NativeSupport.raw(a1, Long.class);
                    v273[0] = v278;
                    v273[1] = L6.class;
                    v466 = (int)(((int)(v273 >>> 32)) >>> 32);
                    v282 = MethodType.methodType();
                    v466 = 5;
                    v486 = MethodHandleNatives.linkMethodHandleConstant();
                    v284 = new Class[1];
                    v284[0] = L6.class;
                    v485 = MethodType.methodType();
                    return null;
                    v287 = new Class[6];
                    v287[0] = MethodHandles.Lookup.class;
                    v287[1] = String.class;
                    v287[2] = MethodType.class;
                    v287[3] = MethodType.class;
                    v287[4] = MethodHandle.class;
                    v287[5] = MethodType.class;
                    v295 = MethodType.methodType();
                    return null;
                    v484 = v484.findStatic();
                    return null;
                    v301 = new Class[2];
                    v301[0] = OM.class;
                    v301[1] = Long.TYPE;
                    v304 = MethodType.methodType();
                    v309 = new Object[6];
                    v309[0] = v484;
                    v309[1] = "apply";
                    v309[2] = v304;
                    v309[3] = v488;
                    v309[4] = v486;
                    v309[5] = v485;
                    v475 = InternalUtil.invokeMethodHandle();
                    v475 = InternalUtil.spreadOf();
                    v315 = NewGlobalRef(v475);
                    v475 = sub_46EF4360ED20(a1, 71722, v315);
                }
                v317 = new Object[2];
                v317[0] = self;
                v321 = Long.valueOf();
                v317[1] = v321;
                v325 = InternalUtil.invokeSpread();
                if (v476 != 0) {
                    v476 = v476.thenApply(v325);
                    if (((int)(NativeSupport.raw(71723, v475))) == 0) {
                        v328 = Object.lookup();
                        return null;
                        v330 = new Class[3];
                        v330[0] = MethodHandles.Lookup.class;
                        v330[1] = String.class;
                        v330[2] = MethodType.class;
                        v337 = MethodType.methodType();
                        return null;
                        v480 = v328.findStatic();
                        return null;
                        v342 = new Class[2];
                        v342[0] = Integer.TYPE;
                        v342[1] = Long.TYPE;
                        v352 = MethodType.methodType();
                        v354 = new Object[3];
                        v354[0] = v328;
                        v354[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v354[2] = v352;
                        v475 = InternalUtil.invokeMethodHandle();
                        v475 = InternalUtil.spreadOf();
                        v358 = NewGlobalRef(v475);
                        v475 = sub_46EF4360ED20(a1, 71723, v358);
                    }
                    v360 = new Object[2];
                    v364 = Integer.valueOf();
                    v360[0] = v364;
                    v368 = Long.valueOf();
                    v360[1] = v368;
                    v372 = InternalUtil.invokeSpread();
                    if (v476 != 0) {
                        v218 = v476.exceptionally(ol.N(0, v372));
                        // goto LABEL_183;
                    }
                    // label LABEL_185:
                    return null;
                }
            }
        }
        // label LABEL_389:
        // goto LABEL_185;
    }

    // native EA: 0x46ef3e390cf0  ((La/h;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture e(h arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            byte v26;
            long v33;
            long v38;
            long v42;
            long v46;
            long v52;
            long v54;
            long v61;
            long v66;
            long v76;
            long v78;
            long v84;
            long v86;
            long v90;
            long v94;
            long v98;
            long v103;
            long v105;
            long v107;
            long v114;
            long v122;
            long v128;
            long v131;
            long v133;
            long v139;
            long v140;
            long v142;
            long v144;
            long v149;
            long v150;
            long v154;
            long v155;
            long v164;
            long v166;
            long v173;
            long v178;
            long v187;
            long v189;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v216;
            long v221;
            long v230;
            long v232;
            long v238;
            long v241;
            long v245;
            long v259;
            long v260;
            long v264;
            long v267;
            long v275;
            long v281;
            long v285;
            long v289;
            long v295;
            long v299;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;

        v10 = OM.a ^ 0x68C5FC6F6A96;
        if (((int)(NativeSupport.raw(71724, v306))) == 0) {
            v105 = Object.lookup();
            return null;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            v105.findStatic();
            v122 = new Class[2];
            v128 = GetStaticObjectField(Long.class);
            v122[0] = v128;
            v122[1] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v105;
            v133[1] = "\u00d8";
            v133[2] = v131;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 71724, v139);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v307 = (int)(v22.booleanValue());
        if (u.class == 0) {
            v140 = NativeSupport.exceptionOccurred();
            v142 = env;
            if ((NativeSupport.raw(a1, v140, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(71725, v306))) == 0) {
                    v164 = Object.lookup();
                    return null;
                    v166 = new Class[3];
                    v166[0] = MethodHandles.Lookup.class;
                    v166[1] = String.class;
                    v166[2] = MethodType.class;
                    v173 = MethodType.methodType();
                    return null;
                    v164.findStatic();
                    return null;
                    v178 = new Class[3];
                    v178[0] = Object.class;
                    v178[1] = Long.TYPE;
                    v178[2] = Long.TYPE;
                    v187 = MethodType.methodType();
                    v189 = new Object[3];
                    v189[0] = v164;
                    v189[1] = "\u00d8";
                    v189[2] = v187;
                    v306 = InternalUtil.invokeMethodHandle();
                    v306 = InternalUtil.spreadOf();
                    v195 = NewGlobalRef(v306);
                    v306 = sub_46EF4360ED20(a1, 71725, v195);
                }
                v144 = new Object[3];
                v144[0] = v140;
                // goto LABEL_140;
            }
            // label LABEL_199:
            v155 = env;
            // goto LABEL_200;
            // label LABEL_198:
            NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        if (v140 == 0) {
            v307 = 0;
            v308 = v307;
            if (v307 != 0) {
                // goto LABEL_151;
            }
            // goto LABEL_150;
        }
        v26 = v307 instanceof u;
        v307 = v26 != 0;
        v308 = v307;
        if (v307 != 0) {
            // goto LABEL_151;
        }
        if (v26 == 0) {
            // label LABEL_150:
            v307 = 0;
            // label LABEL_151:
            v307 = Boolean.valueOf(v307);
            v103 = CompletableFuture.completedFuture(v307);
            // label LABEL_157:
            return null;
        }
        if ((arg0 instanceof u) == 0) {
            // goto LABEL_187;
        }
        if (u.class == 0) {
            // goto LABEL_191;
        }
        if (self.K == 0) {
            // goto LABEL_191;
        }
        if (arg0 == 0) {
            v201 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_191;
            v202 = NativeSupport.raw(a1);
            // label LABEL_192:
            v142 = env;
            if ((NativeSupport.raw(a1, v202, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(71726, v306))) == 0) {
                    v207 = Object.lookup();
                    return null;
                    v209 = new Class[3];
                    v209[0] = MethodHandles.Lookup.class;
                    v209[1] = String.class;
                    v209[2] = MethodType.class;
                    v216 = MethodType.methodType();
                    return null;
                    v207.findStatic();
                    return null;
                    v221 = new Class[3];
                    v221[0] = Object.class;
                    v221[1] = Long.TYPE;
                    v221[2] = Long.TYPE;
                    v230 = MethodType.methodType();
                    v232 = new Object[3];
                    v232[0] = v207;
                    v232[1] = "\u00d8";
                    v232[2] = v230;
                    v306 = InternalUtil.invokeMethodHandle();
                    v306 = InternalUtil.spreadOf();
                    v238 = NewGlobalRef(v306);
                    v306 = sub_46EF4360ED20(a1, 71726, v238);
                }
                v144 = new Object[3];
                v144[0] = v202;
                // label LABEL_140:
                v149 = Long.valueOf();
                v144[1] = v149;
                v150 = Long.valueOf();
                v144[2] = v150;
                v154 = InternalUtil.invokeSpread();
                if (v154 == 0) {
                    // label LABEL_231:
                    // label LABEL_187:
                    // goto LABEL_188;
                }
                v155 = env;
                // label LABEL_200:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_199;
            // goto LABEL_198;
        }
        v307 = v154.K();
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        if (Pb.class == 0) {
            // goto LABEL_191;
        }
        if (Pb.class == 0) {
            // goto LABEL_191;
        }
        v33 = env;
        if (Pb.S == 0) {
            v202 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v307 = NativeSupport.raw(a1, Pb.class, Pb.S, v307);
        if (NativeSupport.hasException()) {
            // label LABEL_191:
            v202 = NativeSupport.exceptionOccurred();
            // goto LABEL_192;
        }
        v308 = 0;
        if (((int)v307) != 0) {
            // goto LABEL_150;
        }
        v308 = arg0.K();
        if (self.I != 0) {
            v307 = self.I.t(v308);
            v309 = OM.a ^ 0x25C89CD63F09;
            if (((int)(NativeSupport.raw(71727, v306))) == 0) {
                v241 = Object.lookup();
                v245 = new Class[1];
                v245[0] = Object.class;
                v316 = MethodType.methodType();
                v312 = new Class[3];
                v259 = env;
                v260 = NativeSupport.raw(a1, Long.class);
                v312[0] = v260;
                v312[1] = h.class;
                v312[2] = Boolean.class;
                v299 = (int)(((int)(v312 >>> 32)) >>> 32);
                v312 = MethodType.methodType();
                v299 = 5;
                v315 = MethodHandleNatives.linkMethodHandleConstant();
                v264 = new Class[1];
                v264[0] = Boolean.class;
                v313 = MethodType.methodType();
                v267 = new Class[6];
                v267[0] = MethodHandles.Lookup.class;
                v267[1] = String.class;
                v267[2] = MethodType.class;
                v267[3] = MethodType.class;
                v267[4] = MethodHandle.class;
                v267[5] = MethodType.class;
                v275 = MethodType.methodType();
                v314 = v241.findStatic();
                return null;
                v281 = new Class[3];
                v281[0] = OM.class;
                v281[1] = Long.TYPE;
                v281[2] = h.class;
                v285 = MethodType.methodType();
                v289 = new Object[6];
                v289[0] = v241;
                v289[1] = "apply";
                v289[2] = v285;
                v289[3] = v316;
                v289[4] = v315;
                v289[5] = v313;
                v306 = InternalUtil.invokeMethodHandle();
                v306 = InternalUtil.spreadOf();
                v295 = NewGlobalRef(v306);
                v306 = sub_46EF4360ED20(a1, 71727, v295);
            }
            v38 = new Object[3];
            v38[0] = self;
            v42 = Long.valueOf();
            v38[1] = v42;
            v38[2] = arg0;
            v46 = InternalUtil.invokeSpread();
            if (v307 != 0) {
                v307 = v307.thenApply(v46);
                v308 = 0;
                v308 = Boolean.valueOf(v308);
                v309 = 7338;
                v310 = OM.a ^ 0x2BA153D522147F96;
                if (((int)(NativeSupport.raw(71728, v306))) == 0) {
                    v52 = Object.lookup();
                    return null;
                    v54 = new Class[3];
                    v54[0] = MethodHandles.Lookup.class;
                    v54[1] = String.class;
                    v54[2] = MethodType.class;
                    v61 = MethodType.methodType();
                    return null;
                    v52.findStatic();
                    return null;
                    v66 = new Class[2];
                    v66[0] = Integer.TYPE;
                    v66[1] = Long.TYPE;
                    v76 = MethodType.methodType();
                    v78 = new Object[3];
                    v78[0] = v52;
                    v78[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v78[2] = v76;
                    v306 = InternalUtil.invokeMethodHandle();
                    v306 = InternalUtil.spreadOf();
                    v84 = NewGlobalRef(v306);
                    v306 = sub_46EF4360ED20(a1, 71728, v84);
                }
                v86 = new Object[2];
                v90 = Integer.valueOf();
                v86[0] = v90;
                v94 = Long.valueOf();
                v86[1] = v94;
                v98 = InternalUtil.invokeSpread();
                v308 = ol.N(v308);
                if (v307 != 0) {
                    v103 = v307.exceptionally(v308);
                    // goto LABEL_157;
                }
            }
            // label LABEL_188:
            return null;
        }
        // goto LABEL_231;
    }

    // native EA: 0x46ef3e394670  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture X(String arg0) {
            long v10;

        if (self != 0) {
            v10 = self.T(Pb.T(arg0));
        }
            return v10 = self.T(Pb.T(arg0));
    }

    // native EA: 0x46ef3e3947f0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    public CompletableFuture T(int[] arg0) {
            long v15;

        if (self.I != 0) {
            v15 = self.I.T(arg0);
            v15 = ol.G(v15);
        }
            return v15 = ol.G(v15);
    }

    // native EA: 0x46ef3e394a60  ((La/h;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture E(h arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            long v30;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v50;
            long v56;
            long v58;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v87;
            long v91;
            long v95;
            long v107;
            long v108;
            long v112;
            long v116;
            long v117;
            long v124;
            long v125;
            long v129;
            long v130;
            long v133;
            long v135;
            long v142;
            long v147;
            long v156;
            long v158;
            long v164;
            long v166;
            long v168;
            long v175;
            long v180;
            long v189;
            long v191;
            long v197;
            long v202;
            long v204;
            long v211;
            long v216;
            long v225;
            long v227;
            long v233;
            long v235;
            long v239;
            long v243;
            long v256;
            long v259;
            long v264;
            long v265;
            long v270;
            long v273;
            long v276;
            long v284;
            long v288;
            long v292;
            long v297;
            long v303;
            long v308;
            long v315;
            long v316;
            long v317;
            long v319;
            long v320;
            long v321;
            long v322;

        v10 = OM.a ^ 0x4B0CAA3BD501;
        if (((int)(NativeSupport.raw(71729, v315))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v56 = env;
            NativeSupport.raw(a1, v50, 2, MethodType.class);
            v58 = MethodType.methodType();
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
            v315 = InternalUtil.invokeMethodHandle();
            v315 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(a1, 71729, v81);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v316 = (int)(v22.booleanValue());
        v317 = v316;
        if (v316 == 0) {
            v317 = 0;
            // goto LABEL_67;
            v116 = env;
            if (NullPointerException.class == 0) {
                v117 = NativeSupport.raw(a1);
                // goto LABEL_123;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_67:
            // goto LABEL_18;
            v117 = NativeSupport.exceptionOccurred();
            // label LABEL_123:
            v33 = env;
            if (Pl.class == 0) {
                // goto LABEL_137;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                // goto LABEL_138;
            }
            if (((int)(NativeSupport.raw(71732, v315))) == 0) {
                v166 = Object.lookup();
                return null;
                v168 = new Class[3];
                v168[0] = MethodHandles.Lookup.class;
                v168[1] = String.class;
                v168[2] = MethodType.class;
                v175 = MethodType.methodType();
                return null;
                v166.findStatic();
                return null;
                v180 = new Class[3];
                v180[0] = Object.class;
                v180[1] = Long.TYPE;
                v180[2] = Long.TYPE;
                v189 = MethodType.methodType();
                v191 = new Object[3];
                v191[0] = v166;
                v191[1] = "\u00d8";
                v191[2] = v189;
                v315 = InternalUtil.invokeMethodHandle();
                v315 = InternalUtil.spreadOf();
                v197 = NewGlobalRef(v315);
                v315 = sub_46EF4360ED20(a1, 71732, v197);
            }
            v112 = new Object[3];
            v112[0] = v117;
            // goto LABEL_128;
            v316 = 0;
            if (Boolean.class == 0) {
                // goto LABEL_110;
            }
            if (Boolean.class == 0) {
                // goto LABEL_110;
            }
            v107 = env;
            v316 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v316);
            // label LABEL_110:
            v108 = NativeSupport.exceptionOccurred();
            // label LABEL_111:
            v33 = env;
            if (Pl.class == 0) {
                // goto LABEL_137;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                // goto LABEL_138;
            }
            if (((int)(NativeSupport.raw(71731, v315))) == 0) {
                v202 = Object.lookup();
                return null;
                v204 = new Class[3];
                v204[0] = MethodHandles.Lookup.class;
                v204[1] = String.class;
                v204[2] = MethodType.class;
                v211 = MethodType.methodType();
                return null;
                v202.findStatic();
                return null;
                v216 = new Class[3];
                v216[0] = Object.class;
                v216[1] = Long.TYPE;
                v216[2] = Long.TYPE;
                v225 = MethodType.methodType();
                v227 = new Object[3];
                v227[0] = v202;
                v227[1] = "\u00d8";
                v227[2] = v225;
                v315 = InternalUtil.invokeMethodHandle();
                v315 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v315);
                v315 = sub_46EF4360ED20(a1, 71731, v233);
            }
            v112 = new Object[3];
            v112[0] = v108;
            // label LABEL_128:
            v124 = Long.valueOf();
            v112[1] = v124;
            v125 = Long.valueOf();
            v112[2] = v125;
            v129 = InternalUtil.invokeSpread();
            if (v129 == 0) {
                // goto LABEL_238;
            }
            // label LABEL_136:
            v130 = env;
            // label LABEL_139:
            NativeSupport.raw(a1);
            return null;
            v107 = env;
            v316 = NativeSupport.raw(a1, v235, InternalUtil.completedFuture, v129);
            return null;
            // goto LABEL_110;
            v108 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        // label LABEL_18:
        if (self.u == arg0) {
            v316 = 1;
            v29 = env;
            if (Boolean.valueOf == 0) {
                // goto LABEL_201;
            }
            v316 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v316);
            v29 = env;
            v316 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v316);
            return null;
            // goto LABEL_23;
            // label LABEL_201:
            v30 = NativeSupport.raw(a1);
            // label LABEL_24:
            v33 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(71733, v315))) == 0) {
                    v133 = Object.lookup();
                    return null;
                    v135 = new Class[3];
                    v135[0] = MethodHandles.Lookup.class;
                    v135[1] = String.class;
                    v135[2] = MethodType.class;
                    v142 = MethodType.methodType();
                    return null;
                    v133.findStatic();
                    return null;
                    v147 = new Class[3];
                    v147[0] = Object.class;
                    v147[1] = Long.TYPE;
                    v147[2] = Long.TYPE;
                    v156 = MethodType.methodType();
                    v158 = new Object[3];
                    v158[0] = v133;
                    v158[1] = "\u00d8";
                    v158[2] = v156;
                    v315 = InternalUtil.invokeMethodHandle();
                    v315 = InternalUtil.spreadOf();
                    v164 = NewGlobalRef(v315);
                    v315 = sub_46EF4360ED20(a1, 71733, v164);
                }
                v35 = new Object[3];
                v35[0] = v30;
                v40 = Long.valueOf();
                v35[1] = v40;
                v41 = Long.valueOf();
                v35[2] = v41;
                v45 = InternalUtil.invokeSpread();
                if (v45 == 0) {
                    // label LABEL_237:
                    // label LABEL_238:
                    return null;
                }
                // goto LABEL_136;
            }
            // label LABEL_138:
            v130 = env;
            // goto LABEL_139;
            // label LABEL_137:
            NativeSupport.raw(a1);
            // goto LABEL_138;
            // label LABEL_23:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_24;
        }
        v317 = arg0.K();
        if (self.I != 0) {
            v316 = self.I.C(v317);
            v319 = OM.a ^ 0x7A03B8D4107B;
            if (((int)(NativeSupport.raw(71735, v315))) == 0) {
                v239 = Object.lookup();
                v243 = new Class[1];
                v243[0] = Object.class;
                v322 = MethodType.methodType();
                v256 = new Class[3];
                v259 = env;
                NativeSupport.raw(a1, v256, 0, h.class);
                v264 = env;
                v265 = NativeSupport.raw(a1, Long.class);
                v256[1] = v265;
                v256[2] = Boolean.class;
                v308 = (int)(((int)(v256 >>> 32)) >>> 32);
                v270 = MethodType.methodType();
                v308 = 5;
                v320 = MethodHandleNatives.linkMethodHandleConstant();
                v273 = new Class[1];
                v273[0] = Boolean.class;
                v321 = MethodType.methodType();
                return null;
                v276 = new Class[6];
                v276[0] = MethodHandles.Lookup.class;
                v276[1] = String.class;
                v276[2] = MethodType.class;
                v276[3] = MethodType.class;
                v276[4] = MethodHandle.class;
                v276[5] = MethodType.class;
                v284 = MethodType.methodType();
                return null;
                v239.findStatic();
                return null;
                v288 = new Class[3];
                v288[0] = OM.class;
                v288[1] = h.class;
                v288[2] = Long.TYPE;
                v292 = MethodType.methodType();
                v297 = new Object[6];
                v297[0] = v239;
                v297[1] = "apply";
                v297[2] = v292;
                v297[3] = v322;
                v297[4] = v320;
                v297[5] = v321;
                v315 = InternalUtil.invokeMethodHandle();
                v315 = InternalUtil.spreadOf();
                v303 = NewGlobalRef(v315);
                v315 = sub_46EF4360ED20(a1, 71735, v303);
            }
            v87 = new Object[3];
            v87[0] = self;
            v87[1] = arg0;
            v91 = Long.valueOf();
            v87[2] = v91;
            v95 = InternalUtil.invokeSpread();
            if (v316 != 0) {
                v316 = v316.thenApply(v95);
                v317 = 0;
                v317 = Boolean.valueOf(v317);
                v317 = ol.y(v317);
                if (v316 != 0) {
                    v316 = v316.exceptionally(v317);
                    return null;
                }
            }
        }
        // goto LABEL_237;
    }

    // native EA: 0x46ef3e398440  ((F)La/tu;)
    // lift confidence: low
    public tu b(float arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x233, ExceptionClear x165, ExceptionOccurred x179, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x76, IsInstanceOf x157, NewGlobalRef x16, NewObjectArray x65, NewStringUTF x32, SetObjectArrayElement x229, Throw x3, ThrowNew x11
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3e3a7fe0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String q(Object[] arg0) {
            byte v8;
            long v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            int v37;
            long v41;
            long v46;
            long v48;
            long v58;
            long v63;
            long v69;
            long v72;
            long v78;
            long v80;
            long v84;
            long v88;
            long v90;
            long v92;
            long v99;
            long v108;
            long v115;
            long v117;
            long v121;
            long v123;
            long v127;
            long v131;
            long v135;
            int v137;
            long v140;
            long v142;
            long v152;
            long v159;
            long v161;
            long v164;
            long v168;
            long v170;
            long v174;
            int v176;
            long v184;
            long v186;
            long v189;
            long v194;
            long v201;
            long v207;
            long v210;
            long v212;
            long v218;
            long v228;
            long v229;
            long v231;
            long v233;
            long v245;
            long v246;
            long v247;

        if (arg0 == 0) {
            // goto LABEL_173;
        }
        if (arg0.length <= 0) {
            // label LABEL_174:
            // goto LABEL_177;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_176:
            // label LABEL_177:
            // goto LABEL_179;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (self.longValue == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // goto LABEL_173;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // label LABEL_173:
            // goto LABEL_177;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_174;
        }
        if (String.class == 0) {
            // goto LABEL_179;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_176;
        }
        if (OM.class == 0) {
            // goto LABEL_179;
        }
        if (OM.a == 0) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v19 = OM.a ^ v12;
        if (((int)(NativeSupport.raw(71737, v228))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v184 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v186 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v189 = env;
            NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_179;
            }
            v186[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v186[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            if (self.findStatic == 0) {
                // goto LABEL_179;
            }
            v184.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Boolean.class == 0) {
                // goto LABEL_179;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_179;
            }
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v201 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_179;
            }
            v207 = GetStaticObjectField(Long.class);
            v201[0] = v207;
            v201[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v212 = new Object[3];
            v212[0] = v184;
            v212[1] = "\u00d8";
            v212[2] = v210;
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_179;
            }
            v228 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_179;
            }
            v228 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v218 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 71737, v218);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v229 = (int)(v31.booleanValue());
        v233 = v229;
        v247 = v19 ^ 0x10EA63CDA894;
        v246 = v19 ^ 0x4E7B01B262E06876;
        do {
            v231 = 2;
            break;
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            v41 = Long.valueOf(v19 ^ 0x10EA63CDA894);
        // [invalid target] v19 ^ 0x10EA63CDA894[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                break;
            }
            if (arg0[1] == 0) {
                // goto LABEL_173;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                break;
            }
            if (OM.class == 0) {
                break;
            }
            if (self.q == 0) {
                break;
            }
            if (self == 0) {
                // goto LABEL_173;
            }
            v229 = self.q(arg0[1]);
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v229) == 0) {
                // goto LABEL_210;
            }
            v229 = v231;
            if (((int)(NativeSupport.raw(71739, v228))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v46 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v48 = new Class[5];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v48[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v48[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v48[2] = MethodType.class;
                if (String.class == 0) {
                    break;
                }
                v48[3] = String.class;
                if (Object[].class == 0) {
                    break;
                }
                v48[4] = Object[].class;
                if (MethodType.class == 0) {
                    break;
                }
                if (MethodType.methodType == 0) {
                    break;
                }
                v58 = MethodType.methodType();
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
                v46.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v63 = new Class[1];
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                v63[0] = Integer.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v69 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v72 = new Object[4];
                v72[0] = v46;
                v72[1] = "makeConcatWithConstants";
                v72[2] = v69;
                v72[3] = " \u0001";
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v228 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v228 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v78 = NewGlobalRef(v228);
                v228 = sub_46EF4360ED20(a1, 71739, v78);
            }
            if (Object.class == 0) {
                break;
            }
            v80 = new Object[1];
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v84 = Integer.valueOf();
            v80[0] = v84;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v88 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)(NativeSupport.raw(71740, v228))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v90 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v92 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v92[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v92[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v92[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v99 = MethodType.methodType();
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
                v245 = v90.findStatic();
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
                v108 = new Class[2];
                v108[0] = Integer.TYPE;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v108[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v115 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v117 = new Object[3];
                v117[0] = v90;
                v117[1] = "f";
                v117[2] = v115;
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v228 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v228 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v121 = NewGlobalRef(v228);
                v228 = sub_46EF4360ED20(a1, 71740, v121);
            }
            if (Object.class == 0) {
                break;
            }
            v123 = new Object[2];
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v127 = Integer.valueOf();
            v123[0] = v127;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v131 = Long.valueOf();
            v123[1] = v131;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v135 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Integer.class == 0) {
                break;
            }
            if (self.intValue == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            v137 = NativeSupport.raw(a1, (int)(sub_46EF4360F510(a1, arg0[1])));
            if (0xF92D69B478F63F12 >= v19) {
                v229 = v233;
                if (((int)v233) != 0) {
                    // label LABEL_210:
                    // label LABEL_211:
                    if (0 != 0) {
                        PopLocalFrame(arg0[1]);
                    }
                    return null;
                }
            } else {
                if (String.class == 0) {
                    break;
                }
                if (self.substring == 0) {
                    break;
                }
                if (arg0[1] == 0) {
                    // goto LABEL_173;
                }
                v229 = arg0[1].substring(0, v137);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v233) != 0) {
                    // goto LABEL_211;
                }
                if (((int)(NativeSupport.raw(71741, v228))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v140 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v142 = new Class[5];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v142[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v142[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v142[2] = MethodType.class;
                    if (String.class == 0) {
                        break;
                    }
                    v142[3] = String.class;
                    if (Object[].class == 0) {
                        break;
                    }
                    v142[4] = Object[].class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v152 = MethodType.methodType();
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
                    v140.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (String.class == 0) {
                        break;
                    }
                    if (Class.class == 0) {
                        break;
                    }
                    v159 = new Class[2];
                    v159[0] = String.class;
                    v159[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v161 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v164 = new Object[4];
                    v164[0] = v140;
                    v164[1] = "makeConcatWithConstants";
                    v164[2] = v161;
                    v164[3] = "\u0001\u0001";
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v228 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v228 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v168 = NewGlobalRef(v228);
                    v228 = sub_46EF4360ED20(a1, 71741, v168);
                }
                if (Object.class == 0) {
                    break;
                }
                v170 = new Object[2];
                v170[0] = v229;
                v170[1] = v88;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v174 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                v229 = 0;
            }
            if (0 >= 0xFF) {
            } else {
                v176 = 0 + 1;
            }
            v37 = v231 + 1;
        } while (Object.class != 0);
        // label LABEL_179:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e3aabc0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean q(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v37;
            long v44;
            long v46;
            long v47;
            long v50;
            long v54;
            long v56;
            long v59;
            long v64;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v85;
            long v86;
            long v90;
            int v95;
            long v100;
            long v102;
            long v105;
            long v110;
            long v117;
            long v123;
            long v126;
            long v128;
            long v134;
            long v136;
            long v141;
            long v143;
            long v145;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            long v160;
            long v162;
            long v169;
            long v171;
            long v176;
            long v177;
            long v182;
            long v185;
            long v188;
            long v190;
            long v196;
            long v199;
            long v204;
            long v205;
            long v209;
            long v212;
            long v214;
            long v221;
            long v226;
            long v235;
            long v237;
            long v243;
            long v245;
            long v248;
            long v249;
            long v250;
            long v255;
            long v256;
            long v257;
            long v258;
            long v271;

        v258 = 1;
        if (arg0 == 0) {
            // goto LABEL_214;
        }
        if (arg0.length <= 1) {
            // goto LABEL_215;
        }
        if (Long.class == 0) {
            // goto LABEL_217;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_113:
            // goto LABEL_215;
        }
        if (Long.class == 0) {
            // goto LABEL_217;
        }
        if (self.longValue == 0) {
            // goto LABEL_217;
        }
        if (arg0[1] == 0) {
            // goto LABEL_214;
        }
        v257 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (OM.class == 0) {
            // goto LABEL_217;
        }
        if (OM.a == 0) {
            // goto LABEL_217;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        v18 = OM.a ^ v257;
        if (((int)(NativeSupport.raw(71742, v255))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            if (lookup == 0) {
                // goto LABEL_217;
            }
            v100 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_217;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v102 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_217;
            }
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_217;
            }
            v102[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_217;
            }
            v102[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_217;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_217;
            }
            if (self.findStatic == 0) {
                // goto LABEL_217;
            }
            v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (Boolean.class == 0) {
                // goto LABEL_217;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_217;
            }
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v117 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_217;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_217;
            }
            v123 = GetStaticObjectField(Long.class);
            v117[0] = v123;
            v117[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_217;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            v128 = new Object[3];
            v128[0] = v100;
            v128[1] = "\u00d8";
            v128[2] = v126;
            if (InternalUtil.class == 0) {
                // goto LABEL_217;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_217;
            }
            v255 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_217;
            }
            v255 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            v134 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 71742, v134);
        }
        if (Object.class == 0) {
            // goto LABEL_217;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_217;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_217;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_217;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_217;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (Boolean.class == 0) {
            // goto LABEL_217;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_217;
        }
        v256 = (int)(v30.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_217;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
        }
        if (OM.class == 0) {
            // goto LABEL_217;
        }
        if (self.v == 0) {
            // goto LABEL_217;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (Mf.class == 0) {
            // goto LABEL_217;
        }
        if (self.L == 0) {
            // goto LABEL_217;
        }
        if (self.v == 0) {
            // goto LABEL_214;
        }
        v257 = self.v.L();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (Map.class == 0) {
            // goto LABEL_217;
        }
        if (self.values == 0) {
            // goto LABEL_217;
        }
        if (v257 == 0) {
            // goto LABEL_214;
        }
        v257 = v257.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (Collection.class == 0) {
            // goto LABEL_217;
        }
        if (self.iterator == 0) {
            // goto LABEL_217;
        }
        if (v257 == 0) {
            // label LABEL_214:
            // label LABEL_215:
            // goto LABEL_217;
        }
        v257 = v257.iterator();
        v37 = -(v18 != 0);
        if (v18 > 0) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_217;
            }
            if (v257 == 0) {
                // goto LABEL_214;
            }
            v256 = (int)(v257.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (((int)v256) == 0) {
                v256 = 0;
                // label LABEL_251:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            if (self.next == 0) {
                // goto LABEL_217;
            }
            if (v257 == 0) {
                // goto LABEL_214;
            }
            v256 = v257.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (h.class == 0) {
                // goto LABEL_217;
            }
            if ((v256 instanceof h) == 0) {
                // goto LABEL_113;
            }
            if (h.class == 0) {
                // goto LABEL_151;
            }
            if (self.F == 0) {
                // goto LABEL_151;
            }
            if (v256 == 0) {
                break;
            }
            v256 = v256.F();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (((int)(NativeSupport.raw(71744, v255))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_151;
                }
                if (lookup == 0) {
                    // goto LABEL_151;
                }
                v44 = Object.lookup();
                // goto LABEL_151;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_144;
                }
                v47 = NativeSupport.raw(a1, 3, Class.class, 0);
                v46 = env;
                // label LABEL_144:
                v136 = NativeSupport.raw(a1);
                // goto LABEL_152;
                NativeSupport.raw(a1, v47, 2, v50);
                if (methodType == 0) {
                    // goto LABEL_151;
                }
                v54 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                // goto LABEL_151;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_151;
                }
                v56 = env;
                if (self.findStatic == 0) {
                    v136 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                v249 = NativeSupport.raw(a1, "c");
                v271 = v44.findStatic();
                // goto LABEL_151;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_144;
                }
                v59 = NativeSupport.raw(a1, 3, Class.class, 0, v249, v54, MethodHandles.Lookup.class, v255);
                v46 = env;
                if (Object.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v59, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_151;
                }
                v64 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_172;
                }
                v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v59[1] = v66;
                v59[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_151;
                }
                v69 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                v46 = env;
                if (Object.class == 0) {
                    // goto LABEL_144;
                }
                v71 = NativeSupport.raw(a1, 3, Object.class, 0, v59);
                v71[0] = v44;
                v71[1] = "\u00d8";
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_151;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_151;
                }
                v255 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_151;
                }
                v255 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                v77 = NewGlobalRef(v255);
                v255 = sub_46EF4360ED20(a1, 71744, v77);
            }
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_144;
            }
            v79 = NativeSupport.raw(a1, 3, Object.class, 0);
            v79[0] = v256;
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_151;
            }
            v85 = Long.valueOf();
            v79[1] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v86 = Long.valueOf();
            v79[2] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_151;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_151;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_151;
            }
            v90 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v258 = 0;
            if (arg0 == 0) {
                break;
            }
            if ((((int)v258) >= arg0.length) || ((v258 & 0x80000000) != 0)) {
                // goto LABEL_149;
            }
            v257 = arg0[v258];
            if (Objects.class == 0) {
                // goto LABEL_151;
            }
            if (Objects.class == 0) {
                // goto LABEL_151;
            }
            v46 = env;
            if (Objects.equals == 0) {
                // goto LABEL_144;
            }
            v256 = NativeSupport.raw(a1, Objects.class, Objects.equals, v90);
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v257 = v256;
            v258 = __PAIR64__((int)(v18 >>> 32), 1);
            if (v256 == 0) {
                // goto LABEL_251;
            }
            if (((int)v256) != 0) {
                v256 = 1;
                // goto LABEL_251;
            }
            v256 = v256;
            if (0 >= 0xFF) {
            } else {
                v95 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_217;
            }
        }
        // label LABEL_149:
        v64 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_151:
            v136 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_172:
            v136 = NativeSupport.raw(a1);
        }
        // label LABEL_152:
        v143 = env;
        if (Pl.class == 0) {
            // goto LABEL_220;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            // goto LABEL_221;
        }
        if (((int)(NativeSupport.raw(71746, v255))) != 0) {
            // goto LABEL_155;
        }
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        if (lookup == 0) {
            // goto LABEL_171;
        }
        v159 = Object.lookup();
        // goto LABEL_171;
        v145 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v162 = NativeSupport.raw(a1, 3, Class.class, 0);
        v145 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
        v145 = env;
        if (String.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v162, 1, String.class);
        v145 = env;
        if (MethodType.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v162, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_171;
        }
        v169 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        // goto LABEL_171;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        v171 = env;
        if (self.findStatic == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        v250 = NativeSupport.raw(a1, "c");
        v159.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (Pl.class == 0) {
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_221;
        }
        v176 = env;
        v177 = NativeSupport.raw(a1, 3, Class.class, 0, v250, v169, MethodHandles.Lookup.class);
        v176 = env;
        NativeSupport.raw(a1, v177, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        v182 = env;
        if (Long.TYPE == 0) {
            v196 = NativeSupport.raw(a1);
            // goto LABEL_260;
        }
        v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v177[1] = v185;
        v177[2] = Long.TYPE;
        // label LABEL_197:
        // label LABEL_260:
        if ((v196 instanceof Pl) == 0) {
            Throw(v196);
            // goto LABEL_217;
        }
        // label LABEL_202:
        if (((int)(NativeSupport.raw(71748, v255))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            if (lookup == 0) {
                // goto LABEL_217;
            }
            v212 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_217;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v214 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_217;
            }
            v214[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_217;
            }
            v214[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_217;
            }
            v214[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_217;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_217;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_217;
            }
            if (self.findStatic == 0) {
                // goto LABEL_217;
            }
            v212.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_217;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v226 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            v226[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_217;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_217;
            }
            v226[1] = Long.TYPE;
            v226[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_217;
            }
            v235 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            v237 = new Object[3];
            v237[0] = v212;
            v237[1] = "\u00d8";
            v237[2] = v235;
            if (InternalUtil.class == 0) {
                // goto LABEL_217;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_217;
            }
            v255 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_217;
            }
            v255 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            v243 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 71748, v243);
        }
        v199 = new Object[3];
        v199[0] = v196;
        v204 = Long.valueOf();
        v199[1] = v204;
        v205 = Long.valueOf();
        v199[2] = v205;
        v209 = InternalUtil.invokeSpread();
        if (v209 == 0) {
            // goto LABEL_214;
        }
        Throw();
        // goto LABEL_217;
        v176 = env;
        v190 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
        v190[0] = v159;
        v190[1] = "\u00d8";
        v190[2] = v188;
        if (InternalUtil.class == 0) {
            // goto LABEL_197;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_197;
        }
        v255 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_197;
        }
        v255 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v248 = NewGlobalRef(v255);
        v255 = sub_46EF4360ED20(a1, 71746, v248);
        // label LABEL_155:
        v145 = env;
        v146 = NativeSupport.raw(a1, 3, Object.class, 0);
        v146[0] = v209;
        v152 = Long.valueOf();
        v146[1] = v152;
        v153 = Long.valueOf();
        v146[2] = v153;
        v157 = InternalUtil.invokeSpread();
        if (v157 != 0) {
            Throw();
            // goto LABEL_171;
        }
        v245 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_171;
        v160 = NativeSupport.raw(a1);
        // label LABEL_199:
        v143 = env;
        if ((NativeSupport.raw(a1, v160, Pl.class)) != 0) {
            // goto LABEL_202;
        }
        // label LABEL_221:
        Throw(v160);
        // goto LABEL_217;
        // label LABEL_220:
        NativeSupport.raw(a1);
        // goto LABEL_221;
        // label LABEL_171:
        v160 = NativeSupport.exceptionOccurred();
        // goto LABEL_199;
        // label LABEL_198:
        v160 = NativeSupport.raw(a1);
        // goto LABEL_199;
        v196 = NativeSupport.raw(a1);
        // goto LABEL_260;
        // label LABEL_217:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e3adaf0  (([Ljava/lang/Object;)La/h;)
    // lift confidence: low
    private h p(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            byte v23;
            long v52;
            long v53;
            long v54;
            int v63;
            long v64;
            long v65;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;

        v79 = 1;
        if (arg0 == 0) {
            // goto LABEL_126;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_127;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_130;
        }
        if (arg0[1] == 0) {
            // goto LABEL_126;
        }
        v78 = arg0[1].longValue();
        v18 = OM.a ^ v78;
        v78 = v18 ^ 0x6C1C70DD1FDE;
        v20 = new h();
        if (v20 == 0) {
            return null;
        }
        v80 = 0;
        if ((((int)v80) >= arg0.length) || (((int)v80) < 0)) {
            // goto LABEL_3;
        }
        v79 = arg0[v80];
        v23 = v79 instanceof String;
        if (v23 == 0) {
            // label LABEL_130:
            // label LABEL_127:
            return null;
        }
        if (v79 == 0) {
            // goto LABEL_126;
        }
        v79 = v79.chars();
        if (v79 == 0) {
            // goto LABEL_126;
        }
        v79 = v79.toArray();
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v80 = self.u.l();
        if (v80 == 0) {
            // goto LABEL_126;
        }
        v80 = v80.x();
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v81 = self.u.C();
        if (v81 == 0) {
            // goto LABEL_126;
        }
        v81 = v81.x();
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v82 = (int)(self.u.N());
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v83 = self.u.L();
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v84 = (int)(self.u.r());
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v85 = (int)(self.u.c());
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v86 = (int)(self.u.g());
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        return null;
        v52 = Long.valueOf(v18 ^ 0x6C1C70DD1FDE);
        // [invalid target] v18 ^ 0x6C1C70DD1FDE[0] = /*value unresolved*/ null;
        v53 = self.u.W();
        v54 = self.u.W();
        if ((self.u.W()) == 0) {
            // goto LABEL_126;
        }
        v54[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_126;
        }
        v87 = self.M(self.u.W());
        if (self == 0) {
        }
        if (self.u == 0) {
            // goto LABEL_126;
        }
        v63 = v18 ^ 0x6C1C70DD1FDE;
        v63[0] = /*value unresolved*/ null;
        v64 = self.u.T();
        v65 = self.u.T();
        if ((self.u.T()) == 0) {
            // goto LABEL_126;
        }
        v65[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_126:
            // goto LABEL_127;
        }
        if (v20 != 0) {
            super.<init>(v79);
            return null;
        }
        // goto LABEL_126;
    }

    // native EA: 0x46ef3e3af080  (([Ljava/lang/Object;)La/tu;)
    // lift confidence: low
    private tu M(Object[] arg0) {
            byte v10;
            long v13;
            byte v17;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v38;
            long v54;
            long v57;
            long v62;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v90;
            long v92;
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

        if (arg0 == 0) {
            // goto LABEL_52;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_53;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // label LABEL_52:
            // goto LABEL_53;
        }
        v13 = arg0[1].longValue();
        v96 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v17 = arg0[0] instanceof tu;
        if (v17 == 0) {
            // label LABEL_56:
            // label LABEL_53:
            return null;
        }
        v95 = v13 ^ OM.a;
        if (((int)(NativeSupport.raw(71753, v90))) == 0) {
            v92 = Object.lookup();
            return null;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v62 = MethodType.methodType();
            v92.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v92;
            v80[1] = "\u00d8";
            v80[2] = v78;
            v90 = InternalUtil.invokeMethodHandle();
            v90 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(a1, 71753, v86);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.booleanValue();
        v38 = new tu();
        if (v38 != 0) {
            v96 = arg0[0].t();
            v97 = arg0[0].T();
            v98 = arg0[0].a();
            v99 = arg0[0].R();
            v100 = arg0[0].v();
            v101 = arg0[0].V();
            v102 = arg0[0].u();
            v103 = arg0[0].Q();
            v104 = arg0[0].c();
            super.<init>(v96);
        }
    }

    // native EA: 0x46ef3e3b00a0  ((La/h;)V)
    // lift confidence: high
    public void k(h arg0) {
        self.u = arg0;
    }

    // native EA: 0x46ef3e3b0190  (()La/Mf;)
    // lift confidence: high
    public Mf n() {
            return self.v;
    }

    // native EA: 0x46ef3e3b0290  (()La/th;)
    // lift confidence: high
    public th V() {
            return self.I;
    }

    // native EA: 0x46ef3e3b0390  (()La/MO;)
    // lift confidence: high
    public MO U() {
            return self.i;
    }

    // native EA: 0x46ef3e3b0490  (()La/h;)
    // lift confidence: high
    public h X() {
            return self.u;
    }

    // native EA: 0x46ef3e3b0590  ((La/h;JLjava/lang/Boolean;)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$loadPreset$0(h arg0, long arg1, Boolean arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v29;
            long v30;
            long v36;
            long v37;
            long v41;
            long v43;
            long v49;
            long v50;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v66;
            long v73;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v99;
            long v101;
            long v104;
            long v105;
            long v109;
            long v110;
            long v116;
            long v118;
            long v120;
            long v121;
            long v123;
            long v130;
            long v132;
            long v139;
            long v141;
            long v145;
            long v149;
            long v152;
            long v155;
            long v157;
            long v163;
            long v166;
            long v167;
            long v169;
            long v171;
            long v173;
            long v177;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v205;
            long v215;
            long v218;
            long v223;
            long v224;
            long v228;
            long v229;
            long v232;
            long v234;
            long v241;
            long v246;
            long v255;
            long v257;
            long v263;
            long v267;
            long v269;
            long v276;
            long v281;
            long v286;
            long v290;
            long v292;
            long v298;
            long v300;
            long v306;
            long v310;
            long v332;
            long v335;
            long v343;
            long v349;
            long v352;
            long v357;
            long v363;
            long v367;
            long v370;
            long v371;
            long v374;
            long v376;
            long v377;
            long v380;
            long v383;
            long v384;
            long v386;
            long v387;
            long v388;
            long v390;
            long v391;
            long v392;

        v12 = OM.a ^ arg1;
        if (((int)(NativeSupport.raw(71758, v386))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v64.findStatic();
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v64;
            v92[1] = "\u00d8";
            v92[2] = v90;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 71758, v98);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v383 = (int)(v24.booleanValue());
        v384 = v383;
        if (v383 == 0) {
            return null;
        }
        if (Boolean.class == 0) {
            v99 = NativeSupport.exceptionOccurred();
            v101 = env;
            if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                if ((v99 instanceof Pl) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            // label LABEL_89:
            if (((int)(NativeSupport.raw(71760, v386))) != 0) {
                // label LABEL_90:
                v109 = env;
                if (Object.class == 0) {
                    v99 = NativeSupport.raw(a1);
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                v110 = NativeSupport.raw(a1, 3, Object.class, 0);
                v110[0] = v99;
                if (Long.class == 0) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (Long.class == 0) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (Long.valueOf == 0) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                v116 = Long.valueOf();
                v110[1] = v116;
                if (NativeSupport.hasException()) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                v198 = Long.valueOf();
                v110[2] = v198;
                if (NativeSupport.hasException()) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (InternalUtil.class == 0) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (InternalUtil.class == 0) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (InternalUtil.invokeSpread == 0) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                v205 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (NativeSupport.hasException()) {
                    v99 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_361;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        // goto LABEL_362;
                    }
                    // goto LABEL_222;
                }
                if (v205 != 0) {
                    Throw();
                } else {
                    v215 = env;
                    if (NullPointerException.class == 0) {
                        v99 = NativeSupport.raw(a1);
                        v118 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_361;
                        }
                        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                            // goto LABEL_362;
                        }
                        // goto LABEL_222;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v99 = NativeSupport.exceptionOccurred();
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) != 0) {
                    // label LABEL_222:
                    // goto LABEL_223;
                }
                // label LABEL_362:
                v229 = env;
                // goto LABEL_363;
            }
            if (Object.class == 0) {
                v99 = NativeSupport.exceptionOccurred();
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            if (lookup == 0) {
                v99 = NativeSupport.exceptionOccurred();
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            v120 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v99 = NativeSupport.exceptionOccurred();
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_361;
            }
            if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                // goto LABEL_362;
            }
            // goto LABEL_222;
            v166 = env;
            if (Class.class == 0) {
                v99 = NativeSupport.raw(a1);
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            v167 = NativeSupport.raw(a1, 3, Class.class, 0);
            v169 = env;
            if (MethodHandles.Lookup.class == 0) {
                v99 = NativeSupport.raw(a1);
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
            v171 = env;
            if (String.class == 0) {
                v99 = NativeSupport.raw(a1);
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v167, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                v99 = NativeSupport.raw(a1);
                v118 = env;
                if (Pl.class == 0) {
                    // goto LABEL_361;
                }
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    // goto LABEL_362;
                }
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, v167, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_102;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            // goto LABEL_102;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_102;
            }
            v141 = env;
            if (self.findStatic == 0) {
                // goto LABEL_354;
            }
            v371 = NativeSupport.raw(a1, "c");
            v120.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v184 = env;
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v177);
            v184 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            v190 = env;
            if (Long.TYPE == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v192;
            v185[2] = Long.TYPE;
            // label LABEL_173:
            // label LABEL_306:
            if ((v196 instanceof Pl) == 0) {
                v229 = env;
                // goto LABEL_363;
            }
            // label LABEL_223:
            if (((int)(NativeSupport.raw(71770, v386))) == 0) {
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
                v257[1] = "\u00d8";
                v257[2] = v255;
                v386 = InternalUtil.invokeMethodHandle();
                v386 = InternalUtil.spreadOf();
                v263 = NewGlobalRef(v386);
                v386 = sub_46EF4360ED20(a1, 71770, v263);
            }
            v218 = new Object[3];
            v218[0] = v196;
            v223 = Long.valueOf();
            v218[1] = v223;
            v224 = Long.valueOf();
            v218[2] = v224;
            v228 = InternalUtil.invokeSpread();
            if (v228 == 0) {
                return null;
            }
            v229 = env;
            // label LABEL_363:
            NativeSupport.raw(a1);
            return null;
            v184 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v300[0] = v120;
            v300[1] = "\u00d8";
            v300[2] = v195;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v306 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 71760, v306);
            // goto LABEL_90;
            // goto LABEL_173;
            v196 = NativeSupport.raw(a1);
            // goto LABEL_306;
            NativeSupport.exceptionOccurred();
            // label LABEL_108:
            // goto LABEL_362;
            // label LABEL_107:
            NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        if (v228 != 0) {
            v383 = (int)(v228.booleanValue());
            if (((int)v383) == 0) {
                return null;
            }
            if (((int)(NativeSupport.raw(71762, v386))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_102;
                }
                if (lookup == 0) {
                    // goto LABEL_102;
                }
                v130 = Object.lookup();
                // goto LABEL_102;
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_353;
                }
                v132 = NativeSupport.raw(a1, 3, Class.class, 0);
                v29 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
                v29 = env;
                if (String.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v132, 1, String.class);
                v29 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v132, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_102;
                }
                v139 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                // goto LABEL_102;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_102;
                }
                v141 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_354;
                }
                v370 = NativeSupport.raw(a1, "c");
                v387 = v130.findStatic();
                // goto LABEL_102;
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_353;
                }
                v145 = NativeSupport.raw(a1, 2, Class.class, 0, v370, v139);
                if (Long.class == 0) {
                    // goto LABEL_102;
                }
                v149 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_355;
                }
                v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v145[0] = v152;
                v145[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_102;
                }
                v155 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                v29 = env;
                if (Object.class == 0) {
                    // goto LABEL_353;
                }
                v157 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
                v157[0] = v130;
                v157[1] = "\u00d8";
                v157[2] = v155;
                if (InternalUtil.class == 0) {
                    // goto LABEL_102;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_102;
                }
                v386 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_102;
                }
                v386 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                v163 = NewGlobalRef(v386);
                v386 = sub_46EF4360ED20(a1, 71762, v163);
            }
            v29 = env;
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v30 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_102;
            }
            if (Long.class == 0) {
                // goto LABEL_102;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_102;
            }
            v36 = Long.valueOf();
            v30[0] = v36;
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v37 = Long.valueOf();
            v30[1] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_102;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_102;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_102;
            }
            v41 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (((int)(NativeSupport.raw(71764, v386))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_102;
                }
                if (lookup == 0) {
                    // goto LABEL_102;
                }
                v267 = Object.lookup();
                // goto LABEL_102;
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_353;
                }
                v269 = NativeSupport.raw(a1, 3, Class.class, 0);
                v29 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
                v29 = env;
                if (String.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v269, 1, String.class);
                v29 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v269, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_102;
                }
                v276 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                // goto LABEL_102;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_102;
                }
                v141 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_354;
                }
                v374 = NativeSupport.raw(a1, "c");
                v267.findStatic();
                // goto LABEL_102;
                v29 = env;
                if (Class.class == 0) {
                    // goto LABEL_353;
                }
                v281 = NativeSupport.raw(a1, 3, Class.class, 0, v374, v276);
                v29 = env;
                if (Object.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v281, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_102;
                }
                v149 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_355;
                }
                v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v281[1] = v286;
                v281[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_102;
                }
                v290 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                v29 = env;
                if (Object.class == 0) {
                    // goto LABEL_353;
                }
                v292 = NativeSupport.raw(a1, 3, Object.class, 0, v281);
                v292[0] = v267;
                v292[1] = "\u00c2";
                v292[2] = v290;
                if (InternalUtil.class == 0) {
                    // goto LABEL_102;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_102;
                }
                v386 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_102;
                }
                v386 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                v298 = NewGlobalRef(v386);
                v386 = sub_46EF4360ED20(a1, 71764, v298);
            }
            v29 = env;
            if (Object.class == 0) {
                // goto LABEL_353;
            }
            v43 = NativeSupport.raw(a1, 3, Object.class, 0, v30);
            v43[0] = v41;
            if (Long.class == 0) {
                // goto LABEL_102;
            }
            if (Long.class == 0) {
                // goto LABEL_102;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_102;
            }
            v49 = Long.valueOf();
            v43[1] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v50 = Long.valueOf();
            v43[2] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_102;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_102;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_102;
            }
            v56 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (((int)(NativeSupport.raw(71766, v386))) != 0) {
                // goto LABEL_48;
            }
            if (Object.class == 0) {
                // goto LABEL_102;
            }
            if (lookup == 0) {
                // goto LABEL_102;
            }
            v310 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (Void.class == 0) {
                // goto LABEL_102;
            }
            v149 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_102;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_102;
            }
            v387 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (OM.class == 0) {
                // goto LABEL_102;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_102;
            }
            v121 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_103;
            }
            v390 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v388 = NativeSupport.raw(a1, 1, Class.class, 0);
            v29 = env;
            if (h.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, v388, 0, h.class);
            if (MethodType.class == 0) {
                // goto LABEL_102;
            }
            v376 = (int)(((int)(v388 >>> 32)) >>> 32);
            v388 = MethodType.methodType();
            v141 = env;
            v380 = NativeSupport.raw(a1, "lambda$loadPreset$1");
            v376 = 5;
            v391 = MethodHandleNatives.linkMethodHandleConstant();
            v149 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v332 = NativeSupport.raw(a1, 0, Class.class, 0, v376, OM.class, v380, v388);
            if (MethodType.class == 0) {
                // goto LABEL_102;
            }
            v388 = MethodType.methodType();
            // goto LABEL_102;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_353;
            }
            v335 = NativeSupport.raw(a1, 6, Class.class, 0, v332);
            v29 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
            v29 = env;
            if (String.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, v335, 1, String.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, v335, 2, MethodType.class);
            v335[3] = MethodType.class;
            v29 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, v335, 4, MethodHandle.class);
            v29 = env;
            if (MethodType.class == 0) {
                // goto LABEL_353;
            }
            NativeSupport.raw(a1, v335, 5, MethodType.class);
            v343 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            // goto LABEL_102;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_102;
            }
            v141 = env;
            v377 = NativeSupport.raw(a1, "metafactory");
            v392 = v310.findStatic();
            // goto LABEL_102;
            v29 = env;
            v349 = NativeSupport.raw(a1, 2, Class.class, 0, v377, v343);
            v349[0] = OM.class;
            v29 = env;
            NativeSupport.raw(a1, v349, 1, h.class);
            v352 = MethodType.methodType();
            v29 = env;
            v357 = NativeSupport.raw(a1, 6, Object.class, 0, v349);
            v357[0] = v310;
            v357[1] = "run";
            v357[2] = v352;
            v357[3] = v387;
            v357[4] = v391;
            v357[5] = v388;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_52;
            }
            v386 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_52;
            }
            v386 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v363 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 71766, v363);
            // label LABEL_48:
            v58 = env;
            if (Object.class != 0) {
                v59 = NativeSupport.raw(a1, 2, Object.class, 0, v43);
                v59[0] = self;
                v59[1] = arg0;
                if (InternalUtil.class == 0) {
                    // goto LABEL_52;
                }
                v61 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_52;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_52;
                }
                if (jp.class == 0) {
                    // goto LABEL_52;
                }
                if (self.execute == 0) {
                    // goto LABEL_52;
                }
                if (v56 != 0) {
                    v56.execute(v61);
                    return null;
                    // goto LABEL_52;
                }
                v367 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_52:
                v62 = NativeSupport.exceptionOccurred();
                // goto LABEL_358;
                v62 = NativeSupport.raw(a1);
            } else {
                v62 = NativeSupport.raw(a1);
            }
            // label LABEL_358:
            v118 = env;
            if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                // goto LABEL_362;
            }
            // goto LABEL_110;
            // goto LABEL_361;
            // goto LABEL_102;
            // goto LABEL_353;
            // label LABEL_102:
            v121 = env;
            // label LABEL_103:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_104;
            // label LABEL_353:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_104;
            // goto LABEL_354;
            // label LABEL_356:
            v123 = NativeSupport.raw(a1);
            // label LABEL_104:
            v118 = env;
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                // goto LABEL_362;
            }
            // label LABEL_110:
            // goto LABEL_223;
            // label LABEL_361:
            NativeSupport.raw(a1);
            // goto LABEL_362;
            // label LABEL_354:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_104;
            // label LABEL_355:
            // goto LABEL_356;
        } else {
            v104 = env;
            if (NullPointerException.class == 0) {
                v105 = NativeSupport.raw(a1);
                // label LABEL_87:
                v101 = env;
                if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
                    if ((v105 instanceof Pl) != 0) {
                        // goto LABEL_110;
                    }
                    // goto LABEL_362;
                }
                // goto LABEL_89;
                // goto LABEL_107;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_87;
    }

    // native EA: 0x46ef3e3b4a70  ((La/h;)V)
    // lift confidence: high
    private void lambda$loadPreset$1(h arg0) {
        if (self != 0) {
            self.V(arg0);
        }
    }

    // native EA: 0x46ef3e3b4b50  ((JLa/h;Ljava/lang/Boolean;)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$deletePreset$0(long arg0, h arg1, Boolean arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v43;
            long v47;
            long v50;
            long v53;
            long v59;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v87;
            long v92;
            long v95;
            long v98;
            long v106;
            long v108;
            long v112;
            long v118;
            long v124;
            long v127;
            long v133;
            long v138;
            long v141;
            long v144;
            long v156;
            long v159;
            long v165;
            long v167;
            long v171;
            long v185;
            long v186;
            long v187;
            long v188;
            long v190;
            long v191;
            long v192;
            long v193;
            long v198;

        v12 = arg0 ^ OM.a;
        if (((int)(NativeSupport.raw(71767, v187))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v59 = env;
            NativeSupport.raw(a1, v53, 2, MethodType.class);
            v61 = MethodType.methodType();
            v186 = v50.findStatic();
            return null;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00d8";
            v75[2] = v73;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 71767, v81);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(71768, v187))) == 0) {
            v192 = Object.lookup();
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v185 = v192.findStatic();
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v192;
            v108[1] = "\u00c2";
            v108[2] = v106;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 71768, v112);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v198 = v12 ^ 0x36A715565041;
        if (((int)(NativeSupport.raw(71769, v187))) == 0) {
            v192 = Object.lookup();
            v118 = env;
            v186 = NativeSupport.raw(a1, Void.class);
            v191 = new Class[0];
            v191 = MethodType.methodType();
            v124 = new Class[2];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, h.class);
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v188 = MethodHandleNatives.linkMethodHandleConstant();
            v138 = new Class[0];
            v193 = MethodType.methodType();
            v141 = new Class[6];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v141[3] = MethodType.class;
            v141[4] = MethodHandle.class;
            v141[5] = MethodType.class;
            v190 = MethodType.methodType();
            v190 = v192.findStatic();
            v156 = new Class[3];
            v156[0] = OM.class;
            v159 = env;
            NativeSupport.raw(a1, v156, 1, h.class);
            v156[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[6];
            v167[0] = v192;
            v167[1] = "run";
            v167[2] = v165;
            v167[3] = v191;
            v167[4] = v188;
            v167[5] = v193;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 71769, v171);
        }
        v39 = new Object[3];
        v39[0] = self;
        v39[1] = arg1;
        v43 = Long.valueOf();
        v39[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v37.execute(v47);
        }
    }

    // native EA: 0x46ef3e3b6c60  ((La/h;J)V)
    // lift confidence: low
    private void lambda$deletePreset$1(h arg0, long arg1) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x296, ExceptionClear x80, ExceptionOccurred x44, GetArrayLength x15, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x85, IsInstanceOf x47, IsSameObject x1, NewGlobalRef x29, NewIntArray x1, NewObjectArray x116, NewStringUTF x58, SetIntArrayRegion x15, SetObjectArrayElement x296, Throw x46, ThrowNew x20
        return;
    }

    // native EA: 0x46ef3e3c9a00  ((JLa/L6;)La/u;)
    // lift confidence: low
    private u lambda$createPreset$0(long arg0, L6 arg1) {
            long v11;
            long v12;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v45;
            long v49;
            long v52;
            long v57;
            long v58;
            long v62;
            byte v67;
            long v75;
            long v77;
            long v84;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v114;
            long v119;
            long v125;
            long v128;
            long v136;
            long v138;
            long v142;
            long v148;
            long v158;
            long v164;
            long v166;
            long v171;
            long v176;
            long v179;
            long v186;
            long v192;
            long v198;
            long v201;
            long v205;
            long v207;
            long v209;
            long v215;
            long v223;
            long v230;
            long v232;
            long v236;
            long v245;
            long v246;
            long v249;
            long v251;
            long v253;
            long v260;
            long v265;
            long v274;
            long v276;
            long v282;
            long v284;
            long v289;
            long v290;
            long v294;
            long v295;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v320;

        v11 = OM.a ^ arg0;
        v12 = (OM.a ^ arg0) ^ 0x4E3DBB2521C5;
        ol.d(arg1);
        if (((int)(NativeSupport.raw(71771, v312))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            v314 = v75.findStatic();
            return null;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v75;
            v101[1] = "\u00d8";
            v101[2] = v99;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 71771, v107);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(71772, v312))) == 0) {
            v109 = Object.lookup();
            return null;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            v109.findStatic();
            return null;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v109;
            v138[1] = "\u00c2";
            v138[2] = v136;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 71772, v142);
        }
        v29 = new Object[3];
        v29[0] = v27;
        v34 = Long.valueOf();
        v29[1] = v34;
        v35 = Long.valueOf();
        v29[2] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(71774, v312))) == 0) {
            v314 = Object.lookup();
            v148 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v320 = MethodType.methodType();
            v158 = new Class[1];
            v158[0] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = MethodHandleNatives.linkMethodHandleConstant();
            v171 = new Class[0];
            v313 = MethodType.methodType();
            v176 = new Class[6];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v176[3] = MethodType.class;
            v176[4] = MethodHandle.class;
            v176[5] = MethodType.class;
            v186 = MethodType.methodType();
            v315 = v314.findStatic();
            v192 = new Class[1];
            v192[0] = Long.TYPE;
            v198 = MethodType.methodType();
            v201 = new Object[6];
            v201[0] = v314;
            v201[1] = "run";
            v201[2] = v198;
            v201[3] = v320;
            v201[4] = v166;
            v201[5] = v313;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 71774, v205);
        }
        v41 = new Object[1];
        v45 = Long.valueOf();
        v41[0] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v39 == 0) {
            // goto LABEL_261;
        }
        v39.execute(v49);
        if (((int)(NativeSupport.raw(71776, v312))) == 0) {
            v207 = Object.lookup();
            return null;
            v209 = new Class[3];
            v209[0] = MethodHandles.Lookup.class;
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v215 = MethodType.methodType();
            return null;
            v207.findStatic();
            v223 = new Class[2];
            v223[0] = Long.TYPE;
            v223[1] = Long.TYPE;
            v230 = MethodType.methodType();
            v232 = new Object[3];
            v232[0] = v207;
            v232[1] = "\u00d8";
            v232[2] = v230;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 71776, v236);
        }
        v52 = new Object[2];
        v57 = Long.valueOf();
        v52[0] = v57;
        v58 = Long.valueOf();
        v52[1] = v58;
        v62 = InternalUtil.invokeSpread();
        v316 = (int)(v62.booleanValue());
        v67 = arg1.TV() instanceof u;
        if (v67 == 0) {
            // goto LABEL_262;
        }
        if ((arg1.TV()) != 0) {
            if (self.v != 0) {
                v317 = self.v.i(arg1.TV().K());
                v317 = v316;
                if ((((int)v316) != 0) || (v317 != 0)) {
                    return null;
                }
                if (L6.class == 0) {
                    // goto LABEL_217;
                }
                if (self.TV == 0) {
                    // goto LABEL_217;
                }
                if (arg1 != 0) {
                    v316 = arg1.TV();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    if (u.class == 0) {
                        // goto LABEL_217;
                    }
                    if ((v316 instanceof u) != 0) {
                        return null;
                    }
        }
                v245 = env;
                if (NullPointerException.class == 0) {
                    v246 = NativeSupport.raw(a1);
                    // label LABEL_219:
                    v249 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v246, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(71789, v312))) == 0) {
                                v251 = Object.lookup();
                                return null;
                                v253 = new Class[3];
                                v253[0] = MethodHandles.Lookup.class;
                                v253[1] = String.class;
                                v253[2] = MethodType.class;
                                v260 = MethodType.methodType();
                                return null;
                                v251.findStatic();
                                return null;
                                v265 = new Class[3];
                                v265[0] = Object.class;
                                v265[1] = Long.TYPE;
                                v265[2] = Long.TYPE;
                                v274 = MethodType.methodType();
                                v276 = new Object[3];
                                v276[0] = v251;
                                v276[1] = "\u00d8";
                                v276[2] = v274;
                                v312 = InternalUtil.invokeMethodHandle();
                                v312 = InternalUtil.spreadOf();
                                v282 = NewGlobalRef(v312);
                                v312 = sub_46EF4360ED20(a1, 71789, v282);
                            }
                            v284 = new Object[3];
                            v284[0] = v246;
                            v289 = Long.valueOf();
                            v284[1] = v289;
                            v290 = Long.valueOf();
                            v284[2] = v290;
                            v294 = InternalUtil.invokeSpread();
                            if (v294 != 0) {
                                v295 = env;
                                // label LABEL_266:
                                NativeSupport.raw(a1);
                                return null;
                            }
                            // goto LABEL_261;
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v295 = env;
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_217:
                v246 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
        }
        // label LABEL_261:
        // label LABEL_262:
    }

    // native EA: 0x46ef3e3cd090  ((J)V)
    // lift confidence: low
    private static void lambda$createPreset$1(long arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x262, GetArrayLength x15, GetStaticLongField x1, GetStaticObjectField x77, NewGlobalRef x26, NewIntArray x1, NewObjectArray x104, NewStringUTF x52, SetIntArrayRegion x15, SetObjectArrayElement x262, ThrowNew x16
        return;
    }

    public static void K(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean t() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean I() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e3dcda0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e3dcdb0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3e3dd540  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5D4D;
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
        if (OM.class == 0) {
            // goto LABEL_186;
        }
        if (OM.c == 0) {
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
        if (OM.c == 0) {
            // goto LABEL_183;
        }
        v129 = OM.c.get(v9);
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
        if (OM.class == 0) {
            // goto LABEL_23;
        }
        if (OM.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (OM.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, OM.class, OM.d);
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
        if (((int)(NativeSupport.raw(71830, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 71830, v84);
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
        if (((int)(NativeSupport.raw(71833, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 71833, v108);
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
                    v129 = NativeSupport.raw(a1, OM.class, OM.d);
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
                                    if (OM.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= OM.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(71835, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 71835, v112);
                                    }
                                    if (OM.b[0] == 0) {
                                        break;
                                    }
                                    v129 = OM.b[0].getBytes(v106);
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
                                    v129 = OM.a(v129);
                                    if (OM.c == 0) {
                                        break;
                                    }
                                    v129 = OM.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(71834, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4D004F002F0061);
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
                v30 = sub_46EF4360ED20(a1, 71834, v58);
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

    // native EA: 0x46ef3e3df240  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3e3df340  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = OM.a(v67);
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

    // native EA: 0x46ef3e3dfe80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (OM.class == 0) {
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
        if (OM.class == 0) {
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
        if (((int)(NativeSupport.raw(71836, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 71836, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(71837, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 71837, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(71838, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 71838, v82);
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
            super.<init>(v89, OM.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3e3e1030  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x15C3;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (OM.f == 0) {
            // goto LABEL_206;
        }
        v158 = OM.f.get(v9);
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
        if (OM.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= OM.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(OM.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(OM.e, v40, 2);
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
        if (OM.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = OM.g.get(v158);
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
            if (((int)(NativeSupport.raw(71839, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 71839, v119);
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
            if (((int)(NativeSupport.raw(71840, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 71840, v125);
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
                        if (((int)(NativeSupport.raw(71844, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4D004F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 71844, v155);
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
            if (OM.class == 0) {
                // goto LABEL_185;
            }
            if (OM.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (OM.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, OM.class, OM.g);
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
        if (OM.f == 0) {
            // goto LABEL_206;
        }
        v158 = OM.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3e3e3310  ((IJIIJ)I)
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

    // native EA: 0x46ef3e3e33e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = OM.b(v73);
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

    // native EA: 0x46ef3e3e3fe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (OM.class == 0) {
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
        if (((int)(NativeSupport.raw(71841, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 71841, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(71842, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 71842, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(71843, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 71843, v86);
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

    // native EA: 0x46ef3e3e5250  ((JJ)I)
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
        if (OM.class == 0) {
            // goto LABEL_138;
        }
        if (OM.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (OM.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= OM.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (OM.j[0] != 0) {
            // goto LABEL_7;
        }
        if (OM.class == 0) {
            // goto LABEL_138;
        }
        if (OM.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (OM.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= OM.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((OM.h[0] != 0) && ((OM.h[0] instanceof String) != 0)) {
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
                    v62 = ((-21) + ((v5 >> 35) & 0x7F)) + ((((-21) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = OM.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (OM.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = OM.h[0].toCharArray();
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
                        if (OM.class == 0) {
                            break;
                        }
                        if (OM.j == 0) {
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
                        if (OM.j == 0) {
                            // goto LABEL_135;
                        }
                        OM.j[(int)v6] = v50;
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

    // native EA: 0x46ef3e3e6110  (()V)
    // lift confidence: low
    private static void a() {
            long v40;
            long v42;
            long v51;
            long v53;
            long v55;
            long v57;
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
            long v89;
            long v91;
            long v92;
            long v94;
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
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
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
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            Object[] v206 = new Object[35];
            Object[] v217 = new Object[3];
            Object[] v220 = new Object[3];
            Object[] v222 = new Object[4];
            Object[] v224 = new Object[5];
            Object[] v227 = new Object[5];
            Object[] v230 = new Object[8];
            Object[] v243 = new Object[8];
            Object[] v246 = new Object[8];
            Object[] v259 = new Object[8];
            Object[] v262 = new Object[8];
            Object[] v265 = new Object[4];
            Object[] v266 = new Object[4];
            Object[] v267 = new Object[4];
            Object[] v268 = new Object[8];
            Object[] v270 = new Object[8];
            Object[] v272 = new Object[6];
            Object[] v273 = new Object[6];
            Object[] v274 = new Object[6];
            Object[] v275 = new Object[6];
            Object[] v276 = new Object[14];

        if (((int)(NativeSupport.raw(71845, v204))) != 0) {
            if (OM.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v55 = NativeSupport.newString(&0x9002A0019001D);
            v204 = v55.intern();
            v57 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(env, 71845, v57);
            if (OM.h != 0) {
                // label LABEL_7:
                OM.h[0] = v204;
                if (((int)(NativeSupport.raw(71846, v203))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x4D0030004B0048);
                    v203 = v59.intern();
                    v61 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 71846, v61);
                }
                OM.h[1] = v203;
                OM.h[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(71847, v202))) != 0) {
                    if (OM.j != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v202 = v62.intern();
                    v64 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 71847, v64);
                    if (OM.j != 0) {
                        // label LABEL_20:
                        OM.j[2] = v202;
                        if (((int)(NativeSupport.raw(71848, v201))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x4C0004000B002E);
                            v201 = v65.intern();
                            v67 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 71848, v67);
                        }
                        OM.h[3] = v201;
                        if (((int)(NativeSupport.raw(71849, v200))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v200 = v68.intern();
                            v70 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 71849, v70);
                        }
                        OM.h[4] = v200;
                        if (((int)(NativeSupport.raw(71850, v199))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x2A006D00770003);
                            v199 = v71.intern();
                            v73 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 71850, v73);
                        }
                        OM.h[5] = v199;
                        if (((int)(NativeSupport.raw(71851, v198))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&7864362);
                            v198 = v74.intern();
                            v76 = NewGlobalRef(v198);
                            v198 = sub_46EF4360ED20(env, 71851, v76);
                        }
                        OM.h[6] = v198;
                        if (((int)(NativeSupport.raw(71852, v197))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v77 = NativeSupport.newString(stack);
                            v197 = v77.intern();
                            v79 = NewGlobalRef(v197);
                            v197 = sub_46EF4360ED20(env, 71852, v79);
                        }
                        OM.h[7] = v197;
                        if (((int)(NativeSupport.raw(71853, v196))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x4A00240079002D);
                            v196 = v80.intern();
                            v82 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(env, 71853, v82);
                        }
                        OM.h[8] = v196;
                        if (((int)(NativeSupport.raw(71854, v195))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&0x8002200170062);
                            v195 = v83.intern();
                            v85 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(env, 71854, v85);
                        }
                        OM.h[9] = v195;
                        if (((int)(NativeSupport.raw(71855, v194))) != 0) {
                        } else {
                            __rdtsc();
                            v86 = NativeSupport.newString(&0xC005B00680014);
                            v194 = v86.intern();
                            v88 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(env, 71855, v88);
                        }
                        OM.h[10] = v194;
                        if (((int)(NativeSupport.raw(71856, v193))) != 0) {
                        } else {
                            __rdtsc();
                            v89 = NativeSupport.newString(&0x5B0001006B0063);
                            v193 = v89.intern();
                            v91 = NewGlobalRef(v193);
                            v193 = sub_46EF4360ED20(env, 71856, v91);
                        }
                        OM.h[11] = v193;
                        OM.h[12] = Void.TYPE;
                        if (((int)(NativeSupport.raw(71857, v192))) != 0) {
                            if (OM.j != 0) {
                                // label LABEL_57:
                                OM.j[12] = v192;
                                OM.h[13] = Double.TYPE;
                                if (((int)(NativeSupport.raw(71858, v191))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v191 = v40.intern();
                                    v42 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 71858, v42);
                                }
                                if (OM.j != 0) {
                                    OM.j[13] = v191;
                                    OM.h[14] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(71859, v190))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v51 = NativeSupport.newString(stack);
                                        v190 = v51.intern();
                                        v53 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 71859, v53);
                                    }
                                    if (OM.j != 0) {
                                        OM.j[14] = v190;
                                        if (((int)(NativeSupport.raw(71860, v189))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x1F006B00630027);
                                            v189 = v95.intern();
                                            v97 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 71860, v97);
                                        }
                                        OM.h[15] = v189;
                                        if (((int)(NativeSupport.raw(71861, v188))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x7B0030002D0051);
                                            v188 = v99.intern();
                                            v101 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 71861, v101);
                                        }
                                        OM.h[16] = v188;
                                        if (((int)(NativeSupport.raw(71862, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v187 = v103.intern();
                                            v105 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 71862, v105);
                                        }
                                        OM.h[17] = v187;
                                        if (((int)(NativeSupport.raw(71863, v186))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v186 = v107.intern();
                                            v109 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 71863, v109);
                                        }
                                        OM.h[18] = v186;
                                        if (((int)(NativeSupport.raw(71864, v185))) != 0) {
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
                                            v111 = NativeSupport.newString(stack);
                                            v185 = v111.intern();
                                            v113 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 71864, v113);
                                        }
                                        OM.h[19] = v185;
                                        if (((int)(NativeSupport.raw(71865, v184))) != 0) {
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
                                            v115 = NativeSupport.newString(stack);
                                            v184 = v115.intern();
                                            v117 = NewGlobalRef(v184);
                                            v184 = sub_46EF4360ED20(env, 71865, v117);
                                        }
                                        OM.h[20] = v184;
                                        if (((int)(NativeSupport.raw(71866, v183))) != 0) {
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
                                            v119 = NativeSupport.newString(stack);
                                            v183 = v119.intern();
                                            v121 = NewGlobalRef(v183);
                                            v183 = sub_46EF4360ED20(env, 71866, v121);
                                        }
                                        OM.h[21] = v183;
                                        if (((int)(NativeSupport.raw(71867, v182))) != 0) {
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
                                            v123 = NativeSupport.newString(stack);
                                            v182 = v123.intern();
                                            v125 = NewGlobalRef(v182);
                                            v182 = sub_46EF4360ED20(env, 71867, v125);
                                        }
                                        OM.h[22] = v182;
                                        if (((int)(NativeSupport.raw(71869, v181))) != 0) {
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
                                            v127 = NativeSupport.newString(&0x24002D0044002C);
                                            v181 = v127.intern();
                                            v129 = NewGlobalRef(v181);
                                            v181 = sub_46EF4360ED20(env, 71869, v129);
                                        }
                                        OM.h[23] = v181;
                                        if (((int)(NativeSupport.raw(71870, v180))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v180 = v131.intern();
                                            v133 = NewGlobalRef(v180);
                                            v180 = sub_46EF4360ED20(env, 71870, v133);
                                        }
                                        OM.h[24] = v180;
                                        if (((int)(NativeSupport.raw(71872, v179))) != 0) {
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
                                            v135 = NativeSupport.newString(stack);
                                            v179 = v135.intern();
                                            v137 = NewGlobalRef(v179);
                                            v179 = sub_46EF4360ED20(env, 71872, v137);
                                        }
                                        OM.h[25] = v179;
                                        if (((int)(NativeSupport.raw(71873, v178))) != 0) {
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
                                            v139 = NativeSupport.newString(stack);
                                            v178 = v139.intern();
                                            v141 = NewGlobalRef(v178);
                                            v178 = sub_46EF4360ED20(env, 71873, v141);
                                        }
                                        OM.h[26] = v178;
                                        if (((int)(NativeSupport.raw(71874, v177))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v177 = v143.intern();
                                            v145 = NewGlobalRef(v177);
                                            v177 = sub_46EF4360ED20(env, 71874, v145);
                                        }
                                        OM.h[27] = v177;
                                        if (((int)(NativeSupport.raw(71875, v176))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v176 = v147.intern();
                                            v149 = NewGlobalRef(v176);
                                            v176 = sub_46EF4360ED20(env, 71875, v149);
                                        }
                                        OM.h[28] = v176;
                                        if (((int)(NativeSupport.raw(71876, v175))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v175 = v151.intern();
                                            v153 = NewGlobalRef(v175);
                                            v175 = sub_46EF4360ED20(env, 71876, v153);
                                        }
                                        OM.h[29] = v175;
                                        if (((int)(NativeSupport.raw(71877, v174))) != 0) {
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
                                            v155 = NativeSupport.newString(stack);
                                            v174 = v155.intern();
                                            v157 = NewGlobalRef(v174);
                                            v174 = sub_46EF4360ED20(env, 71877, v157);
                                        }
                                        OM.h[30] = v174;
                                        if (((int)(NativeSupport.raw(71878, v173))) != 0) {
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
                                            v159 = NativeSupport.newString(&0x1B0078005E0055);
                                            v173 = v159.intern();
                                            v161 = NewGlobalRef(v173);
                                            v173 = sub_46EF4360ED20(env, 71878, v161);
                                        }
                                        OM.h[31] = v173;
                                        if (((int)(NativeSupport.raw(71879, v172))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v172 = v163.intern();
                                            v165 = NewGlobalRef(v172);
                                            v172 = sub_46EF4360ED20(env, 71879, v165);
                                        }
                                        OM.h[32] = v172;
                                        if (((int)(NativeSupport.raw(71881, v171))) != 0) {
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
                                            v167 = NativeSupport.newString(stack);
                                            v171 = v167.intern();
                                            v169 = NewGlobalRef(v171);
                                            v171 = sub_46EF4360ED20(env, 71881, v169);
                                        }
                                        OM.h[33] = v171;
                                        return;
                                    }
        }
                                // label LABEL_149:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v92 = NativeSupport.newString(stack);
                            v192 = v92.intern();
                            v94 = NewGlobalRef(v192);
                            v192 = sub_46EF4360ED20(env, 71857, v94);
                            if (OM.j != 0) {
                                // goto LABEL_57;
                            }
                        }
                        // goto LABEL_149;
                    }
                }
                // goto LABEL_149;
            }
        }
        // goto LABEL_149;
    }

    // native EA: 0x46ef3e3e9cd0  ((JJ)Ljava/lang/Class;)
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

        v53 = OM.a(arg0);
        v54 = v53;
        if (OM.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= OM.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((OM.h[0] == 0) || (v15 = OM.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((OM.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (OM.class == 0) {
            // goto LABEL_41;
        }
        if (OM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (OM.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, OM.class, OM.j);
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
        if (OM.class == 0) {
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
        if (OM.class == 0) {
            // goto LABEL_41;
        }
        if (OM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, OM.class, OM.h);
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

    // native EA: 0x46ef3e3ea4b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e3ea930  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.a == 0) {
            // goto LABEL_4;
        }
        v30 = OM.a(arg0);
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
                if (OM.class == 0) {
                    // goto LABEL_4;
                }
                if (OM.b == 0) {
                    // goto LABEL_4;
                }
                v30 = OM.b(v30);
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

    // native EA: 0x46ef3e3ead10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.a == 0) {
            // goto LABEL_4;
        }
        v150 = OM.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (OM.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (OM.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= OM.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (OM.h[0] != 0) {
            v16 = OM.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (OM.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (OM.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < OM.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (OM.j[0] != 0) {
                        v150 = OM.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (OM.j[0] != 0) {
                            v150 = OM.j[0].substring(v151);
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
                            if (OM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (OM.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = OM.b(v150);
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
                            if (OM.j[0] != 0) {
                                v150 = OM.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (OM.j[0] != 0) {
                                    v150 = OM.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (OM.j[0] != 0) {
                                        v150 = OM.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = OM.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (OM.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = OM.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (OM.h == 0) {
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
                                                if (OM.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                OM.h[(int)v151] = v124;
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
                                                        if (OM.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (OM.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = OM.b(v150);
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
                                            if (OM.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = OM.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(71868, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 71868, v94);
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
                                                if (((int)(NativeSupport.raw(71871, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 71871, v148);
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
                                            if (OM.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = OM.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = OM.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (OM.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (OM.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = OM.b(&0x444C9F768B9AB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = OM.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (OM.class == 0) {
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
        v108 = OM.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (OM.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = OM.h[0].getKey();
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

    // native EA: 0x46ef3e3eccf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e3ed470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.a == 0) {
            // goto LABEL_4;
        }
        v37 = OM.a(arg0);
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
                if (OM.class == 0) {
                    // goto LABEL_4;
                }
                if (OM.b == 0) {
                    // goto LABEL_4;
                }
                v37 = OM.b(v37);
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

    // native EA: 0x46ef3e3ed8d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.a == 0) {
            // goto LABEL_4;
        }
        v315 = OM.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (OM.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (OM.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= OM.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((OM.h[0] == 0) || (v16 = OM.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = OM.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (OM.h[0] != 0) {
                v315 = OM.h[0].getKey();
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
        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.b == 0) {
            // goto LABEL_4;
        }
        v315 = OM.b(v315);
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
                if (OM.class == 0) {
                    // goto LABEL_4;
                }
                if (OM.b == 0) {
                    // goto LABEL_4;
                }
                v315 = OM.b(v315);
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
        if (OM.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (OM.a == 0) {
                // goto LABEL_4;
            }
            v315 = OM.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(71880, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 71880, v105);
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
                v315 = OM.b(&0x444C9F768B9AB);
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
                            if (OM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (OM.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = OM.b(v315);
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
                        if (OM.h == 0) {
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
                        if (OM.h == 0) {
                            // goto LABEL_289;
                        }
                        OM.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(71882, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 71882, v172);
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
                        if (((int)(NativeSupport.raw(71883, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 71883, v197);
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
                        if (OM.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = OM.h[0].getName();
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
                        if (OM.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = OM.h[0].getName();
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
                                if (((int)(NativeSupport.raw(71884, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 71884, v223);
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
                        if (OM.class == 0) {
                            // goto LABEL_4;
                        }
                        if (OM.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = OM.b(&0x444C9F768B9AB);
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
            if (OM.class == 0) {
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

    // native EA: 0x46ef3e3f0df0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 161) {
            if ((((int)v138) != 67) && (((int)v138) != 107)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 214) || (((int)v138) == 162)) {
            // label LABEL_11:
            if (OM.class == 0) {
                // goto LABEL_22;
            }
            if (OM.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (OM.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, OM.class, OM.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (OM.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, OM.class, OM.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (OM.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, OM.class, OM.a, arg4);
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
                        case 67:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 214:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 107:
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
        if (OM.class == 0) {
            // goto LABEL_22;
        }
        if (OM.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, OM.class, OM.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (OM.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, OM.class, OM.h);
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
        if (OM.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, OM.class, OM.a, arg4);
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
                                if (v138 == 216) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 194) {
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
        if (((int)(NativeSupport.raw(71888, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 71888, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(71889, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 71889, v110);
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
        if (((int)(NativeSupport.raw(71890, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 71890, v113);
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

    // native EA: 0x46ef3e3f2c10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = OM.a(arg0);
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

    // native EA: 0x46ef3e3f3290  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (OM.class == 0) {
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
        if (OM.class == 0) {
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
        if (((int)(NativeSupport.raw(71885, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 71885, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(71886, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 71886, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(71887, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 71887, v79);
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
            super.<init>(v86, OM.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e3f4440  (()V)
    // lift confidence: low
    private static void _49151cec0236ac8972f63320d0b7ef77() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v82;
            long v87;
            long v96;
            long v98;
            long v104;
            long v105;
            long v107;
            long v108;
            long v110;
            int v112;
            int v115;
            long v122;
            long v129;
            long v131;
            long v132;
            long v134;
            int v138;
            int v140;
            long v141;
            long v144;
            long v145;
            long v147;
            int v162;
            int v164;
            int v167;
            long v174;
            long v181;
            long v186;
            long v187;
            long v189;
            long v194;
            long v195;
            long v197;
            long v201;
            long v204;
            int v205;
            long v212;
            int v215;
            int v216;
            long v226;
            long v231;
            long v233;
            long v234;
            long v236;
            long v250;
            long v251;
            long v253;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            int v289;
            int v291;
            long v293;
            int v294;
            long v296;
            int v297;
            long v299;
            int v300;
            long v302;
            int v303;
            int v305;
            int v309;
            long v310;
            int v311;
            long v312;
            int v313;
            long v314;
            int v315;
            long v316;
            int v317;
            long v318;
            int v319;
            long v320;
            int v321;
            long v322;
            int v323;
            long v324;
            int v325;
            int v332;
            long v336;
            long v343;
            long v345;
            long v347;
            long v348;
            long v350;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            int v374;
            int v379;
            long v388;
            long v397;
            long v398;
            long v399;
            long v400;
            long v404;
            long v405;
            long v406;
            long v407;
            long v409;
            long v422;
            int v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v434;
            int v496;
            int v499;
            Object[] v500 = new Object[2];
            Object[] v502 = new Object[2];
            Object[] v504 = new Object[2];
            Object[] v506 = new Object[4];
            Object[] v508 = new Object[4];
            Object[] v509 = new Object[6];
            Object[] v510 = new Object[36];
            Object[] v512 = new Object[47];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v397 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v397 == 0) {
            // goto LABEL_392;
        }
        v397 = v397.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dw == 0) {
            // goto LABEL_4;
        }
        v397 = odd.Dw(v397);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.a == 0) {
            // goto LABEL_4;
        }
        OM.a = v397;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = OM.a ^ 0x118E697F92F7;
        v397 = (int)(((OM.a ^ 0x118E697F92F7) >> 32) >>> 32);
        v397 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v397 = new Object[(int)v397];
        if (v397 == 0) {
            // goto LABEL_4;
        }
        if (OM.h == 0) {
            // goto LABEL_4;
        }
        OM.h = v397;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v397 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v397 = new String[(int)v397];
        if (v397 == 0) {
            // goto LABEL_4;
        }
        if (OM.j == 0) {
            // goto LABEL_4;
        }
        OM.j = v397;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (OM.a == 0) {
            // goto LABEL_4;
        }
        OM.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v397 = 1;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v399.m256i_i64[0] = v25;
        v399.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v399.m256i_i64[0] == 0) {
            // goto LABEL_392;
        }
        super.<init>(v399.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (OM.class == 0) {
            // goto LABEL_4;
        }
        if (OM.d == 0) {
            // goto LABEL_4;
        }
        OM.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v399.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(71891, v424))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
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
            v82 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = env;
            NativeSupport.raw(a1, v82, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v64;
            v98[1] = "\u00d8";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v424 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v424 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 71891, v104);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(71892, v434))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v105 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v434 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v434);
            v45 = sub_46EF4360ED20(a1, 71892, v107);
        }
        v397 = Cipher.getInstance(v45);
        v398 = (int)(((int)(v397 >>> 32)) >>> 32);
        v398 = 2;
        if (((int)(NativeSupport.raw(71893, v433))) != 0) {
        } else {
            __rdtsc();
            v108 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v433 = v108.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v110 = NewGlobalRef(v433);
            v50 = sub_46EF4360ED20(a1, 71893, v110);
        }
        v399.m256i_i64[0] = v50;
        v399.m256i_i64[0] = SecretKeyFactory.getInstance(v399);
        v399.m256i_i32[2] = 8;
        v54 = new byte[8];
        v399.m256i_i64[1] = v54;
        if (v54 != 0) {
            v399.m256i_i64[2] = v54;
            v399.m256i_i32[6] = 0;
            v56 = HIBYTE(OM.a);
            v400 = (int)(((int)(v56 >>> 32)) >>> 32);
            v407 = (byte)v56;
            v400 = (byte)v56;
            if ((v399.m256i_i32[6] >= v54.length) || (v399.m256i_i32[6] < 0)) {
                // goto LABEL_380;
            }
            NativeSupport.setByteArrayRegion(v54, v399.m256i_u32[6], 1, v400);
            do {
                v399.m256i_i64[2] = v399.m256i_i64[1];
                v399.m256i_i32[6] = 1;
                v400 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v399.m256i_i64[1] == 0) {
                    // goto LABEL_392;
                }
                v115 = v399.m256i_i64[1].length;
                if ((v399.m256i_i32[6] >= v115) || (v399.m256i_i32[6] < 0)) {
                    // goto LABEL_380;
                }
                NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v400);
                if (0 < 0xFF) {
                    v112 = 0 + 1;
                } else {
                    v499 = *v399.m256i_i8;
                    *v399.m256i_i8 = v499;
                }
                v399.m256i_i32[4] = ++v60;
                v399.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i64[2] = new DESKeySpec();
            if (v399.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v399.m256i_u64[2]) = *(v399.m256i_u64[1]);
            v399.m256i_i64[1] = v399.m256i_i64[3];
            v399.m256i_i64[2] = v399.m256i_i64[3];
            v399.m256i_i64[3] = v399.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v399.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v399.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v399.m256i_i64[0] == 0) {
                // goto LABEL_392;
            }
            v399.m256i_i64[0] = v399.m256i_i64[0].generateSecret(v399.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v122 = new IvParameterSpec();
            v399.m256i_i64[1] = v122;
            if (v122 == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i64[2] = v122;
            v399.m256i_i32[6] = 8;
            v399.m256i_i64[3] = new byte[8];
            if (v399.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v399.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v399.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v397 == 0) {
                // goto LABEL_392;
            }
            v397.init(v398);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v397 = 3;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v129 = new String[(int)v397];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v397 = 0;
            if (((int)(NativeSupport.raw(71894, v432))) != 0) {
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
                v132 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v432 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v432);
                v131 = sub_46EF4360ED20(a1, 71894, v134);
            }
            v397 = sub_46EF4360F510(a1, v131);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v422 = v397;
            while (1) {
                v406 = 0;
                v409 = 0;
                v140 = (-1) + 1;
                v398 = v140;
                v141 = (int)(((int)(v398 >>> 32)) >>> 32);
                v399.m256i_i32[2] = 56;
                v141 = 56 + v140;
                v399.m256i_i64[0] = v141;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v131 == 0) {
                    // goto LABEL_392;
                }
                v397 = v131.substring(v398);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v398 = -1;
                if (((int)(NativeSupport.raw(71898, v431))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v145 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v431 = v145.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v147 = NewGlobalRef(v431);
                    v144 = sub_46EF4360ED20(a1, 71898, v147);
                }
                v399.m256i_i64[0] = v144;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v397 == 0) {
                    // goto LABEL_392;
                }
                v398 = v397.getBytes(v399);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v399.m256i_i64[0] = v398;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v397 == 0) {
                    // goto LABEL_392;
                }
                v398 = v397.doFinal(v399);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (OM.class == 0) {
                    // goto LABEL_4;
                }
                if (OM.a == 0) {
                    // goto LABEL_4;
                }
                v398 = OM.a(v398);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v398 == 0) {
                    // goto LABEL_392;
                }
                v398 = v398.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v406) < 0xFF) {
                    v162 = v406 + 1;
        }
                v404 = 0;
                v399.m256i_i32[0] = v409;
                v399.m256i_i64[0] = v398;
                if (v129 == 0) {
                    // goto LABEL_392;
                }
                v129[(int)v409] = v398;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v397 = 56 + v140;
                v164 = 56 + v140;
                v398 = __PAIR64__((int)(v397 >>> 32), v422);
                if ((56 + v140) >= ((int)v422)) {
                    break;
                }
                v398 = v164;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v131 == 0) {
                    // goto LABEL_392;
                }
                v397 = v131.charAt(v398);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v404) == 255) {
                } else {
                    v167 = v404 + 1;
                }
                v138 = v409 + 1;
            }
            if (OM.class == 0) {
                // goto LABEL_4;
            }
            if (OM.b == 0) {
                // goto LABEL_4;
            }
            OM.b = v129;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v174 = new ConcurrentHashMap();
            if (v174 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v174 == 0) {
                // goto LABEL_392;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (OM.class == 0) {
                // goto LABEL_4;
            }
            if (OM.c == 0) {
                // goto LABEL_4;
            }
            OM.c = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v181 = new HashMap();
            if (v181 == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v181 == 0) {
                // goto LABEL_392;
            }
            super.<init>(v399);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (OM.class == 0) {
                // goto LABEL_4;
            }
            if (OM.g == 0) {
                // goto LABEL_4;
            }
            OM.g = v181;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(71899, v430))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v187 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v430 = v187.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v189 = NewGlobalRef(v430);
                v186 = sub_46EF4360ED20(a1, 71899, v189);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v397 = Cipher.getInstance(v186);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v398 = (int)(((int)(v397 >>> 32)) >>> 32);
            v398 = 2;
            if (((int)(NativeSupport.raw(71900, v429))) != 0) {
            } else {
                __rdtsc();
                v195 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v429 = v195.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v197 = NewGlobalRef(v429);
                v194 = sub_46EF4360ED20(a1, 71900, v197);
            }
            v399.m256i_i64[0] = v194;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i64[0] = SecretKeyFactory.getInstance(v399);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v399.m256i_i32[2] = 8;
            v201 = new byte[8];
            v399.m256i_i64[1] = v201;
            if (v201 == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i64[2] = v201;
            v399.m256i_i32[6] = 0;
            v400 = __PAIR64__((int)(v56 >>> 32), v407);
            if ((v399.m256i_i32[6] >= v201.length) || (v399.m256i_i32[6] < 0)) {
                // label LABEL_380:
                // goto LABEL_393;
            }
            NativeSupport.setByteArrayRegion(v201, v399.m256i_u32[6], 1, v400);
            do {
                v399.m256i_i64[2] = v399.m256i_i64[1];
                v404 = 1;
                v399.m256i_i32[6] = 1;
                v212 = ((long)(v14 << 8)) >> 56;
                v400 = (int)(((int)(v212 >>> 32)) >>> 32);
                v400 = (byte)v212;
                if (v399.m256i_i64[1] == 0) {
                    // goto LABEL_392;
                }
                v215 = v399.m256i_i64[1].length;
                if ((v399.m256i_i32[6] >= v215) || (v399.m256i_i32[6] < 0)) {
                    // goto LABEL_380;
                }
                NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v400);
                if (v404 >= 0xFF) {
                    v496 = *v399.m256i_i8;
                    *v399.m256i_i8 = v496;
                } else {
                    v216 = v404 + 1;
                }
                v205 = v404 + 1;
                v399.m256i_i32[4] = v404 + 1;
                v399.m256i_i32[6] = 8;
                v204 = 8 + 8;
                v404 = v216;
            } while (v204 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i64[2] = new DESKeySpec();
            if (v399.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v399.m256i_u64[2]) = *(v399.m256i_u64[1]);
            v399.m256i_i64[1] = v399.m256i_i64[3];
            v399.m256i_i64[2] = v399.m256i_i64[3];
            v399.m256i_i64[3] = v399.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v399.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v399.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v399.m256i_i64[0] == 0) {
                // goto LABEL_392;
            }
            v399.m256i_i64[0] = v399.m256i_i64[0].generateSecret(v399.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v226 = new IvParameterSpec();
            v399.m256i_i64[1] = v226;
            if (v226 == 0) {
                // goto LABEL_4;
            }
            v399.m256i_i64[2] = v226;
            v399.m256i_i32[6] = 8;
            v399.m256i_i64[3] = new byte[8];
            if (v399.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v399.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v399.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v397 == 0) {
                // goto LABEL_392;
            }
            v397.init(v398);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v397 = 21;
            v231 = new long[21];
            if (v231 == 0) {
                // goto LABEL_4;
            }
            v397 = 0;
            if (((int)(NativeSupport.raw(71902, v428))) != 0) {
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
                v234 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v428 = v234.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v236 = NewGlobalRef(v428);
                v233 = sub_46EF4360ED20(a1, 71902, v236);
            }
            v397 = sub_46EF4360F510(a1, v233);
            v398 = 0;
            v399.m256i_i32[0] = 8;
            // label LABEL_253:
            v405 = v397;
            v404 = 8;
            if (v233 == 0) {
                // goto LABEL_392;
            }
            v397 = v233.substring(v398);
            if (((int)(NativeSupport.raw(71904, v427))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v251 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v427 = v251.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v253 = NewGlobalRef(v427);
                v250 = sub_46EF4360ED20(a1, 71904, v253);
            }
            if (v397 != 0) {
                v397 = v397.getBytes(v250);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v398 = 0;
                v399.m256i_i64[0] = v397;
                v399.m256i_i32[2] = 0;
                if (v397 != 0) {
                    if ((v399.m256i_i32[2] < v397.length) && (v399.m256i_i32[2] >= 0)) {
                        v257 = GetPrimitiveArrayCritical(v397, 0);
                        v399.m256i_i32[0] = *(v257 + v399.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v397, v257, 2);
                        v399.m256i_i64[0] = ((long)v399.m256i_u32[0]) << 56;
                        v399.m256i_i64[1] = v397;
                        v399.m256i_i32[4] = 1;
                        if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                            v259 = GetPrimitiveArrayCritical(v397, 0);
                            v399.m256i_i32[2] = *(v259 + v399.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v397, v259, 2);
                            v399.m256i_i64[2] = 2;
                            v399.m256i_i64[0] = ((long)v399.m256i_u8[8]) << 48;
                            v399.m256i_i64[1] = v397;
                            if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                                v261 = GetPrimitiveArrayCritical(v397, 0);
                                v399.m256i_i32[2] = *(v261 + v399.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v397, v261, 2);
                                v399.m256i_i64[2] = 3;
                                v399.m256i_i64[0] = ((long)v399.m256i_u8[8]) << 40;
                                v399.m256i_i64[1] = v397;
                                if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                                    v263 = GetPrimitiveArrayCritical(v397, 0);
                                    v399.m256i_i32[2] = *(v263 + v399.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v397, v263, 2);
                                    v399.m256i_i64[2] = 4;
                                    v399.m256i_i64[0] = ((long)v399.m256i_u8[8]) << 32;
                                    v399.m256i_i64[1] = v397;
                                    if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                                        v265 = GetPrimitiveArrayCritical(v397, 0);
                                        v399.m256i_i32[2] = *(v265 + v399.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v397, v265, 2);
                                        v399.m256i_i64[2] = 5;
                                        v399.m256i_i64[0] = (int)(v399.m256i_i32[2] << 24);
                                        v399.m256i_i64[1] = v397;
                                        if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                                            v267 = GetPrimitiveArrayCritical(v397, 0);
                                            v399.m256i_i32[2] = *(v267 + v399.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v397, v267, 2);
                                            v399.m256i_i64[2] = 6;
                                            v399.m256i_i64[0] = v399.m256i_u8[8] << 16;
                                            v399.m256i_i64[1] = v397;
                                            if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                                                v269 = GetPrimitiveArrayCritical(v397, 0);
                                                v399.m256i_i32[2] = *(v269 + v399.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v397, v269, 2);
                                                v399.m256i_i64[2] = 7;
                                                v399.m256i_i64[0] = (int)(v399.m256i_i16[4] << 8);
                                                v399.m256i_i64[1] = v397;
                                                if ((v399.m256i_i32[4] < v397.length) && (v399.m256i_i32[4] >= 0)) {
                                                    v271 = GetPrimitiveArrayCritical(v397, 0);
                                                    v399.m256i_i32[2] = *(v271 + v399.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v397, v271, 2);
                                                    v399.m256i_i64[0] = v399.m256i_u8[8];
                                                    v399.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v399.m256i_u64[1]) = *v399.m256i_i8;
                                                    v399.m256i_i64[0] = v399.m256i_i64[2];
                                                    v399.m256i_i32[2] = 8;
                                                    v273 = new byte[8];
                                                    v399.m256i_i64[1] = v273;
                                                    if (v273 != 0) {
                                                        v423 = 0 + 1;
                                                        while (1) {
                                                            v407 = v404;
                                                            v405 = v405;
                                                            v399.m256i_i64[2] = v273;
                                                            v399.m256i_i32[6] = 0;
                                                            v400 = (int)(SHIBYTE(v399.m256i_i64[1]));
                                                            if (v399.m256i_i32[6] >= v273.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v273, v399.m256i_u32[6], 1, v400);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 1;
                                                            v400 = (int)(SBYTE6(v399.m256i_i64[1]));
                                                            v289 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v289) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v400);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 2;
                                                            v400 = (int)(SBYTE5(v399.m256i_i64[1]));
                                                            v291 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v291) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v400);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 3;
                                                            v293 = (int)(v399.m256i_i64[1] >>> 32);
                                                            v293 = SBYTE4(v399.m256i_i64[1]);
                                                            v294 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v294) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v293);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 4;
                                                            v296 = v399.m256i_i64[1] >> 24;
                                                            v296 = SBYTE3(v399.m256i_i64[1]);
                                                            v297 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v297) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v296);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 5;
                                                            v299 = v399.m256i_i64[1] >> 16;
                                                            v299 = SBYTE2(v399.m256i_i64[1]);
                                                            v300 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v300) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v299);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 6;
                                                            v302 = v399.m256i_i64[1] >> 8;
                                                            v302 = SBYTE1(v399.m256i_i64[1]);
                                                            v303 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v303) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v302);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 7;
                                                            v400 = (int)(((int)(v399.m256i_i64[1] >>> 32)) >>> 32);
                                                            v400 = (byte)v399.m256i_i64[1];
                                                            v305 = v399.m256i_i64[1].length;
                                                            if ((v399.m256i_i32[6] >= v305) || (v399.m256i_i32[6] < 0)) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v399.m256i_i64[1], v399.m256i_u32[6], 1, v400);
                                                            v399.m256i_i64[1] = v397;
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v399.m256i_i64[1] == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v399.m256i_i64[1] = v399.m256i_i64[1].doFinal(v399.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v399.m256i_i32[4] = 0;
                                                            if (v399.m256i_i64[1] == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v309 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[4] >= v309) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[2] = *(v310 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v310, 2);
                                                            v399.m256i_i64[1] = ((long)v399.m256i_u32[2]) << 56;
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v399.m256i_i32[6] = 1;
                                                            v311 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v311) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v312 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v312 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v312, 2);
                                                            v399.m256i_i64[3] = 2;
                                                            v399.m256i_i64[1] = ((long)v399.m256i_u8[16]) << 48;
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v313 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v313) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v314 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v314 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v314, 2);
                                                            v399.m256i_i64[3] = 3;
                                                            v399.m256i_i64[1] = ((long)v399.m256i_u8[16]) << 40;
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v315 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v315) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v316 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v316 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v316, 2);
                                                            v399.m256i_i64[3] = 4;
                                                            v399.m256i_i64[1] = ((long)v399.m256i_u8[16]) << 32;
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v317 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v317) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v318 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v318 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v318, 2);
                                                            v399.m256i_i64[3] = 5;
                                                            v399.m256i_i64[1] = (int)(v399.m256i_i32[4] << 24);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v319 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v319) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v320 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v320 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v320, 2);
                                                            v399.m256i_i64[3] = 6;
                                                            v399.m256i_i64[1] = v399.m256i_u8[16] << 16;
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v321 = v399.m256i_i64[1].length;
                                                            if (v399.m256i_i32[6] >= v321) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v322 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v322 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v322, 2);
                                                            v399.m256i_i64[3] = 7;
                                                            v399.m256i_i64[1] = (int)(v399.m256i_i16[8] << 8);
                                                            v399.m256i_i64[2] = v399.m256i_i64[1];
                                                            v323 = v399.m256i_i64[1].length;
                                                            if ((v399.m256i_i32[6] >= v323) || (v399.m256i_i32[6] < 0)) {
                                                                // goto LABEL_380;
                                                            }
                                                            v324 = GetPrimitiveArrayCritical(v399.m256i_i64[1], 0);
                                                            v399.m256i_i32[4] = *(v324 + v399.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v399.m256i_i64[1], v324, 2);
                                                            v399.m256i_i64[3] = 255;
                                                            v399.m256i_i64[1] = v399.m256i_u8[16];
                                                            *(v399.m256i_u64[1]) = *v399.m256i_i8;
                                                            v399.m256i_i64[0] = v399.m256i_i64[2];
                                                            if (v404 >= 0xFF) {
                                                            } else {
                                                                v325 = v404 + 1;
                                                            }
                                                            if (v399.m256i_i32[2] != 0) {
                                                                if (v231 == 0) {
                                                                    // goto LABEL_392;
                                                                }
                                                                if ((((int)v398) >= v231.length) || (((int)v398) < 0)) {
                                                                    // goto LABEL_380;
                                                                }
                                                                SetLongArrayRegion(v231, (int)v398, 1, v399.m256i_i64[0]);
                                                                v397 = v407;
                                                                v398 = v405;
                                                                if (((int)v407) < ((int)v405)) {
                                                                    if (v325 == 255) {
                                                                    } else {
                                                                        v374 = v325 + 1;
                                                                    }
                                                                    v398 = v407;
                                                                    v379 = v407 + 8;
                                                                    v399.m256i_i32[0] = v407 + 8;
                                                                    // goto LABEL_253;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(71905, v426))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v343 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v426 = v343.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v345 = NewGlobalRef(v426);
                                                                    v336 = sub_46EF4360ED20(a1, 71905, v345);
                                                                }
                                                                v397 = sub_46EF4360F510(a1, v336);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v397 == 0) {
                                                                    // goto LABEL_392;
                                                                }
                                                                if ((((int)v336) >= v397.length) || (((int)v336) < 0)) {
                                                                    // goto LABEL_380;
                                                                }
                                                                SetLongArrayRegion(v231, (int)v336, 1, v399.m256i_i64[0]);
                                                                v397 = v407;
                                                                v398 = v405;
                                                                if (((int)v407) >= ((int)v405)) {
                                                                    OM.e = v231;
                                                                    v388 = new ConcurrentHashMap();
                                                                    if (v388 != 0) {
                                                                        if (v388 == 0) {
                                                                            // goto LABEL_392;
                                                                        }
                                                                        super.<init>();
                                                                        OM.f = v388;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v325 == 255) {
                                                                    // goto LABEL_344;
                                                                }
                                                                ++v332;
                                                            }
                                                            // label LABEL_344:
                                                            v406 = 0;
                                                            v405 = v405;
                                                            v398 = v407;
                                                            v409 = v407 + 8;
                                                            v399.m256i_i32[0] = v407 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v233 == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v397 = v233.substring(v398);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(71906, v425))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v348 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v425 = v348.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v350 = NewGlobalRef(v425);
                                                                v347 = sub_46EF4360ED20(a1, 71906, v350);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v397 == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v397 = v397.getBytes(v347);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v398 = v423;
                                                            v399.m256i_i64[0] = v397;
                                                            v399.m256i_i32[2] = 0;
                                                            if (v397 == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            if (v399.m256i_i32[2] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[2] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v353 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[0] = *(v353 + v399.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v397, v353, 2);
                                                            v399.m256i_i64[0] = ((long)v399.m256i_u32[0]) << 56;
                                                            v399.m256i_i64[1] = v397;
                                                            v399.m256i_i32[4] = 1;
                                                            if (v399.m256i_i32[4] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v355 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v355 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v355, 2);
                                                            v399.m256i_i64[2] = 2;
                                                            v399.m256i_i64[0] = ((long)v399.m256i_u8[8]) << 48;
                                                            v399.m256i_i64[1] = v397;
                                                            if (v399.m256i_i32[4] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v357 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v357 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v357, 2);
                                                            v399.m256i_i64[2] = 3;
                                                            v399.m256i_i64[0] = ((long)v399.m256i_u8[8]) << 40;
                                                            v399.m256i_i64[1] = v397;
                                                            if (v399.m256i_i32[4] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v359 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v359 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v359, 2);
                                                            v399.m256i_i64[2] = 4;
                                                            v399.m256i_i64[0] = ((long)v399.m256i_u8[8]) << 32;
                                                            v399.m256i_i64[1] = v397;
                                                            if (v399.m256i_i32[4] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v361 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v361 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v361, 2);
                                                            v399.m256i_i64[2] = 5;
                                                            v399.m256i_i64[0] = (int)(v399.m256i_i32[2] << 24);
                                                            v399.m256i_i64[1] = v397;
                                                            if (v399.m256i_i32[4] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v363 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v363 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v363, 2);
                                                            v399.m256i_i64[2] = 6;
                                                            v399.m256i_i64[0] = v399.m256i_u8[8] << 16;
                                                            v399.m256i_i64[1] = v397;
                                                            if (v399.m256i_i32[4] >= v397.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v399.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v365 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v365 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v365, 2);
                                                            v399.m256i_i64[2] = 7;
                                                            v399.m256i_i64[0] = (int)(v399.m256i_i16[4] << 8);
                                                            v399.m256i_i64[1] = v397;
                                                            if ((v399.m256i_i32[4] >= v397.length) || (v399.m256i_i32[4] < 0)) {
                                                                // goto LABEL_380;
                                                            }
                                                            v367 = GetPrimitiveArrayCritical(v397, 0);
                                                            v399.m256i_i32[2] = *(v367 + v399.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v397, v367, 2);
                                                            *v399.m256i_i8 = v399.m256i_u8[8] | ((int)v399.m256i_u64[0]);
                                                            *(v399.m256i_u64[1]) = *v399.m256i_i8;
                                                            v399.m256i_i64[0] = v399.m256i_i64[2];
                                                            v399.m256i_i32[2] = 8;
                                                            v399.m256i_i64[1] = new byte[8];
                                                            ++v423;
                                                            if (v399.m256i_i64[1] == 0) {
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
                    // goto LABEL_380;
                }
            }
            // label LABEL_392:
            // label LABEL_393:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
