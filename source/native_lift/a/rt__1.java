package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/rt
public class rt {

    private static String w; // Ljava/lang/String;
    private static List s; // Ljava/util/List;
    private static List p; // Ljava/util/List;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public rt() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fe7f510  (()Ljava/nio/file/Path;)
    // lift confidence: low
    public static Path k() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v36;
            long v40;
            long v44;
            long v50;
            long v51;
            long v54;
            long v56;
            long v58;
            long v65;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v97;
            long v102;
            long v105;
            long v113;
            long v115;
            long v119;
            long v121;
            long v123;
            long v130;
            long v135;
            long v145;
            long v147;
            long v151;
            long v160;
            long v161;
            long v162;
            long v163;
            long v165;

        v6 = rt.a ^ 0x7D01BCA7B3FB;
        if (((int)(NativeSupport.raw(20761, v160))) == 0) {
            v56 = Object.lookup();
            return null;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v165 = v56.findStatic();
            return null;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "\u00e1";
            v81[2] = v79;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 20761, v87);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(20762, v160))) == 0) {
            v89 = Object.lookup();
            return null;
            v91 = new Class[3];
            v91[0] = MethodHandles.Lookup.class;
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v97 = MethodType.methodType();
            return null;
            v89.findStatic();
            return null;
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, Object.class);
            v102[1] = Long.TYPE;
            v102[2] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v89;
            v115[1] = "\u00c8";
            v115[2] = v113;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 20762, v119);
        }
        v20 = new Object[3];
        v20[0] = v18;
        v25 = Long.valueOf();
        v20[1] = v25;
        v26 = Long.valueOf();
        v20[2] = v26;
        v30 = InternalUtil.invokeSpread();
        v162 = 49;
        v163 = rt.a ^ 0x4ACEB4373F25E8A1;
        if (((int)(NativeSupport.raw(20764, v160))) == 0) {
            v121 = Object.lookup();
            return null;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            return null;
            v121.findStatic();
            return null;
            v135 = new Class[2];
            v135[0] = Integer.TYPE;
            v135[1] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v121;
            v147[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v147[2] = v145;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 20764, v151);
        }
        v32 = new Object[2];
        v36 = Integer.valueOf();
        v32[0] = v36;
        v40 = Long.valueOf();
        v32[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            v161 = v30.resolve(v44);
            v162 = 0;
            v162 = new FileAttribute[(int)v162];
            if (v162 != 0) {
                v50 = env;
                if (Files.createDirectories == 0) {
                    v51 = NativeSupport.raw(a1);
                    // label LABEL_48:
                    v54 = env;
                    if (IOException.class != 0) {
                        if ((NativeSupport.raw(a1, v51, IOException.class)) != 0) {
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v51);
                    return null;
                }
                v161 = NativeSupport.raw(a1, Files.class, Files.createDirectories, v161);
                return null;
            }
            v51 = NativeSupport.exceptionOccurred();
            // goto LABEL_48;
        }
    }

    // native EA: 0x46ef3fe81330  (()Ljava/util/List;)
    // lift confidence: low
    public static List p() {
            long v6;
            long v7;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v32;
            long v39;
            long v42;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v76;
            long v79;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            long v102;
            long v103;
            byte v107;
            long v109;
            long v116;
            long v118;
            long v122;
            long v127;
            long v129;
            long v133;
            long v135;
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
            long v175;
            long v180;
            long v182;
            long v186;
            long v188;
            long v194;
            long v197;
            long v198;
            long v204;
            long v205;
            long v209;
            long v211;
            long v212;
            long v214;
            long v221;
            long v223;
            long v227;
            long v232;
            long v234;
            long v238;
            long v240;
            long v246;
            long v249;
            long v254;
            long v255;
            long v259;
            long v260;
            long v263;
            long v265;
            long v272;
            long v277;
            long v286;
            long v288;
            long v294;
            long v301;
            long v303;
            long v305;
            long v310;
            long v312;

        v6 = rt.a ^ 0x14D713ADE003;
        v7 = rt.a ^ 0x563C67758980;
        v310 = rt.k();
        if (((int)(NativeSupport.raw(20768, v312))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v67[2] = v65;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 20768, v73);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v310 = v22.intValue();
        return null;
        v28 = Long.valueOf(v7);
        v7[0] = /*value unresolved*/ null;
        v32 = rt.R(v7);
        v310 = rt.R(v7);
        if (v310 == 0) {
            // label LABEL_36:
            // label LABEL_38:
            v310 = List.of(v310);
            return null;
        }
        if (v32 == 0) {
            // label LABEL_35:
            // goto LABEL_36;
        }
        if (Path.class == 0) {
            // goto LABEL_69;
        }
        if (self.equals == 0) {
            // goto LABEL_69;
        }
        if (v310 == 0) {
            v75 = env;
            if (NullPointerException.class == 0) {
                v76 = NativeSupport.raw(a1);
                // label LABEL_70:
                v79 = env;
                if (Pl.class == 0) {
                    // label LABEL_103:
                    NativeSupport.raw(a1);
                    // goto LABEL_238;
                }
                if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
                    if ((v76 instanceof Pl) == 0) {
                        // goto LABEL_238;
                    }
                    // goto LABEL_132;
                }
                if (((int)(NativeSupport.raw(20776, v312))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_91;
                    }
                    if (lookup == 0) {
                        // goto LABEL_91;
                    }
                    v96 = Object.lookup();
                    // goto LABEL_91;
                    v82 = env;
                    if (Class.class == 0) {
                        // goto LABEL_129;
                    }
                    v109 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v82 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_129;
                    }
                    NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
                    v82 = env;
                    if (String.class == 0) {
                        // goto LABEL_129;
                    }
                    NativeSupport.raw(a1, v109, 1, String.class);
                    v82 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_129;
                    }
                    NativeSupport.raw(a1, v109, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_91;
                    }
                    v116 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_91;
                    }
                    // goto LABEL_91;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_91;
                    }
                    v118 = env;
                    if (self.findStatic == 0) {
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_130;
                    }
                    v301 = NativeSupport.raw(a1, aBxes);
                    v96.findStatic();
                    // goto LABEL_91;
                    v82 = env;
                    if (Class.class == 0) {
                        // goto LABEL_129;
                    }
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v301, v116);
                    v82 = env;
                    if (Object.class == 0) {
                        // goto LABEL_129;
                    }
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_91;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_279;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_91;
                    }
                    v133 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_91;
                    }
                    v82 = env;
                    if (Object.class == 0) {
                        // label LABEL_129:
                        v97 = NativeSupport.raw(a1);
                        // goto LABEL_130;
                    }
                    v135 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v135[0] = v96;
                    v135[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v135[2] = v133;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_91;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_91;
                    }
                    v312 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_91;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_91;
                    }
                    v312 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_91;
                    }
                    v141 = NewGlobalRef(v312);
                    v312 = sub_46EF4360ED20(a1, 20776, v141);
                }
                v82 = env;
                v83 = NativeSupport.raw(a1, 3, Object.class, 0);
                v83[0] = v76;
                if (Long.class == 0) {
                    // goto LABEL_91;
                }
                if (Long.class == 0) {
                    // goto LABEL_91;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_91;
                }
                v89 = Long.valueOf();
                v83[1] = v89;
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
                v90 = Long.valueOf();
                v83[2] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_91;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_91;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_91;
                }
                v94 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_91;
                }
                if (v94 != 0) {
                    Throw();
                    // label LABEL_91:
                    v97 = NativeSupport.exceptionOccurred();
                    // label LABEL_130:
                    v143 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_237;
                    }
                    if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                        // goto LABEL_238;
                    }
                    // label LABEL_132:
                    if (((int)(NativeSupport.raw(20778, v312))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_149;
                        }
                        if (lookup == 0) {
                            // goto LABEL_149;
                        }
                        v159 = Object.lookup();
                        // goto LABEL_149;
                        v145 = env;
                        if (Class.class == 0) {
                            // goto LABEL_175;
                        }
                        v162 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v145 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_175;
                        }
                        NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
                        v145 = env;
                        if (String.class == 0) {
                            // goto LABEL_175;
                        }
                        NativeSupport.raw(a1, v162, 1, String.class);
                        v145 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_175;
                        }
                        NativeSupport.raw(a1, v162, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_149;
                        }
                        v169 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_149;
                        }
                        // goto LABEL_149;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_149;
                        }
                        v171 = env;
                        if (self.findStatic == 0) {
                            v160 = NativeSupport.raw(a1);
                            // goto LABEL_176;
                        }
                        v303 = NativeSupport.raw(a1, aBxes);
                        v159.findStatic();
                        // goto LABEL_149;
                        v145 = env;
                        if (Class.class == 0) {
                            // goto LABEL_175;
                        }
                        v175 = NativeSupport.raw(a1, 3, Class.class, 0, v303, v169);
                        v145 = env;
                        if (Object.class == 0) {
                            // goto LABEL_175;
                        }
                        NativeSupport.raw(a1, v175, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_149;
                        }
                        v180 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_284:
                            v160 = NativeSupport.raw(a1);
                            // label LABEL_176:
                            v143 = env;
                            if ((NativeSupport.raw(a1, v160, Pl.class)) != 0) {
                                // goto LABEL_178;
                            }
                            // label LABEL_238:
                            v260 = env;
                            // goto LABEL_239;
                            // label LABEL_237:
                            NativeSupport.raw(a1);
                            // goto LABEL_238;
                        }
                        v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v175[1] = v182;
                        v175[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_149;
                        }
                        v186 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_149;
                        }
                        v145 = env;
                        if (Object.class == 0) {
                            // label LABEL_175:
                            v160 = NativeSupport.raw(a1);
                            // goto LABEL_176;
                        }
                        v188 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                        v188[0] = v159;
                        v188[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v188[2] = v186;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_149;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_149;
                        }
                        v312 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_149;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_149;
                        }
                        v312 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_149;
                        }
                        v194 = NewGlobalRef(v312);
                        v312 = sub_46EF4360ED20(a1, 20778, v194);
                    }
                    v145 = env;
                    v146 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v146[0] = v97;
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_149;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_149;
                    }
                    v152 = Long.valueOf();
                    v146[1] = v152;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    v153 = Long.valueOf();
                    v146[2] = v153;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_149;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_149;
                    }
                    v157 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_149;
                    }
                    if (v157 != 0) {
                        Throw();
                        // label LABEL_149:
                        v160 = NativeSupport.exceptionOccurred();
                        // goto LABEL_176;
                    }
                    v180 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_149;
                    // goto LABEL_284;
                    // goto LABEL_175;
                }
                v127 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_91;
                // label LABEL_279:
                v97 = NativeSupport.raw(a1);
                // goto LABEL_130;
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_69:
            v76 = NativeSupport.exceptionOccurred();
            // goto LABEL_70;
        }
        v310 = v157.equals(0xBB77D1C90B5495E8);
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (((int)v310) != 0) {
            // goto LABEL_35;
        }
        if (LinkOption.class == 0) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (Files.class == 0) {
            // goto LABEL_99;
        }
        if (Files.class == 0) {
            // goto LABEL_99;
        }
        v102 = env;
        v310 = NativeSupport.raw(a1, Files.class, Files.isDirectory, v32);
        if (((int)v310) != 0) {
            // goto LABEL_38;
        }
        // goto LABEL_35;
        // label LABEL_99:
        v103 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        v103 = NativeSupport.raw(a1);
        // label LABEL_100:
        v79 = env;
        if (Pl.class == 0) {
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
            v107 = v103 instanceof Pl;
            // goto LABEL_224;
        }
        // label LABEL_178:
        if (((int)(NativeSupport.raw(20781, v312))) != 0) {
            // label LABEL_179:
            v197 = env;
            v198 = NativeSupport.raw(a1, 3, Object.class, 0);
            v198[0] = v103;
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_195;
            }
            v204 = Long.valueOf();
            v198[1] = v204;
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v205 = Long.valueOf();
            v198[2] = v205;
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
            v209 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (v209 != 0) {
                Throw();
                // label LABEL_195:
                v212 = NativeSupport.exceptionOccurred();
                // goto LABEL_222;
            }
            v232 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_195;
            // goto LABEL_285;
            // label LABEL_221:
            v212 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        if (Object.class == 0) {
            // goto LABEL_195;
        }
        if (lookup == 0) {
            // goto LABEL_195;
        }
        v211 = Object.lookup();
        // goto LABEL_195;
        v197 = env;
        if (Class.class == 0) {
            // goto LABEL_221;
        }
        v214 = NativeSupport.raw(a1, 3, Class.class, 0);
        v197 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_221;
        }
        NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
        v197 = env;
        if (String.class == 0) {
            // goto LABEL_221;
        }
        NativeSupport.raw(a1, v214, 1, String.class);
        v197 = env;
        if (MethodType.class == 0) {
            // goto LABEL_221;
        }
        NativeSupport.raw(a1, v214, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_195;
        }
        v221 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        // goto LABEL_195;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        v223 = env;
        if (self.findStatic == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v305 = NativeSupport.raw(a1, aBxes);
        v211.findStatic();
        // goto LABEL_195;
        v197 = env;
        if (Class.class == 0) {
            // goto LABEL_221;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0, v305, v221);
        v197 = env;
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        NativeSupport.raw(a1, v227, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        v232 = env;
        v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v227[1] = v234;
        v227[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_195;
        }
        v238 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v197 = env;
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        v240 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
        v240[0] = v211;
        v240[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v240[2] = v238;
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_195;
        }
        v312 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_195;
        }
        v312 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v246 = NewGlobalRef(v312);
        v312 = sub_46EF4360ED20(a1, 20781, v246);
        // goto LABEL_179;
        // label LABEL_285:
        v212 = NativeSupport.raw(a1);
        // label LABEL_222:
        v143 = env;
        if (Pl.class == 0) {
            // goto LABEL_237;
        }
        v107 = NativeSupport.raw(a1, v212, Pl.class);
        // label LABEL_224:
        if (v107 == 0) {
            // goto LABEL_238;
        }
        if (((int)(NativeSupport.raw(20785, v312))) == 0) {
            v263 = Object.lookup();
            return null;
            v265 = new Class[3];
            v265[0] = MethodHandles.Lookup.class;
            v265[1] = String.class;
            v265[2] = MethodType.class;
            v272 = MethodType.methodType();
            return null;
            v263.findStatic();
            return null;
            v277 = new Class[3];
            v277[0] = Object.class;
            v277[1] = Long.TYPE;
            v277[2] = Long.TYPE;
            v286 = MethodType.methodType();
            v288 = new Object[3];
            v288[0] = v263;
            v288[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v288[2] = v286;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v294 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 20785, v294);
        }
        v249 = new Object[3];
        v249[0] = v212;
        v254 = Long.valueOf();
        v249[1] = v254;
        v255 = Long.valueOf();
        v249[2] = v255;
        v259 = InternalUtil.invokeSpread();
        if (v259 != 0) {
            v260 = env;
            // label LABEL_239:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef3fe84980  (()Ljava/nio/file/Path;)
    // lift confidence: low
    public static Path J() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            long v23;
            long v28;
            long v32;
            long v34;
            long v36;
            long v43;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            byte v74;
            long v76;
            long v77;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v109;
            long v116;
            long v118;
            long v122;
            long v127;
            long v129;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v144;
            long v149;
            long v150;
            long v151;
            long v156;
            long v157;
            long v163;
            long v164;
            long v168;
            long v170;
            long v171;
            long v173;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            long v190;
            long v191;
            long v193;
            long v200;
            long v202;
            long v206;
            long v211;
            long v213;
            long v217;
            long v219;
            long v225;
            long v228;
            long v229;
            long v235;
            long v236;
            long v240;
            long v242;
            long v243;
            long v245;
            long v252;
            long v254;
            long v258;
            long v263;
            long v265;
            long v269;
            long v271;
            long v277;
            long v280;
            long v285;
            long v286;
            long v290;
            long v291;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v325;
            long v328;
            long v335;
            long v337;
            long v341;
            long v346;
            long v348;
            long v352;
            long v354;
            long v360;
            long v364;
            long v366;
            long v373;
            long v378;
            long v387;
            long v389;
            long v395;
            long v407;
            long v408;
            long v415;
            long v418;
            long v419;
            long v424;
            long v426;
            long v427;
            long v434;
            long v436;
            long v440;
            long v445;
            long v447;
            long v450;
            long v452;
            long v458;
            long v460;
            long v466;
            long v467;
            long v471;
            byte v472;
            long v473;
            long v477;
            long v479;
            long v486;
            long v491;
            long v500;
            long v502;
            long v508;
            long v510;
            long v515;
            long v516;
            long v520;
            long v522;
            long v524;
            long v526;
            long v529;
            long v532;
            Object[] v536 = new Object[5];
            long v537;
            long v538;

        v6 = rt.a ^ 0x1D6E8D7C8B90;
        if (((int)(NativeSupport.raw(20790, v537))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v34;
            v62[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v62[2] = v60;
            v537 = InternalUtil.invokeMethodHandle();
            v537 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v537);
            v537 = sub_46EF4360ED20(a1, 20790, v68);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v23 = rt.k();
        return null;
        v28 = Long.valueOf(rt.a ^ 0x563C67758980);
        // [invalid target] rt.a ^ 0x563C67758980[0] = /*value unresolved*/ null;
        v32 = rt.R(rt.a ^ 0x563C67758980);
        if ((((int)(v18.intValue())) != 0) || ((rt.R(rt.a ^ 0x563C67758980)) == 0)) {
            return null;
        }
        if (Path.class == 0) {
            v70 = NativeSupport.exceptionOccurred();
            v72 = env;
            if (Pl.class == 0) {
                // goto LABEL_454;
            }
            if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
                v74 = v70 instanceof Pl;
                // label LABEL_172:
                if (v74 == 0) {
                    // goto LABEL_509;
                }
                // goto LABEL_173;
            }
            // goto LABEL_73;
        }
        // [invalid target] if ((rt.R(rt.a ^ 0x563C67758980)) != 0) {
        // [invalid target] if (((int)(rt.R(rt.a ^ 0x563C67758980).equals(v23))) != 0) {
                return null;
            }
            v103 = env;
            if (Files.isDirectory == 0) {
                v104 = NativeSupport.raw(a1);
                // label LABEL_104:
                v72 = env;
                if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                    if ((v104 instanceof Pl) == 0) {
                        // goto LABEL_509;
                    }
                    // goto LABEL_265;
                }
                // goto LABEL_219;
                // label LABEL_454:
                NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            if (((int)(NativeSupport.raw(a1, Files.class, Files.isDirectory, stack))) == 0) {
                return null;
            }
            v144 = rt.a ^ 0x2ABE8266AB84;
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            v149 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v150 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v144[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (v23 == 0) {
                v415 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_143;
                v151 = NativeSupport.raw(a1);
                // label LABEL_144:
                v72 = env;
                if (Pl.class == 0) {
                    // goto LABEL_454;
                }
                if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
                    if ((v151 instanceof Pl) == 0) {
                        // goto LABEL_509;
                    }
                    // goto LABEL_337;
                }
                if (((int)(NativeSupport.raw(20806, v537))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_165;
                    }
                    if (lookup == 0) {
                        // goto LABEL_165;
                    }
                    v170 = Object.lookup();
                    // goto LABEL_165;
                    v156 = env;
                    if (Class.class == 0) {
                        // goto LABEL_334;
                    }
                    v328 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v156 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_334;
                    }
                    NativeSupport.raw(a1, v328, 0, MethodHandles.Lookup.class);
                    v156 = env;
                    if (String.class == 0) {
                        // goto LABEL_334;
                    }
                    NativeSupport.raw(a1, v328, 1, String.class);
                    v156 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_334;
                    }
                    NativeSupport.raw(a1, v328, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_165;
                    }
                    v335 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    // goto LABEL_165;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_165;
                    }
                    v337 = env;
                    if (self.findStatic == 0) {
                        v171 = NativeSupport.raw(a1);
                        // goto LABEL_335;
                    }
                    v529 = NativeSupport.raw(a1, aBxes);
                    v170.findStatic();
                    // goto LABEL_165;
                    v156 = env;
                    if (Class.class == 0) {
                        // goto LABEL_334;
                    }
                    v341 = NativeSupport.raw(a1, 3, Class.class, 0, v529, v335);
                    v156 = env;
                    if (Object.class == 0) {
                        // goto LABEL_334;
                    }
                    NativeSupport.raw(a1, v341, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_165;
                    }
                    v346 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_406;
                    }
                    v348 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v341[1] = v348;
                    v341[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_165;
                    }
                    v352 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    v156 = env;
                    if (Object.class == 0) {
                        // label LABEL_334:
                        v171 = NativeSupport.raw(a1);
                        // goto LABEL_335;
                    }
                    v354 = NativeSupport.raw(a1, 3, Object.class, 0, v341);
                    v354[0] = v170;
                    v354[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v354[2] = v352;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_165;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_165;
                    }
                    v537 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_165;
                    }
                    v537 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    v360 = NewGlobalRef(v537);
                    v537 = sub_46EF4360ED20(a1, 20806, v360);
                }
                v156 = env;
                v157 = NativeSupport.raw(a1, 3, Object.class, 0);
                v157[0] = v151;
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                if (Long.class == 0) {
                    // goto LABEL_165;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_165;
                }
                v163 = Long.valueOf();
                v157[1] = v163;
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                v164 = Long.valueOf();
                v157[2] = v164;
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_165;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_165;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_165;
                }
                v168 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_165;
                }
                if (v168 != 0) {
                    Throw();
                    // label LABEL_165:
                    v171 = NativeSupport.exceptionOccurred();
                    // label LABEL_335:
                    v98 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_508;
                    }
                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                        // goto LABEL_509;
                    }
                    // label LABEL_337:
                    if (((int)(NativeSupport.raw(20807, v537))) == 0) {
                        v364 = Object.lookup();
                        return null;
                        v366 = new Class[3];
                        v366[0] = MethodHandles.Lookup.class;
                        v366[1] = String.class;
                        v366[2] = MethodType.class;
                        v373 = MethodType.methodType();
                        return null;
                        v364.findStatic();
                        return null;
                        v378 = new Class[3];
                        v378[0] = Object.class;
                        v378[1] = Long.TYPE;
                        v378[2] = Long.TYPE;
                        v387 = MethodType.methodType();
                        v389 = new Object[3];
                        v389[0] = v364;
                        v389[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v389[2] = v387;
                        v537 = InternalUtil.invokeMethodHandle();
                        v537 = InternalUtil.spreadOf();
                        v395 = NewGlobalRef(v537);
                        v537 = sub_46EF4360ED20(a1, 20807, v395);
                    }
                    v280 = new Object[3];
                    v280[0] = v171;
                    // goto LABEL_268;
                }
                v346 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_165;
                // label LABEL_406:
                v171 = NativeSupport.raw(a1);
                // goto LABEL_335;
                // goto LABEL_334;
            }
            v23[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (rt.class == 0) {
                // goto LABEL_143;
            }
            if (rt.class == 0) {
                // goto LABEL_143;
            }
            v149 = env;
            if (((int)(NativeSupport.raw(a1, rt.class, rt.E, stack))) == 0) {
                return null;
            }
            v407 = env;
            if (Long.valueOf == 0) {
                // label LABEL_456:
                v419 = NativeSupport.raw(a1);
                // goto LABEL_410;
            }
            v408 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v144[0] = /*value unresolved*/ null;
            if (v32 != 0) {
                v32[0] = /*value unresolved*/ null;
                v407 = env;
                return null;
                // goto LABEL_409;
                // goto LABEL_456;
            } else {
                v418 = env;
                if (NullPointerException.class == 0) {
                    v419 = NativeSupport.raw(a1);
                    // label LABEL_410:
                    v72 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_454;
                    }
                    if ((NativeSupport.raw(a1, v419, Pl.class)) == 0) {
                        v472 = v419 instanceof Pl;
                        // goto LABEL_466;
                    }
                    if (((int)(NativeSupport.raw(20809, v537))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_462;
                        }
                        if (lookup == 0) {
                            // goto LABEL_462;
                        }
                        v424 = Object.lookup();
                        // goto LABEL_462;
                        v426 = env;
                        if (Class.class == 0) {
                            // goto LABEL_459;
                        }
                        v427 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v426 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v427, 0, MethodHandles.Lookup.class);
                        v426 = env;
                        if (String.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v427, 1, String.class);
                        v426 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v427, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_462;
                        }
                        v434 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_462;
                        }
                        // goto LABEL_462;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_462;
                        }
                        v436 = env;
                        if (self.findStatic == 0) {
                            v473 = NativeSupport.raw(a1);
                            // label LABEL_464:
                            v98 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_508;
                            }
                            v472 = NativeSupport.raw(a1, v473, Pl.class);
                            // label LABEL_466:
                            if (v472 != 0) {
                                if (((int)(NativeSupport.raw(20812, v537))) == 0) {
                                    v477 = Object.lookup();
                                    return null;
                                    v479 = new Class[3];
                                    v479[0] = MethodHandles.Lookup.class;
                                    v479[1] = String.class;
                                    v479[2] = MethodType.class;
                                    v486 = MethodType.methodType();
                                    return null;
                                    v477.findStatic();
                                    return null;
                                    v491 = new Class[3];
                                    v491[0] = Object.class;
                                    v491[1] = Long.TYPE;
                                    v491[2] = Long.TYPE;
                                    v500 = MethodType.methodType();
                                    v502 = new Object[3];
                                    v502[0] = v477;
                                    v502[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                    v502[2] = v500;
                                    v537 = InternalUtil.invokeMethodHandle();
                                    v537 = InternalUtil.spreadOf();
                                    v508 = NewGlobalRef(v537);
                                    v537 = sub_46EF4360ED20(a1, 20812, v508);
                                }
                                v510 = new Object[3];
                                v510[0] = v473;
                                v515 = Long.valueOf();
                                v510[1] = v515;
                                v516 = Long.valueOf();
                                v510[2] = v516;
                                v520 = InternalUtil.invokeSpread();
                                if (v520 != 0) {
                                    // goto LABEL_276;
                                }
                                // goto LABEL_371;
                            }
                            // goto LABEL_509;
                        }
                        v532 = NativeSupport.raw(a1, aBxes);
                        v538 = v424.findStatic();
                        // goto LABEL_462;
                        v426 = env;
                        if (Class.class == 0) {
                            // goto LABEL_459;
                        }
                        v440 = NativeSupport.raw(a1, 3, Class.class, 0, v532, v434);
                        v426 = env;
                        if (Object.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v440, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_462:
                            v473 = NativeSupport.exceptionOccurred();
                            // goto LABEL_464;
                        }
                        v445 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_463:
                            v473 = NativeSupport.raw(a1);
                            // goto LABEL_464;
                        }
                        v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v440[1] = v447;
                        v440[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_462;
                        }
                        v450 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_462;
                        }
                        v426 = env;
                        if (Object.class == 0) {
                            // label LABEL_459:
                            v473 = NativeSupport.raw(a1);
                            // goto LABEL_464;
                        }
                        v452 = NativeSupport.raw(a1, 3, Object.class, 0, v440);
                        v452[0] = v424;
                        v452[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v452[2] = v450;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_462;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_462;
                        }
                        v537 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_462;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_462;
                        }
                        v537 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_462;
                        }
                        v458 = NewGlobalRef(v537);
                        v537 = sub_46EF4360ED20(a1, 20809, v458);
                    }
                    v426 = env;
                    v460 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v460[0] = v520;
                    if (Long.class == 0) {
                        // goto LABEL_462;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_462;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_462;
                    }
                    v466 = Long.valueOf();
                    v460[1] = v466;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_462;
                    }
                    v467 = Long.valueOf();
                    v460[2] = v467;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_462;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_462;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_462;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_462;
                    }
                    v471 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_462;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_462;
                    }
                    if (v471 != 0) {
                        Throw();
                        // goto LABEL_462;
                    }
                    v445 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_462;
                    // goto LABEL_463;
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_409:
            v419 = NativeSupport.exceptionOccurred();
            // goto LABEL_410;
            // label LABEL_143:
            v151 = NativeSupport.exceptionOccurred();
            // goto LABEL_144;
            v151 = NativeSupport.raw(a1);
            // goto LABEL_144;
            v104 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
        } else {
            v76 = env;
            if (NullPointerException.class == 0) {
                v77 = NativeSupport.raw(a1);
                // label LABEL_71:
                v72 = env;
                if (Pl.class == 0) {
                    // goto LABEL_454;
                }
                if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                    if ((v77 instanceof Pl) == 0) {
                        // goto LABEL_509;
                    }
                    // goto LABEL_173;
                }
                // label LABEL_73:
                if (((int)(NativeSupport.raw(20797, v537))) != 0) {
                    // goto LABEL_74;
                }
                v95 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v81 = env;
                if (Class.class == 0) {
                    // goto LABEL_133;
                }
                v109 = NativeSupport.raw(a1, 3, Class.class, 0);
                v81 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
                v81 = env;
                if (String.class == 0) {
                    // goto LABEL_133;
                }
                NativeSupport.raw(a1, v109, 1, String.class);
                v81 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_133;
                }
                NativeSupport.raw(a1, v109, 2, MethodType.class);
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v118 = env;
                if (self.findStatic == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_170;
                }
                v522 = NativeSupport.raw(a1, aBxes);
                v95.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v81 = env;
                v122 = NativeSupport.raw(a1, 3, Class.class, 0, v522, v116);
                v81 = env;
                NativeSupport.raw(a1, v122, 0, Object.class);
                v127 = env;
                if (Long.TYPE == 0) {
                    v96 = NativeSupport.raw(a1);
                    // goto LABEL_91;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v122[1] = v129;
                v122[2] = Long.TYPE;
                v133 = MethodType.methodType();
                v135 = env;
                if (Object.class == 0) {
                    v96 = NativeSupport.raw(a1);
                    // goto LABEL_91;
                }
                v136 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                v136[0] = v95;
                v136[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v136[2] = v133;
                v537 = InternalUtil.invokeMethodHandle();
                v537 = InternalUtil.spreadOf();
                v142 = NewGlobalRef(v537);
                v537 = sub_46EF4360ED20(a1, 20797, v142);
                // label LABEL_74:
                v81 = env;
                v82 = NativeSupport.raw(a1, 3, Object.class, 0);
                v82[0] = v77;
                v88 = Long.valueOf();
                v82[1] = v88;
                v89 = Long.valueOf();
                v82[2] = v89;
                v93 = InternalUtil.invokeSpread();
                if (v93 != 0) {
                    Throw();
                } else {
                    v173 = env;
                    if (NullPointerException.class == 0) {
                        v143 = NativeSupport.raw(a1);
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_169;
                // goto LABEL_133;
                // label LABEL_90:
                v96 = NativeSupport.exceptionOccurred();
                // label LABEL_91:
                v98 = env;
                if (Pl.class == 0) {
                    // goto LABEL_508;
                }
                if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
                    // goto LABEL_509;
                }
                // label LABEL_173:
                if (((int)(NativeSupport.raw(20800, v537))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_190;
                    }
                    if (lookup == 0) {
                        // goto LABEL_190;
                    }
                    v190 = Object.lookup();
                    // goto LABEL_190;
                    v176 = env;
                    if (Class.class == 0) {
                        // goto LABEL_216;
                    }
                    v193 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v176 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
                    v176 = env;
                    if (String.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v193, 1, String.class);
                    v176 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v193, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_190;
                    }
                    v200 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    // goto LABEL_190;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_190;
                    }
                    v202 = env;
                    if (self.findStatic == 0) {
                        v191 = NativeSupport.raw(a1);
                        // goto LABEL_217;
                    }
                    v524 = NativeSupport.raw(a1, aBxes);
                    v190.findStatic();
                    // goto LABEL_190;
                    v176 = env;
                    if (Class.class == 0) {
                        // goto LABEL_216;
                    }
                    v206 = NativeSupport.raw(a1, 3, Class.class, 0, v524, v200);
                    v176 = env;
                    if (Object.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v206, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_190;
                    }
                    v211 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_374;
                    }
                    v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v206[1] = v213;
                    v206[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_190;
                    }
                    v217 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    v176 = env;
                    if (Object.class == 0) {
                        // label LABEL_216:
                        v191 = NativeSupport.raw(a1);
                        // goto LABEL_217;
                    }
                    v219 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
                    v219[0] = v190;
                    v219[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v219[2] = v217;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_190;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_190;
                    }
                    v537 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_190;
                    }
                    v537 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    v225 = NewGlobalRef(v537);
                    v537 = sub_46EF4360ED20(a1, 20800, v225);
                }
                v176 = env;
                v177 = NativeSupport.raw(a1, 3, Object.class, 0);
                v177[0] = v96;
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_190;
                }
                v183 = Long.valueOf();
                v177[1] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v184 = Long.valueOf();
                v177[2] = v184;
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
                v188 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (v188 != 0) {
                    Throw();
                    // label LABEL_190:
                    v191 = NativeSupport.exceptionOccurred();
                    // label LABEL_217:
                    v98 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_508;
                    }
                    if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                        // goto LABEL_509;
                    }
                    // label LABEL_219:
                    if (((int)(NativeSupport.raw(20802, v537))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_236;
                        }
                        if (lookup == 0) {
                            // goto LABEL_236;
                        }
                        v242 = Object.lookup();
                        // goto LABEL_236;
                        v228 = env;
                        if (Class.class == 0) {
                            // goto LABEL_262;
                        }
                        v245 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v228 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_262;
                        }
                        NativeSupport.raw(a1, v245, 0, MethodHandles.Lookup.class);
                        v228 = env;
                        if (String.class == 0) {
                            // goto LABEL_262;
                        }
                        NativeSupport.raw(a1, v245, 1, String.class);
                        v228 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_262;
                        }
                        NativeSupport.raw(a1, v245, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_236;
                        }
                        v252 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        // goto LABEL_236;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_236;
                        }
                        v254 = env;
                        if (self.findStatic == 0) {
                            v243 = NativeSupport.raw(a1);
                            // goto LABEL_263;
                        }
                        v526 = NativeSupport.raw(a1, aBxes);
                        v242.findStatic();
                        // goto LABEL_236;
                        v228 = env;
                        if (Class.class == 0) {
                            // goto LABEL_262;
                        }
                        v258 = NativeSupport.raw(a1, 3, Class.class, 0, v526, v252);
                        v228 = env;
                        if (Object.class == 0) {
                            // goto LABEL_262;
                        }
                        NativeSupport.raw(a1, v258, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_236;
                        }
                        v263 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_397:
                            v243 = NativeSupport.raw(a1);
                            // label LABEL_263:
                            v98 = env;
                            if ((NativeSupport.raw(a1, v243, Pl.class)) != 0) {
                                // label LABEL_265:
                                if (((int)(NativeSupport.raw(20804, v537))) == 0) {
                                    v294 = Object.lookup();
                                    return null;
                                    v296 = new Class[3];
                                    v296[0] = MethodHandles.Lookup.class;
                                    v296[1] = String.class;
                                    v296[2] = MethodType.class;
                                    v303 = MethodType.methodType();
                                    return null;
                                    v294.findStatic();
                                    return null;
                                    v308 = new Class[3];
                                    v308[0] = Object.class;
                                    v308[1] = Long.TYPE;
                                    v308[2] = Long.TYPE;
                                    v317 = MethodType.methodType();
                                    v319 = new Object[3];
                                    v319[0] = v294;
                                    v319[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                    v319[2] = v317;
                                    v537 = InternalUtil.invokeMethodHandle();
                                    v537 = InternalUtil.spreadOf();
                                    v325 = NewGlobalRef(v537);
                                    v537 = sub_46EF4360ED20(a1, 20804, v325);
                                }
                                v280 = new Object[3];
                                v280[0] = v243;
                                // label LABEL_268:
                                v285 = Long.valueOf();
                                v280[1] = v285;
                                v286 = Long.valueOf();
                                v280[2] = v286;
                                v290 = InternalUtil.invokeSpread();
                                if (v290 != 0) {
                                    // label LABEL_276:
                                    v291 = env;
                                    // label LABEL_510:
                                    NativeSupport.raw(a1);
                                    return null;
                                }
                                // label LABEL_371:
                                return null;
                            }
                            // label LABEL_509:
                            v291 = env;
                            // goto LABEL_510;
                            // label LABEL_508:
                            NativeSupport.raw(a1);
                            // goto LABEL_509;
                        }
                        v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v258[1] = v265;
                        v258[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_236;
                        }
                        v269 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        v228 = env;
                        if (Object.class == 0) {
                            // label LABEL_262:
                            v243 = NativeSupport.raw(a1);
                            // goto LABEL_263;
                        }
                        v271 = NativeSupport.raw(a1, 3, Object.class, 0, v258);
                        v271[0] = v242;
                        v271[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v271[2] = v269;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_236;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_236;
                        }
                        v537 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_236;
                        }
                        v537 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        v277 = NewGlobalRef(v537);
                        v537 = sub_46EF4360ED20(a1, 20802, v277);
                    }
                    v228 = env;
                    v229 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v229[0] = v290;
                    if (Long.class == 0) {
                        // goto LABEL_236;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_236;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_236;
                    }
                    v235 = Long.valueOf();
                    v229[1] = v235;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    v236 = Long.valueOf();
                    v229[2] = v236;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_236;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_236;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_236;
                    }
                    v240 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (v240 != 0) {
                        Throw();
                        // label LABEL_236:
                        v243 = NativeSupport.exceptionOccurred();
                        // goto LABEL_263;
                    }
                    v263 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_236;
                    // goto LABEL_397;
                    // goto LABEL_262;
                }
                v211 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_190;
                // label LABEL_374:
                v191 = NativeSupport.raw(a1);
                // goto LABEL_217;
                // goto LABEL_216;
                // label LABEL_133:
                v143 = NativeSupport.raw(a1);
                // label LABEL_170:
                v98 = env;
                if (Pl.class == 0) {
                    // goto LABEL_508;
                }
                v74 = NativeSupport.raw(a1, v143, Pl.class);
                // goto LABEL_172;
                // label LABEL_169:
                v143 = NativeSupport.exceptionOccurred();
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_71;
    }

    // native EA: 0x46ef3fe8a9b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean E(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            byte v34;
            long v39;
            long v42;
            long v43;
            long v47;
            long v51;
            long v55;
            long v57;
            long v60;
            long v66;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v94;
            long v95;
            long v98;
            long v100;
            long v101;
            long v105;
            long v110;
            long v113;
            long v114;
            long v125;
            long v129;
            long v133;
            long v135;
            long v137;
            long v138;
            long v142;
            long v147;
            long v150;
            long v158;
            long v165;
            long v169;
            long v171;
            long v177;
            long v183;
            long v184;
            long v188;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;

        v193 = 1;
        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 1) {
            // goto LABEL_50;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_50:
            return false;
        }
        if (arg0[1] == 0) {
            // label LABEL_49:
            // goto LABEL_50;
        }
        v192 = arg0[1].longValue();
        v17 = rt.a ^ v192;
        if (((int)(NativeSupport.raw(20803, v195))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v83[2] = v81;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 20803, v89);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v191 = v29.intValue();
        v192 = 0;
        if ((((int)v192) >= arg0.length) || (((int)v192) < 0)) {
        } else {
            v191 = arg0[v192];
            if (Path.class == 0) {
                // goto LABEL_84;
            }
            v34 = v191 instanceof Path;
            if (v34 != 0) {
                if (Files.class == 0) {
                    // goto LABEL_84;
                }
                if (Files.class == 0) {
                    // goto LABEL_84;
                }
                v39 = env;
                if (Files.list == 0) {
                    v95 = NativeSupport.raw(a1);
                    // goto LABEL_86;
                }
                v191 = NativeSupport.raw(a1, Files.class, Files.list, v191);
                v192 = v17 ^ 0x4051CF15C6D5;
                if (((int)(NativeSupport.raw(20805, v195))) != 0) {
                    // goto LABEL_34;
                }
                if (Object.class == 0) {
                    // goto LABEL_96;
                }
                if (lookup == 0) {
                    // goto LABEL_96;
                }
                v194 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_96;
                }
                v110 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_175;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v113 = env;
                v114 = NativeSupport.raw(a1, 1, Class.class, 0);
                v113 = env;
                NativeSupport.raw(a1, v114, 0, Object.class);
                if (MethodType.class == 0) {
                    // goto LABEL_96;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_96;
                }
                v196 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (rt.class == 0) {
                    // goto LABEL_96;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_96;
                }
                v100 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_97;
                }
                v197 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v113 = env;
                v125 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_96;
                }
                v110 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_175;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v125[0] = v129;
                v113 = env;
                NativeSupport.raw(a1, v125, 1, Path.class);
                if (MethodType.class == 0) {
                    // goto LABEL_96;
                }
                v133 = MethodType.methodType();
                v135 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_125:
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_98;
                }
                v188 = NativeSupport.raw(a1, "lambda$isEmpty$0");
                v142 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_96;
                }
                v110 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_175;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v113 = env;
                v147 = NativeSupport.raw(a1, 1, Class.class, 0);
                v147[0] = Path.class;
                if (MethodType.class == 0) {
                    // goto LABEL_96;
                }
                v198 = MethodType.methodType();
                // goto LABEL_96;
                v113 = env;
                v150 = NativeSupport.raw(a1, 6, Class.class, 0, v147, rt.class, v188, v133);
                v113 = env;
                NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
                v113 = env;
                NativeSupport.raw(a1, v150, 1, String.class);
                v113 = env;
                NativeSupport.raw(a1, v150, 2, MethodType.class);
                v150[3] = MethodType.class;
                v113 = env;
                NativeSupport.raw(a1, v150, 4, MethodHandle.class);
                v113 = env;
                NativeSupport.raw(a1, v150, 5, MethodType.class);
                v158 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (LambdaMetafactory.class == 0) {
                    // goto LABEL_96;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_96;
                }
                v135 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_125;
                }
                v184 = NativeSupport.raw(a1, "metafactory");
                v194 = v194.findStatic();
                // goto LABEL_96;
                v113 = env;
                v165 = NativeSupport.raw(a1, 1, Class.class, 0, v184, v158);
                if (Long.class == 0) {
                    // goto LABEL_96;
                }
                v110 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_175;
                }
                v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v165[0] = v169;
                if (MethodType.class == 0) {
                    // goto LABEL_96;
                }
                v171 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                v113 = env;
                v177 = NativeSupport.raw(a1, 6, Object.class, 0, v165);
                v177[0] = v194;
                v177[1] = "test";
                v177[2] = v171;
                v177[3] = v196;
                v177[4] = v142;
                v177[5] = v198;
                if (InternalUtil.class == 0) {
                    // goto LABEL_96;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_96;
                }
                v195 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_96;
                }
                v195 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                v183 = NewGlobalRef(v195);
                v195 = sub_46EF4360ED20(a1, 20805, v183);
                // label LABEL_34:
                v42 = env;
                if (Object.class != 0) {
                    v43 = NativeSupport.raw(a1, 1, Object.class, 0);
                    v47 = Long.valueOf();
                    v43[0] = v47;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_96;
                    }
                    v51 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_96;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_96;
                    }
                    if (v191 != 0) {
                        v191 = v191.noneMatch(v51);
                        v192 = v191;
                        if ((v191 == 0) && (v191 == 0)) {
                            return false;
                        }
                        if (Stream.class == 0) {
                            // goto LABEL_84;
                        }
                        if (self.close == 0) {
                            // goto LABEL_84;
                        }
                        if (v191 != 0) {
                            v191.close();
                            return false;
                            // goto LABEL_84;
                        }
                        // label LABEL_142:
                        // goto LABEL_82;
                        // goto LABEL_96;
                    }
                    v110 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_96;
                    // label LABEL_175:
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_98;
                    // label LABEL_96:
                    v100 = env;
                    // label LABEL_97:
                    v101 = NativeSupport.raw(a1);
                    // label LABEL_98:
                    // label LABEL_102:
                    if ((v191 != 0) || (v191 == 0)) {
                        // goto LABEL_133;
                    }
                    if (v191 != 0) {
                        v191.close();
                        // goto LABEL_133;
                    } else {
                        v137 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_129;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v137 = env;
                    // label LABEL_129:
                    v138 = NativeSupport.raw(a1);
                    if (Throwable.class == 0) {
                        // goto LABEL_84;
                    }
                    if (self.addSuppressed == 0) {
                        // goto LABEL_84;
                    }
                    if (v101 == 0) {
                        // goto LABEL_142;
                    }
                    v101.addSuppressed(v138);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_84;
                    }
                    // label LABEL_133:
                    if (v101 != 0) {
                        Throw(v101);
                        // goto LABEL_84;
                    }
                    // goto LABEL_142;
                    v105 = NativeSupport.exceptionOccurred();
                } else {
                    v105 = NativeSupport.raw(a1);
                }
                // goto LABEL_102;
                v101 = NativeSupport.raw(a1);
                // goto LABEL_98;
                // label LABEL_84:
                v95 = NativeSupport.exceptionOccurred();
                // goto LABEL_86;
            }
        }
        // label LABEL_82:
        v94 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_84;
        v95 = NativeSupport.raw(a1);
        // label LABEL_86:
        v98 = env;
        if (IOException.class != 0) {
            if ((NativeSupport.raw(a1, v95, IOException.class)) != 0) {
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v95);
    }

    // native EA: 0x46ef3fe8c920  (()Ljava/util/List;)
    // lift confidence: low
    public static List R() {
            long v6;
            long v7;
            long v10;
            long v13;
            long v18;
            long v19;
            long v23;
            int v31;
            long v38;
            long v39;
            long v43;
            long v47;
            long v50;
            long v54;
            long v57;
            long v61;
            long v65;
            long v68;
            long v74;
            long v76;
            long v86;
            long v90;
            long v94;
            long v99;
            long v102;
            long v104;
            long v110;
            long v113;
            long v121;
            long v128;
            long v132;
            long v136;
            long v141;
            long v143;
            long v146;
            long v150;
            long v152;
            long v156;
            long v160;
            long v164;
            long v168;
            long v178;
            long v190;
            long v192;
            long v199;
            long v203;
            long v211;
            long v218;
            long v220;
            long v222;
            long v228;
            long v230;
            long v234;
            long v238;
            long v242;
            long v245;
            long v246;
            long v249;
            long v250;
            long v256;
            long v266;
            long v269;
            long v276;
            long v277;
            long v290;
            long v292;
            long v295;
            long v305;
            long v307;
            long v310;
            long v314;
            long v317;
            long v320;
            long v328;
            long v332;
            long v334;
            long v340;
            long v346;
            long v353;
            long v357;
            long v361;
            long v364;
            long v371;
            long v374;
            long v382;
            long v386;
            long v390;
            long v394;
            long v396;
            long v398;
            long v402;
            long v404;
            long v406;
            long v412;
            long v420;
            long v426;
            long v429;
            long v431;
            long v437;
            long v446;
            long v447;
            long v448;
            long v449;
            long v451;
            long v452;
            long v453;
            long v454;
            long v462;
            long v463;
            long v465;
            long v466;
            long v471;
            long v472;
            long v473;
            long v474;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v488;
            int v490;
            int v491;
            int v492;

        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v6 = rt.a ^ 0x5DB3B6CA26D5;
        v472 = rt.a ^ 0x13D4517D6821;
        v474 = 32;
        v7 = ((int)rt.a) ^ 0x517D6821;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v10 = new ArrayList();
        if (v10 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v10 == 0) {
            // goto LABEL_449;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(20815, v476))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v404 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v406 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v406[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v406[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v406[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v412 = MethodType.methodType();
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
            v404.findStatic();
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
            v420 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v426 = GetStaticObjectField(Long.class);
            v420[0] = v426;
            v420[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v429 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v431 = new Object[3];
            v431[0] = v404;
            v431[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v431[2] = v429;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v476 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v476 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v437 = NewGlobalRef(v476);
            v476 = sub_46EF4360ED20(a1, 20815, v437);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v471 = v23.intValue();
        v472 = rt.p();
        if (v472 != 0) {
            v472 = v472.iterator();
            v484 = v471;
            v492 = HIWORD(rt.a);
            v491 = (rt.a ^ 0x408D86A03BAC) >> 16;
            v488 = ((int)(rt.a >>> 32)) ^ 0x13D4;
            v490 = ((int)rt.a) ^ 0x3BAC;
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v472 == 0) {
                    // goto LABEL_449;
                }
                v471 = (int)(v472.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v471) == 0) {
                    // goto LABEL_440;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v472 == 0) {
                    // goto LABEL_449;
                }
                v471 = v472.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Path.class == 0) {
                    // goto LABEL_4;
                }
                if ((v471 instanceof Path) == 0) {
                    // goto LABEL_450;
                }
                if (Files.class == 0) {
                    // goto LABEL_46;
                }
                if (Files.class == 0) {
                    // goto LABEL_46;
                }
                v38 = env;
                break;
                v39 = NativeSupport.raw(a1);
                // label LABEL_47:
                if (IOException.class == 0) {
                    // goto LABEL_453;
                }
                if ((v39 instanceof IOException) == 0) {
                    // goto LABEL_454;
                }
                v471 = __PAIR64__((int)(v39 >>> 32), v484);
                if (((int)v484) == 0) {
                    // label LABEL_440:
                    v472 = Comparator.naturalOrder();
                    if (v10 == 0) {
                        // goto LABEL_449;
                    }
                    v10.sort(v472);
                    // label LABEL_447:
                    if (0 != 0) {
                        PopLocalFrame(v10);
                    }
                    return null;
                    // goto LABEL_4;
                }
                // label LABEL_50:
                if (0 >= 0xFF) {
                } else {
                    ++v31;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            v471 = NativeSupport.raw(a1, Files.class, Files.list, v472);
            if (((int)v484) == 0) {
                // goto LABEL_447;
            }
            if (((int)(NativeSupport.raw(20816, v476))) != 0) {
                // label LABEL_58:
                v43 = env;
                if (Object.class != 0) {
                    NativeSupport.raw(a1, 0, Object.class, 0);
                    if (InternalUtil.class == 0) {
                        // goto LABEL_244;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_244;
                    }
                    v47 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_242;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_242;
                    }
                    if (v471 != 0) {
                        v471 = v471.method(v47);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v472 = v484;
                        if (((int)(NativeSupport.raw(20818, v476))) != 0) {
                            // goto LABEL_68;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_242;
                        }
                        if (lookup == 0) {
                            // goto LABEL_242;
                        }
                        v480 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v276 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v277 = env;
                        NativeSupport.raw(a1, v276, 0, Object.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_242;
                        }
                        v477 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (rt.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandleNatives.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                            // goto LABEL_242;
                        }
                        if (String.class == 0) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v478 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v50 = env;
                        if (Path.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v478, 0, Path.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v449 = (int)(((int)(v478 >>> 32)) >>> 32);
                        v483 = MethodType.methodType();
                        v104 = env;
                        v290 = NativeSupport.raw(a1, "lambda$list$1");
                        v449 = 6;
                        v482 = MethodHandleNatives.linkMethodHandleConstant();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v292 = NativeSupport.raw(a1, 1, Class.class, 0, v449, rt.class, v290, v483);
                        v292[0] = Path.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v483 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (CallSite.class == 0) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v295 = NativeSupport.raw(a1, 6, Class.class, 0, v292);
                        v50 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v295, 1, String.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v295, 2, MethodType.class);
                        v295[3] = MethodType.class;
                        v50 = env;
                        if (MethodHandle.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v295, 4, MethodHandle.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v295, 5, MethodType.class);
                        v478 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (LambdaMetafactory.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_242;
                        }
                        v104 = env;
                        v305 = NativeSupport.raw(a1, "metafactory");
                        v480 = v480.findStatic();
                        // goto LABEL_242;
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v451 = NativeSupport.raw(a1, 0, Class.class, 0, v305, v478);
                        v307 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        v310 = NativeSupport.raw(a1, 6, Object.class, 0, v451);
                        v310[0] = v480;
                        v310[1] = "apply";
                        v310[2] = v307;
                        v310[3] = v477;
                        v310[4] = v482;
                        v310[5] = v483;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v314 = NewGlobalRef(v476);
                        v476 = sub_46EF4360ED20(a1, 20818, v314);
                        // label LABEL_68:
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, 0, Object.class, 0);
                        if (InternalUtil.class == 0) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_242;
                        }
                        v54 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Stream.class == 0) {
                            // goto LABEL_242;
                        }
                        if (self.map == 0) {
                            // goto LABEL_242;
                        }
                        if (v471 == 0) {
                            // goto LABEL_355;
                        }
                        v471 = v471.map(v54);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v472 = v488;
                        if (((int)(NativeSupport.raw(20822, v476))) != 0) {
                            // goto LABEL_78;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_242;
                        }
                        if (lookup == 0) {
                            // goto LABEL_242;
                        }
                        v480 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Boolean.TYPE == 0) {
                            // label LABEL_329:
                            v238 = NativeSupport.raw(a1);
                            // goto LABEL_243;
                        }
                        v482 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v346 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v346, 0, Object.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_242;
                        }
                        v479 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (rt.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandleNatives.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                            // goto LABEL_329;
                        }
                        v477 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v353 = NativeSupport.raw(a1, 3, Class.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v357 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v353[0] = v357;
                        if (Long.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v353[1] = v361;
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v353, 2, String.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v364 = MethodType.methodType();
                        v104 = env;
                        v466 = NativeSupport.raw(a1, "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477");
                        v477 = MethodHandleNatives.linkMethodHandleConstant();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v371 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v371[0] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v483 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (CallSite.class == 0) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v374 = NativeSupport.raw(a1, 6, Class.class, 0, v371, rt.class, v466, v364);
                        v50 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v374, 1, String.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v374, 2, MethodType.class);
                        v374[3] = MethodType.class;
                        v50 = env;
                        if (MethodHandle.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v374, 4, MethodHandle.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v374, 5, MethodType.class);
                        v382 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (LambdaMetafactory.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_242;
                        }
                        v104 = env;
                        v454 = NativeSupport.raw(a1, "metafactory");
                        v480 = v480.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Predicate.class == 0) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v386 = NativeSupport.raw(a1, 2, Class.class, 0, v454, v382);
                        if (Integer.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v390 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v386[0] = v390;
                        if (Long.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v394 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v386[1] = v394;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v396 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        v398 = NativeSupport.raw(a1, 6, Object.class, 0, v386);
                        v398[0] = v480;
                        v398[1] = "test";
                        v398[2] = v396;
                        v398[3] = v479;
                        v398[4] = v477;
                        v398[5] = v483;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v402 = NewGlobalRef(v476);
                        v476 = sub_46EF4360ED20(a1, 20822, v402);
                        // label LABEL_78:
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        v57 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_242;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_242;
                        }
                        v61 = Integer.valueOf();
                        v57[0] = v61;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_242;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_242;
                        }
                        v65 = Long.valueOf();
                        v57[1] = v65;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_242;
                        }
                        v68 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Stream.class == 0) {
                            // goto LABEL_242;
                        }
                        if (self.filter == 0) {
                            // goto LABEL_242;
                        }
                        if (v471 == 0) {
                            // goto LABEL_355;
                        }
                        v471 = v471.filter(v68);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v472 = v492;
                        v473 = v491;
                        if (((int)(NativeSupport.raw(20881, v476))) != 0) {
                            // goto LABEL_153;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_242;
                        }
                        if (lookup == 0) {
                            // goto LABEL_242;
                        }
                        v479 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v477 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v76 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v76, 0, Object.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_242;
                        }
                        v482 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (rt.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandleNatives.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                            // goto LABEL_329;
                        }
                        v481 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v86 = NativeSupport.raw(a1, 5, Class.class, 0);
                        if (Character.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Character.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v90 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                        v86[0] = v90;
                        if (Integer.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v94 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v86[1] = v94;
                        v50 = env;
                        if (List.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v86, 2, List.class);
                        if (Character.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Character.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v99 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                        v86[3] = v99;
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v86, 4, String.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v102 = MethodType.methodType();
                        v104 = env;
                        v462 = NativeSupport.raw(a1, "lambda$list$2");
                        v483 = MethodHandleNatives.linkMethodHandleConstant();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v110 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v110[0] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v478 = MethodType.methodType();
                        // goto LABEL_242;
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v113 = NativeSupport.raw(a1, 6, Class.class, 0, v110, rt.class, v462, v102);
                        v50 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v113, 1, String.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v113, 2, MethodType.class);
                        v113[3] = MethodType.class;
                        v50 = env;
                        if (MethodHandle.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v113, 4, MethodHandle.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v113, 5, MethodType.class);
                        v121 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (LambdaMetafactory.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_242;
                        }
                        v104 = env;
                        v446 = NativeSupport.raw(a1, "metafactory");
                        v479 = v479.findStatic();
                        // goto LABEL_242;
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v128 = NativeSupport.raw(a1, 4, Class.class, 0, v446, v121);
                        if (Character.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Character.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v132 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                        v128[0] = v132;
                        if (Integer.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v136 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v128[1] = v136;
                        v50 = env;
                        if (List.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v128, 2, List.class);
                        if (Character.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Character.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        v141 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                        v128[3] = v141;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v143 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        v146 = NativeSupport.raw(a1, 6, Object.class, 0, v128);
                        v146[0] = v479;
                        v146[1] = "test";
                        v146[2] = v143;
                        v146[3] = v482;
                        v146[4] = v483;
                        v146[5] = v478;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v150 = NewGlobalRef(v476);
                        v476 = sub_46EF4360ED20(a1, 20881, v150);
                        // label LABEL_153:
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        v152 = NativeSupport.raw(a1, 4, Object.class, 0);
                        if (Character.class == 0) {
                            // goto LABEL_242;
                        }
                        if (Character.valueOf == 0) {
                            // goto LABEL_242;
                        }
                        v156 = Character.valueOf();
                        v152[0] = v156;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_242;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_242;
                        }
                        v160 = Integer.valueOf();
                        v152[1] = v160;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v152[2] = v10;
                        if (Character.class == 0) {
                            // goto LABEL_242;
                        }
                        if (Character.valueOf == 0) {
                            // goto LABEL_242;
                        }
                        v164 = Character.valueOf();
                        v152[3] = v164;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_242;
                        }
                        v168 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Stream.class == 0) {
                            // goto LABEL_242;
                        }
                        if (self.filter == 0) {
                            // goto LABEL_242;
                        }
                        if (v471 == 0) {
                            // goto LABEL_355;
                        }
                        v471 = v471.filter(v168);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Objects.class == 0) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        if (Objects.requireNonNull == 0) {
                            // goto LABEL_410;
                        }
                        v473 = NativeSupport.raw(a1, Objects.class, Objects.requireNonNull, v10);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (((int)(NativeSupport.raw(20884, v476))) != 0) {
                            // goto LABEL_224;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_242;
                        }
                        if (lookup == 0) {
                            // goto LABEL_242;
                        }
                        v477 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v178 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v50 = env;
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v178, 0, Object.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_242;
                        }
                        v482 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (List.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandleNatives.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                            // goto LABEL_242;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v190 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v190[0] = Object.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v192 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v104 = env;
                        v463 = NativeSupport.raw(a1, "add");
                        v479 = MethodHandleNatives.linkMethodHandleConstant();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_242;
                        }
                        v74 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_329;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v199 = NativeSupport.raw(a1, 1, Class.class, 0);
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v199, 0, String.class);
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v478 = MethodType.methodType();
                        // goto LABEL_242;
                        v50 = env;
                        if (Class.class == 0) {
                            // goto LABEL_410;
                        }
                        v203 = NativeSupport.raw(a1, 6, Class.class, 0, v199, List.class, v463, v192);
                        v50 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
                        v50 = env;
                        if (String.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v203, 1, String.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v203, 2, MethodType.class);
                        v203[3] = MethodType.class;
                        v50 = env;
                        if (MethodHandle.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v203, 4, MethodHandle.class);
                        v50 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_410;
                        }
                        NativeSupport.raw(a1, v203, 5, MethodType.class);
                        v211 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (LambdaMetafactory.class == 0) {
                            // goto LABEL_242;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_242;
                        }
                        v104 = env;
                        v447 = NativeSupport.raw(a1, "metafactory");
                        v477.findStatic();
                        // goto LABEL_242;
                        v50 = env;
                        v218 = NativeSupport.raw(a1, 1, Class.class, 0, v447, v211);
                        v218[0] = List.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_242;
                        }
                        v220 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v50 = env;
                        v222 = NativeSupport.raw(a1, 6, Object.class, 0, v218);
                        v222[0] = v477;
                        v222[1] = "accept";
                        v222[2] = v220;
                        v222[3] = v482;
                        v222[4] = v479;
                        v222[5] = v478;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_242;
                        }
                        v476 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        v228 = NewGlobalRef(v476);
                        v476 = sub_46EF4360ED20(a1, 20884, v228);
                        // label LABEL_224:
                        v50 = env;
                        v230 = NativeSupport.raw(a1, 1, Object.class, 0);
                        v230[0] = v10;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_242;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_242;
                        }
                        v234 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_242;
                        }
                        if (Stream.class == 0) {
                            // goto LABEL_242;
                        }
                        if (self.forEach == 0) {
                            // goto LABEL_242;
                        }
                        if (v471 != 0) {
                            v471.forEach(v234);
                            if (v471 == 0) {
                                // goto LABEL_238;
                            }
                            if (v471 != 0) {
                                v471.method();
                                // label LABEL_238:
                                v471 = v484;
                                // goto LABEL_50;
                                // goto LABEL_264;
                            }
                            // label LABEL_262:
                            v249 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_264;
                            v250 = NativeSupport.raw(a1);
                            if (IOException.class == 0) {
                                // label LABEL_453:
                                // label LABEL_454:
                                Throw(v250);
                                // goto LABEL_4;
                            }
                            if ((v250 instanceof IOException) == 0) {
                                // goto LABEL_454;
                            }
                            v471 = __PAIR64__((int)(v250 >>> 32), v484);
                            // goto LABEL_50;
                            // label LABEL_242:
                            v238 = NativeSupport.exceptionOccurred();
                            // label LABEL_243:
                            // label LABEL_247:
                            if (v471 != 0) {
                                if (Stream.class == 0) {
                                    // goto LABEL_255;
                                }
                                if (self.close == 0) {
                                    // goto LABEL_255;
                                }
                                if (v471 != 0) {
                                    v471.close();
                                    // goto LABEL_260;
                                    // label LABEL_255:
                                    v245 = env;
                                } else {
                                    v245 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_255;
                                }
                                v246 = NativeSupport.raw(a1);
                                if (Throwable.class == 0) {
                                    // goto LABEL_264;
                                }
                                if (self.addSuppressed == 0) {
                                    // goto LABEL_264;
                                }
                                if (v238 == 0) {
                                    // goto LABEL_262;
                                }
                                v238.addSuppressed(v246);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_264;
                                }
                            }
                            // label LABEL_260:
                            if (v238 != 0) {
                                Throw(v238);
                                // goto LABEL_264;
                            }
                            // goto LABEL_262;
                        }
                        // label LABEL_355:
                        v74 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_329;
                        }
                        // label LABEL_285:
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_242;
                        // label LABEL_410:
                        v238 = NativeSupport.raw(a1);
                        // goto LABEL_243;
                        // label LABEL_283:
                        v238 = NativeSupport.raw(a1);
                        // goto LABEL_243;
                    }
                    v74 = env;
                    // goto LABEL_285;
                    v242 = NativeSupport.raw(a1);
                } else {
                    v242 = NativeSupport.raw(a1);
                }
                // goto LABEL_247;
            }
            if (Object.class == 0) {
                // goto LABEL_242;
            }
            if (lookup == 0) {
                // goto LABEL_242;
            }
            v480 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            if (Boolean.class == 0) {
                // goto LABEL_242;
            }
            v74 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_329;
            }
            v477 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v50 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v256 = NativeSupport.raw(a1, 1, Class.class, 0);
            v50 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v256, 0, Object.class);
            if (MethodType.class == 0) {
                // goto LABEL_242;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_242;
            }
            v479 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            if (rt.class == 0) {
                // goto LABEL_242;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_242;
            }
            v74 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_329;
            }
            v481 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v50 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v266 = NativeSupport.raw(a1, 1, Class.class, 0);
            v50 = env;
            if (Path.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v266, 0, Path.class);
            if (MethodType.class == 0) {
                // goto LABEL_242;
            }
            v448 = (int)(((int)(v266 >>> 32)) >>> 32);
            v269 = MethodType.methodType();
            v104 = env;
            v465 = NativeSupport.raw(a1, "lambda$list$0");
            v448 = 6;
            v483 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v50 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v317 = NativeSupport.raw(a1, 1, Class.class, 0, v448, rt.class, v465, v269);
            v317[0] = Path.class;
            if (MethodType.class == 0) {
                // goto LABEL_242;
            }
            v482 = MethodType.methodType();
            // goto LABEL_242;
            v50 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v320 = NativeSupport.raw(a1, 6, Class.class, 0, v317);
            v50 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
            v50 = env;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v320, 1, String.class);
            v50 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v320, 2, MethodType.class);
            v320[3] = MethodType.class;
            v50 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v320, 4, MethodHandle.class);
            v50 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v320, 5, MethodType.class);
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_242;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_242;
            }
            v104 = env;
            v452 = NativeSupport.raw(a1, "metafactory");
            v480 = v480.findStatic();
            // goto LABEL_242;
            v50 = env;
            v453 = NativeSupport.raw(a1, 0, Class.class, 0, v452, v328);
            v332 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            v50 = env;
            v334 = NativeSupport.raw(a1, 6, Object.class, 0, v453);
            v334[0] = v480;
            v334[1] = "test";
            v334[2] = v332;
            v334[3] = v479;
            v334[4] = v483;
            v334[5] = v482;
            v476 = InternalUtil.invokeMethodHandle();
            v476 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v476);
            v476 = sub_46EF4360ED20(a1, 20816, v340);
            // goto LABEL_58;
            // goto LABEL_242;
            // goto LABEL_410;
            // goto LABEL_283;
            // label LABEL_46:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_47;
            // goto LABEL_4;
        }
        // label LABEL_449:
        // label LABEL_450:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fe92b50  (([Ljava/lang/Object;)Ljava/nio/file/Path;)
    // lift confidence: low
    private static Path R(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x1, CallStaticObjectMethodA x5, ExceptionCheck x229, ExceptionClear x18, ExceptionOccurred x35, GetArrayLength x1, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x19, NewGlobalRef x23, NewObjectArray x87, NewString x2, NewStringUTF x42, SetObjectArrayElement x230, Throw x5, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3fea0190  ((Ljava/lang/String;)La/Nh;)
    // lift confidence: low
    public static Nh w(String arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v32;
            long v35;
            long v36;
            long v40;
            long v47;
            long v50;
            long v58;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v86;
            long v88;
            long v95;
            long v100;
            long v103;
            long v112;
            long v114;
            long v120;
            long v126;
            long v127;

        v9 = rt.a ^ 0x3F81C415479B;
        if (((int)(NativeSupport.raw(20861, v126))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v47.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v47;
            v77[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v77[2] = v75;
            v126 = InternalUtil.invokeMethodHandle();
            v126 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(a1, 20861, v83);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v127 = v21.intValue();
        v28 = Long.valueOf(rt.a ^ 0x16CAA30EFF05);
        // [invalid target] rt.a ^ 0x16CAA30EFF05[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(20880, v126))) == 0) {
                v86 = Object.lookup();
                return null;
                v88 = new Class[3];
                v88[0] = MethodHandles.Lookup.class;
                v88[1] = String.class;
                v88[2] = MethodType.class;
                v95 = MethodType.methodType();
                return null;
                v86.findStatic();
                return null;
                v100 = new Class[3];
                v103 = env;
                NativeSupport.raw(a1, v100, 0, Object.class);
                v100[1] = Long.TYPE;
                v100[2] = Long.TYPE;
                v112 = MethodType.methodType();
                v114 = new Object[3];
                v114[0] = v86;
                v114[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v114[2] = v112;
                v126 = InternalUtil.invokeMethodHandle();
                v126 = InternalUtil.spreadOf();
                v120 = NewGlobalRef(v126);
                v126 = sub_46EF4360ED20(a1, 20880, v120);
            }
            v32 = new Object[3];
            v32[0] = arg0;
            v35 = Long.valueOf();
            v32[1] = v35;
            v36 = Long.valueOf();
            v32[2] = v36;
            v40 = InternalUtil.invokeSpread();
            if ((v127 != 0) || (v40 != 0)) {
                v127 = rt.P(v40);
            }
        }
    }

    // native EA: 0x46ef3fea1660  ((Ljava/nio/file/Path;)La/Nh;)
    // lift confidence: low
    public static Nh P(Path arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v33;
            int v34;
            long v38;
            long v39;
            long v43;
            long v47;
            long v51;
            long v60;
            long v61;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v103;
            long v104;
            int v110;
            long v118;
            long v120;
            long v127;
            long v134;
            long v142;
            long v144;
            long v150;
            long v151;
            long v154;
            long v157;
            long v160;
            long v161;
            long v167;
            long v168;
            long v172;
            byte v173;
            long v175;
            long v177;
            long v184;
            long v186;
            long v190;
            long v195;
            long v197;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v223;
            long v228;
            long v238;
            long v240;
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            long v261;
            long v263;
            long v268;
            long v269;
            long v273;
            long v276;
            long v278;
            long v285;
            long v290;
            long v299;
            long v301;
            long v307;
            long v308;
            long v315;
            long v316;
            long v321;
            long v323;
            long v330;
            long v331;

        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = rt.a ^ 0x19B451136DBC;
        if (((int)(NativeSupport.raw(20878, v315))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v118 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v120 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v120[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v120[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v120[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v118.findStatic();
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
            v134 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v134[0] = Long.TYPE;
            v134[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v144 = new Object[3];
            v144[0] = v118;
            v144[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v144[2] = v142;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v315 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v315 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v150 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(a1, 20878, v150);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v27 = Long.valueOf(rt.a ^ 0x49A329DE2DD4);
        // [invalid target] rt.a ^ 0x49A329DE2DD4[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_257;
        }
        arg0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v33 = rt.e(arg0);
        if ((rt.e(arg0)) != 0) {
            v34 = v21.intValue();
            if (Path.class == 0) {
                // goto LABEL_4;
            }
            if (self.getFileName == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (self.toString == 0) {
                // goto LABEL_4;
            }
            if ((arg0.getFileName()) != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                v38 = arg0.getFileName().toString();
                v39 = arg0.getFileName().toString();
                if ((arg0.getFileName().toString()) != 0) {
                    v39[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v43 = Long.valueOf(arg0.getFileName().toString());
                    arg0.getFileName().toString()[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (rt.class == 0) {
                        // goto LABEL_4;
                    }
                    if (rt.Y == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v47 = rt.Y(arg0.getFileName().toString());
                    if (rt.p == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (List.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.iterator == 0) {
                        // goto LABEL_4;
                    }
                    if (rt.p != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v51 = rt.p.iterator();
                        if (Iterator.class == 0) {
                            // goto LABEL_4;
                        }
                        while (1) {
                            if (self.hasNext == 0) {
                                // goto LABEL_4;
                            }
                            if ((rt.p.iterator()) == 0) {
                                break;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)((int)(rt.p.iterator().hasNext()))) == 0) {
                                // goto LABEL_143;
                            }
                            if (self.next == 0) {
                                // goto LABEL_4;
                            }
                            if (v51 == 0) {
                                break;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (FE.class == 0) {
                                // goto LABEL_4;
                            }
                            if ((v51.next() instanceof FE) == 0) {
                                // goto LABEL_258;
                            }
                            if (v34 == 0) {
                                // goto LABEL_199;
                            }
                            v323 = v51.next();
                            if (((int)(NativeSupport.raw(20891, v315))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_146;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_146;
                                }
                                v321 = Object.lookup();
                                // goto LABEL_146;
                                v60 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_193;
                                }
                                v61 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v60 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_193;
                                }
                                NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
                                v60 = env;
                                if (String.class == 0) {
                                    // goto LABEL_193;
                                }
                                NativeSupport.raw(a1, v61, 1, String.class);
                                v60 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_193;
                                }
                                NativeSupport.raw(a1, v61, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_146;
                                }
                                v67 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_146;
                                }
                                // goto LABEL_146;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_146;
                                }
                                v69 = env;
                                if (self.findStatic == 0) {
                                    v154 = NativeSupport.raw(a1);
                                    // goto LABEL_147;
                                }
                                NativeSupport.raw(a1, aBxes);
                                v330 = v321.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_146;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_146;
                                }
                                v75 = env;
                                if (Boolean.TYPE == 0) {
                                    // goto LABEL_197;
                                }
                                v331 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                v60 = env;
                                // label LABEL_193:
                                v154 = NativeSupport.raw(a1);
                                // goto LABEL_147;
                                NativeSupport.raw(a1, v77, 0, v78);
                                v77[1] = v78;
                                if (Long.class == 0) {
                                    // goto LABEL_146;
                                }
                                v75 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_197:
                                    v154 = NativeSupport.raw(a1);
                                    // label LABEL_147:
                                    v157 = env;
                                    if (Pl.class == 0) {
                                        NativeSupport.raw(a1);
                                        // goto LABEL_289;
                                    }
                                    if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
                                        v173 = v154 instanceof Pl;
                                        // label LABEL_244:
                                        if (v173 != 0) {
                                            if (((int)(NativeSupport.raw(20897, v315))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v276 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v278 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v278[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v278[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v278[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v285 = MethodType.methodType();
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
                                                v276.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v290 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v290[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v290[1] = Long.TYPE;
                                                v290[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v299 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v301 = new Object[3];
                                                v301[0] = v276;
                                                v301[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                                v301[2] = v299;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v307 = NewGlobalRef(v315);
                                                v315 = sub_46EF4360ED20(a1, 20897, v307);
                                            }
                                            v263 = new Object[3];
                                            v263[0] = v154;
                                            v268 = Long.valueOf();
                                            v263[1] = v268;
                                            v269 = Long.valueOf();
                                            v263[2] = v269;
                                            v273 = InternalUtil.invokeSpread();
                                            if (v273 == 0) {
                                                break;
                                            }
                                            Throw();
                                            // label LABEL_4:
                                            if (0 != 0) {
                                                PopLocalFrame(0);
                                            }
                                            return null;
                                        }
                                        // goto LABEL_289;
                                    }
                                    if (((int)(NativeSupport.raw(20895, v315))) != 0) {
                                        // goto LABEL_150;
                                    }
                                    v175 = Object.lookup();
                                    v160 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    v177 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v160 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
                                    v160 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    NativeSupport.raw(a1, v177, 1, String.class);
                                    v160 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    NativeSupport.raw(a1, v177, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_241;
                                    }
                                    v184 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_241;
                                    }
                                    // goto LABEL_241;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_241;
                                    }
                                    v186 = env;
                                    if (self.findStatic == 0) {
                                        v209 = NativeSupport.raw(a1);
                                        // goto LABEL_242;
                                    }
                                    v308 = NativeSupport.raw(a1, aBxes);
                                    v316 = v175.findStatic();
                                    // goto LABEL_241;
                                    v160 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    v190 = NativeSupport.raw(a1, 3, Class.class, 0, v308, v184);
                                    v160 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    NativeSupport.raw(a1, v190, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_241;
                                    }
                                    v195 = env;
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_292;
                                    }
                                    v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v190[1] = v197;
                                    v190[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_241;
                                    }
                                    v200 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_241;
                                    }
                                    v160 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_194;
                                    }
                                    v202 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
                                    v202[0] = v175;
                                    v202[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                                    v202[2] = v200;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_241;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_241;
                                    }
                                    v315 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_241;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_241;
                                    }
                                    v315 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_241;
                                    }
                                    v208 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(a1, 20895, v208);
                                    // label LABEL_150:
                                    v160 = env;
                                    if (Object.class == 0) {
                                        // label LABEL_194:
                                        v209 = NativeSupport.raw(a1);
                                        // goto LABEL_242;
                                    }
                                    v161 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v161[0] = v154;
                                    v167 = Long.valueOf();
                                    v161[1] = v167;
                                    v168 = Long.valueOf();
                                    v161[2] = v168;
                                    v172 = InternalUtil.invokeSpread();
                                    if (v172 != 0) {
                                        Throw();
                                        // goto LABEL_241;
                                    }
                                    v195 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_241;
                                    // label LABEL_292:
                                    v209 = NativeSupport.raw(a1);
                                    // label LABEL_242:
                                    v261 = env;
                                    v173 = NativeSupport.raw(a1, v209, Pl.class);
                                    // goto LABEL_244;
                                    NativeSupport.raw(a1);
                                    // label LABEL_289:
                                    Throw(v209);
                                    // goto LABEL_4;
                                    // label LABEL_241:
                                    v209 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_242;
                                }
                                v84 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v77[2] = v84;
                                v77[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_146;
                                }
                                v87 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_146;
                                }
                                v60 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_193;
                                }
                                v89 = NativeSupport.raw(a1, 3, Object.class, 0, v77, v67);
                                v89[0] = v321;
                                v89[1] = "\u00c8";
                                v89[2] = v87;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_146;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_146;
                                }
                                v315 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_146;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_146;
                                }
                                v315 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_146;
                                }
                                v95 = NewGlobalRef(v315);
                                v315 = sub_46EF4360ED20(a1, 20891, v95);
                            }
                            v60 = env;
                            if (Object.class == 0) {
                                // goto LABEL_193;
                            }
                            v97 = NativeSupport.raw(a1, 4, Object.class, 0);
                            v97[0] = v172;
                            v97[1] = 0x36C8DCAA49EA1857;
                            if (Long.class == 0) {
                                // goto LABEL_146;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_146;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_146;
                            }
                            v103 = Long.valueOf();
                            v97[2] = v103;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_146;
                            }
                            v104 = Long.valueOf();
                            v97[3] = v104;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_146;
                            }
                            // label LABEL_146:
                            v154 = NativeSupport.exceptionOccurred();
                            // goto LABEL_147;
                            if (((int)v172) != 0) {
                                // label LABEL_199:
                                if (((int)(NativeSupport.raw(20899, v315))) == 0) {
                                    v214 = Object.lookup();
                                    v216 = new Class[3];
                                    v216[0] = MethodHandles.Lookup.class;
                                    v216[1] = String.class;
                                    v216[2] = MethodType.class;
                                    v223 = MethodType.methodType();
                                    v214.findStatic();
                                    v228 = new Class[5];
                                    v228[0] = Object.class;
                                    v228[1] = Object.class;
                                    v228[2] = Object.class;
                                    v228[3] = Long.TYPE;
                                    v228[4] = Long.TYPE;
                                    v238 = MethodType.methodType();
                                    v240 = new Object[3];
                                    v240[0] = v214;
                                    v240[1] = "\u00c8";
                                    v240[2] = v238;
                                    v315 = InternalUtil.invokeMethodHandle();
                                    v315 = InternalUtil.spreadOf();
                                    v246 = NewGlobalRef(v315);
                                    v315 = sub_46EF4360ED20(a1, 20899, v246);
                                    // goto LABEL_228;
                                    // goto LABEL_4;
                                }
                                // label LABEL_228:
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v248 = new Object[5];
                                v248[0] = v323;
                                v248[1] = v47;
                                v248[2] = v33;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v253 = Long.valueOf();
                                v248[3] = v253;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v254 = Long.valueOf();
                                v248[4] = v254;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v258 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (0 == 0) {
                                    return null;
                                }
                                v151 = env;
                                // label LABEL_145:
                                NativeSupport.raw(a1, v258);
                                return null;
                            }
                            if (0 >= 0xFF) {
                            } else {
                                v110 = 0 + 1;
                            }
                            if (Iterator.class == 0) {
                                // goto LABEL_4;
                            }
                        }
                    }
                }
            }
            // label LABEL_257:
            // label LABEL_258:
            // goto LABEL_4;
        }
        // label LABEL_143:
        if (0 != 0) {
            v151 = env;
            // goto LABEL_145;
        }
    }

    // native EA: 0x46ef3fea5110  (([Ljava/lang/Object;)La/sG;)
    // lift confidence: low
    private static sG e(Object[] arg0) {
            byte v10;
            long v18;
            long v20;
            long v21;
            long v27;
            long v28;
            long v33;
            long v34;
            long v41;
            long v43;
            long v49;
            long v51;
            long v55;
            long v56;
            long v60;
            long v64;
            long v66;
            long v72;
            long v75;
            long v76;
            long v79;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 1) {
            // goto LABEL_29;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_29:
            return null;
        }
        if (arg0[1] == 0) {
            // label LABEL_28:
            // goto LABEL_29;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
        } else {
            v18 = env;
            if (Path.class == 0) {
                // goto LABEL_66;
            }
            if ((NativeSupport.raw(a1, arg0[0], Path.class)) != 0) {
                if (((int)(NativeSupport.raw(20886, v79))) != 0) {
                    // goto LABEL_17;
                }
                // label LABEL_37:
                v34 = NativeSupport.exceptionOccurred();
                // goto LABEL_67;
                v20 = env;
                if (Class.class == 0) {
                    // goto LABEL_72;
                }
                v43 = NativeSupport.raw(a1, 3, Class.class, 0);
                v20 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_72;
                }
                NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
                v20 = env;
                if (String.class == 0) {
                    // goto LABEL_72;
                }
                NativeSupport.raw(a1, v43, 1, String.class);
                v20 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_72;
                }
                NativeSupport.raw(a1, v43, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_37;
                }
                v49 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_37;
                }
                // goto LABEL_37;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_37;
                }
                v51 = env;
                if (self.findStatic == 0) {
                    v34 = NativeSupport.raw(a1);
                    // label LABEL_67:
                    v75 = env;
                    if (IOException.class != 0) {
                        if ((NativeSupport.raw(a1, v34, IOException.class)) != 0) {
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v34);
                    return null;
                }
                v76 = NativeSupport.raw(a1, aBxes);
                v41.findStatic();
                // goto LABEL_37;
                v20 = env;
                // label LABEL_72:
                v34 = NativeSupport.raw(a1);
                // goto LABEL_67;
                NativeSupport.raw(a1, v55, 0, v56);
                if (Long.class == 0) {
                    // goto LABEL_37;
                }
                v18 = env;
                v60 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v55[1] = v60;
                v55[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_37;
                }
                v64 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_37;
                }
                v20 = env;
                v66 = NativeSupport.raw(a1, 3, Object.class, 0, v55);
                v66[0] = v41;
                v66[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v66[2] = v64;
                v79 = InternalUtil.invokeMethodHandle();
                v79 = InternalUtil.spreadOf();
                v72 = NewGlobalRef(v79);
                v79 = sub_46EF4360ED20(a1, 20886, v72);
                // label LABEL_17:
                v20 = env;
                v21 = NativeSupport.raw(a1, 3, Object.class, 0);
                v21[0] = arg0[0];
                v27 = Long.valueOf();
                v21[1] = v27;
                v28 = Long.valueOf();
                v21[2] = v28;
                InternalUtil.invokeSpread();
                v33 = env;
                if (NativeSupport.hasException()) {
                    v34 = NativeSupport.raw(a1);
                    // goto LABEL_67;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_37;
                // goto LABEL_72;
                // goto LABEL_37;
                // goto LABEL_72;
                // label LABEL_66:
                v34 = NativeSupport.raw(a1);
                // goto LABEL_67;
            }
        }
        v18 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_37;
        // goto LABEL_66;
    }

    private static Path O(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3fea5d60  ((IJLjava/lang/String;)Z)
    // lift confidence: low
    private static boolean z(int arg0, long arg1, String arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v45;
            long v50;
            long v52;
            long v59;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v89;
            long v90;
            long v93;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v112;
            long v119;
            long v121;
            long v125;
            long v130;
            long v131;
            long v135;
            long v137;
            long v143;
            long v146;
            long v151;
            long v152;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v193;
            long v198;
            long v199;
            long v201;

        v198 = arg1 | (((long)((int)arg0)) << 32);
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = v198 ^ rt.a;
        if (((int)(NativeSupport.raw(20887, v201))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v50 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v52 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v52[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v52[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v52[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v50.findStatic();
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
            v67 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v78 = new Object[3];
            v78[0] = v50;
            v78[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v78[2] = v76;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v201 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v201 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v84 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 20887, v84);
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
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v198 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Locale.class == 0) {
            // goto LABEL_4;
        }
        if (Locale.ROOT == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.toLowerCase == 0) {
            // goto LABEL_4;
        }
        if (arg2 == 0) {
            // goto LABEL_155;
        }
        v199 = arg2.toLowerCase(Locale.ROOT);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (rt.s == 0) {
            // label LABEL_155:
            // label LABEL_156:
            // goto LABEL_4;
        }
        v198 = rt.s.iterator();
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
            if (v198 == 0) {
                // goto LABEL_155;
            }
            v198 = (int)(v198.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v198) == 0) {
                v198 = 0;
                // goto LABEL_107;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v198 == 0) {
                // goto LABEL_155;
            }
            v198 = v198.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v198 instanceof String) == 0) {
                // goto LABEL_156;
            }
            if (String.class == 0) {
                // goto LABEL_89;
            }
            if (self.endsWith == 0) {
                // goto LABEL_89;
            }
            if (v199 == 0) {
                break;
            }
            v198 = v199.endsWith(v198);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v199 = v198;
            if (arg0 <= 0) {
                if (v198 != 0) {
                    // goto LABEL_107;
                }
            } else {
                if (v198 != 0) {
                    // goto LABEL_107;
                }
                v199 = 0;
            }
            if (((int)v198) != 0) {
                v198 = 1;
                // label LABEL_107:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            v198 = v198;
            if (0 >= 0xFF) {
            } else {
                v45 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v89 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_89:
            v90 = NativeSupport.exceptionOccurred();
        } else {
            v90 = NativeSupport.raw(a1);
        }
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // label LABEL_159:
            Throw(v90);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(20892, v201))) != 0) {
            // goto LABEL_93;
        }
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        if (lookup == 0) {
            // goto LABEL_113;
        }
        v109 = Object.lookup();
        // goto LABEL_113;
        v95 = env;
        if (Class.class == 0) {
            // goto LABEL_140;
        }
        v112 = NativeSupport.raw(a1, 3, Class.class, 0);
        v95 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_140;
        }
        NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
        v95 = env;
        if (String.class == 0) {
            // goto LABEL_140;
        }
        NativeSupport.raw(a1, v112, 1, String.class);
        v95 = env;
        if (MethodType.class == 0) {
            // goto LABEL_140;
        }
        NativeSupport.raw(a1, v112, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_113;
        }
        v119 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        // goto LABEL_113;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v121 = env;
        if (self.findStatic == 0) {
            v110 = NativeSupport.raw(a1);
            // goto LABEL_141;
        }
        v193 = NativeSupport.raw(a1, aBxes);
        v109.findStatic();
        // label LABEL_113:
        v110 = NativeSupport.exceptionOccurred();
        // goto LABEL_141;
        v95 = env;
        if (Class.class == 0) {
            // goto LABEL_140;
        }
        v125 = NativeSupport.raw(a1, 3, Class.class, 0, v193, v119);
        v95 = env;
        if (Object.class == 0) {
            // goto LABEL_140;
        }
        NativeSupport.raw(a1, v125, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        v130 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_191;
        }
        v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v125[1] = v131;
        v125[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_113;
        }
        v135 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v95 = env;
        if (Object.class == 0) {
            // goto LABEL_140;
        }
        v137 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
        v137[0] = v109;
        v137[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v137[2] = v135;
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_113;
        }
        v201 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_113;
        }
        v201 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v143 = NewGlobalRef(v201);
        v201 = sub_46EF4360ED20(a1, 20892, v143);
        // label LABEL_93:
        v95 = env;
        if (Object.class == 0) {
            // label LABEL_140:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_141;
        }
        v96 = NativeSupport.raw(a1, 3, Object.class, 0);
        v96[0] = v90;
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_113;
        }
        v102 = Long.valueOf();
        v96[1] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v103 = Long.valueOf();
        v96[2] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_113;
        }
        v107 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (v107 != 0) {
            Throw();
            // goto LABEL_113;
        }
        v130 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_113;
        // label LABEL_191:
        v110 = NativeSupport.raw(a1);
        // label LABEL_141:
        v93 = env;
        if (Pl.class == 0) {
            // label LABEL_158:
            NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            // goto LABEL_159;
        }
        if (((int)(NativeSupport.raw(20894, v201))) != 0) {
            // goto LABEL_144;
        }
        v159 = Object.lookup();
        v161 = new Class[3];
        v161[0] = MethodHandles.Lookup.class;
        v161[1] = String.class;
        v161[2] = MethodType.class;
        v168 = MethodType.methodType();
        v159.findStatic();
        v173 = new Class[3];
        v173[0] = Object.class;
        v173[1] = Long.TYPE;
        v173[2] = Long.TYPE;
        v182 = MethodType.methodType();
        v184 = new Object[3];
        v184[0] = v159;
        v184[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v184[2] = v182;
        v201 = InternalUtil.invokeMethodHandle();
        v201 = InternalUtil.spreadOf();
        v190 = NewGlobalRef(v201);
        v201 = sub_46EF4360ED20(a1, 20894, v190);
        // label LABEL_144:
        v146 = new Object[3];
        v146[0] = v110;
        v151 = Long.valueOf();
        v146[1] = v151;
        v152 = Long.valueOf();
        v146[2] = v152;
        v156 = InternalUtil.invokeSpread();
        if (v156 == 0) {
            // goto LABEL_155;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3fea7fe0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String Y(Object[] arg0) {
            byte v7;
            byte v15;
            long v27;
            long v28;

        if (arg0 == 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_28;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_31;
        }
        if (arg0[0] == 0) {
            // label LABEL_27:
            // goto LABEL_28;
        }
        v28 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof String;
        if (v15 == 0) {
            // label LABEL_31:
            // label LABEL_28:
            return null;
        }
        v28 = rt.e;
        if (arg0[1] == 0) {
            // goto LABEL_27;
        }
        v27 = arg0[1].lastIndexOf(v28);
        if (((int)v27) > 0) {
            v28 = 0;
            if (arg0[1] != 0) {
                v27 = arg0[1].substring(v28);
                return null;
            }
            // goto LABEL_27;
        }
    }

    // native EA: 0x46ef3fea8450  ((CILjava/util/List;CLjava/lang/String;)Z)
    // lift confidence: medium
    private static boolean lambda$list$2(char arg0, int arg1, List arg2, char arg3, String arg4) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v29;
            long v36;
            long v44;
            long v52;
            long v54;
            long v60;
            long v62;
            long v63;
            long v66;
            long v68;
            long v73;
            long v74;
            long v78;
            long v79;
            long v82;
            long v84;
            long v91;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v121;

        v121 = 48;
        v119 = (arg3 | (((long)arg0) << 48)) | (((long)arg1) << 16);
        v11 = v119 ^ rt.a;
        if (((int)(NativeSupport.raw(20889, v118))) == 0) {
            v27 = Object.lookup();
            return false;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v44[0] = Long.TYPE;
            v44[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v27;
            v54[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v54[2] = v52;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 20889, v60);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v119 = v23.intValue();
        if (arg2 != 0) {
            v119 = arg2.contains(arg4);
            return false;
        } else {
            v62 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                // label LABEL_52:
                v66 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v63, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(20890, v118))) == 0) {
                            v82 = Object.lookup();
                            return false;
                            v84 = new Class[3];
                            v84[0] = MethodHandles.Lookup.class;
                            v84[1] = String.class;
                            v84[2] = MethodType.class;
                            v91 = MethodType.methodType();
                            return false;
                            v82.findStatic();
                            return false;
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v82;
                            v107[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(a1, 20890, v113);
                        }
                        v68 = new Object[3];
                        v68[0] = v63;
                        v73 = Long.valueOf();
                        v68[1] = v73;
                        v74 = Long.valueOf();
                        v68[2] = v74;
                        v78 = InternalUtil.invokeSpread();
                        if (v78 == 0) {
                            return false;
                        }
                        v79 = env;
                        // label LABEL_68:
                        NativeSupport.raw(a1);
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v79 = env;
                // goto LABEL_68;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_52;
    }

    // native EA: 0x46ef3fea9840  ((Ljava/nio/file/Path;)Ljava/lang/String;)
    // lift confidence: medium
    private static String lambda$list$1(Path arg0) {
            long v6;

        v6 = arg0.getFileName();
        if (v6 != 0) {
            v6.toString();
            return null;
        }
        // goto LABEL_8;
    }

    // native EA: 0x46ef3fea9980  ((Ljava/nio/file/Path;)Z)
    // lift confidence: high
    private static boolean lambda$list$0(Path arg0) {
            long v8;
            long v9;

        v9 = new LinkOption[0];
        if (v9 != 0) {
            v8 = Files.isRegularFile(arg0);
        }
            return (v8 = Files.isRegularFile(arg0) != 0);
    }

    // native EA: 0x46ef3fea9a70  ((JLjava/nio/file/Path;)Z)
    // lift confidence: low
    private static boolean lambda$isEmpty$0(long arg0, Path arg1) {
            long v10;
            int v11;
            long v12;
            long v14;
            long v20;
            long v21;
            long v25;
            long v33;
            long v35;
            long v38;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v76;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v101;
            long v103;
            long v105;
            long v112;
            long v117;
            long v126;
            long v128;
            long v134;
            byte v137;
            long v139;
            long v140;
            long v143;
            long v150;
            long v152;
            long v156;
            long v161;
            long v163;
            long v167;
            long v169;
            long v175;
            long v178;
            long v183;
            long v184;
            long v188;
            long v189;
            long v192;
            long v194;
            long v201;
            long v206;
            long v215;
            long v217;
            long v227;
            long v232;
            long v233;

        v10 = rt.a ^ arg0;
        v11 = ((int)(v10 >>> 32)) ^ 0x793B;
        v12 = ((int)v10) ^ 0x1C0E0570;
        if (((int)(NativeSupport.raw(20893, v232))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v35;
            v65[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v65[2] = v63;
            v232 = InternalUtil.invokeMethodHandle();
            v232 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(a1, 20893, v71);
        }
        v14 = new Object[2];
        v20 = Long.valueOf();
        v14[0] = v20;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v233 = v25.intValue();
        if (v233 != 0) {
            // label LABEL_18:
            if (arg1 != 0) {
                v233 = arg1.toString();
                v33 = env;
                v233 = NativeSupport.raw(a1, rt.class, rt.z, v11);
                return false;
                // goto LABEL_80;
                v98 = NativeSupport.raw(a1);
                // label LABEL_81:
                v101 = env;
                if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(20900, v232))) != 0) {
                        // goto LABEL_155;
                    }
                    v103 = Object.lookup();
                    return false;
                    v105 = new Class[3];
                    v105[0] = MethodHandles.Lookup.class;
                    v105[1] = String.class;
                    v105[2] = MethodType.class;
                    v112 = MethodType.methodType();
                    return false;
                    v103.findStatic();
                    return false;
                    v117 = new Class[3];
                    v117[0] = Object.class;
                    v117[1] = Long.TYPE;
                    v117[2] = Long.TYPE;
                    v126 = MethodType.methodType();
                    v128 = new Object[3];
                    v128[0] = v103;
                    v128[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                    v128[2] = v126;
                    v232 = InternalUtil.invokeMethodHandle();
                    v232 = InternalUtil.spreadOf();
                    v134 = NewGlobalRef(v232);
                    // goto LABEL_197;
                }
                // goto LABEL_167;
                // label LABEL_166:
                NativeSupport.raw(a1);
                // goto LABEL_167;
            } else {
                v97 = env;
                if (NullPointerException.class == 0) {
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_81;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_80:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
        }
        v76 = env;
        if (Files.isRegularFile == 0) {
            v77 = NativeSupport.raw(a1);
            // label LABEL_61:
            v80 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                v137 = v77 instanceof Pl;
                // goto LABEL_153;
            }
            if (((int)(NativeSupport.raw(20896, v232))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_116;
                }
                if (lookup == 0) {
                    // goto LABEL_116;
                }
                v139 = Object.lookup();
                // goto LABEL_116;
                v83 = env;
                if (Class.class == 0) {
                    // goto LABEL_150;
                }
                v143 = NativeSupport.raw(a1, 3, Class.class, 0);
                v83 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_150;
                }
                NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
                v83 = env;
                if (String.class == 0) {
                    // goto LABEL_150;
                }
                NativeSupport.raw(a1, v143, 1, String.class);
                v83 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_150;
                }
                NativeSupport.raw(a1, v143, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_116;
                }
                v150 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                // goto LABEL_116;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_116;
                }
                v152 = env;
                if (self.findStatic == 0) {
                    v140 = NativeSupport.raw(a1);
                    // goto LABEL_151;
                }
                v227 = NativeSupport.raw(a1, aBxes);
                v139.findStatic();
                // goto LABEL_116;
                v83 = env;
                if (Class.class == 0) {
                    // goto LABEL_150;
                }
                v156 = NativeSupport.raw(a1, 3, Class.class, 0, v227, v150, MethodHandles.Lookup.class, v232);
                v83 = env;
                if (Object.class == 0) {
                    // goto LABEL_150;
                }
                NativeSupport.raw(a1, v156, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                v161 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_202:
                    v140 = NativeSupport.raw(a1);
                    // goto LABEL_151;
                }
                v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v156[1] = v163;
                v156[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_116;
                }
                v167 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v83 = env;
                if (Object.class == 0) {
                    // goto LABEL_150;
                }
                v169 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
                v169[0] = v139;
                v169[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v169[2] = v167;
                if (InternalUtil.class == 0) {
                    // goto LABEL_116;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_116;
                }
                v232 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_116;
                }
                v232 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v175 = NewGlobalRef(v232);
                v232 = sub_46EF4360ED20(a1, 20896, v175);
            }
            v83 = env;
            v84 = NativeSupport.raw(a1, 3, Object.class, 0);
            v84[0] = v77;
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_116;
            }
            v90 = Long.valueOf();
            v84[1] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v91 = Long.valueOf();
            v84[2] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_116;
            }
            v95 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (v95 != 0) {
                Throw();
                // label LABEL_116:
                v140 = NativeSupport.exceptionOccurred();
                // label LABEL_151:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_166;
                }
                v137 = NativeSupport.raw(a1, v140, Pl.class);
                // label LABEL_153:
                if (v137 != 0) {
                    if (((int)(NativeSupport.raw(20898, v232))) == 0) {
                        v192 = Object.lookup();
                        return false;
                        v194 = new Class[3];
                        v194[0] = MethodHandles.Lookup.class;
                        v194[1] = String.class;
                        v194[2] = MethodType.class;
                        v201 = MethodType.methodType();
                        return false;
                        v192.findStatic();
                        return false;
                        v206 = new Class[3];
                        v206[0] = Object.class;
                        v206[1] = Long.TYPE;
                        v206[2] = Long.TYPE;
                        v215 = MethodType.methodType();
                        v217 = new Object[3];
                        v217[0] = v192;
                        v217[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                        v217[2] = v215;
                        v232 = InternalUtil.invokeMethodHandle();
                        v232 = InternalUtil.spreadOf();
                        v134 = NewGlobalRef(v232);
                        // label LABEL_197:
                        v232 = sub_46EF4360ED20(a1, 20898, v134);
                    }
                    // label LABEL_155:
                    v178 = new Object[3];
                    v178[0] = v140;
                    v183 = Long.valueOf();
                    v178[1] = v183;
                    v184 = Long.valueOf();
                    v178[2] = v184;
                    v188 = InternalUtil.invokeSpread();
                    if (v188 == 0) {
                        return false;
                    }
                    v189 = env;
                    // label LABEL_168:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_167:
                v189 = env;
                // goto LABEL_168;
            }
            // goto LABEL_200;
            // label LABEL_150:
            v140 = NativeSupport.raw(a1);
            // goto LABEL_151;
        }
        v233 = NativeSupport.raw(a1, Files.class, Files.isRegularFile, v188);
        if (((int)v233) == 0) {
            return false;
        }
        if (Path.class == 0) {
            // goto LABEL_116;
        }
        if (self.getFileName == 0) {
            // goto LABEL_116;
        }
        v233 = arg1.getFileName();
        // goto LABEL_18;
        // goto LABEL_116;
        // label LABEL_200:
        v161 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_116;
        // goto LABEL_202;
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_61;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3feac1e0  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef3feac1f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3feac980  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x33EA;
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
        if (rt.class == 0) {
            // goto LABEL_186;
        }
        if (rt.c == 0) {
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
        if (rt.c == 0) {
            // goto LABEL_183;
        }
        v129 = rt.c.get(v9);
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
        if (rt.class == 0) {
            // goto LABEL_23;
        }
        if (rt.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (rt.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, rt.class, rt.d);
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
        if (((int)(NativeSupport.raw(20901, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 20901, v84);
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
        if (((int)(NativeSupport.raw(20902, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 20902, v108);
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
                    v129 = NativeSupport.raw(a1, rt.class, rt.d);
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
                                    if (rt.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= rt.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(20907, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 20907, v112);
                                    }
                                    if (rt.b[0] == 0) {
                                        break;
                                    }
                                    v129 = rt.b[0].getBytes(v106);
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
                                    v129 = rt.a(v129);
                                    if (rt.c == 0) {
                                        break;
                                    }
                                    v129 = rt.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(20906, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x740072002F0061);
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
                v30 = sub_46EF4360ED20(a1, 20906, v58);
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

    // native EA: 0x46ef3feae680  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3feae750  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = rt.a(v67);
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

    // native EA: 0x46ef3feaf290  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rt.class == 0) {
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
        if (rt.class == 0) {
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
        if (((int)(NativeSupport.raw(20903, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 20903, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(20904, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 20904, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(20905, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 20905, v82);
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
            super.<init>(v89, rt.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3feb0440  ((JJ)I)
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
        if (rt.class == 0) {
            // goto LABEL_138;
        }
        if (rt.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rt.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= rt.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (rt.g[0] != 0) {
            // goto LABEL_7;
        }
        if (rt.class == 0) {
            // goto LABEL_138;
        }
        if (rt.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rt.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= rt.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((rt.f[0] != 0) && ((rt.f[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = rt.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (rt.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = rt.f[0].toCharArray();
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
                        if (rt.class == 0) {
                            break;
                        }
                        if (rt.g == 0) {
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
                        if (rt.g == 0) {
                            // goto LABEL_135;
                        }
                        rt.g[(int)v6] = v50;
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

    // native EA: 0x46ef3feb1300  (()V)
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
            long v115;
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
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            Object[] v173 = new Object[4];
            Object[] v176 = new Object[4];
            Object[] v179 = new Object[4];
            Object[] v181 = new Object[4];
            Object[] v183 = new Object[5];
            Object[] v186 = new Object[5];
            Object[] v189 = new Object[5];
            Object[] v192 = new Object[4];
            Object[] v194 = new Object[8];
            Object[] v197 = new Object[8];
            Object[] v200 = new Object[8];
            Object[] v203 = new Object[8];
            Object[] v206 = new Object[4];
            Object[] v207 = new Object[4];
            Object[] v208 = new Object[6];
            Object[] v209 = new Object[11];

        if (((int)(NativeSupport.raw(20908, v140))) != 0) {
            if (rt.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1E003E00200015);
            v140 = v35.intern();
            v37 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 20908, v37);
            if (rt.f == 0) {
                // goto LABEL_70;
            }
        }
        rt.f[0] = v140;
        rt.f[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(20909, v139))) != 0) {
            if (rt.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v139 = v39.intern();
            v41 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 20909, v41);
            if (rt.g == 0) {
                // goto LABEL_70;
            }
        }
        rt.g[1] = v139;
        if (((int)(NativeSupport.raw(20910, v138))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0xC00290060005A);
            v138 = v42.intern();
            v44 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 20910, v44);
        }
        rt.f[2] = v138;
        if (((int)(NativeSupport.raw(20911, v137))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v137 = v45.intern();
            v47 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 20911, v47);
        }
        rt.f[3] = v137;
        if (((int)(NativeSupport.raw(20912, v136))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v136 = v48.intern();
            v50 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 20912, v50);
        }
        rt.f[4] = v136;
        if (((int)(NativeSupport.raw(20913, v135))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v135 = v51.intern();
            v53 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 20913, v53);
        }
        rt.f[5] = v135;
        if (((int)(NativeSupport.raw(20914, v134))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x1D0012002B0008);
            v134 = v54.intern();
            v56 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 20914, v56);
        }
        rt.f[6] = v134;
        if (((int)(NativeSupport.raw(20915, v133))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x4A000000610018);
            v133 = v57.intern();
            v59 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 20915, v59);
        }
        rt.f[7] = v133;
        if (((int)(NativeSupport.raw(20916, v132))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x5B000D005A0033);
            v132 = v60.intern();
            v62 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 20916, v62);
        }
        rt.f[8] = v132;
        if (((int)(NativeSupport.raw(20917, v131))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&0x3C002C0054006C);
            v131 = v63.intern();
            v65 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 20917, v65);
        }
        rt.f[9] = v131;
        if (((int)(NativeSupport.raw(20918, v130))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x5F0000006F0032);
            v130 = v66.intern();
            v68 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 20918, v68);
        }
        rt.f[10] = v130;
        if (((int)(NativeSupport.raw(20919, v129))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v129 = v69.intern();
            v71 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 20919, v71);
        }
        rt.f[11] = v129;
        if (((int)(NativeSupport.raw(20920, v128))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&0x9005700370054);
            v128 = v72.intern();
            v74 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 20920, v74);
        }
        rt.f[12] = v128;
        rt.f[13] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(20921, v127))) != 0) {
            if (rt.g != 0) {
                // goto LABEL_60;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v75 = NativeSupport.newString(stack);
            v127 = v75.intern();
            v77 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 20921, v77);
            if (rt.g != 0) {
                // label LABEL_60:
                rt.g[13] = v127;
                if (((int)(NativeSupport.raw(20922, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v126 = v78.intern();
                    v80 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 20922, v80);
                }
                rt.f[14] = v126;
                if (((int)(NativeSupport.raw(20923, v125))) != 0) {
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
                    v125 = v81.intern();
                    v83 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 20923, v83);
                }
                rt.f[15] = v125;
                if (((int)(NativeSupport.raw(20924, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v124 = v85.intern();
                    v87 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 20924, v87);
                }
                rt.f[16] = v124;
                if (((int)(NativeSupport.raw(20925, v123))) != 0) {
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
                    v123 = v89.intern();
                    v91 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 20925, v91);
                }
                rt.f[17] = v123;
                if (((int)(NativeSupport.raw(20928, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v122 = v93.intern();
                    v95 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 20928, v95);
                }
                rt.f[18] = v122;
                if (((int)(NativeSupport.raw(20929, v121))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v121 = v97.intern();
                    v99 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 20929, v99);
                }
                rt.f[19] = v121;
                if (((int)(NativeSupport.raw(20931, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v120 = v101.intern();
                    v103 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 20931, v103);
                }
                rt.f[20] = v120;
                if (((int)(NativeSupport.raw(20932, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v119 = v105.intern();
                    v107 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 20932, v107);
                }
                rt.f[21] = v119;
                if (((int)(NativeSupport.raw(20934, v118))) != 0) {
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
                    v118 = v109.intern();
                    v111 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 20934, v111);
                }
                rt.f[22] = v118;
                if (((int)(NativeSupport.raw(20936, v117))) != 0) {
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
                    v113 = NativeSupport.newString(stack);
                    v117 = v113.intern();
                    v115 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 20936, v115);
                }
                rt.f[23] = v117;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3feb3b50  ((JJ)Ljava/lang/Class;)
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

        v53 = rt.a(arg0);
        v54 = v53;
        if (rt.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= rt.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((rt.f[0] == 0) || (v15 = rt.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((rt.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (rt.class == 0) {
            // goto LABEL_41;
        }
        if (rt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (rt.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, rt.class, rt.g);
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
        if (rt.class == 0) {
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
        if (rt.class == 0) {
            // goto LABEL_41;
        }
        if (rt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, rt.class, rt.f);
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

    // native EA: 0x46ef3feb4330  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3feb47b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        v30 = rt.a(arg0);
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
                if (rt.class == 0) {
                    // goto LABEL_4;
                }
                if (rt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = rt.b(v30);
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

    // native EA: 0x46ef3feb4b90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        v150 = rt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (rt.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= rt.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (rt.f[0] != 0) {
            v16 = rt.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (rt.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (rt.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < rt.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (rt.g[0] != 0) {
                        v150 = rt.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (rt.g[0] != 0) {
                            v150 = rt.g[0].substring(v151);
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
                            if (rt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = rt.b(v150);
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
                            if (rt.g[0] != 0) {
                                v150 = rt.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (rt.g[0] != 0) {
                                    v150 = rt.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (rt.g[0] != 0) {
                                        v150 = rt.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = rt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (rt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = rt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (rt.f == 0) {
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
                                                if (rt.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                rt.f[(int)v151] = v124;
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
                                                        if (rt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (rt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = rt.b(v150);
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
                                            if (rt.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rt.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(20926, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 20926, v94);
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
                                                if (((int)(NativeSupport.raw(20927, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 20927, v148);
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
                                            if (rt.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rt.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = rt.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (rt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (rt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = rt.b(&0x3B6E73186BAB6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = rt.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (rt.class == 0) {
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
        v108 = rt.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (rt.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = rt.f[0].getKey();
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

    // native EA: 0x46ef3feb6b70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3feb72f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        v37 = rt.a(arg0);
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
                if (rt.class == 0) {
                    // goto LABEL_4;
                }
                if (rt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = rt.b(v37);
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

    // native EA: 0x46ef3feb7750  ((JJ)Ljava/lang/reflect/Method;)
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

        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        v315 = rt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (rt.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= rt.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((rt.f[0] == 0) || (v16 = rt.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = rt.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (rt.f[0] != 0) {
                v315 = rt.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.b == 0) {
            // goto LABEL_4;
        }
        v315 = rt.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (rt.class == 0) {
                    // goto LABEL_4;
                }
                if (rt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = rt.b(v315);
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
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (rt.a == 0) {
                // goto LABEL_4;
            }
            v315 = rt.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(20930, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 20930, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = rt.b(&0x3B6E73186BAB6);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (rt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = rt.b(v315);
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
                        if (rt.f == 0) {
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
                        if (rt.f == 0) {
                            // goto LABEL_289;
                        }
                        rt.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(20933, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 20933, v172);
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
                        if (((int)(NativeSupport.raw(20935, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 20935, v197);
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
                        if (rt.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rt.f[0].getName();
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
                        if (rt.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rt.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(20937, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 20937, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (rt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (rt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = rt.b(&0x3B6E73186BAB6);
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
            if (rt.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3febac70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 205)) > 0x21) || (, !(_bittest64(&0x200100001, (int)(v139 + 51))))) {
            if (((int)v139) != 120) {
                if (rt.class == 0) {
                    // goto LABEL_19;
                }
                if (rt.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (rt.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, rt.class, rt.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (rt.f == 0) {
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
                v139 = NativeSupport.raw(a1, rt.class, rt.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (rt.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, rt.class, rt.a, arg4);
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
                                    if (v139 == 109) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 200) {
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
        if (rt.class == 0) {
            // goto LABEL_19;
        }
        if (rt.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, rt.class, rt.c, arg4);
        v20 = env;
        if (rt.f == 0) {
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
        v139 = NativeSupport.raw(a1, rt.class, rt.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (rt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, rt.class, rt.a, arg4);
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
                            case 205:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 225:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 238:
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
        if (((int)(NativeSupport.raw(20941, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 20941, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(20942, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 20942, v111);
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
        if (((int)(NativeSupport.raw(20943, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 20943, v114);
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

    // native EA: 0x46ef3febca90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = rt.a(arg0);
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

    // native EA: 0x46ef3febd110  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rt.class == 0) {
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
        if (rt.class == 0) {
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
        if (((int)(NativeSupport.raw(20938, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 20938, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(20939, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 20939, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(20940, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 20940, v79);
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
            super.<init>(v86, rt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3febe2c0  (()V)
    // lift confidence: low
    private static void _6e9a27b671a3153abbb81ef6d673f71e() {
            long v13;
            long v24;
            long v29;
            long v33;
            long v34;
            long v38;
            long v45;
            long v47;
            long v48;
            long v50;
            int v51;
            long v61;
            long v68;
            long v70;
            long v71;
            long v73;
            int v74;
            int v79;
            int v80;
            int v85;
            long v86;
            int v90;
            long v95;
            long v96;
            long v97;
            long v99;
            long v101;
            long v103;
            long v108;
            long v109;
            int v110;
            int v113;
            long v114;
            int v115;
            int v116;
            int v118;
            int v122;
            int v123;
            int v124;
            long v125;
            long v127;
            int v129;
            long v130;
            int v133;
            int v135;
            int v136;
            long v142;
            long v148;
            long v150;
            long v156;
            long v163;
            long v173;
            long v175;
            long v181;
            long v183;
            long v187;
            long v191;
            long v195;
            long v199;
            long v200;
            long v202;
            long v206;
            long v207;
            long v208;
            long v210;
            long v214;
            long v217;
            int v218;
            int v219;
            long v226;
            long v236;
            long v242;
            long v250;
            long v253;
            long v256;
            long v259;
            long v265;
            int v266;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v286;
            long v288;
            long v295;
            long v300;
            long v310;
            long v312;
            long v318;
            long v320;
            long v324;
            long v328;
            long v332;
            long v334;
            long v336;
            long v343;
            long v348;
            long v358;
            long v360;
            long v364;
            long v366;
            long v370;
            long v374;
            long v378;
            long v380;
            long v382;
            long v389;
            long v394;
            long v404;
            long v406;
            long v410;
            long v412;
            long v416;
            long v420;
            long v424;
            long v426;
            long v428;
            long v435;
            long v440;
            long v450;
            long v452;
            long v456;
            long v458;
            long v462;
            long v466;
            long v470;
            long v479;
            long v483;
            long v487;
            long v510;
            long v513;
            long v514;
            long v515;
            byte v522;
            byte v523;
            byte v524;
            long v529;
            long v530;
            long v532;
            long v534;
            long v536;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            long v573;
            int v574;
            long v576;
            int v577;
            Object[] v578 = new Object[2];
            Object[] v580 = new Object[4];
            Object[] v582 = new Object[6];
            Object[] v584 = new Object[14];
            Object[] v586 = new Object[83];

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
            // goto LABEL_490;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ok == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        rt.a = odd.Ok(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = rt.a ^ 0x63A3BD40ADD2;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (rt.f == 0) {
            // goto LABEL_4;
        }
        rt.f = new Object[(int)24];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (rt.g == 0) {
            // goto LABEL_4;
        }
        rt.g = new String[(int)24];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.a == 0) {
            // goto LABEL_4;
        }
        rt.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v24 = new HashMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_490;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rt.class == 0) {
            // goto LABEL_4;
        }
        if (rt.d == 0) {
            // goto LABEL_4;
        }
        rt.d = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(20944, v542))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v542 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v542);
            v29 = sub_46EF4360ED20(env, 20944, v47);
        }
        v33 = Cipher.getInstance(v29);
        if (((int)(NativeSupport.raw(20945, v541))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v541 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v541);
            v34 = sub_46EF4360ED20(env, 20945, v50);
        }
        v38 = new byte[8];
        if (v38 != 0) {
            v530 = HIBYTE(rt.a);
            v534 = SHIBYTE(rt.a);
            v510 = (int)(SHIBYTE(rt.a));
            if ((((int)0) >= v38.length) || (((int)0) < 0)) {
                // label LABEL_493:
                // label LABEL_491:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v38, (int)0, 1, v510);
            while (1) {
                v510 = (int)((byte)(((long)(v13 << 8)) >> 56));
                if (v38 == 0) {
                    break;
                }
                if ((((int)1) >= v38.length) || (((int)1) < 0)) {
                    // goto LABEL_493;
                }
                NativeSupport.setByteArrayRegion(v38, (int)1, 1, v510);
                if (0 < 0xFF) {
                    v51 = 0 + 1;
                } else {
                    v576 = Cipher.getInstance(v29);
                    v577 = SecretKeyFactory.getInstance(v34);
                    SecretKeyFactory.getInstance(v34) = v577;
                }
                if (8 == 64) {
                    if (v38 == 0) {
                        break;
                    }
                    super.<init>(v38);
                    if ((SecretKeyFactory.getInstance(v34)) == 0) {
                        break;
                    }
                    v61 = new IvParameterSpec();
                    if (v61 != 0) {
                        if (v61 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v576 == 0) {
                            break;
                        }
                        v576.init(2, SecretKeyFactory.getInstance(v34).generateSecret(v38), v61);
                        v68 = new String[(int)15];
                        if (v68 != 0) {
                            if (((int)(NativeSupport.raw(20946, v540))) != 0) {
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
                                v71 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v540 = v71.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v73 = NewGlobalRef(v540);
                                v70 = sub_46EF4360ED20(env, 20946, v73);
                            }
                            v74 = sub_46EF4360F510(env, v70);
                            // label LABEL_94:
                            v514 = 0;
                            v85 = (-1) + 1;
                            v86 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v86 = (16 + (-1)) + 1;
                            if (v70 == 0) {
                                break;
                            }
                            while (1) {
                                v529 = v514;
                                v532 = v74;
                                v95 = v70.substring((-1) + 1, v86);
                                if (((int)(NativeSupport.raw(20956, v538))) != 0) {
                                } else {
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
                                    v538 = v97.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v99 = NewGlobalRef(v538);
                                    v96 = sub_46EF4360ED20(env, 20956, v99);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v95 == 0) {
                                    // goto LABEL_490;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v101 = v95.getBytes(v96);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v33 == 0) {
                                    // goto LABEL_490;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v103 = v33.doFinal(v101);
                                if (rt.class == 0) {
                                    break;
                                }
                                if (rt.a == 0) {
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
                                if ((rt.a(v33.doFinal(v101))) == 0) {
                                    // goto LABEL_490;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v109 = rt.a(v33.doFinal(v101)).intern();
                                if (((int)v529) >= 0xFF) {
                                    v108 = -1;
                                } else {
                                    v110 = v529 + 1;
                                }
                                if (((int)v108) != 0) {
                                    if (v68 == 0) {
                                        // goto LABEL_490;
                                    }
                                    v68[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v113 = v85 + 16;
                                    if ((v85 + 16) < ((int)v532)) {
                                        v133 = v85 + 16;
                                        if (v70 == 0) {
                                            // goto LABEL_490;
                                        }
                                        v135 = 0 + 1;
                                        v136 = v70.charAt(v113);
                                        v51 = v110 + 1;
                                        v79 = v70.charAt(v113);
                                        v80 = 0 + 1;
                                        if (v110 == 255) {
                                        }
                                        // goto LABEL_94;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(20951, v539))) != 0) {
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
                                        v125 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v539 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v127 = NewGlobalRef(v539);
                                        v114 = sub_46EF4360ED20(env, 20951, v127);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v123 = sub_46EF4360F510(env, v114);
                                } else {
                                    if (v68 == 0) {
                                        // goto LABEL_490;
                                    }
                                    v68[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v115 = v85 + 16;
                                    if ((v85 + 16) >= ((int)v532)) {
                                        if (rt.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (rt.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        rt.b = v68;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v142 = new ConcurrentHashMap();
                                        if (v142 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v142 == 0) {
                                            // goto LABEL_490;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (rt.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (rt.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        rt.c = v142;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(20955, v513))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v148 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150[2] = MethodType.class;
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
                                            v148.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v163 = new Class[2];
                                            if (Integer.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Integer.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v163[0] = Integer.TYPE;
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v163[1] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v173 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v175 = new Object[3];
                                            v175[0] = v148;
                                            v175[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                            v175[2] = v173;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v513 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v513 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v181 = NewGlobalRef(v513);
                                            v513 = sub_46EF4360ED20(env, 20955, v181);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v183 = new Object[2];
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v187 = Integer.valueOf();
                                        v183[0] = v187;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v191 = Long.valueOf();
                                        v183[1] = v191;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_4;
                                        }
                                        v195 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (rt.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (rt.w == 0) {
                                            // goto LABEL_4;
                                        }
                                        rt.w = v195;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(20958, v537))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v200 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v537 = v200.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v202 = NewGlobalRef(v537);
                                            v199 = sub_46EF4360ED20(env, 20958, v202);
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
                                        v206 = Cipher.getInstance(v199);
                                        if (((int)(NativeSupport.raw(20959, v536))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v208 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v536 = v208.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v210 = NewGlobalRef(v536);
                                            v207 = sub_46EF4360ED20(env, 20959, v210);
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
                                        v214 = new byte[8];
                                        if (v214 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v510 = __PAIR64__((int)(v530 >>> 32), v534);
                                        if ((((int)0) >= v214.length) || (((int)0) < 0)) {
                                            // goto LABEL_493;
                                        }
                                        NativeSupport.setByteArrayRegion(v214, (int)0, 1, v510);
                                        while (1) {
                                            v515 = 1;
                                            v226 = ((long)(v13 << 8)) >> 56;
                                            v510 = (int)(((int)(v226 >>> 32)) >>> 32);
                                            v510 = (byte)v226;
                                            if (v214 == 0) {
                                                // goto LABEL_490;
                                            }
                                            if ((((int)1) >= v214.length) || (((int)1) < 0)) {
                                                // goto LABEL_493;
                                            }
                                            NativeSupport.setByteArrayRegion(v214, (int)1, 1, v510);
                                            if (v110 >= 0xFF) {
                                                v573 = Cipher.getInstance(v199);
                                                v574 = SecretKeyFactory.getInstance(v207);
                                                SecretKeyFactory.getInstance(v207) = v574;
                                            } else {
                                                ++v219;
                                            }
                                            v218 = v515 + 1;
                                            v217 = 8 + 8;
                                            v532 = 0;
                                            if (v217 == 64) {
                                                if (v214 == 0) {
                                                    // goto LABEL_490;
                                                }
                                                super.<init>(v214);
                                                if ((SecretKeyFactory.getInstance(v207)) == 0) {
                                                    // goto LABEL_490;
                                                }
                                                v236 = new IvParameterSpec();
                                                if (v236 != 0) {
                                                    if (v236 == 0) {
                                                        // goto LABEL_490;
                                                    }
                                                    super.<init>(new byte[8]);
                                                    if (v573 == 0) {
                                                        // goto LABEL_490;
                                                    }
                                                    v573.init(2, SecretKeyFactory.getInstance(v207).generateSecret(v214), v236);
                                                    v242 = new byte[8];
                                                    if (v242 != 0) {
                                                        if (((int)0) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)0) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v524 = (int)(SHIBYTE(0xC9B3E194A46881BD));
                                                        NativeSupport.setByteArrayRegion(v242, (int)0, 1, v524);
                                                        if (((int)1) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)1) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v523 = (int)(SBYTE6(0xC9B3E194A46881BD));
                                                        NativeSupport.setByteArrayRegion(v242, (int)1, 1, v523);
                                                        if (((int)2) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)2) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v522 = (int)(SBYTE5(0xC9B3E194A46881BD));
                                                        NativeSupport.setByteArrayRegion(v242, (int)2, 1, v522);
                                                        v250 = (int)(0xC9B3E194A46881BD >>> 32);
                                                        v250 = SBYTE4(0xC9B3E194A46881BD);
                                                        if (((int)3) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)3) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v242, (int)3, 1, v250);
                                                        v253 = 0xC9B3E194A46881BD >> 24;
                                                        v253 = SBYTE3(0xC9B3E194A46881BD);
                                                        if (((int)4) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)4) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v242, (int)4, 1, v253);
                                                        v256 = 0xC9B3E194A46881BD >> 16;
                                                        v256 = SBYTE2(0xC9B3E194A46881BD);
                                                        if (((int)5) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)5) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v242, (int)5, 1, v256);
                                                        v259 = 0xC9B3E194A46881BD >> 8;
                                                        v259 = SBYTE1(0xC9B3E194A46881BD);
                                                        if (((int)6) >= v242.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)6) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v242, (int)6, 1, v259);
                                                        if ((((int)7) >= v242.length) || (((int)7) < 0)) {
                                                            // goto LABEL_493;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v242, (int)7, 1, &0xC9B3E194A46881BD);
                                                        if (v206 == 0) {
                                                            // goto LABEL_490;
                                                        }
                                                        v265 = v206.doFinal(v242);
                                                        if ((v206.doFinal(v242)) == 0) {
                                                            // goto LABEL_490;
                                                        }
                                                        v266 = v206.doFinal(v242).length;
                                                        if (((int)0) >= v266) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)0) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v267 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v267, 2);
                                                        if (((int)1) >= v265.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)1) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v269 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v269, 2);
                                                        if (((int)2) >= v265.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)2) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v271 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v271, 2);
                                                        if (((int)3) >= v265.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)3) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v273 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v273, 2);
                                                        if (((int)4) >= v265.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)4) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v275 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v275, 2);
                                                        if (((int)5) >= v265.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)5) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v277 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v277, 2);
                                                        if (((int)6) >= v265.length) {
                                                            // goto LABEL_493;
                                                        }
                                                        if (((int)6) < 0) {
                                                            // goto LABEL_493;
                                                        }
                                                        v279 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v279, 2);
                                                        if ((((int)7) >= v265.length) || (((int)7) < 0)) {
                                                            // goto LABEL_493;
                                                        }
                                                        v281 = GetPrimitiveArrayCritical(v265, 0);
                                                        ReleasePrimitiveArrayCritical(v265, v281, 2);
                                                        if (((int)(v532 - 255)) <= 0xFFFFFEFF) {
                                                        }
                                                        rt.e = 0xC9B3E194A46881BD;
                                                        if (((int)(NativeSupport.raw(20962, v513))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v286 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v288 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v288[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v288[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v288[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v295 = MethodType.methodType();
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
                                                            v286.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v300 = new Class[2];
                                                            if (Integer.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Integer.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v300[0] = Integer.TYPE;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v300[1] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v310 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v312 = new Object[3];
                                                            v312[0] = v286;
                                                            v312[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                            v312[2] = v310;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v318 = NewGlobalRef(v513);
                                                            v513 = sub_46EF4360ED20(env, 20962, v318);
                                                        }
                                                        v320 = new Object[2];
                                                        v324 = Integer.valueOf();
                                                        v320[0] = v324;
                                                        v328 = Long.valueOf();
                                                        v320[1] = v328;
                                                        v332 = InternalUtil.invokeSpread();
                                                        if (((int)(NativeSupport.raw(20963, v513))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v334 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v336 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v336[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v336[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v336[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v343 = MethodType.methodType();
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
                                                            v530 = v334.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v348 = new Class[2];
                                                            if (Integer.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Integer.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v348[0] = Integer.TYPE;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v348[1] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v358 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v360 = new Object[3];
                                                            v360[0] = v334;
                                                            v360[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                            v360[2] = v358;
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v364 = NewGlobalRef(v513);
                                                            v513 = sub_46EF4360ED20(env, 20963, v364);
                                                        }
                                                        v366 = new Object[2];
                                                        v370 = Integer.valueOf();
                                                        v366[0] = v370;
                                                        v374 = Long.valueOf();
                                                        v366[1] = v374;
                                                        v378 = InternalUtil.invokeSpread();
                                                        if (((int)(NativeSupport.raw(20965, v513))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v380 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v382 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v382[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v382[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v382[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v389 = MethodType.methodType();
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
                                                            v530 = v380.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v394 = new Class[2];
                                                            if (Integer.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Integer.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v394[0] = Integer.TYPE;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v394[1] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v404 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v406 = new Object[3];
                                                            v406[0] = v380;
                                                            v406[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                            v406[2] = v404;
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v410 = NewGlobalRef(v513);
                                                            v513 = sub_46EF4360ED20(env, 20965, v410);
                                                        }
                                                        v412 = new Object[2];
                                                        v416 = Integer.valueOf();
                                                        v412[0] = v416;
                                                        v420 = Long.valueOf();
                                                        v412[1] = v420;
                                                        v424 = InternalUtil.invokeSpread();
                                                        if (((int)(NativeSupport.raw(20966, v513))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v426 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v428 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v428[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v428[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v428[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v435 = MethodType.methodType();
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
                                                            v426.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v440 = new Class[2];
                                                            if (Integer.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Integer.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v440[0] = Integer.TYPE;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v440[1] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v450 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v452 = new Object[3];
                                                            v452[0] = v426;
                                                            v452[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                            v452[2] = v450;
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v513 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v456 = NewGlobalRef(v513);
                                                            v513 = sub_46EF4360ED20(env, 20966, v456);
                                                        }
                                                        v458 = new Object[2];
                                                        v462 = Integer.valueOf();
                                                        v458[0] = v462;
                                                        v466 = Long.valueOf();
                                                        v458[1] = v466;
                                                        v470 = InternalUtil.invokeSpread();
                                                        rt.s = List.of(v332, v378, v424, v470);
                                                        v479 = new Me();
                                                        if (v479 != 0) {
                                                            if (v479 == 0) {
                                                                // goto LABEL_490;
                                                            }
                                                            super.<init>();
                                                            v483 = new NI();
                                                            if (v483 != 0) {
                                                                if (v483 == 0) {
                                                                    // goto LABEL_490;
                                                                }
                                                                super.<init>();
                                                                v487 = new sW();
                                                                if (v487 != 0) {
                                                                    if (v487 == 0) {
                                                                        // goto LABEL_490;
                                                                    }
                                                                    super.<init>();
                                                                    rt.p = List.of(v479, v483, v487);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                        }
                                    }
                                    v116 = List.of(v479, v483, v487);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v68 == 0) {
                                        // goto LABEL_490;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v118 = v68.charAt(v115);
                                    if (v110 == 255) {
                                    } else {
                                        v124 = v110 + 1;
                                        v122 = v68.charAt(v115);
                                    }
                                }
                                v514 = v124;
                                v129 = v116 + 1;
                                v130 = (int)(((int)((v116 + 1) >>> 32)) >>> 32);
                                v130 = (v122 + v116) + 1;
                                if (v68 == 0) {
                                    // goto LABEL_490;
                                }
                                v90 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_490:
            // goto LABEL_491;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
