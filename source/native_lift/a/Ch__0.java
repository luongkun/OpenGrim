package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ch
public class Ch {

    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public Ch() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37570ea0  ((Ljava/util/List;JLa/DE;)Ljava/util/List;)
    // lift confidence: low
    public List v(List arg0, long arg1, DE arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v33;
            long v37;
            long v39;
            long v42;
            long v47;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            int v77;
            int v86;
            long v93;
            long v94;
            long v95;
            long v97;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            byte v113;
            long v115;
            long v116;
            long v118;
            long v121;
            long v125;
            long v127;
            long v133;
            long v134;
            long v139;
            long v141;
            long v144;
            long v145;
            long v147;
            long v149;
            long v154;
            long v155;
            long v159;
            long v165;
            long v167;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v200;
            long v201;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v236;
            long v238;
            long v244;
            long v247;
            long v253;
            long v254;
            long v255;

        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = Ch.a ^ 0x5DD4A51E6308;
        if (((int)(NativeSupport.raw(86281, v253))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v37 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v39 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v42 = env;
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v39[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v39[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v47 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v54 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "\u00a2";
            v65[2] = v63;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v253 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v253 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v71 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 86281, v71);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v14 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v14[0] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v14[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v24 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v254 = (int)(v24.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v28 = new ArrayList();
        if (v28 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v28 == 0) {
            // goto LABEL_173;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v255 = v254;
        if (v254 == 0) {
            v255 = 0;
            // label LABEL_62:
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.iterator == 0) {
                // goto LABEL_4;
            }
            v254 = arg0.iterator();
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v254 == 0) {
                    // goto LABEL_173;
                }
                v254 = (int)(v254.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v254) == 0) {
                    // goto LABEL_205;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v254 == 0) {
                    // goto LABEL_173;
                }
                v254 = v254.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (oV.class == 0) {
                    // goto LABEL_4;
                }
                if ((v254 instanceof oV) == 0) {
                    // goto LABEL_174;
                }
                if (oV.class == 0) {
                    // goto LABEL_4;
                }
                if (self.S == 0) {
                    // goto LABEL_4;
                }
                if (v254 == 0) {
                    // goto LABEL_173;
                }
                v254 = v254.S();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v254 != 0) {
                    v86 = -(v254 != 0);
                    if (v254 > 0) {
                    }
                    v254 = 1;
                    if (v254 <= 0) {
                        if (0 >= 0xFF) {
                            // goto LABEL_105;
                        }
                        // goto LABEL_103;
                    }
                }
                if ((v254 > arg1) && (v254 = v254, v254 != 0)) {
                    if (0 >= 0xFF) {
                        // label LABEL_105:
                        // goto LABEL_106;
                    }
                } else {
                    if (Ch.class == 0) {
                        // goto LABEL_210;
                    }
                    if (self.x == 0) {
                        // goto LABEL_210;
                    }
                    if (self == 0) {
                        // goto LABEL_208;
                    }
                    v254 = self.x(v254);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_210;
                    }
                    if (v254 != 0) {
                        if (List.class == 0) {
                            // goto LABEL_210;
                        }
                        if (self.add == 0) {
                            // goto LABEL_210;
                        }
                        if (v28 == 0) {
                            // label LABEL_208:
                            v200 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_210:
                                v201 = NativeSupport.exceptionOccurred();
                            } else {
                                v201 = NativeSupport.raw(a1);
                            }
                            v147 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_242;
                            }
                            if ((NativeSupport.raw(a1, v201, Pl.class)) == 0) {
                                // goto LABEL_243;
                            }
                            if (((int)(NativeSupport.raw(86289, v253))) != 0) {
                                // goto LABEL_162;
                            }
                            v204 = Object.lookup();
                            v206 = new Class[3];
                            v206[0] = MethodHandles.Lookup.class;
                            v206[1] = String.class;
                            v206[2] = MethodType.class;
                            v213 = MethodType.methodType();
                            v204.findStatic();
                            v218 = new Class[3];
                            v218[0] = Object.class;
                            v218[1] = Long.TYPE;
                            v218[2] = Long.TYPE;
                            v227 = MethodType.methodType();
                            v229 = new Object[3];
                            v229[0] = v204;
                            v229[1] = "\u00a2";
                            v229[2] = v227;
                            v253 = InternalUtil.invokeMethodHandle();
                            v253 = InternalUtil.spreadOf();
                            v196 = NewGlobalRef(v253);
                            // goto LABEL_204;
                            // goto LABEL_4;
                        }
                        v254 = v201.add(&0x5BAB09B12489209A);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_210;
                        }
                    }
                    v254 = v254;
                    if (v254 == 0) {
                        // label LABEL_205:
                        if (0 == 0) {
                            return null;
                        }
                        v33 = env;
                        // goto LABEL_33;
                    }
                    if (0 >= 0xFF) {
                        // goto LABEL_105;
                    }
                }
                // label LABEL_103:
                ++v77;
                // label LABEL_106:
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            // goto LABEL_4;
            // label LABEL_173:
            // label LABEL_174:
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (List.class == 0) {
            // goto LABEL_111;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_111;
        }
        if (v254 == 0) {
            v93 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // label LABEL_112:
                v97 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                        v113 = v94 instanceof Pl;
                        // label LABEL_159:
                        if (v113 != 0) {
                            // goto LABEL_161;
                        }
                        // label LABEL_243:
                        Throw(v94);
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(86285, v253))) != 0) {
                        // label LABEL_115:
                        v100 = env;
                        v101 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v101[0] = v94;
                        v107 = Long.valueOf();
                        v101[1] = v107;
                        v108 = Long.valueOf();
                        v101[2] = v108;
                        v112 = InternalUtil.invokeSpread();
                        if (v112 != 0) {
                            Throw();
                        } else {
                            v236 = env;
                            if (NullPointerException.class == 0) {
                                v116 = NativeSupport.raw(a1);
                                // goto LABEL_157;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_134;
                        // goto LABEL_156;
                    }
                    // label LABEL_134:
                    v116 = NativeSupport.exceptionOccurred();
                    // label LABEL_157:
                    v147 = env;
                    if (Pl.class == 0) {
                        // label LABEL_242:
                        NativeSupport.raw(a1);
                        // goto LABEL_243;
                    }
                    v113 = NativeSupport.raw(a1, v116, Pl.class);
                    // goto LABEL_159;
                    v100 = env;
                    if (Class.class == 0) {
                        // goto LABEL_156;
                    }
                    v118 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v100 = env;
                    // label LABEL_156:
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_157;
                    NativeSupport.raw(a1, v118, 2, v121);
                    if (methodType == 0) {
                        // goto LABEL_134;
                    }
                    v125 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    // goto LABEL_134;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_134;
                    }
                    v127 = env;
                    if (self.findStatic == 0) {
                        v116 = NativeSupport.raw(a1);
                        // goto LABEL_157;
                    }
                    v247 = NativeSupport.raw(a1, "a");
                    v115.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    v133 = env;
                    v134 = NativeSupport.raw(a1, 3, Class.class, 0, v247, v125, MethodHandles.Lookup.class, v253);
                    v133 = env;
                    NativeSupport.raw(a1, v134, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_155;
                    }
                    v139 = env;
                    if (Long.TYPE == 0) {
                        v145 = NativeSupport.raw(a1);
                        // goto LABEL_260;
                    }
                    v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v134[1] = v141;
                    v134[2] = Long.TYPE;
                    // label LABEL_155:
                    // label LABEL_260:
                    if ((v145 instanceof Pl) == 0) {
                        Throw(v145);
                        // goto LABEL_4;
                    }
                    // label LABEL_161:
                    if (((int)(NativeSupport.raw(86286, v253))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v165 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v167 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v167[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v167[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v167[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v174 = MethodType.methodType();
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
                        v165.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v179 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v179[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v179[1] = Long.TYPE;
                        v179[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v188 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v190 = new Object[3];
                        v190[0] = v165;
                        v190[1] = "\u00a2";
                        v190[2] = v188;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v253 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v253 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v196 = NewGlobalRef(v253);
                        // label LABEL_204:
                        v253 = sub_46EF4360ED20(a1, 86286, v196);
                    }
                    // label LABEL_162:
                    v149 = new Object[3];
                    v149[0] = v145;
                    v154 = Long.valueOf();
                    v149[1] = v154;
                    v155 = Long.valueOf();
                    v149[2] = v155;
                    v159 = InternalUtil.invokeSpread();
                    if (v159 != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_173;
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                    v133 = env;
                    v238 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
                    v238[0] = v115;
                    v238[1] = "\u00a2";
                    v238[2] = v144;
                    v253 = InternalUtil.invokeMethodHandle();
                    v253 = InternalUtil.spreadOf();
                    v244 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(a1, 86285, v244);
                    // goto LABEL_115;
                    // goto LABEL_155;
                    v145 = NativeSupport.raw(a1);
                    // goto LABEL_260;
                    v95 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_243;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            v94 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        v254 = (int)(v159.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (((int)v254) == 0) {
            // goto LABEL_62;
        }
        // label LABEL_31:
        if (0 != 0) {
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v28);
        }
    }

    // native EA: 0x46ef37573cc0  ((La/oV;La/DE;)La/CF0;)
    // lift confidence: low
    public CF0 x(oV arg0, DE arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v30;
            long v32;
            long v35;
            long v40;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v68;
            long v70;
            long v72;
            long v73;
            long v75;
            long v77;
            long v82;
            long v83;
            long v87;
            long v89;
            long v91;
            long v98;
            long v103;
            long v112;
            long v114;
            long v120;
            int v146;
            int v154;
            long v162;
            byte v164;
            long v166;
            long v167;
            long v171;
            long v172;
            long v178;
            long v179;
            long v183;
            long v185;
            long v186;
            long v188;
            long v195;
            long v197;
            long v203;
            long v204;
            long v209;
            long v211;
            long v214;
            long v216;
            long v222;
            long v225;
            long v227;
            long v234;
            long v239;
            long v248;
            long v250;
            long v257;
            long v258;
            long v262;
            long v263;
            long v269;
            long v270;
            long v274;
            byte v275;
            long v277;
            long v278;
            long v280;
            long v287;
            long v289;
            long v295;
            long v296;
            long v301;
            long v303;
            long v306;
            long v308;
            long v314;
            long v317;
            long v322;
            long v323;
            long v327;
            long v329;
            long v331;
            long v338;
            long v343;
            long v352;
            long v354;
            long v360;
            long v362;
            long v365;
            long v367;
            long v369;
            long v371;
            long v374;
            long v379;
            long v380;
            long v381;

        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = Ch.a ^ 0x544390CC920F;
        if (((int)(NativeSupport.raw(86291, v379))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v30 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v32 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v32[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v32[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v40 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v30.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v47 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v56 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "\u00a2";
            v58[2] = v56;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v379 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v379 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v64 = NewGlobalRef(v379);
            v379 = sub_46EF4360ED20(a1, 86291, v64);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v380 = (int)(v23.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        v381 = v380;
        if ((v380 != 0) && (arg1 == 0)) {
            // goto LABEL_22;
        }
        if (DE.class == 0) {
            // goto LABEL_4;
        }
        if (self.R == 0) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            // label LABEL_164:
            // label LABEL_165:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_166;
        }
        v380 = arg1.R();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v381 = v380;
        if ((v380 != 0) && (v380 == 0)) {
            // label LABEL_22:
            if (0 == 0) {
                return null;
            }
            v26 = env;
            // label LABEL_24:
            NativeSupport.raw(a1, 0);
            return null;
        }
        if (List.class == 0) {
            // goto LABEL_67;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_67;
        }
        if (0 == 0) {
            v72 = env;
            if (NullPointerException.class == 0) {
                v73 = NativeSupport.raw(a1);
                // label LABEL_68:
                v75 = env;
                if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
                    // goto LABEL_264;
                }
                // label LABEL_70:
                if (((int)(NativeSupport.raw(86301, v379))) != 0) {
                    // label LABEL_71:
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v77 = new Object[3];
                    v77[0] = v73;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v82 = Long.valueOf();
                    v77[1] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v83 = Long.valueOf();
                    v77[2] = v83;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v87 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v87 != 0) {
                        // goto LABEL_81;
                    }
                    // goto LABEL_164;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v89 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v91 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v91[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v91[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v91[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v98 = MethodType.methodType();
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
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v103 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v103[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v103[1] = Long.TYPE;
                v103[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v112 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v114 = new Object[3];
                v114[0] = v89;
                v114[1] = "\u00a2";
                v114[2] = v112;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v379 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v379 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v120 = NewGlobalRef(v379);
                // label LABEL_110:
                v379 = sub_46EF4360ED20(a1, 86301, v120);
                // goto LABEL_71;
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_67:
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_68;
        }
        v380 = (int)(v87.isEmpty());
        if (NativeSupport.hasException()) {
            v68 = NativeSupport.exceptionOccurred();
            v70 = env;
            if (Pl.class == 0) {
                // goto LABEL_333;
            }
            if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                // goto LABEL_264;
            }
            // goto LABEL_70;
        }
        if (((int)v380) != 0) {
            // goto LABEL_22;
        }
        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.b == 0) {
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
        if (v380 == 0) {
            // goto LABEL_164;
        }
        v380 = v380.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        do {
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v380 == 0) {
                    // goto LABEL_164;
                }
                v380 = (int)(v380.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v380) == 0) {
                    // label LABEL_169:
                    if (0 == 0) {
                        return null;
                    }
                    v26 = env;
                    // goto LABEL_24;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v380 == 0) {
                    // goto LABEL_164;
                }
                v380 = v380.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if ((v380 instanceof CF0) == 0) {
                    // goto LABEL_165;
                }
                v381 = v380;
                if (v380 == 0) {
                    // goto LABEL_169;
                }
                if (v380 != 0) {
                    break;
                }
                if (0 >= 0xFF) {
                    // goto LABEL_143;
                }
                // label LABEL_141:
                v146 = 0 + 1;
                // label LABEL_144:
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            if (CF0.class == 0) {
                v68 = NativeSupport.exceptionOccurred();
                v162 = env;
                if (Pl.class == 0) {
                    // goto LABEL_201;
                }
                if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                    v164 = v68 instanceof Pl;
                    // goto LABEL_232;
                }
                // label LABEL_181:
                if (((int)(NativeSupport.raw(86305, v379))) != 0) {
                    // goto LABEL_182;
                }
                if (Object.class == 0) {
                    // goto LABEL_198;
                }
                if (lookup == 0) {
                    // goto LABEL_198;
                }
                v185 = Object.lookup();
                // goto LABEL_198;
                v171 = env;
                if (Class.class == 0) {
                    // goto LABEL_229;
                }
                v188 = NativeSupport.raw(a1, 3, Class.class, 0);
                v171 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
                v171 = env;
                if (String.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v188, 1, String.class);
                v171 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v188, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_198;
                }
                v195 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                // goto LABEL_198;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_198;
                }
                v197 = env;
                if (self.findStatic == 0) {
                    v186 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v371 = NativeSupport.raw(a1, "a");
                v185.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                if (Pl.class == 0) {
                    // goto LABEL_371;
                }
                v203 = env;
                v204 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v195, MethodHandles.Lookup.class, v379);
                v203 = env;
                NativeSupport.raw(a1, v204, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_228;
                }
                v209 = env;
                if (Long.TYPE == 0) {
                    v222 = NativeSupport.raw(a1);
                    // goto LABEL_369;
                }
                v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v204[1] = v211;
                v204[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_228;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                v203 = env;
                v216 = NativeSupport.raw(a1, 3, Object.class, 0, v204);
                v216[0] = v185;
                v216[1] = "\u00a2";
                v216[2] = v214;
                v379 = InternalUtil.invokeMethodHandle();
                v379 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v379);
                v379 = sub_46EF4360ED20(a1, 86305, v365);
                // label LABEL_182:
                v171 = env;
                v172 = NativeSupport.raw(a1, 3, Object.class, 0);
                v172[0] = v68;
                if (Long.class == 0) {
                    // goto LABEL_198;
                }
                if (Long.class == 0) {
                    // goto LABEL_198;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_198;
                }
                v178 = Long.valueOf();
                v172[1] = v178;
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                v179 = Long.valueOf();
                v172[2] = v179;
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_198;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_198;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_198;
                }
                v183 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                if (v183 != 0) {
                    Throw();
                    // label LABEL_198:
                    v186 = NativeSupport.exceptionOccurred();
                    // goto LABEL_230;
                }
                v362 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_198;
                v186 = NativeSupport.raw(a1);
                // label LABEL_230:
                v75 = env;
                v164 = NativeSupport.raw(a1, v186, Pl.class);
                // label LABEL_232:
                if (v164 == 0) {
                    // goto LABEL_264;
                }
                // goto LABEL_233;
                // label LABEL_263:
                NativeSupport.raw(a1);
                // goto LABEL_264;
                // label LABEL_229:
                v186 = NativeSupport.raw(a1);
                // goto LABEL_230;
                // label LABEL_228:
                v222 = NativeSupport.exceptionOccurred();
                // label LABEL_369:
                if ((v222 instanceof Pl) == 0) {
                    // goto LABEL_383;
                }
                // goto LABEL_234;
                v222 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            if (self.P == 0) {
                // goto LABEL_178;
            }
            if (v222 == 0) {
                v166 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_178:
                    v167 = NativeSupport.exceptionOccurred();
                } else {
                    v167 = NativeSupport.raw(a1);
                }
                v162 = env;
                if (Pl.class == 0) {
                    // goto LABEL_201;
                }
                if ((NativeSupport.raw(a1, v167, Pl.class)) == 0) {
                    if ((v167 instanceof Pl) == 0) {
                        // goto LABEL_264;
                    }
                    // label LABEL_233:
                    // label LABEL_234:
                    if (((int)(NativeSupport.raw(86307, v379))) != 0) {
                        // goto LABEL_71;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v225 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v227 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v227[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v227[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v227[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v234 = MethodType.methodType();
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
                    v225.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v239 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v239[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v239[1] = Long.TYPE;
                    v239[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v248 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v250 = new Object[3];
                    v250[0] = v225;
                    v250[1] = "\u00a2";
                    v250[2] = v248;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v379 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v379 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v120 = NewGlobalRef(v379);
                    // goto LABEL_110;
                }
                // goto LABEL_181;
            }
            v380 = (int)(v167.P());
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (((int)v380) == 0) {
                v380 = v380;
                if (v146 >= 0xFF) {
                    // label LABEL_143:
                    // goto LABEL_144;
                }
                // goto LABEL_141;
            }
            if (CF0.class == 0) {
                // goto LABEL_267;
            }
            if (self.N == 0) {
                // goto LABEL_267;
            }
            if (v380 == 0) {
                v257 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_267:
                    v258 = NativeSupport.exceptionOccurred();
                } else {
                    v258 = NativeSupport.raw(a1);
                }
                v162 = env;
                if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
                    v275 = v258 instanceof Pl;
                    // goto LABEL_319;
                }
                if (((int)(NativeSupport.raw(86308, v379))) != 0) {
                    // goto LABEL_271;
                }
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                if (lookup == 0) {
                    // goto LABEL_289;
                }
                v277 = Object.lookup();
                // goto LABEL_289;
                v262 = env;
                if (Class.class == 0) {
                    // goto LABEL_316;
                }
                v280 = NativeSupport.raw(a1, 3, Class.class, 0);
                v262 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, v280, 0, MethodHandles.Lookup.class);
                v262 = env;
                if (String.class == 0) {
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, v280, 1, String.class);
                v262 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, v280, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_289;
                }
                v287 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                // goto LABEL_289;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_289;
                }
                v289 = env;
                if (self.findStatic == 0) {
                    v278 = NativeSupport.raw(a1);
                    // goto LABEL_317;
                }
                v374 = NativeSupport.raw(a1, "a");
                v277.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                v295 = env;
                if (Class.class == 0) {
                    // goto LABEL_380;
                }
                v296 = NativeSupport.raw(a1, 3, Class.class, 0, v374, v287, MethodHandles.Lookup.class, v379);
                v295 = env;
                if (Object.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v296, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_315;
                }
                v301 = env;
                if (Long.TYPE != 0) {
                    v303 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v296[1] = v303;
                    v296[2] = Long.TYPE;
                    if ((MethodType.class == 0) || (, v306 = MethodType.methodType(), NativeSupport.hasException())) {
                        // label LABEL_315:
                    } else {
                        v295 = env;
                        v308 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
                        v308[0] = v277;
                        v308[1] = "\u00a2";
                        v308[2] = v306;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_315;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_315;
                        }
                        v379 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_315;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_315;
                        }
                        v379 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_315;
                        }
                        v369 = NewGlobalRef(v379);
                        v379 = sub_46EF4360ED20(a1, 86308, v369);
                        // label LABEL_271:
                        v262 = env;
                        v263 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v263[0] = v258;
                        v269 = Long.valueOf();
                        v263[1] = v269;
                        v270 = Long.valueOf();
                        v263[2] = v270;
                        v274 = InternalUtil.invokeSpread();
                        if (v274 != 0) {
                            Throw();
                            // goto LABEL_289;
                        }
                        v367 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_289;
                        v278 = NativeSupport.raw(a1);
                        // label LABEL_317:
                        v70 = env;
                        v275 = NativeSupport.raw(a1, v278, Pl.class);
                        // label LABEL_319:
                        if (v275 != 0) {
                            // goto LABEL_321;
                        }
                        // label LABEL_264:
                        Throw(v278);
                        break;
                        // label LABEL_333:
                        NativeSupport.raw(a1);
                        // goto LABEL_264;
                        // label LABEL_289:
                        v278 = NativeSupport.exceptionOccurred();
                        // goto LABEL_317;
                        // label LABEL_316:
                        v278 = NativeSupport.raw(a1);
                        // goto LABEL_317;
                        // label LABEL_380:
                        v314 = NativeSupport.raw(a1);
                    }
                } else {
                    v314 = NativeSupport.raw(a1);
                }
                if ((v314 instanceof Pl) != 0) {
                    // label LABEL_321:
                    if (((int)(NativeSupport.raw(86309, v379))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v329 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v331 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v331[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v331[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v331[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v338 = MethodType.methodType();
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
                        v329.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v343 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v343[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v343[1] = Long.TYPE;
                        v343[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v352 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v354 = new Object[3];
                        v354[0] = v329;
                        v354[1] = "\u00a2";
                        v354[2] = v352;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v379 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v379 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v360 = NewGlobalRef(v379);
                        v379 = sub_46EF4360ED20(a1, 86309, v360);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v317 = new Object[3];
                    v317[0] = v314;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v322 = Long.valueOf();
                    v317[1] = v322;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v323 = Long.valueOf();
                    v317[2] = v323;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v327 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (v327 != 0) {
                        // label LABEL_81:
                        Throw();
                        break;
                    }
                    // label LABEL_363:
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    // label LABEL_166:
                    break;
                }
                // label LABEL_383:
                Throw(v314);
                break;
                // label LABEL_371:
                v68 = NativeSupport.exceptionOccurred();
                // label LABEL_202:
                // goto LABEL_264;
                // label LABEL_201:
                NativeSupport.raw(a1);
                // goto LABEL_202;
            }
            v380 = v327.N(&0xAAAC0026115BD19D);
            if (NativeSupport.hasException()) {
                // goto LABEL_267;
            }
            if (((int)v380) == 0) {
                // goto LABEL_159;
            }
            if (CF0.class == 0) {
                break;
            }
            if (self.G == 0) {
                break;
            }
            if (v380 == 0) {
                // goto LABEL_363;
            }
            v380 = v380.G();
            if (NativeSupport.hasException()) {
                break;
            }
            if ((0 == 0) || (v381 = Ch.b, , , v380 > Ch.b)) {
            }
            // label LABEL_159:
            v380 = v380;
            v154 = v146 + 1;
            if (v154 >= 0x100) {
        }
        } while (Iterator.class != 0);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37577fb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37577fc0  ((JJ)I)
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
        if (Ch.class == 0) {
            // goto LABEL_138;
        }
        if (Ch.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Ch.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Ch.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Ch.d[0] != 0) {
            // goto LABEL_7;
        }
        if (Ch.class == 0) {
            // goto LABEL_138;
        }
        if (Ch.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Ch.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Ch.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Ch.c[0] != 0) && ((Ch.c[0] instanceof String) != 0)) {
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
                    v62 = ((-33) + ((v5 >> 35) & 0x7F)) + ((((-33) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Ch.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Ch.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Ch.c[0].toCharArray();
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
                        if (Ch.class == 0) {
                            break;
                        }
                        if (Ch.d == 0) {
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
                        if (Ch.d == 0) {
                            // goto LABEL_135;
                        }
                        Ch.d[(int)v6] = v50;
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

    // native EA: 0x46ef37578fe0  (()V)
    // lift confidence: low
    private static void a() {
            long v19;
            long v21;
            long v23;
            long v25;
            long v26;
            long v28;
            long v29;
            long v31;
            long v32;
            long v34;
            long v35;
            long v37;
            long v38;
            long v40;
            long v42;
            long v43;
            long v44;
            long v45;
            long v46;
            long v47;
            long v48;
            Object[] v59 = new Object[4];
            Object[] v61 = new Object[4];
            Object[] v62 = new Object[6];
            Object[] v63 = new Object[13];

        if (((int)(NativeSupport.raw(86311, v48))) != 0) {
            if (Ch.c == 0) {
                // goto LABEL_37;
            }
        } else {
            __rdtsc();
            v19 = NativeSupport.newString(&0x52006F00450047);
            v48 = v19.intern();
            v21 = NewGlobalRef(v48);
            v48 = sub_46EF4360ED20(env, 86311, v21);
            if (Ch.c == 0) {
                // goto LABEL_37;
            }
        }
        Ch.c[0] = v48;
        if (((int)(NativeSupport.raw(86312, v47))) != 0) {
        } else {
            __rdtsc();
            v23 = NativeSupport.newString(&0x43006D00120053);
            v47 = v23.intern();
            v25 = NewGlobalRef(v47);
            v47 = sub_46EF4360ED20(env, 86312, v25);
        }
        Ch.c[1] = v47;
        if (((int)(NativeSupport.raw(86313, v46))) != 0) {
        } else {
            __rdtsc();
            v26 = NativeSupport.newString(&0x44001C0073000E);
            v46 = v26.intern();
            v28 = NewGlobalRef(v46);
            v46 = sub_46EF4360ED20(env, 86313, v28);
        }
        Ch.c[2] = v46;
        Ch.c[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(86314, v45))) != 0) {
            if (Ch.d != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v29 = NativeSupport.newString(stack);
            v45 = v29.intern();
            v31 = NewGlobalRef(v45);
            v45 = sub_46EF4360ED20(env, 86314, v31);
            if (Ch.d != 0) {
                // label LABEL_23:
                Ch.d[3] = v45;
                if (((int)(NativeSupport.raw(86315, v44))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v32 = NativeSupport.newString(stack);
                    v44 = v32.intern();
                    v34 = NewGlobalRef(v44);
                    v44 = sub_46EF4360ED20(env, 86315, v34);
                }
                Ch.c[4] = v44;
                if (((int)(NativeSupport.raw(86316, v43))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(stack);
                    v43 = v35.intern();
                    v37 = NewGlobalRef(v43);
                    v43 = sub_46EF4360ED20(env, 86316, v37);
                }
                Ch.c[5] = v43;
                if (((int)(NativeSupport.raw(86317, v42))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v38 = NativeSupport.newString(stack);
                    v42 = v38.intern();
                    v40 = NewGlobalRef(v42);
                    v42 = sub_46EF4360ED20(env, 86317, v40);
                }
                Ch.c[6] = v42;
                return;
            }
        }
        // label LABEL_37:
    }

    // native EA: 0x46ef37579c00  ((JJ)Ljava/lang/Class;)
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

        v53 = Ch.a(arg0);
        v54 = v53;
        if (Ch.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Ch.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Ch.c[0] == 0) || (v15 = Ch.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Ch.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Ch.class == 0) {
            // goto LABEL_41;
        }
        if (Ch.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Ch.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Ch.class, Ch.d);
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
        if (Ch.class == 0) {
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
        if (Ch.class == 0) {
            // goto LABEL_41;
        }
        if (Ch.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Ch.class, Ch.c);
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

    // native EA: 0x46ef3757a3e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3757a860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        v30 = Ch.a(arg0);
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
                if (Ch.class == 0) {
                    // goto LABEL_4;
                }
                if (Ch.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Ch.b(v30);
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

    // native EA: 0x46ef3757ac40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        v150 = Ch.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ch.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Ch.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Ch.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.c[0] != 0) {
            v16 = Ch.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Ch.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Ch.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Ch.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Ch.d[0] != 0) {
                        v150 = Ch.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Ch.d[0] != 0) {
                            v150 = Ch.d[0].substring(v151);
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
                            if (Ch.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ch.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Ch.b(v150);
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
                            if (Ch.d[0] != 0) {
                                v150 = Ch.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Ch.d[0] != 0) {
                                    v150 = Ch.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Ch.d[0] != 0) {
                                        v150 = Ch.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Ch.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Ch.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Ch.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Ch.c == 0) {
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
                                                if (Ch.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Ch.c[(int)v151] = v124;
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
                                                        if (Ch.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Ch.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Ch.b(v150);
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
                                            if (Ch.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ch.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86320, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 86320, v94);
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
                                                if (((int)(NativeSupport.raw(86321, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 86321, v148);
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
                                            if (Ch.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ch.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Ch.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Ch.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Ch.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Ch.b(&0x132D03EA956B8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Ch.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Ch.class == 0) {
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
        v108 = Ch.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Ch.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Ch.c[0].getKey();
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

    // native EA: 0x46ef3757cc20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3757d3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        v37 = Ch.a(arg0);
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
                if (Ch.class == 0) {
                    // goto LABEL_4;
                }
                if (Ch.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Ch.b(v37);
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

    // native EA: 0x46ef3757d800  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        v315 = Ch.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ch.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Ch.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Ch.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Ch.c[0] == 0) || (v16 = Ch.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Ch.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Ch.c[0] != 0) {
                v315 = Ch.c[0].getKey();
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
        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.b == 0) {
            // goto LABEL_4;
        }
        v315 = Ch.b(v315);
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
                if (Ch.class == 0) {
                    // goto LABEL_4;
                }
                if (Ch.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Ch.b(v315);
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
        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Ch.a == 0) {
                // goto LABEL_4;
            }
            v315 = Ch.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(86322, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 86322, v105);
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
                v315 = Ch.b(&0x132D03EA956B8);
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
                            if (Ch.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ch.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Ch.b(v315);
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
                        if (Ch.c == 0) {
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
                        if (Ch.c == 0) {
                            // goto LABEL_289;
                        }
                        Ch.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(86323, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 86323, v172);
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
                        if (((int)(NativeSupport.raw(86324, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 86324, v197);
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
                        if (Ch.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ch.c[0].getName();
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
                        if (Ch.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ch.c[0].getName();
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
                                if (((int)(NativeSupport.raw(86325, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 86325, v223);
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
                        if (Ch.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Ch.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Ch.b(&0x132D03EA956B8);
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
            if (Ch.class == 0) {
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

    // native EA: 0x46ef37580d20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 219) {
            if ((((int)v138) != 78) && (((int)v138) != 89)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 229) || (((int)v138) == 220)) {
            // label LABEL_11:
            if (Ch.class == 0) {
                // goto LABEL_22;
            }
            if (Ch.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Ch.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Ch.class, Ch.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Ch.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Ch.class, Ch.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Ch.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Ch.class, Ch.a, arg4);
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
                        case 229:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 89:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 78:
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
        if (Ch.class == 0) {
            // goto LABEL_22;
        }
        if (Ch.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Ch.class, Ch.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Ch.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Ch.class, Ch.c);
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
        if (Ch.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Ch.class, Ch.a, arg4);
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
                                if (v138 == 162) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 120) {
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
        if (((int)(NativeSupport.raw(86326, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 86326, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86327, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 86327, v110);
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
        if (((int)(NativeSupport.raw(86328, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 86328, v113);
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

    // native EA: 0x46ef37582b40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Ch.a(arg0);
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

    // native EA: 0x46ef375831c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Ch.class == 0) {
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
        if (Ch.class == 0) {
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
        if (((int)(NativeSupport.raw(86329, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86329, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86330, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86330, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86332, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86332, v79);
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
            super.<init>(v86, Ch.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37584370  (()V)
    // lift confidence: low
    private static void _a10259419a189f4d926884f561aae707() {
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
        if (odd.Be == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ch.class == 0) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        Ch.a = odd.Be(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Ch.c == 0) {
            // goto LABEL_4;
        }
        Ch.c = new Object[(int)7];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Ch.d == 0) {
            // goto LABEL_4;
        }
        Ch.d = new String[(int)7];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        Ch.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ch.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = Ch.a ^ 0x7224F9FD5FEF;
        if (((int)(NativeSupport.raw(86331, v128))) != 0) {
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
            v24 = sub_46EF4360ED20(env, 86331, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(86333, v127))) != 0) {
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
            v29 = sub_46EF4360ED20(env, 86333, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(Ch.a);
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
                    v123 = (int)(SHIBYTE(0x88B62A0C17BCAD4A));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0x88B62A0C17BCAD4A));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0x88B62A0C17BCAD4A));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0x88B62A0C17BCAD4A >>> 32);
                    v72 = SBYTE4(0x88B62A0C17BCAD4A);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0x88B62A0C17BCAD4A >> 24;
                    v75 = SBYTE3(0x88B62A0C17BCAD4A);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0x88B62A0C17BCAD4A >> 16;
                    v78 = SBYTE2(0x88B62A0C17BCAD4A);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0x88B62A0C17BCAD4A >> 8;
                    v81 = SBYTE1(0x88B62A0C17BCAD4A);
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
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0x88B62A0C17BCAD4A);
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
                                                    Ch.b = 0x88B62A0C17BCAD4A;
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
