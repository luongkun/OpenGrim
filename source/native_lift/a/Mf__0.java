package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Mf
public class Mf {

    private Map d; // Ljava/util/Map;
    private List V; // Ljava/util/List;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Mf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bfbdf40  ((La/Dy;)V)
    // lift confidence: low
    public void S(Dy arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v29;
            long v31;
            long v33;
            long v36;
            long v41;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v66;
            long v68;
            long v73;
            long v79;
            long v80;
            long v81;
            long v82;
            long v88;
            long v89;
            int v93;
            long v97;
            long v98;
            long v105;
            long v107;
            long v108;
            long v114;
            long v115;
            long v119;
            long v121;
            long v122;
            long v124;
            long v126;
            long v127;
            long v130;
            long v134;
            long v136;
            long v142;
            long v143;
            long v148;
            long v150;
            long v153;
            long v154;
            long v156;
            long v159;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v174;
            long v176;
            long v183;
            long v185;
            long v191;
            long v192;
            long v197;
            long v199;
            long v202;
            long v203;
            long v206;
            long v211;
            long v212;
            long v216;
            long v217;
            long v220;
            long v222;
            long v229;
            long v234;
            long v243;
            long v245;
            long v251;
            long v254;
            long v259;
            long v260;
            long v262;
            long v265;
            long v266;
            long v269;
            long v270;
            long v274;
            long v280;
            long v284;
            long v290;
            long v293;
            long v295;
            long v300;
            Object[] v301 = new Object[5];
            long v302;

        v10 = Mf.a ^ 0x3C7258227812;
        if (((int)(NativeSupport.raw(74494, v302))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v31.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "\u00e9";
            v59[2] = v57;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 74494, v65);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v300 = (int)(v22.booleanValue());
        if (ee.class == 0) {
            v66 = NativeSupport.exceptionOccurred();
            v68 = env;
            if (Pl.class == 0) {
                // goto LABEL_230;
            }
            if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                // goto LABEL_231;
            }
            // goto LABEL_127;
        }
        if (ee.class == 0) {
            // goto LABEL_21;
        }
        v28 = env;
        v300 = NativeSupport.raw(a1, ee.class, ee.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if (Dy.class == 0) {
            // goto LABEL_21;
        }
        if (self.pv == 0) {
            // goto LABEL_21;
        }
        if (arg0 == 0) {
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if (ie.class == 0) {
            // goto LABEL_21;
        }
        if (self.ordinal == 0) {
            // goto LABEL_21;
        }
        if ((arg0.pv()) == 0) {
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v29 = NativeSupport.exceptionOccurred();
            // label LABEL_125:
            v105 = env;
            if (Pl.class == 0) {
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1, v29, Pl.class)) == 0) {
                // label LABEL_283:
                Throw(v29);
                return;
            }
            // label LABEL_127:
            if (((int)(NativeSupport.raw(74507, v302))) != 0) {
                // label LABEL_128:
                v107 = env;
                if (Object.class == 0) {
                    v124 = NativeSupport.raw(a1);
                    // label LABEL_174:
                    v68 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_230;
                    }
                    if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                        // goto LABEL_231;
                    }
                    // goto LABEL_176;
                }
                v108 = NativeSupport.raw(a1, 3, Object.class, 0);
                v108[0] = v29;
                v114 = Long.valueOf();
                v108[1] = v114;
                v115 = Long.valueOf();
                v108[2] = v115;
                v119 = InternalUtil.invokeSpread();
                if (v119 != 0) {
                    Throw();
                } else {
                    v156 = env;
                    if (NullPointerException.class == 0) {
                        v124 = NativeSupport.raw(a1);
                        // goto LABEL_174;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_173:
                v124 = NativeSupport.exceptionOccurred();
                // goto LABEL_174;
            }
            if (Object.class == 0) {
                // goto LABEL_173;
            }
            v121 = Object.lookup();
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v127 = NativeSupport.raw(a1, 3, Class.class, 0);
            v126 = env;
            // label LABEL_168:
            v122 = NativeSupport.raw(a1);
            // goto LABEL_145;
            NativeSupport.raw(a1, v127, 2, v130);
            v134 = Object.methodType();
            v136 = env;
            v293 = NativeSupport.raw(a1, "a");
            v121.findStatic();
            if (Pl.class == 0) {
                v66 = NativeSupport.exceptionOccurred();
                // label LABEL_292:
                // goto LABEL_283;
            }
            v142 = env;
            v143 = NativeSupport.raw(a1, 3, Class.class, 0, v293, v134);
            v142 = env;
            NativeSupport.raw(a1, v143, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_167;
            }
            v148 = env;
            if (Long.TYPE == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_308;
            }
            v150 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v143[1] = v150;
            v143[2] = Long.TYPE;
            // label LABEL_167:
            // label LABEL_308:
            if ((v154 instanceof Pl) == 0) {
                Throw(v154);
                return;
            }
            // label LABEL_177:
            if (((int)(NativeSupport.raw(74511, v302))) != 0) {
                // goto LABEL_178;
            }
            if (Object.class == 0) {
                // goto LABEL_194;
            }
            if (lookup == 0) {
                // goto LABEL_194;
            }
            v173 = Object.lookup();
            // goto LABEL_194;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v176 = NativeSupport.raw(a1, 3, Class.class, 0);
            v159 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v159 = env;
            if (String.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v176, 1, String.class);
            v159 = env;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v176, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_194;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            // goto LABEL_194;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_194;
            }
            v185 = env;
            if (self.findStatic == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_215;
            }
            v295 = NativeSupport.raw(a1, "a");
            v173.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_231;
            }
            v191 = env;
            v192 = NativeSupport.raw(a1, 3, Class.class, 0, v295, v183);
            v191 = env;
            NativeSupport.raw(a1, v192, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_213;
            }
            v197 = env;
            if (Long.TYPE == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v192[1] = v199;
            v192[2] = Long.TYPE;
            // label LABEL_213:
            // label LABEL_319:
            if ((v203 instanceof Pl) == 0) {
                v217 = env;
                // goto LABEL_232;
            }
            // goto LABEL_218;
            v191 = env;
            v284 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
            v284[0] = v173;
            v284[1] = "\u00e9";
            v284[2] = v202;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 74511, v290);
            // label LABEL_178:
            v159 = env;
            v160 = NativeSupport.raw(a1, 3, Object.class, 0);
            v160[0] = v203;
            if (Long.class == 0) {
                // goto LABEL_194;
            }
            if (Long.class == 0) {
                // goto LABEL_194;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_194;
            }
            v166 = Long.valueOf();
            v160[1] = v166;
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            v167 = Long.valueOf();
            v160[2] = v167;
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_194;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_194;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_194;
            }
            v171 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
            if (v171 != 0) {
                Throw();
                // label LABEL_194:
                v174 = NativeSupport.exceptionOccurred();
                // goto LABEL_215;
            }
            v254 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_194;
            v174 = NativeSupport.raw(a1);
            // label LABEL_215:
            v68 = env;
            if ((NativeSupport.raw(a1, v174, Pl.class)) != 0) {
                // goto LABEL_217;
            }
            // label LABEL_231:
            v217 = env;
            // goto LABEL_232;
            // label LABEL_230:
            NativeSupport.raw(a1);
            // goto LABEL_231;
            // label LABEL_214:
            v174 = NativeSupport.raw(a1);
            // goto LABEL_215;
            // goto LABEL_213;
            v203 = NativeSupport.raw(a1);
            // goto LABEL_319;
            v142 = env;
            v274 = NativeSupport.raw(a1, 3, Object.class, 0, v143);
            v274[0] = v121;
            v274[1] = "\u00e9";
            v274[2] = v153;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 74507, v280);
            // goto LABEL_128;
            // goto LABEL_167;
            v154 = NativeSupport.raw(a1);
            // goto LABEL_308;
            // goto LABEL_144;
            v122 = NativeSupport.raw(a1);
            // label LABEL_145:
            v105 = env;
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                // goto LABEL_283;
            }
            // goto LABEL_176;
            // label LABEL_282:
            NativeSupport.raw(a1);
            // goto LABEL_283;
            // label LABEL_144:
            v122 = NativeSupport.exceptionOccurred();
            // goto LABEL_145;
        }
        if (v171 != 0) {
            if ((((int)0x67B23E58B5C9412B) < v171.length) && (((int)0x67B23E58B5C9412B) >= 0)) {
                v73 = GetPrimitiveArrayCritical(v171, 0);
                v300 = *(v73 + (4 * ((int)0x67B23E58B5C9412B)));
                ReleasePrimitiveArrayCritical(v171, v73, 2);
                switch ((int)v300) {
                    case 1:
                        if (Dy.class == 0) {
                            // goto LABEL_286;
                        }
                        if (self.gB == 0) {
                            // goto LABEL_286;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_286;
                        }
                        // goto LABEL_286;
                        if (Long.class == 0) {
                            // goto LABEL_286;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_286;
                        }
                        v79 = env;
                        if (Long.valueOf == 0) {
                            v270 = NativeSupport.raw(a1);
                            // goto LABEL_287;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        v80 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] Mf.a ^ 0x4BC2E7699473[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_286;
                        }
                        v81 = arg0.gB();
                        v82 = arg0.gB();
                        if ((arg0.gB()) != 0) {
                            v82[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_286;
                            }
                            if (Mf.class == 0) {
                                // goto LABEL_286;
                            }
                            if (self.Q == 0) {
                                // goto LABEL_286;
                            }
                            self.Q(arg0.gB());
                            if (v300 == 0) {
                                return;
                            }
                            // label LABEL_84:
                            if (Dy.class == 0) {
                                // goto LABEL_271;
                            }
                            if (self.gB == 0) {
                                // goto LABEL_271;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_271;
                            }
                            if (List.class == 0) {
                                // goto LABEL_271;
                            }
                            if (self.getFirst == 0) {
                                // goto LABEL_271;
                            }
                            if ((arg0.gB()) != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_271;
                                }
                                if (u.class == 0) {
                                    // goto LABEL_271;
                                }
                                if ((arg0.gB().getFirst() instanceof u) == 0) {
                                    // goto LABEL_269;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_271;
                                }
                                // goto LABEL_271;
                                v88 = arg0.gB().getFirst();
                                v89 = arg0.gB().getFirst();
                                if ((arg0.gB().getFirst()) != 0) {
                                    v89[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_271;
                                    }
                                    if (Mf.class == 0) {
                                        // goto LABEL_271;
                                    }
                                    if (self.P == 0) {
                                        // goto LABEL_271;
                                    }
                                    self.P(arg0.gB().getFirst());
                                    if (v300 == 0) {
                                        return;
                                    }
                                    // goto LABEL_103;
                                    // goto LABEL_271;
                                }
                            }
                            // label LABEL_269:
                            v259 = env;
                            if (NullPointerException.class == 0) {
                                v260 = NativeSupport.raw(a1);
                                // label LABEL_272:
                                v262 = env;
                                if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                                    if ((v260 instanceof Pl) == 0) {
                                        // goto LABEL_283;
                                    }
                                    // label LABEL_217:
                                    // label LABEL_218:
                                    if (((int)(NativeSupport.raw(74515, v302))) == 0) {
                                        v220 = Object.lookup();
                                        return;
                                        v222 = new Class[3];
                                        v222[0] = MethodHandles.Lookup.class;
                                        v222[1] = String.class;
                                        v222[2] = MethodType.class;
                                        v229 = MethodType.methodType();
                                        return;
                                        v220.findStatic();
                                        return;
                                        v234 = new Class[3];
                                        v234[0] = Object.class;
                                        v234[1] = Long.TYPE;
                                        v234[2] = Long.TYPE;
                                        v243 = MethodType.methodType();
                                        v245 = new Object[3];
                                        v245[0] = v220;
                                        v245[1] = "\u00e9";
                                        v245[2] = v243;
                                        v302 = InternalUtil.invokeMethodHandle();
                                        v302 = InternalUtil.spreadOf();
                                        v251 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(a1, 74515, v251);
                                    }
                                    v206 = new Object[3];
                                    v206[0] = v260;
                                    v211 = Long.valueOf();
                                    v206[1] = v211;
                                    v212 = Long.valueOf();
                                    v206[2] = v212;
                                    v216 = InternalUtil.invokeSpread();
                                    if (v216 == 0) {
                                        return;
                                    }
                                    v217 = env;
                                    // label LABEL_232:
                                    NativeSupport.raw(a1);
                                    return;
                                }
                                // goto LABEL_176;
                                // goto LABEL_291;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_271:
                            v260 = NativeSupport.exceptionOccurred();
                            // goto LABEL_272;
                            // goto LABEL_286;
                        }
                        v269 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_286:
                        v270 = NativeSupport.exceptionOccurred();
                        // goto LABEL_287;
                        v270 = NativeSupport.raw(a1);
                        // label LABEL_287:
                        v262 = env;
                        if (Pl.class == 0) {
                            // label LABEL_291:
                            NativeSupport.raw(a1);
                            // goto LABEL_292;
                        }
                        if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
                            if ((v270 instanceof Pl) == 0) {
                                // goto LABEL_283;
                            }
                            // label LABEL_176:
                            // goto LABEL_177;
                        }
                        // goto LABEL_127;
                    case 2:
                        // goto LABEL_84;
                    case 3:
                        // label LABEL_103:
                        if (Dy.class == 0) {
                            // goto LABEL_278;
                        }
                        if (self.p9 == 0) {
                            // goto LABEL_278;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_278;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_278;
                        }
                        // goto LABEL_278;
                        v93 = arg0.p9();
                        if ((*((v93) + 1)) != 0) {
                            *((v93) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_278;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_278;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_278;
                            }
                            v97 = env;
                            if (Long.valueOf == 0) {
                                v266 = NativeSupport.raw(a1);
                                // goto LABEL_279;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_278;
                            }
                            v98 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                            arg0.p9()[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_278;
                            }
                            if (Mf.class == 0) {
                                // goto LABEL_278;
                            }
                            if (self.q == 0) {
                                // goto LABEL_278;
                            }
                            self.q(arg0.p9());
                            return;
                            // goto LABEL_278;
                        }
                        v265 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_278:
                        v266 = NativeSupport.exceptionOccurred();
                        // goto LABEL_279;
                        v266 = NativeSupport.raw(a1);
                        // label LABEL_279:
                        v105 = env;
                        if ((NativeSupport.raw(a1, v266, Pl.class)) == 0) {
                            // goto LABEL_283;
                        }
                        // goto LABEL_217;
                        // goto LABEL_282;
                    default:
                        return;
                }
            }
        } else {
            // label LABEL_121:
        }
        v28 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_21;
        v29 = NativeSupport.raw(a1);
        // goto LABEL_125;
    }

    // native EA: 0x46ef3bfc17d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Q(Object[] arg0) {
            byte v11;
            long v18;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            byte v38;
            int v41;
            int v44;
            long v54;
            long v68;
            long v70;
            long v76;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v104;
            long v107;
            long v109;
            long v114;
            long v115;
            long v119;
            long v121;
            long v123;
            long v130;
            long v135;
            long v144;
            long v146;
            long v152;
            long v165;
            long v166;
            long v168;
            long v172;

        if (arg0 == 0) {
            // goto LABEL_172;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_173;
        }
        if (Long.class == 0) {
            // goto LABEL_175;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_175;
        }
        if (self.longValue == 0) {
            // goto LABEL_175;
        }
        if (arg0[1] == 0) {
            // goto LABEL_172;
        }
        v166 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        if (Mf.class == 0) {
            // goto LABEL_175;
        }
        if (Mf.a == 0) {
            // goto LABEL_175;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        v18 = Mf.a ^ v166;
        if (LinkedHashMap.class == 0) {
            // goto LABEL_175;
        }
        v21 = new LinkedHashMap();
        if (v21 == 0) {
            // goto LABEL_175;
        }
        if (self. >= init>) {
            // goto LABEL_175;
        }
        if (v21 == 0) {
            // goto LABEL_172;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        if (((int)(NativeSupport.raw(74522, v168))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            if (lookup == 0) {
                // goto LABEL_175;
            }
            v68 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            // goto LABEL_175;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v70 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            v70[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_175;
            }
            v70[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            v70[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_175;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            // goto LABEL_175;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            if (self.findStatic == 0) {
                // goto LABEL_175;
            }
            v68.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (Boolean.class == 0) {
                // goto LABEL_175;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_175;
            }
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v84 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_175;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_175;
            }
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_175;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            v95 = new Object[3];
            v95[0] = v68;
            v95[1] = "\u00e9";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_175;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_175;
            }
            v168 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_175;
            }
            v168 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            v101 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 74522, v101);
        }
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_175;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_175;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_175;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_175;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        if (Boolean.class == 0) {
            // goto LABEL_175;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_175;
        }
        v165 = (int)(v34.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (List.class == 0) {
            // goto LABEL_175;
        }
        v38 = arg0[0] instanceof List;
        if (v38 == 0) {
            // label LABEL_80:
            // label LABEL_81:
            // goto LABEL_173;
        }
        if (List.class == 0) {
            // goto LABEL_175;
        }
        if (self.iterator == 0) {
            // goto LABEL_175;
        }
        if (arg0[0] == 0) {
            // goto LABEL_172;
        }
        v166 = arg0[0].iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        v172 = v165;
        if (Iterator.class == 0) {
            // goto LABEL_175;
        }
        if (v18 <= 0) {
            v41 = -(v18 != 0);
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_175;
            }
            if (v166 == 0) {
                // goto LABEL_172;
            }
            v165 = (int)(v166.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (((int)v165) == 0) {
                // goto LABEL_159;
            }
            if (self.next == 0) {
                // goto LABEL_175;
            }
            if (v166 == 0) {
                // goto LABEL_172;
            }
            v165 = v166.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (u.class == 0) {
                // goto LABEL_175;
            }
            if ((v165 instanceof u) == 0) {
                // goto LABEL_81;
            }
            v165 = v172;
            v166 = __PAIR64__((int)(v18 >>> 32), v41);
            if (v18 <= 0) {
                break;
            }
            if (u.class == 0) {
                // goto LABEL_112;
            }
            if (self.K == 0) {
                // goto LABEL_112;
            }
            if (v165 == 0) {
                // goto LABEL_110;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Pb.class == 0) {
                // goto LABEL_112;
            }
            if (Pb.class == 0) {
                // goto LABEL_112;
            }
            v54 = env;
            if (Pb.V == 0) {
                v104 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Map.class == 0) {
                // goto LABEL_112;
            }
            if (self.put == 0) {
                // goto LABEL_112;
            }
            if (v21 == 0) {
                // label LABEL_110:
                v103 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_112:
                    v104 = NativeSupport.exceptionOccurred();
                } else {
                    v104 = NativeSupport.raw(a1);
                }
                // label LABEL_113:
                v107 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v104, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(74525, v168))) != 0) {
                            // goto LABEL_116;
                        }
                        v121 = Object.lookup();
                        v123 = new Class[3];
                        v123[0] = MethodHandles.Lookup.class;
                        v123[1] = String.class;
                        v123[2] = MethodType.class;
                        v130 = MethodType.methodType();
                        v121.findStatic();
                        v135 = new Class[3];
                        v135[0] = Object.class;
                        v135[1] = Long.TYPE;
                        v135[2] = Long.TYPE;
                        v144 = MethodType.methodType();
                        v146 = new Object[3];
                        v146[0] = v121;
                        v146[1] = "\u00e9";
                        v146[2] = v144;
                        v168 = InternalUtil.invokeMethodHandle();
                        v168 = InternalUtil.spreadOf();
                        v152 = NewGlobalRef(v168);
                        v168 = sub_46EF4360ED20(a1, 74525, v152);
                        // label LABEL_116:
                        v109 = new Object[3];
                        v109[0] = v104;
                        v114 = Long.valueOf();
                        v109[1] = v114;
                        v115 = Long.valueOf();
                        v109[2] = v115;
                        v119 = InternalUtil.invokeSpread();
                        if (v119 == 0) {
                            // goto LABEL_172;
                        }
                        Throw();
                        // goto LABEL_175;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v104);
                // goto LABEL_175;
            }
            v166 = 0x94723DA44E5DB2EB.put(v18, v165);
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (((int)v119) == 0) {
                // goto LABEL_175;
            }
            v165 = v172;
            if (((int)v172) == 0) {
                // goto LABEL_159;
            }
            // label LABEL_68:
            // label LABEL_69:
            if (0 >= 0xFF) {
            } else {
                ++v44;
            }
            if (Iterator.class == 0) {
                // goto LABEL_175;
            }
        }
        if (((int)v172) != 0) {
            // goto LABEL_68;
        }
        while (1) {
            v165 = __PAIR64__((int)(v18 >>> 32), v41);
            if (v18 >= 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v44 = 0 + 1;
            }
            v165 = 0;
            v166 = __PAIR64__((int)(v18 >>> 32), v41);
            if (((int)v172) != 0) {
                // goto LABEL_69;
            }
        }
        // label LABEL_159:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_175;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
        }
        if (Mf.class == 0) {
            // goto LABEL_175;
        }
        if (self.d == 0) {
            // goto LABEL_175;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        if (Map.class == 0) {
            // goto LABEL_175;
        }
        if (self.clear == 0) {
            // goto LABEL_175;
        }
        if (self.d == 0) {
            // label LABEL_172:
            // label LABEL_173:
            // goto LABEL_175;
        }
        self.d.clear();
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_175;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
        }
        if (self.d != 0) {
            self.d.putAll(v21);
            // goto LABEL_175;
        }
        // goto LABEL_172;
        // label LABEL_175:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3bfc3760  (([I)La/u;)
    // lift confidence: low
    public u i(int[] arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v28;
            long v29;
            long v31;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v48;
            long v51;
            long v59;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            byte v85;
            long v87;
            long v88;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v126;
            long v128;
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
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v192;
            byte v195;
            long v198;
            long v199;
            long v201;
            long v204;
            long v208;
            long v210;
            long v215;
            long v216;
            long v221;
            long v223;
            long v227;
            long v228;
            long v231;
            long v233;
            long v240;
            long v245;
            long v254;
            long v256;
            long v263;
            long v265;
            long v267;
            long v273;
            long v277;
            long v283;
            long v285;
            long v288;
            long v293;
            long v295;
            long v296;

        v9 = Mf.a ^ 0x5FB17F0F2A2E;
        if (((int)(NativeSupport.raw(74516, v293))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v48.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v48;
            v78[1] = "\u00e9";
            v78[2] = v76;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 74516, v84);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v295 = (int)(v21.booleanValue());
        v296 = v295;
        if (v295 == 0) {
            // goto LABEL_84;
        }
        if (Pb.class == 0) {
            // goto LABEL_22;
        }
        if (Pb.class == 0) {
            // goto LABEL_22;
        }
        v27 = env;
        if (Pb.S == 0) {
            v28 = NativeSupport.raw(a1);
            // label LABEL_23:
            v31 = env;
            if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
                v85 = v28 instanceof Pl;
                // goto LABEL_136;
            }
            if (((int)(NativeSupport.raw(74517, v293))) != 0) {
                // label LABEL_26:
                v34 = env;
                v35 = NativeSupport.raw(a1, 3, Object.class, 0);
                v35[0] = v28;
                if (Long.class == 0) {
                    // goto LABEL_70;
                }
                if (Long.class == 0) {
                    // goto LABEL_70;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_70;
                }
                v41 = Long.valueOf();
                v35[1] = v41;
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                v42 = Long.valueOf();
                v35[2] = v42;
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_70;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_70;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_70;
                }
                v46 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (v46 != 0) {
                    Throw();
                    // label LABEL_70:
                    v88 = NativeSupport.exceptionOccurred();
                    // goto LABEL_134;
                }
                v263 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_70;
                v88 = NativeSupport.raw(a1);
                // label LABEL_134:
                v147 = env;
                v85 = NativeSupport.raw(a1, v88, Pl.class);
                // label LABEL_136:
                if (v85 != 0) {
                    // label LABEL_138:
                    if (((int)(NativeSupport.raw(74518, v293))) != 0) {
                        // goto LABEL_139;
                    }
                    v161 = Object.lookup();
                    return null;
                    v163 = new Class[3];
                    v163[0] = MethodHandles.Lookup.class;
                    v163[1] = String.class;
                    v163[2] = MethodType.class;
                    v170 = MethodType.methodType();
                    return null;
                    v161.findStatic();
                    return null;
                    v175 = new Class[3];
                    v175[0] = Object.class;
                    v175[1] = Long.TYPE;
                    v175[2] = Long.TYPE;
                    v184 = MethodType.methodType();
                    v186 = new Object[3];
                    v186[0] = v161;
                    v186[1] = "\u00e9";
                    v186[2] = v184;
                    v293 = InternalUtil.invokeMethodHandle();
                    v293 = InternalUtil.spreadOf();
                    v192 = NewGlobalRef(v293);
                    // goto LABEL_178;
                }
                // label LABEL_241:
                Throw(v88);
                return null;
                // label LABEL_240:
                NativeSupport.raw(a1);
                // goto LABEL_241;
                // label LABEL_133:
                v88 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            if (Object.class == 0) {
                // goto LABEL_70;
            }
            if (lookup == 0) {
                // goto LABEL_70;
            }
            v87 = Object.lookup();
            // goto LABEL_70;
            v34 = env;
            if (Class.class == 0) {
                // goto LABEL_133;
            }
            v119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v34 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
            v34 = env;
            if (String.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v119, 1, String.class);
            v34 = env;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, v119, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_70;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            // goto LABEL_70;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_70;
            }
            v128 = env;
            if (self.findStatic == 0) {
                v88 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            v285 = NativeSupport.raw(a1, "a");
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v133 = env;
            v134 = NativeSupport.raw(a1, 3, Class.class, 0, v285, v126);
            v133 = env;
            NativeSupport.raw(a1, v134, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_132:
                v145 = NativeSupport.exceptionOccurred();
                // goto LABEL_260;
            }
            v139 = env;
            if (Long.TYPE == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v134[1] = v141;
            v134[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_132;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            v133 = env;
            v267 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
            v267[0] = v87;
            v267[1] = "\u00e9";
            v267[2] = v144;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 74517, v273);
            // goto LABEL_26;
            // goto LABEL_132;
            v145 = NativeSupport.raw(a1);
            // label LABEL_260:
            if ((v145 instanceof Pl) != 0) {
                // goto LABEL_138;
            }
            // label LABEL_274:
            Throw(v145);
            return null;
            // goto LABEL_246;
            // label LABEL_112:
            NativeSupport.raw(a1);
            // label LABEL_113:
            // goto LABEL_241;
        }
        v295 = NativeSupport.raw(a1, Pb.class, Pb.S, v145);
        if (NativeSupport.hasException()) {
            // label LABEL_22:
            v28 = NativeSupport.exceptionOccurred();
            // goto LABEL_23;
        }
        if (((int)v295) == 0) {
            v296 = Pb.V(arg0);
            if (self.d == 0) {
                // label LABEL_242:
                // label LABEL_94:
                return null;
            }
            v295 = self.d.get(v296);
            // label LABEL_84:
            if ((v295 instanceof h) == 0) {
                // label LABEL_93:
                // goto LABEL_94;
            }
            v296 = v295;
            if (v295 == 0) {
                // label LABEL_91:
                if ((u.class == 0) || ((v295 instanceof u) != 0)) {
                    return null;
                }
                // goto LABEL_93;
            }
            if ((v295 == 0) || ((v295 instanceof u) == 0)) {
                return null;
            }
            // goto LABEL_91;
            v29 = NativeSupport.exceptionOccurred();
            v31 = env;
            if (Pl.class == 0) {
                // goto LABEL_112;
            }
            if ((NativeSupport.raw(a1, v29, Pl.class)) == 0) {
                v195 = v29 instanceof Pl;
                // label LABEL_209:
                if (v195 == 0) {
                    // goto LABEL_241;
                }
                // goto LABEL_211;
            }
            if (((int)(NativeSupport.raw(74519, v293))) != 0) {
                // label LABEL_99:
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                v106[0] = v29;
                v112 = Long.valueOf();
                v106[1] = v112;
                v113 = Long.valueOf();
                v106[2] = v113;
                v117 = InternalUtil.invokeSpread();
                if (v117 != 0) {
                    Throw();
                } else {
                    v265 = env;
                    if (NullPointerException.class == 0) {
                        v199 = NativeSupport.raw(a1);
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_186;
                // goto LABEL_206;
            }
            // label LABEL_186:
            v199 = NativeSupport.exceptionOccurred();
            // label LABEL_207:
            v147 = env;
            if (Pl.class == 0) {
                // goto LABEL_240;
            }
            v195 = NativeSupport.raw(a1, v199, Pl.class);
            // goto LABEL_209;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v201 = NativeSupport.raw(a1, 3, Class.class, 0);
            v105 = env;
            // label LABEL_206:
            v199 = NativeSupport.raw(a1);
            // goto LABEL_207;
            NativeSupport.raw(a1, v201, 2, v204);
            if (methodType == 0) {
                // goto LABEL_186;
            }
            v208 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            // goto LABEL_186;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_186;
            }
            v210 = env;
            if (self.findStatic == 0) {
                v199 = NativeSupport.raw(a1);
                // goto LABEL_207;
            }
            v288 = NativeSupport.raw(a1, "a");
            v198.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            if (Pl.class == 0) {
                // label LABEL_246:
                v29 = NativeSupport.exceptionOccurred();
                // goto LABEL_113;
            }
            v215 = env;
            v216 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v208);
            v215 = env;
            NativeSupport.raw(a1, v216, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_205;
            }
            v221 = env;
            if (Long.TYPE == 0) {
                v228 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[1] = v223;
            v216[2] = Long.TYPE;
            // label LABEL_205:
            // label LABEL_272:
            if ((v228 instanceof Pl) == 0) {
                // goto LABEL_274;
            }
            // label LABEL_211:
            if (((int)(NativeSupport.raw(74520, v293))) != 0) {
                // label LABEL_139:
                v149 = new Object[3];
                v149[0] = v228;
                v154 = Long.valueOf();
                v149[1] = v154;
                v155 = Long.valueOf();
                v149[2] = v155;
                v159 = InternalUtil.invokeSpread();
                if (v159 != 0) {
                    Throw();
                    return null;
                }
                // goto LABEL_242;
            }
            v231 = Object.lookup();
            return null;
            v233 = new Class[3];
            v233[0] = MethodHandles.Lookup.class;
            v233[1] = String.class;
            v233[2] = MethodType.class;
            v240 = MethodType.methodType();
            return null;
            v231.findStatic();
            return null;
            v245 = new Class[3];
            v245[0] = Object.class;
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v254 = MethodType.methodType();
            v256 = new Object[3];
            v256[0] = v231;
            v256[1] = "\u00e9";
            v256[2] = v254;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v293);
            // label LABEL_178:
            v293 = sub_46EF4360ED20(a1, 74520, v192);
            // goto LABEL_139;
            v215 = env;
            v277 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
            v277[0] = v198;
            v277[1] = "\u00e9";
            v277[2] = v227;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 74519, v283);
            // goto LABEL_99;
            // goto LABEL_205;
            v228 = NativeSupport.raw(a1);
            // goto LABEL_272;
        }
    }

    // native EA: 0x46ef3bfc6990  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void P(Object[] arg0) {
            long v20;
            long v21;
            long v22;

        v22 = 0;
        if (arg0 == 0) {
            // goto LABEL_23;
        }
        if (arg0.length <= 0) {
            // goto LABEL_23;
        }
        if ((arg0[0] instanceof u) == 0) {
            // label LABEL_23:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_28:
            return;
        }
        v21 = arg0[0].K();
        v21 = Pb.V(v21);
        if (self.d != 0) {
            v20 = self.d.put(v21);
            return;
        }
        // goto LABEL_28;
    }

    // native EA: 0x46ef3bfc6d80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v35;
            long v37;
            long v38;
            long v41;
            long v44;
            long v45;
            long v51;
            long v52;
            long v56;
            long v64;
            long v66;
            long v69;
            long v74;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            byte v99;
            long v101;
            long v102;
            long v109;
            long v116;
            long v118;
            long v123;
            long v124;
            long v129;
            long v131;
            long v134;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v150;
            long v154;
            long v156;
            long v163;
            long v168;
            long v177;
            long v179;
            long v185;
            long v187;
            long v190;
            long v196;
            long v199;
            long v204;
            long v205;
            long v206;
            long v207;

        v206 = 0;
        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_54:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_143;
        }
        v205 = arg0[0].longValue();
        v206 = 1;
        if (arg0 == 0) {
            // goto LABEL_143;
        }
        if ((((int)v206) >= arg0.length) || (((int)v206) < 0)) {
            // goto LABEL_144;
        }
        v205 = arg0[v206];
        if ((v205 instanceof int[]) == 0) {
            // goto LABEL_144;
        }
        v19 = Mf.a ^ v205;
        if (((int)(NativeSupport.raw(74521, v207))) == 0) {
            v64 = Object.lookup();
            return;
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v64.findStatic();
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v64;
            v92[1] = "\u00e9";
            v92[2] = v90;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 74521, v98);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v204 = (int)(v31.booleanValue());
        v205 = v204;
        if (v204 != 0) {
            return;
        }
        // label LABEL_34:
        v38 = NativeSupport.exceptionOccurred();
        // goto LABEL_35;
        v37 = env;
        v204 = NativeSupport.raw(a1, v35, Boolean.S, v205);
        if (((int)v204) != 0) {
            return;
        }
        if (self == 0) {
            v187 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
        }
        if (Mf.class == 0) {
            // goto LABEL_91;
        }
        if (self.d == 0) {
            // goto LABEL_91;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Pb.class == 0) {
            // goto LABEL_91;
        }
        if (Pb.class == 0) {
            // goto LABEL_91;
        }
        v44 = env;
        v205 = NativeSupport.raw(a1, Pb.class, Pb.V, v205);
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Map.class == 0) {
            // goto LABEL_91;
        }
        if (self.remove == 0) {
            // goto LABEL_91;
        }
        if (self.d != 0) {
            v204 = self.d.remove(v205);
            return;
            // goto LABEL_91;
        }
        // goto LABEL_181;
        // goto LABEL_126;
        // goto LABEL_34;
        v38 = NativeSupport.raw(a1);
        // label LABEL_35:
        v41 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
            v99 = v38 instanceof Pl;
            // goto LABEL_129;
        }
        if (((int)(NativeSupport.raw(74523, v207))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_91;
            }
            if (lookup == 0) {
                // goto LABEL_91;
            }
            v101 = Object.lookup();
            // goto LABEL_91;
            v44 = env;
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v44 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v44 = env;
            NativeSupport.raw(a1, v109, 1, String.class);
            v44 = env;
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
                v102 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            v199 = NativeSupport.raw(a1, "a");
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v123 = env;
            v124 = NativeSupport.raw(a1, 3, Class.class, 0, v199, v116);
            v123 = env;
            NativeSupport.raw(a1, v124, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            v129 = env;
            if (Long.TYPE == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_195;
            }
            v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v124[1] = v131;
            v124[2] = Long.TYPE;
            // label LABEL_125:
            // label LABEL_195:
            if ((v135 instanceof Pl) == 0) {
                v150 = env;
                // goto LABEL_149;
            }
            // goto LABEL_131;
            v123 = env;
            v190 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
            v190[0] = v101;
            v190[1] = "\u00e9";
            v190[2] = v134;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 74523, v196);
            // goto LABEL_38;
            // goto LABEL_125;
            v135 = NativeSupport.raw(a1);
            // goto LABEL_195;
            NativeSupport.exceptionOccurred();
            // label LABEL_86:
            // label LABEL_148:
            v150 = env;
            // goto LABEL_149;
            // label LABEL_126:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        // label LABEL_38:
        v44 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v45 = NativeSupport.raw(a1, 3, Object.class, 0);
        v45[0] = v135;
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_91;
        }
        v51 = Long.valueOf();
        v45[1] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        v52 = Long.valueOf();
        v45[2] = v52;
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
        v56 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (v56 == 0) {
            // label LABEL_181:
            v187 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_91;
            // label LABEL_183:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        Throw();
        // label LABEL_91:
        v102 = NativeSupport.exceptionOccurred();
        // label LABEL_127:
        v137 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_148;
        }
        v99 = NativeSupport.raw(a1, v102, Pl.class);
        // label LABEL_129:
        if (v99 == 0) {
            // goto LABEL_148;
        }
        // label LABEL_131:
        if (((int)(NativeSupport.raw(74524, v207))) == 0) {
            v154 = Object.lookup();
            return;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v163 = MethodType.methodType();
            return;
            v154.findStatic();
            return;
            v168 = new Class[3];
            v168[0] = Object.class;
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v177 = MethodType.methodType();
            v179 = new Object[3];
            v179[0] = v154;
            v179[1] = "\u00e9";
            v179[2] = v177;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 74524, v185);
        }
        v139 = new Object[3];
        v139[0] = v102;
        v144 = Long.valueOf();
        v139[1] = v144;
        v145 = Long.valueOf();
        v139[2] = v145;
        v149 = InternalUtil.invokeSpread();
        if (v149 != 0) {
            v150 = env;
            // label LABEL_149:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_143:
        // label LABEL_144:
    }

    // native EA: 0x46ef3bfc9020  (()Ljava/util/Map;)
    // lift confidence: high
    public Map L() {
            return self.d;
    }

    // native EA: 0x46ef3bfc9120  (()Ljava/util/List;)
    // lift confidence: high
    public List F() {
            return self.V;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bfc9220  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bfc9230  ((JJ)I)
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
        if (Mf.class == 0) {
            // goto LABEL_138;
        }
        if (Mf.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mf.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Mf.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Mf.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Mf.class == 0) {
            // goto LABEL_138;
        }
        if (Mf.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mf.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Mf.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Mf.b[0] != 0) && ((Mf.b[0] instanceof String) != 0)) {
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
                    v62 = ((-59) + ((v5 >> 35) & 0x7F)) + ((((-59) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Mf.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Mf.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Mf.b[0].toCharArray();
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
                        if (Mf.class == 0) {
                            break;
                        }
                        if (Mf.c == 0) {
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
                        if (Mf.c == 0) {
                            // goto LABEL_135;
                        }
                        Mf.c[(int)v6] = v50;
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

    // native EA: 0x46ef3bfca0f0  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v65 = new Object[4];
            Object[] v67 = new Object[4];
            Object[] v68 = new Object[8];
            Object[] v70 = new Object[6];
            Object[] v71 = new Object[11];

        if (((int)(NativeSupport.raw(74526, v53))) != 0) {
            if (Mf.b == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x16000D0053004D);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 74526, v22);
            if (Mf.b == 0) {
                // goto LABEL_40;
            }
        }
        Mf.b[0] = v53;
        if (((int)(NativeSupport.raw(74527, v52))) != 0) {
        } else {
            __rdtsc();
            v24 = NativeSupport.newString(&0x5F003C00010026);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 74527, v26);
        }
        Mf.b[1] = v52;
        if (((int)(NativeSupport.raw(74528, v51))) != 0) {
        } else {
            __rdtsc();
            v27 = NativeSupport.newString(&0x65002900470054);
            v51 = v27.intern();
            v29 = NewGlobalRef(v51);
            v51 = sub_46EF4360ED20(env, 74528, v29);
        }
        Mf.b[2] = v51;
        Mf.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(74529, v50))) != 0) {
            if (Mf.c != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(stack);
            v50 = v30.intern();
            v32 = NewGlobalRef(v50);
            v50 = sub_46EF4360ED20(env, 74529, v32);
            if (Mf.c != 0) {
                // label LABEL_23:
                Mf.c[3] = v50;
                if (((int)(NativeSupport.raw(74530, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 74530, v35);
                }
                Mf.b[4] = v49;
                if (((int)(NativeSupport.raw(74531, v48))) != 0) {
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
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 74531, v38);
                }
                Mf.b[5] = v48;
                if (((int)(NativeSupport.raw(74532, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 74532, v41);
                }
                Mf.b[6] = v47;
                if (((int)(NativeSupport.raw(74533, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 74533, v44);
                }
                Mf.b[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef3bfcaec0  ((JJ)Ljava/lang/Class;)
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

        v53 = Mf.a(arg0);
        v54 = v53;
        if (Mf.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Mf.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Mf.b[0] == 0) || (v15 = Mf.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Mf.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Mf.class == 0) {
            // goto LABEL_41;
        }
        if (Mf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Mf.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Mf.class, Mf.c);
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
        if (Mf.class == 0) {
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
        if (Mf.class == 0) {
            // goto LABEL_41;
        }
        if (Mf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Mf.class, Mf.b);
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

    // native EA: 0x46ef3bfcb6a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bfcbb20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Mf.class == 0) {
            // goto LABEL_4;
        }
        if (Mf.a == 0) {
            // goto LABEL_4;
        }
        v30 = Mf.a(arg0);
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
                if (Mf.class == 0) {
                    // goto LABEL_4;
                }
                if (Mf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Mf.b(v30);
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

    // native EA: 0x46ef3bfcbf00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Mf.class == 0) {
            // goto LABEL_4;
        }
        if (Mf.a == 0) {
            // goto LABEL_4;
        }
        v150 = Mf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mf.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Mf.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Mf.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Mf.b[0] != 0) {
            v16 = Mf.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Mf.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Mf.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Mf.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Mf.c[0] != 0) {
                        v150 = Mf.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Mf.c[0] != 0) {
                            v150 = Mf.c[0].substring(v151);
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
                            if (Mf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Mf.b(v150);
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
                            if (Mf.c[0] != 0) {
                                v150 = Mf.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Mf.c[0] != 0) {
                                    v150 = Mf.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Mf.c[0] != 0) {
                                        v150 = Mf.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Mf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Mf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Mf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Mf.b == 0) {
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
                                                if (Mf.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Mf.b[(int)v151] = v124;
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
                                                        if (Mf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Mf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Mf.b(v150);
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
                                            if (Mf.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mf.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74534, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 74534, v94);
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
                                                if (((int)(NativeSupport.raw(74535, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 74535, v148);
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
                                            if (Mf.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mf.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Mf.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Mf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Mf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Mf.b(&0x1026846C7AC40);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Mf.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Mf.class == 0) {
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
        v108 = Mf.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Mf.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Mf.b[0].getKey();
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

    // native EA: 0x46ef3bfcdee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bfce660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Mf.class == 0) {
            // goto LABEL_4;
        }
        if (Mf.a == 0) {
            // goto LABEL_4;
        }
        v37 = Mf.a(arg0);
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
                if (Mf.class == 0) {
                    // goto LABEL_4;
                }
                if (Mf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Mf.b(v37);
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

    // native EA: 0x46ef3bfceac0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Mf.class == 0) {
            // goto LABEL_4;
        }
        if (Mf.a == 0) {
            // goto LABEL_4;
        }
        v315 = Mf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mf.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Mf.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Mf.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Mf.b[0] == 0) || (v16 = Mf.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Mf.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Mf.b[0] != 0) {
                v315 = Mf.b[0].getKey();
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
        if (Mf.class == 0) {
            // goto LABEL_4;
        }
        if (Mf.b == 0) {
            // goto LABEL_4;
        }
        v315 = Mf.b(v315);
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
                if (Mf.class == 0) {
                    // goto LABEL_4;
                }
                if (Mf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Mf.b(v315);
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
        if (Mf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Mf.a == 0) {
                // goto LABEL_4;
            }
            v315 = Mf.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(74536, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 74536, v105);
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
                v315 = Mf.b(&0x1026846C7AC40);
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
                            if (Mf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Mf.b(v315);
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
                        if (Mf.b == 0) {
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
                        if (Mf.b == 0) {
                            // goto LABEL_289;
                        }
                        Mf.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(74537, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 74537, v172);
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
                        if (((int)(NativeSupport.raw(74538, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 74538, v197);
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
                        if (Mf.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mf.b[0].getName();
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
                        if (Mf.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mf.b[0].getName();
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
                                if (((int)(NativeSupport.raw(74539, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 74539, v223);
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
                        if (Mf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Mf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Mf.b(&0x1026846C7AC40);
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
            if (Mf.class == 0) {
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

    // native EA: 0x46ef3bfd1fe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 221) {
            if ((((int)v138) != 71) && (((int)v138) != 116)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 222)) {
            // label LABEL_11:
            if (Mf.class == 0) {
                // goto LABEL_22;
            }
            if (Mf.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Mf.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Mf.class, Mf.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Mf.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Mf.class, Mf.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Mf.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Mf.class, Mf.a, arg4);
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
                        case 244:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 116:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 71:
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
        if (Mf.class == 0) {
            // goto LABEL_22;
        }
        if (Mf.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Mf.class, Mf.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Mf.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Mf.class, Mf.b);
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
        if (Mf.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Mf.class, Mf.a, arg4);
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
                                if (v138 == 233) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 73) {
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
        if (((int)(NativeSupport.raw(74542, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 74542, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74544, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 74544, v110);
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
        if (((int)(NativeSupport.raw(74545, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 74545, v113);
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

    // native EA: 0x46ef3bfd3e00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Mf.a(arg0);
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

    // native EA: 0x46ef3bfd4480  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mf.class == 0) {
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
        if (Mf.class == 0) {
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
        if (((int)(NativeSupport.raw(74540, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 74540, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(74541, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 74541, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(74543, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 74543, v79);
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
            super.<init>(v86, Mf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bfd5630  (()V)
    // lift confidence: high
    private static void _ebd649f91afad24c0a244b7d183e6135() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Mf.a = odd.Fw(v5.lookupClass());
            Mf.b = new Object[(int)8];
            Mf.c = new String[(int)8];
            Mf.a();
        }
    }

}
