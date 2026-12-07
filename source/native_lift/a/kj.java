package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/kj
public class kj {

    private wX S; // La/wX;
    private List z; // Ljava/util/List;
    private jn g; // La/jn;
    private double l; // D
    private int N; // I
    private static String[] A; // [Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public kj(wX arg0, List arg1, jn arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bac44e0  (()La/wX;)
    // lift confidence: high
    public wX d() {
            return self.S;
    }

    public List J() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bac45e0  (()La/jn;)
    // lift confidence: high
    public jn a() {
            return self.g;
    }

    public double M() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef3bac46e0  (()I)
    // lift confidence: high
    public int Z() {
            return self.N;
    }

    public int G() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3bac47e0  (()Z)
    // lift confidence: high
    public boolean a() {
        if (self.z != 0) {
            self.z.isEmpty();
        }
            return (self.z.isEmpty() != 0);
    }

    // native EA: 0x46ef3bac49d0  (()La/wX;)
    // lift confidence: low
    public wX V() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v37;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            boolean v69;
            long v76;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            byte v129;
            long v131;
            long v132;
            long v134;
            long v141;
            long v143;
            long v148;
            long v149;
            long v154;
            long v156;
            long v159;
            long v160;
            long v162;
            long v164;
            long v169;
            long v170;
            long v174;
            long v175;
            long v178;
            long v180;
            long v187;
            long v192;
            long v201;
            long v203;
            long v209;
            long v217;
            long v222;
            long v228;
            long v234;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;

        v7 = kj.a ^ 0x5C26DB023C1F;
        if (((int)(NativeSupport.raw(31716, v238))) == 0) {
            v35 = Object.lookup();
            return null;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v242 = v35.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00c9";
            v60[2] = v58;
            v238 = InternalUtil.invokeMethodHandle();
            v238 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v238);
            v238 = sub_46EF4360ED20(a1, 31716, v66);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if (self == 0) {
                v76 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_194;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_73:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_74;
                }
            }
            if (kj.class == 0) {
                // goto LABEL_73;
            }
            if (self.z == 0) {
                // goto LABEL_73;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (List.class == 0) {
                // goto LABEL_73;
            }
            if (self.isEmpty == 0) {
                // goto LABEL_73;
            }
            if (self.z != 0) {
                v239 = (int)(self.z.isEmpty());
                v69 = ((int)v239) == 0;
                if (v69) {
                    if (self == 0) {
                    }
                    if (self == 0) {
                    }
                    if (self.z != 0) {
                        v240 = self.z.size();
                        v241 = 1;
                        v240 = v240 - 1;
                        if (self.z != 0) {
                            v239 = self.z.get(v240);
                            // goto LABEL_16;
                        }
                    }
                    // goto LABEL_218;
                }
                // goto LABEL_64;
                v217 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_64:
                return null;
                // label LABEL_124:
                v132 = NativeSupport.exceptionOccurred();
                // label LABEL_145:
                v162 = env;
                if (IndexOutOfBoundsException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_190;
                }
                v129 = NativeSupport.raw(a1, v132, IndexOutOfBoundsException.class);
                // goto LABEL_147;
                // goto LABEL_222;
                // goto LABEL_73;
            }
            v76 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_73;
            // label LABEL_194:
            v77 = NativeSupport.raw(a1);
            // label LABEL_74:
            v80 = env;
            if (IndexOutOfBoundsException.class != 0) {
                if ((NativeSupport.raw(a1, v77, IndexOutOfBoundsException.class)) == 0) {
                    v129 = v77 instanceof IndexOutOfBoundsException;
                    // label LABEL_147:
                    if (v129 != 0) {
                        // goto LABEL_149;
                    }
                    // label LABEL_190:
                    v175 = env;
                    // goto LABEL_191;
                }
                if (((int)(NativeSupport.raw(31717, v238))) != 0) {
                    // label LABEL_77:
                    v83 = env;
                    v84 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                    v84[0] = v77;
                    if (Long.class == 0) {
                        // goto LABEL_124;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_124;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_124;
                    }
                    v90 = Long.valueOf();
                    v84[1] = v90;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    v91 = Long.valueOf();
                    v84[2] = v91;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_124;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_124;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_124;
                    }
                    v95 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    if (v95 != 0) {
                        Throw();
                        // goto LABEL_124;
                    }
                    v217 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_124;
                    // label LABEL_222:
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                    // label LABEL_144:
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                }
                if (Object.class == 0) {
                    // goto LABEL_124;
                }
                if (lookup == 0) {
                    // goto LABEL_124;
                }
                v131 = Object.lookup();
                // goto LABEL_124;
                v83 = env;
                if (Class.class == 0) {
                    // goto LABEL_144;
                }
                v134 = NativeSupport.raw(a1, 3, Class.class, 0);
                v83 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
                v83 = env;
                if (String.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v134, 1, String.class);
                v83 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v134, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_124;
                }
                v141 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                // goto LABEL_124;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_124;
                }
                v143 = env;
                if (self.findStatic == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                }
                v234 = NativeSupport.raw(a1, "a");
                v131.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                v148 = env;
                v149 = NativeSupport.raw(a1, 3, Class.class, 0, v234, v141, MethodHandles.Lookup.class, v238);
                v148 = env;
                NativeSupport.raw(a1, v149, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                v154 = env;
                if (Long.TYPE == 0) {
                    v160 = NativeSupport.raw(a1);
                    // goto LABEL_233;
                }
                v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v149[1] = v156;
                v149[2] = Long.TYPE;
                // label LABEL_143:
                // label LABEL_233:
                if ((v160 instanceof IndexOutOfBoundsException) == 0) {
                    v175 = env;
                    // goto LABEL_191;
                }
                // label LABEL_149:
                if (((int)(NativeSupport.raw(31718, v238))) == 0) {
                    v178 = Object.lookup();
                    return null;
                    v180 = new Class[3];
                    v180[0] = MethodHandles.Lookup.class;
                    v180[1] = String.class;
                    v180[2] = MethodType.class;
                    v187 = MethodType.methodType();
                    return null;
                    v178.findStatic();
                    return null;
                    v192 = new Class[3];
                    v192[0] = Object.class;
                    v192[1] = Long.TYPE;
                    v192[2] = Long.TYPE;
                    v201 = MethodType.methodType();
                    v203 = new Object[3];
                    v203[0] = v178;
                    v203[1] = "\u00c9";
                    v203[2] = v201;
                    v238 = InternalUtil.invokeMethodHandle();
                    v238 = InternalUtil.spreadOf();
                    v209 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(a1, 31718, v209);
                }
                v164 = new Object[3];
                v164[0] = v160;
                v169 = Long.valueOf();
                v164[1] = v169;
                v170 = Long.valueOf();
                v164[2] = v170;
                v174 = InternalUtil.invokeSpread();
                if (v174 != 0) {
                    v175 = env;
                    // label LABEL_191:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_218:
                // label LABEL_69:
                return null;
                v148 = env;
                v222 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
                v222[0] = v131;
                v222[1] = "\u00c9";
                v222[2] = v159;
                v238 = InternalUtil.invokeMethodHandle();
                v238 = InternalUtil.spreadOf();
                v228 = NewGlobalRef(v238);
                v238 = sub_46EF4360ED20(a1, 31717, v228);
                // goto LABEL_77;
                // goto LABEL_143;
                v160 = NativeSupport.raw(a1);
                // goto LABEL_233;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_190;
        }
        // label LABEL_16:
        if ((v174 instanceof cw) == 0) {
            // goto LABEL_69;
        }
        if (((int)(NativeSupport.raw(31719, v238))) == 0) {
            v97 = Object.lookup();
            return null;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v106 = MethodType.methodType();
            return null;
            v97.findStatic();
            return null;
            v111 = new Class[3];
            v111[0] = Object.class;
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v97;
            v122[1] = "S";
            v122[2] = v120;
            v238 = InternalUtil.invokeMethodHandle();
            v238 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v238);
            v238 = sub_46EF4360ED20(a1, 31719, v128);
        }
        v23 = new Object[3];
        v23[0] = v174;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bac74e0  ((ILa/kj;)La/kj;)
    // lift confidence: low
    public kj K(int arg0, kj arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v32;
            long v38;
            long v39;
            long v40;
            long v44;
            long v46;
            long v49;
            long v57;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v107;
            int v108;
            long v122;
            long v124;
            long v125;
            long v133;
            long v135;
            long v136;
            long v143;
            long v145;
            long v151;
            long v153;
            long v158;
            long v161;
            long v163;
            long v169;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v189;
            long v190;
            long v193;
            long v195;
            long v198;
            long v199;
            long v201;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v237;
            long v239;
            long v241;
            long v244;
            long v245;
            long v251;
            long v252;
            long v256;
            long v257;
            long v260;
            long v261;
            byte v263;
            long v267;
            long v274;
            long v276;
            long v281;
            long v282;
            long v287;
            long v289;
            long v292;
            long v293;
            long v300;
            long v301;
            long v305;
            long v306;
            long v309;
            long v311;
            long v318;
            long v323;
            long v332;
            long v334;
            long v340;
            long v348;
            long v354;
            long v356;
            long v360;
            long v362;
            long v365;
            long v370;
            long v374;
            long v376;
            long v382;
            long v385;
            long v388;
            long v393;
            long v396;
            long v399;
            long v407;
            long v409;
            long v415;
            long v417;
            long v418;
            long v420;
            long v426;
            long v428;
            long v439;
            long v443;
            long v448;
            long v449;
            long v453;
            long v455;
            long v457;
            long v464;
            long v469;
            long v478;
            long v480;
            long v486;
            long v490;
            long v491;
            long v494;
            long v496;
            long v497;
            long v500;
            long v504;
            long v506;
            byte v510;
            long v514;
            long v516;
            long v523;
            long v531;
            long v543;
            long v545;
            long v551;
            long v553;
            long v557;
            long v562;
            long v563;
            long v567;
            long v571;
            long v572;
            long v577;
            long v579;
            long v582;
            long v584;
            long v590;
            long v593;
            long v595;
            long v601;
            long v602;
            long v606;
            long v608;
            long v611;
            long v613;
            long v620;
            long v625;
            long v634;
            long v636;
            long v642;
            long v646;
            long v653;
            long v660;
            long v661;
            long v662;
            long v663;
            long v665;
            long v667;
            long v668;
            long v669;
            long v670;
            long v671;

        v11 = kj.a ^ 0x7AC0D75A3EF0;
        if (((int)(NativeSupport.raw(31720, v665))) == 0) {
            v46 = Object.lookup();
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v669 = v46.findStatic();
            return null;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v46;
            v72[1] = "\u00c9";
            v72[2] = v70;
            v665 = InternalUtil.invokeMethodHandle();
            v665 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v665);
            v665 = sub_46EF4360ED20(a1, 31720, v78);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v661 = Objects.requireNonNull(arg1);
        v660 = arg0;
        if (v23 == 0) {
            v661 = -1;
            if (arg0 < (-1)) {
                // goto LABEL_68;
            }
            // goto LABEL_199;
            v198 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_199:
            if (kj.class == 0) {
                // goto LABEL_262;
            }
            if (self.z == 0) {
                // goto LABEL_262;
            }
            if (List.class == 0) {
                // goto LABEL_262;
            }
            if (self.size == 0) {
                // goto LABEL_262;
            }
            if (self.z != 0) {
                v661 = self.z.size();
                if (((int)v660) < ((int)v661)) {
                    // goto LABEL_19;
                }
                // label LABEL_68:
                v80 = env;
                if (IndexOutOfBoundsException.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_221:
                    // label LABEL_281:
                    v257 = env;
                    // goto LABEL_282;
                }
                v82 = NativeSupport.raw(a1, IndexOutOfBoundsException.class);
                if (v82 != 0) {
                    v662 = arg0;
                    if (self == 0) {
                        v237 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_360;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_286:
                            v261 = NativeSupport.exceptionOccurred();
                            // label LABEL_287:
                            v193 = env;
                            if (IndexOutOfBoundsException.class == 0) {
                                // goto LABEL_661;
                            }
                            v263 = NativeSupport.raw(a1, v261, IndexOutOfBoundsException.class);
                            // goto LABEL_291;
                        }
                    }
                    if (kj.class == 0) {
                        // goto LABEL_286;
                    }
                    if (self.z == 0) {
                        // goto LABEL_286;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    if (List.class == 0) {
                        // goto LABEL_286;
                    }
                    if (self.size == 0) {
                        // goto LABEL_286;
                    }
                    if (self.z != 0) {
                        v663 = self.z.size();
                        v663 = v663 - 1;
                        if (v82 != 0) {
                            super.<init>(&0);
                            Throw(v82);
                        } else {
                            v417 = env;
                            if (NullPointerException.class == 0) {
                                v418 = NativeSupport.raw(a1);
                                // label LABEL_423:
                                v257 = env;
                                // goto LABEL_290;
                                // label LABEL_282:
                                NativeSupport.raw(a1);
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v418 = NativeSupport.exceptionOccurred();
                        // goto LABEL_423;
                        // goto LABEL_419;
                        // goto LABEL_286;
                    }
                    // label LABEL_358:
                    v237 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_286;
                    // label LABEL_360:
                    v261 = NativeSupport.raw(a1);
                    // goto LABEL_287;
                }
                // goto LABEL_311;
                // goto LABEL_224;
            }
            v198 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_262:
            v239 = NativeSupport.exceptionOccurred();
            // label LABEL_264:
            v241 = env;
            if (IndexOutOfBoundsException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_281;
            }
            if ((NativeSupport.raw(a1, v239, IndexOutOfBoundsException.class)) == 0) {
                v257 = env;
                // label LABEL_290:
                v263 = NativeSupport.raw(a1, v239, IndexOutOfBoundsException.class);
                // label LABEL_291:
                if (v263 == 0) {
                    // goto LABEL_662;
                }
                // goto LABEL_292;
            }
            // label LABEL_266:
            if (((int)(NativeSupport.raw(31723, v665))) != 0) {
                // goto LABEL_267;
            }
            if (Object.class == 0) {
                // goto LABEL_286;
            }
            if (lookup == 0) {
                // goto LABEL_286;
            }
            v260 = Object.lookup();
            // goto LABEL_286;
            v244 = env;
            if (Class.class == 0) {
                // goto LABEL_354;
            }
            v267 = NativeSupport.raw(a1, 3, Class.class, 0);
            v244 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v244 = env;
            if (String.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v267, 1, String.class);
            v244 = env;
            if (MethodType.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, v267, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_286;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
            // goto LABEL_286;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_286;
            }
            v276 = env;
            if (self.findStatic == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_287;
            }
            v646 = NativeSupport.raw(a1, "a");
            v260.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
            if (IndexOutOfBoundsException.class == 0) {
                // label LABEL_419:
                NativeSupport.exceptionOccurred();
                // goto LABEL_221;
            }
            v281 = env;
            v282 = NativeSupport.raw(a1, 3, Class.class, 0, v646, v274);
            v281 = env;
            NativeSupport.raw(a1, v282, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_311;
            }
            v287 = env;
            if (Long.TYPE == 0) {
                v293 = NativeSupport.raw(a1);
                // goto LABEL_312;
            }
            v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v282[1] = v289;
            v282[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_311;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_311;
            }
            v281 = env;
            v420 = NativeSupport.raw(a1, 3, Object.class, 0, v282);
            v420[0] = v260;
            v420[1] = "\u00c9";
            v420[2] = v292;
            v665 = InternalUtil.invokeMethodHandle();
            v665 = InternalUtil.spreadOf();
            v426 = NewGlobalRef(v665);
            v665 = sub_46EF4360ED20(a1, 31723, v426);
            // label LABEL_267:
            v244 = env;
            v245 = NativeSupport.raw(a1, 3, Object.class, 0);
            v245[0] = v239;
            if (Long.class == 0) {
                // goto LABEL_286;
            }
            if (Long.class == 0) {
                // goto LABEL_286;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_286;
            }
            v251 = Long.valueOf();
            v245[1] = v251;
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
            v252 = Long.valueOf();
            v245[2] = v252;
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_286;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_286;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_286;
            }
            v256 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
            if (v256 == 0) {
                // goto LABEL_358;
            }
            Throw();
            // goto LABEL_286;
            // label LABEL_354:
            v261 = NativeSupport.raw(a1);
            // goto LABEL_287;
            // label LABEL_311:
            v293 = NativeSupport.exceptionOccurred();
            // label LABEL_312:
            if ((v293 instanceof IndexOutOfBoundsException) == 0) {
                // goto LABEL_607;
            }
            // goto LABEL_314;
            v293 = NativeSupport.raw(a1);
            // goto LABEL_312;
            // label LABEL_263:
            v239 = NativeSupport.raw(a1);
            // goto LABEL_264;
            // label LABEL_224:
            v199 = NativeSupport.exceptionOccurred();
            v201 = env;
            if (IndexOutOfBoundsException.class == 0) {
                // goto LABEL_541;
            }
            if ((NativeSupport.raw(a1, v199, IndexOutOfBoundsException.class)) == 0) {
                if ((v199 instanceof IndexOutOfBoundsException) == 0) {
                    // goto LABEL_662;
                }
                // label LABEL_292:
                // label LABEL_314:
                if (((int)(NativeSupport.raw(31724, v665))) == 0) {
                    v309 = Object.lookup();
                    return null;
                    v311 = new Class[3];
                    v311[0] = MethodHandles.Lookup.class;
                    v311[1] = String.class;
                    v311[2] = MethodType.class;
                    v318 = MethodType.methodType();
                    return null;
                    v309.findStatic();
                    return null;
                    v323 = new Class[3];
                    v323[0] = Object.class;
                    v323[1] = Long.TYPE;
                    v323[2] = Long.TYPE;
                    v332 = MethodType.methodType();
                    v334 = new Object[3];
                    v334[0] = v309;
                    v334[1] = "\u00c9";
                    v334[2] = v332;
                    v665 = InternalUtil.invokeMethodHandle();
                    v665 = InternalUtil.spreadOf();
                    v340 = NewGlobalRef(v665);
                    v665 = sub_46EF4360ED20(a1, 31724, v340);
                }
                v195 = new Object[3];
                v195[0] = v199;
                // label LABEL_317:
                v300 = Long.valueOf();
                v195[1] = v300;
                v301 = Long.valueOf();
                v195[2] = v301;
                v305 = InternalUtil.invokeSpread();
                if (v305 != 0) {
                    // label LABEL_325:
                    v306 = env;
                    // label LABEL_663:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_355;
            }
            // goto LABEL_266;
        }
        // label LABEL_19:
        if (arg0 >= 0) {
            if (self == 0) {
            }
            v661 = arg0;
            if (self.z != 0) {
                v660 = self.z.get(v661);
                if ((v660 instanceof cw) != 0) {
                    if (((int)(NativeSupport.raw(31726, v665))) == 0) {
                        v668 = Object.lookup();
                        return null;
                        v385 = new Class[3];
                        v388 = env;
                        NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
                        v385[1] = String.class;
                        v385[2] = MethodType.class;
                        v393 = MethodType.methodType();
                        return null;
                        v667 = v668.findStatic();
                        return null;
                        v396 = new Class[3];
                        v399 = env;
                        NativeSupport.raw(a1, v396, 0, Object.class);
                        v396[1] = Long.TYPE;
                        v396[2] = Long.TYPE;
                        v407 = MethodType.methodType();
                        v409 = new Object[3];
                        v409[0] = v668;
                        v409[1] = "S";
                        v409[2] = v407;
                        v665 = InternalUtil.invokeMethodHandle();
                        v665 = InternalUtil.spreadOf();
                        v415 = NewGlobalRef(v665);
                        v665 = sub_46EF4360ED20(a1, 31726, v415);
                    }
                    v32 = new Object[3];
                    v32[0] = v660;
                    v38 = Long.valueOf();
                    v39 = env;
                    NativeSupport.raw(a1, v32, 1, v38);
                    v40 = Long.valueOf();
                    v32[2] = v40;
                    v44 = InternalUtil.invokeSpread();
                    // goto LABEL_87;
                }
                // label LABEL_356:
                // goto LABEL_357;
            }
            // label LABEL_355:
            // goto LABEL_356;
        }
        if (self == 0) {
            v189 = env;
            if (NullPointerException.class == 0) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
        }
        // label LABEL_213:
        v190 = NativeSupport.exceptionOccurred();
        // label LABEL_214:
        v193 = env;
        if (IndexOutOfBoundsException.class == 0) {
            // goto LABEL_661;
        }
        if ((NativeSupport.raw(a1, v190, IndexOutOfBoundsException.class)) == 0) {
            // goto LABEL_662;
        }
        if (((int)(NativeSupport.raw(31725, v665))) == 0) {
            v204 = Object.lookup();
            return null;
            v206 = new Class[3];
            v206[0] = MethodHandles.Lookup.class;
            v206[1] = String.class;
            v206[2] = MethodType.class;
            v213 = MethodType.methodType();
            return null;
            v204.findStatic();
            return null;
            v218 = new Class[3];
            v218[0] = Object.class;
            v218[1] = Long.TYPE;
            v218[2] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v204;
            v229[1] = "\u00c9";
            v229[2] = v227;
            v665 = InternalUtil.invokeMethodHandle();
            v665 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v665);
            v665 = sub_46EF4360ED20(a1, 31725, v235);
        }
        v195 = new Object[3];
        v195[0] = v190;
        // goto LABEL_317;
        // label LABEL_87:
        if (kj.class == 0) {
            // goto LABEL_455;
        }
        if (self.d == 0) {
            // goto LABEL_455;
        }
        if (arg1 == 0) {
            // goto LABEL_453;
        }
        v661 = arg1.d();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        if (((int)(NativeSupport.raw(31727, v665))) != 0) {
            // goto LABEL_92;
        }
        if (Object.class == 0) {
            // goto LABEL_455;
        }
        if (lookup == 0) {
            // goto LABEL_455;
        }
        v669 = Object.lookup();
        // goto LABEL_455;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_501;
        }
        v348 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_501;
        }
        NativeSupport.raw(a1, v348, 0, MethodHandles.Lookup.class);
        v91 = env;
        if (String.class == 0) {
            // goto LABEL_501;
        }
        NativeSupport.raw(a1, v348, 1, String.class);
        v91 = env;
        if (MethodType.class == 0) {
            // goto LABEL_501;
        }
        NativeSupport.raw(a1, v348, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_455;
        }
        v354 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        // goto LABEL_455;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_455;
        }
        v356 = env;
        if (self.findStatic == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, "a");
        v670 = v669.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        if (Boolean.class == 0) {
            // goto LABEL_455;
        }
        v360 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_475:
            v439 = NativeSupport.raw(a1);
            // goto LABEL_456;
        }
        v671 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_501;
        }
        v362 = NativeSupport.raw(a1, 4, Class.class, 0);
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_501;
        }
        NativeSupport.raw(a1, v362, 0, Object.class);
        v365 = env;
        NativeSupport.raw(a1, v362, 1, Object.class);
        if (Long.class == 0) {
            // label LABEL_455:
            v439 = NativeSupport.exceptionOccurred();
            // goto LABEL_456;
        }
        v360 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_475;
        }
        v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v362[2] = v370;
        v362[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_455;
        }
        v374 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        v91 = env;
        if (Object.class == 0) {
            // goto LABEL_501;
        }
        v376 = NativeSupport.raw(a1, 3, Object.class, 0, v362, v354);
        v376[0] = v669;
        v376[1] = "S";
        v376[2] = v374;
        if (InternalUtil.class == 0) {
            // goto LABEL_455;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_455;
        }
        v665 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_455;
        }
        v665 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        v382 = NewGlobalRef(v665);
        v665 = sub_46EF4360ED20(a1, 31727, v382);
        // label LABEL_92:
        v91 = env;
        if (Object.class == 0) {
            // label LABEL_501:
            v439 = NativeSupport.raw(a1);
            // goto LABEL_456;
        }
        v92 = NativeSupport.raw(a1, 4, Object.class, 0);
        v92[0] = v190;
        v92[1] = v661;
        if (Long.class == 0) {
            // goto LABEL_455;
        }
        if (Long.class == 0) {
            // goto LABEL_455;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_455;
        }
        v98 = Long.valueOf();
        v92[2] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        v99 = Long.valueOf();
        v92[3] = v99;
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_455;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_455;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_455;
        }
        v103 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        if (Boolean.class == 0) {
            // goto LABEL_455;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_455;
        }
        v660 = (int)(v103.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_455;
        }
        if (((int)v660) == 0) {
            v356 = env;
            v428 = NativeSupport.raw(a1, IllegalArgumentException.class);
            if (v428 == 0) {
                // goto LABEL_455;
            }
            if (kj.class == 0) {
                // goto LABEL_455;
            }
            if (self.d == 0) {
                // goto LABEL_455;
            }
            if (arg1 == 0) {
                // goto LABEL_453;
            }
            v662 = arg1.d();
            if (NativeSupport.hasException()) {
                // goto LABEL_455;
            }
            if (String.class == 0) {
                // goto LABEL_455;
            }
            if (String.class == 0) {
                // goto LABEL_455;
            }
            v91 = env;
            v662 = NativeSupport.raw(a1, String.class, String.valueOf, v662);
            if (NativeSupport.hasException()) {
                // goto LABEL_455;
            }
            v663 = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_455;
            }
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_455;
            }
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_455;
            }
            if (self. >= init>) {
                // goto LABEL_455;
            }
            if (v428 != 0) {
                super.<init>(&0);
                Throw(v428);
                // goto LABEL_455;
            }
            // label LABEL_453:
            v360 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_455;
            // goto LABEL_475;
            // goto LABEL_501;
            // label LABEL_502:
            v439 = NativeSupport.raw(a1);
            // label LABEL_456:
            v193 = env;
            if ((NativeSupport.raw(a1, v439, IndexOutOfBoundsException.class)) != 0) {
                if (((int)(NativeSupport.raw(31728, v665))) == 0) {
                    v455 = Object.lookup();
                    return null;
                    v457 = new Class[3];
                    v457[0] = MethodHandles.Lookup.class;
                    v457[1] = String.class;
                    v457[2] = MethodType.class;
                    v464 = MethodType.methodType();
                    return null;
                    v455.findStatic();
                    return null;
                    v469 = new Class[3];
                    v469[0] = Object.class;
                    v469[1] = Long.TYPE;
                    v469[2] = Long.TYPE;
                    v478 = MethodType.methodType();
                    v480 = new Object[3];
                    v480[0] = v455;
                    v480[1] = "\u00c9";
                    v480[2] = v478;
                    v665 = InternalUtil.invokeMethodHandle();
                    v665 = InternalUtil.spreadOf();
                    v486 = NewGlobalRef(v665);
                    v665 = sub_46EF4360ED20(a1, 31728, v486);
                }
                v443 = new Object[3];
                v443[0] = v439;
                // label LABEL_461:
                v448 = Long.valueOf();
                v443[1] = v448;
                v449 = Long.valueOf();
                v443[2] = v449;
                v453 = InternalUtil.invokeSpread();
                if (v453 == 0) {
                    // label LABEL_469:
                    // label LABEL_357:
                    return null;
                }
                // goto LABEL_325;
            }
            // goto LABEL_662;
            // label LABEL_661:
            NativeSupport.raw(a1);
            // goto LABEL_662;
        }
        v107 = new ArrayList();
        if (v107 == 0) {
            return null;
        }
        v108 = arg0 + 1;
        v662 = arg0 + 1;
        if (arg1 == 0) {
        }
        if (arg1.z == 0) {
            // goto LABEL_469;
        }
        v663 = arg1.z.size();
        v662 = v663 + v662;
        if (v107 == 0) {
            // goto LABEL_469;
        }
        super.<init>(v662);
        if (self == 0) {
            v122 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
        }
        if (kj.class == 0) {
            // goto LABEL_511;
        }
        if (self.z == 0) {
            // goto LABEL_511;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        v662 = 0;
        v663 = v108;
        if (List.class == 0) {
            // goto LABEL_511;
        }
        if (self.subList == 0) {
            // goto LABEL_511;
        }
        if (self.z == 0) {
            // goto LABEL_509;
        }
        v661 = self.z.subList(v662);
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (self.addAll == 0) {
            // goto LABEL_511;
        }
        if (v107 == 0) {
            // goto LABEL_509;
        }
        v660 = v107.addAll(v661);
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (arg1 == 0) {
            v122 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (v107 == 0) {
            // goto LABEL_509;
        }
        v660 = v107.addAll(arg1.z);
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        v124 = env;
        if (kj.class == 0) {
            v490 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
        v125 = NativeSupport.raw(a1, kj.class);
        if (v125 == 0) {
            // goto LABEL_511;
        }
        if (self == 0) {
            v122 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
        }
        if (kj.class == 0) {
            // goto LABEL_511;
        }
        if (self.S == 0) {
            // goto LABEL_511;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (arg1 == 0) {
            v122 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_511:
                v490 = NativeSupport.exceptionOccurred();
                // label LABEL_513:
                v193 = env;
                if (IndexOutOfBoundsException.class == 0) {
                    // goto LABEL_661;
                }
                if ((NativeSupport.raw(a1, v490, IndexOutOfBoundsException.class)) == 0) {
                    // goto LABEL_662;
                }
                // goto LABEL_515;
            }
        }
        if (self.g == 0) {
            // goto LABEL_511;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (self. >= init>) {
            // goto LABEL_511;
        }
        if (v125 == 0) {
            // label LABEL_509:
            v122 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_511;
            // label LABEL_512:
            v490 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
        super.<init>(self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_511;
        }
        if (v23 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(31729, v665))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            if (lookup == 0) {
                // goto LABEL_197;
            }
            v133 = Object.lookup();
            // goto LABEL_197;
            v135 = env;
            if (Class.class == 0) {
                // goto LABEL_535;
            }
            v136 = NativeSupport.raw(a1, 3, Class.class, 0);
            v135 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v135 = env;
            if (String.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v136, 1, String.class);
            v135 = env;
            if (MethodType.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v136, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_197;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v145 = env;
            if (self.findStatic == 0) {
                v184 = NativeSupport.raw(a1);
                // goto LABEL_536;
            }
            NativeSupport.raw(a1, "a");
            v133.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Boolean.class == 0) {
                // goto LABEL_197;
            }
            v151 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_534;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v135 = env;
            if (Class.class == 0) {
                // label LABEL_535:
                v184 = NativeSupport.raw(a1);
                // label LABEL_536:
                v201 = env;
                if ((NativeSupport.raw(a1, v184, IndexOutOfBoundsException.class)) == 0) {
                    v510 = v184 instanceof IndexOutOfBoundsException;
                    // label LABEL_539:
                    if (v510 == 0) {
                        // goto LABEL_662;
                    }
                    // goto LABEL_628;
                }
                // label LABEL_515:
                if (((int)(NativeSupport.raw(31730, v665))) != 0) {
                    // goto LABEL_609;
                }
                if (Object.class == 0) {
                    // goto LABEL_625;
                }
                if (lookup == 0) {
                    // goto LABEL_625;
                }
                v494 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_530;
                }
                // goto LABEL_625;
                v496 = env;
                if (Class.class == 0) {
                    // goto LABEL_622;
                }
                v497 = NativeSupport.raw(a1, 3, Class.class, 0);
                v496 = env;
                // label LABEL_622:
                v567 = NativeSupport.raw(a1);
                // goto LABEL_626;
                NativeSupport.raw(a1, v497, 2, v500);
                if (methodType == 0) {
                    // goto LABEL_625;
                }
                v504 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_530;
                }
                // goto LABEL_625;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_625;
                }
                v506 = env;
                if (self.findStatic == 0) {
                    v567 = NativeSupport.raw(a1);
                    // goto LABEL_626;
                }
                v653 = NativeSupport.raw(a1, "a");
                v494.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_530:
                    v491 = NativeSupport.exceptionOccurred();
                    v193 = env;
                    v510 = NativeSupport.raw(a1, v491, IndexOutOfBoundsException.class);
                    // goto LABEL_539;
                    // goto LABEL_661;
                }
                v571 = env;
                v572 = NativeSupport.raw(a1, 3, Class.class, 0, v653, v504);
                v571 = env;
                NativeSupport.raw(a1, v572, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_601:
                    v590 = NativeSupport.exceptionOccurred();
                    // goto LABEL_605;
                }
                v577 = env;
                if (Long.TYPE == 0) {
                    v590 = NativeSupport.raw(a1);
                    // goto LABEL_605;
                }
                v579 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v572[1] = v579;
                v572[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_601;
                }
                v582 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_601;
                }
                v571 = env;
                v584 = NativeSupport.raw(a1, 3, Object.class, 0, v572);
                v584[0] = v494;
                v584[1] = "\u00c9";
                v584[2] = v582;
                if (InternalUtil.class == 0) {
                    // goto LABEL_601;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_601;
                }
                v665 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_601;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_601;
                }
                v665 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_601;
                }
                v593 = NewGlobalRef(v665);
                v665 = sub_46EF4360ED20(a1, 31730, v593);
                // label LABEL_609:
                v496 = env;
                v595 = NativeSupport.raw(a1, 3, Object.class, 0);
                v595[0] = v184;
                v601 = Long.valueOf();
                v595[1] = v601;
                v602 = Long.valueOf();
                v595[2] = v602;
                v606 = InternalUtil.invokeSpread();
                if (v606 != 0) {
                    Throw();
                } else {
                    v608 = env;
                    if (NullPointerException.class == 0) {
                        v567 = NativeSupport.raw(a1);
                        // label LABEL_626:
                        v193 = env;
                        if ((NativeSupport.raw(a1, v567, IndexOutOfBoundsException.class)) != 0) {
                            // label LABEL_628:
                            // goto LABEL_629;
                        }
                        // label LABEL_662:
                        v306 = env;
                        // goto LABEL_663;
                        // goto LABEL_661;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_625:
                v567 = NativeSupport.exceptionOccurred();
                // goto LABEL_626;
                // goto LABEL_622;
                v590 = NativeSupport.raw(a1);
                // label LABEL_605:
                if ((v590 instanceof IndexOutOfBoundsException) != 0) {
                    // label LABEL_629:
                    if (((int)(NativeSupport.raw(31731, v665))) == 0) {
                        v611 = Object.lookup();
                        return null;
                        v613 = new Class[3];
                        v613[0] = MethodHandles.Lookup.class;
                        v613[1] = String.class;
                        v613[2] = MethodType.class;
                        v620 = MethodType.methodType();
                        return null;
                        v611.findStatic();
                        return null;
                        v625 = new Class[3];
                        v625[0] = Object.class;
                        v625[1] = Long.TYPE;
                        v625[2] = Long.TYPE;
                        v634 = MethodType.methodType();
                        v636 = new Object[3];
                        v636[0] = v611;
                        v636[1] = "\u00c9";
                        v636[2] = v634;
                        v665 = InternalUtil.invokeMethodHandle();
                        v665 = InternalUtil.spreadOf();
                        v642 = NewGlobalRef(v665);
                        v665 = sub_46EF4360ED20(a1, 31731, v642);
                    }
                    v443 = new Object[3];
                    v443[0] = v590;
                    // goto LABEL_461;
                }
                // label LABEL_607:
                v306 = env;
                // goto LABEL_663;
                NativeSupport.exceptionOccurred();
                // label LABEL_542:
                // goto LABEL_662;
                // label LABEL_541:
                NativeSupport.raw(a1);
                // goto LABEL_542;
            }
            v153 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // label LABEL_197:
                v184 = NativeSupport.exceptionOccurred();
                // goto LABEL_536;
            }
            v151 = env;
            if (Long.TYPE == 0) {
                // label LABEL_534:
                v184 = NativeSupport.raw(a1);
                // goto LABEL_536;
            }
            v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v153[0] = v158;
            v153[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v135 = env;
            if (Object.class == 0) {
                // goto LABEL_535;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v153, v143);
            v163[0] = v133;
            v163[1] = "\u00c9";
            v163[2] = v161;
            if (InternalUtil.class == 0) {
                // goto LABEL_197;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_197;
            }
            v665 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_197;
            }
            v665 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v169 = NewGlobalRef(v665);
            v665 = sub_46EF4360ED20(a1, 31729, v169);
        }
        v135 = env;
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        v171 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_197;
        }
        v177 = Long.valueOf();
        v171[0] = v177;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v178 = Long.valueOf();
        v171[1] = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_197;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_197;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_197;
        }
        v182 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (Boolean.class == 0) {
            // goto LABEL_197;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_197;
        }
        v661 = (int)(v182.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v661 = v661 == 0;
        if (((int)(NativeSupport.raw(31732, v665))) == 0) {
            v514 = Object.lookup();
            return null;
            v516 = new Class[3];
            v516[0] = MethodHandles.Lookup.class;
            v516[1] = String.class;
            v516[2] = MethodType.class;
            v523 = MethodType.methodType();
            return null;
            v514.findStatic();
            v531 = new Class[3];
            v531[0] = Boolean.TYPE;
            v531[1] = Long.TYPE;
            v531[2] = Long.TYPE;
            v543 = MethodType.methodType();
            v545 = new Object[3];
            v545[0] = v514;
            v545[1] = "\u00c9";
            v545[2] = v543;
            v665 = InternalUtil.invokeMethodHandle();
            v665 = InternalUtil.spreadOf();
            v551 = NewGlobalRef(v665);
            v665 = sub_46EF4360ED20(a1, 31732, v551);
        }
        v553 = new Object[3];
        v557 = Boolean.valueOf();
        v553[0] = v557;
        v562 = Long.valueOf();
        v553[1] = v562;
        v563 = Long.valueOf();
        v553[2] = v563;
        InternalUtil.invokeSpread();
    }

    public static void y(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3bacef50  (()[Ljava/lang/String;)
    // lift confidence: high
    public static String[] c() {
            return kj.A;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3baceff0  ((Ljava/lang/IndexOutOfBoundsException;)Ljava/lang/IndexOutOfBoundsException;)
    // lift confidence: high
    private static IndexOutOfBoundsException a(IndexOutOfBoundsException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bacf000  ((JJ)I)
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
        if (kj.class == 0) {
            // goto LABEL_138;
        }
        if (kj.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kj.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= kj.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (kj.c[0] != 0) {
            // goto LABEL_7;
        }
        if (kj.class == 0) {
            // goto LABEL_138;
        }
        if (kj.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kj.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= kj.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((kj.b[0] != 0) && ((kj.b[0] instanceof String) != 0)) {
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
                    v62 = ((-10) + ((v5 >> 35) & 0x7F)) + ((((-10) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = kj.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (kj.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = kj.b[0].toCharArray();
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
                        if (kj.class == 0) {
                            break;
                        }
                        if (kj.c == 0) {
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
                        if (kj.c == 0) {
                            // goto LABEL_135;
                        }
                        kj.c[(int)v6] = v50;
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

    // native EA: 0x46ef3bad0020  (()V)
    // lift confidence: low
    private static void b() {
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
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
            long v119;
            long v121;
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
            long v141;
            long v142;
            long v143;
            long v144;
            Object[] v171 = new Object[4];
            Object[] v174 = new Object[4];
            Object[] v177 = new Object[3];
            Object[] v179 = new Object[4];
            Object[] v181 = new Object[4];
            Object[] v183 = new Object[5];
            Object[] v186 = new Object[6];
            Object[] v188 = new Object[6];
            Object[] v190 = new Object[8];
            Object[] v193 = new Object[8];
            Object[] v196 = new Object[4];
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[8];
            Object[] v200 = new Object[8];
            Object[] v202 = new Object[6];
            Object[] v203 = new Object[6];
            Object[] v204 = new Object[6];
            Object[] v205 = new Object[15];

        if (((int)(NativeSupport.raw(31733, v144))) != 0) {
            if (kj.b == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0xA0019002F0069);
            v144 = v48.intern();
            v50 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(env, 31733, v50);
            if (kj.b == 0) {
                // goto LABEL_76;
            }
        }
        kj.b[0] = v144;
        if (((int)(NativeSupport.raw(31734, v143))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v143 = v52.intern();
            v54 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 31734, v54);
        }
        kj.b[1] = v143;
        if (((int)(NativeSupport.raw(31735, v142))) != 0) {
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
            v142 = v55.intern();
            v57 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 31735, v57);
        }
        kj.b[2] = v142;
        if (((int)(NativeSupport.raw(31736, v141))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&0x6C0048005C001C);
            v141 = v58.intern();
            v60 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 31736, v60);
        }
        kj.b[3] = v141;
        if (((int)(NativeSupport.raw(31737, v140))) != 0) {
        } else {
            __rdtsc();
            v61 = NativeSupport.newString(&0x6B003900670074);
            v140 = v61.intern();
            v63 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 31737, v63);
        }
        kj.b[4] = v140;
        if (((int)(NativeSupport.raw(31738, v139))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v64 = NativeSupport.newString(stack);
            v139 = v64.intern();
            v66 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 31738, v66);
        }
        kj.b[5] = v139;
        kj.b[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(31739, v138))) != 0) {
            if (kj.c == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v67 = NativeSupport.newString(stack);
            v138 = v67.intern();
            v69 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 31739, v69);
            if (kj.c == 0) {
                // goto LABEL_76;
            }
        }
        kj.c[6] = v138;
        if (((int)(NativeSupport.raw(31740, v137))) != 0) {
        } else {
            __rdtsc();
            v70 = NativeSupport.newString(&0x740065006D0035);
            v137 = v70.intern();
            v72 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 31740, v72);
        }
        kj.b[7] = v137;
        kj.b[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(31741, v136))) != 0) {
            if (kj.c == 0) {
                // goto LABEL_76;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v73 = NativeSupport.newString(stack);
            v136 = v73.intern();
            v75 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 31741, v75);
            if (kj.c == 0) {
                // goto LABEL_76;
            }
        }
        kj.c[8] = v136;
        kj.b[9] = Integer.TYPE;
        if (((int)(NativeSupport.raw(31742, v135))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v76 = NativeSupport.newString(stack);
            v135 = v76.intern();
            v78 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 31742, v78);
            if (kj.c == 0) {
                // goto LABEL_76;
            }
            // goto LABEL_55;
        }
        if (kj.c != 0) {
            // label LABEL_55:
            kj.c[9] = v135;
            kj.b[10] = Double.TYPE;
            if (((int)(NativeSupport.raw(31743, v134))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v44 = NativeSupport.newString(stack);
                v134 = v44.intern();
                v46 = NewGlobalRef(v134);
                v134 = sub_46EF4360ED20(env, 31743, v46);
            }
            if (kj.c != 0) {
                kj.c[10] = v134;
                if (((int)(NativeSupport.raw(31744, v133))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v133 = v79.intern();
                    v81 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 31744, v81);
                }
                kj.b[11] = v133;
                if (((int)(NativeSupport.raw(31745, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v132 = v83.intern();
                    v85 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 31745, v85);
                }
                kj.b[12] = v132;
                if (((int)(NativeSupport.raw(31746, v131))) != 0) {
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
                    v87 = NativeSupport.newString(stack);
                    v131 = v87.intern();
                    v89 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 31746, v89);
                }
                kj.b[13] = v131;
                if (((int)(NativeSupport.raw(31747, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v91 = NativeSupport.newString(stack);
                    v130 = v91.intern();
                    v93 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 31747, v93);
                }
                kj.b[14] = v130;
                if (((int)(NativeSupport.raw(31748, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v95 = NativeSupport.newString(stack);
                    v129 = v95.intern();
                    v97 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 31748, v97);
                }
                kj.b[15] = v129;
                if (((int)(NativeSupport.raw(31749, v128))) != 0) {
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
                    v99 = NativeSupport.newString(stack);
                    v128 = v99.intern();
                    v101 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 31749, v101);
                }
                kj.b[16] = v128;
                if (((int)(NativeSupport.raw(31750, v127))) != 0) {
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
                    v103 = NativeSupport.newString(stack);
                    v127 = v103.intern();
                    v105 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 31750, v105);
                }
                kj.b[17] = v127;
                if (((int)(NativeSupport.raw(31751, v126))) != 0) {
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
                    v107 = NativeSupport.newString(stack);
                    v126 = v107.intern();
                    v109 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 31751, v109);
                }
                kj.b[18] = v126;
                if (((int)(NativeSupport.raw(31752, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v111 = NativeSupport.newString(stack);
                    v125 = v111.intern();
                    v113 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 31752, v113);
                }
                kj.b[19] = v125;
                if (((int)(NativeSupport.raw(31753, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v115 = NativeSupport.newString(stack);
                    v124 = v115.intern();
                    v117 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 31753, v117);
                }
                kj.b[20] = v124;
                if (((int)(NativeSupport.raw(31754, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v119 = NativeSupport.newString(stack);
                    v123 = v119.intern();
                    v121 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 31754, v121);
                }
                kj.b[21] = v123;
                return;
            }
        }
        // label LABEL_76:
    }

    // native EA: 0x46ef3bad2920  ((JJ)Ljava/lang/Class;)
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

        v53 = kj.a(arg0);
        v54 = v53;
        if (kj.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= kj.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((kj.b[0] == 0) || (v15 = kj.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((kj.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (kj.class == 0) {
            // goto LABEL_41;
        }
        if (kj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (kj.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, kj.class, kj.c);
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
        if (kj.class == 0) {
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
        if (kj.class == 0) {
            // goto LABEL_41;
        }
        if (kj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, kj.class, kj.b);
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

    // native EA: 0x46ef3bad3100  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bad3580  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (kj.class == 0) {
            // goto LABEL_4;
        }
        if (kj.a == 0) {
            // goto LABEL_4;
        }
        v30 = kj.a(arg0);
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
                if (kj.class == 0) {
                    // goto LABEL_4;
                }
                if (kj.b == 0) {
                    // goto LABEL_4;
                }
                v30 = kj.b(v30);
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

    // native EA: 0x46ef3bad3960  ((JJ)Ljava/lang/reflect/Field;)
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

        if (kj.class == 0) {
            // goto LABEL_4;
        }
        if (kj.a == 0) {
            // goto LABEL_4;
        }
        v150 = kj.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kj.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (kj.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= kj.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (kj.b[0] != 0) {
            v16 = kj.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (kj.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (kj.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < kj.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (kj.c[0] != 0) {
                        v150 = kj.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (kj.c[0] != 0) {
                            v150 = kj.c[0].substring(v151);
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
                            if (kj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kj.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = kj.b(v150);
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
                            if (kj.c[0] != 0) {
                                v150 = kj.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (kj.c[0] != 0) {
                                    v150 = kj.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (kj.c[0] != 0) {
                                        v150 = kj.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = kj.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (kj.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = kj.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (kj.b == 0) {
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
                                                if (kj.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                kj.b[(int)v151] = v124;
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
                                                        if (kj.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (kj.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = kj.b(v150);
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
                                            if (kj.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kj.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31755, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31755, v94);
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
                                                if (((int)(NativeSupport.raw(31756, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31756, v148);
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
                                            if (kj.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kj.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = kj.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (kj.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (kj.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = kj.b(&0x2C4851DF4FBF8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = kj.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (kj.class == 0) {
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
        v108 = kj.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (kj.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = kj.b[0].getKey();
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

    // native EA: 0x46ef3bad5970  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bad60f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (kj.class == 0) {
            // goto LABEL_4;
        }
        if (kj.a == 0) {
            // goto LABEL_4;
        }
        v37 = kj.a(arg0);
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
                if (kj.class == 0) {
                    // goto LABEL_4;
                }
                if (kj.b == 0) {
                    // goto LABEL_4;
                }
                v37 = kj.b(v37);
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

    // native EA: 0x46ef3bad6550  ((JJ)Ljava/lang/reflect/Method;)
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

        if (kj.class == 0) {
            // goto LABEL_4;
        }
        if (kj.a == 0) {
            // goto LABEL_4;
        }
        v315 = kj.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kj.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (kj.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= kj.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((kj.b[0] == 0) || (v16 = kj.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = kj.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (kj.b[0] != 0) {
                v315 = kj.b[0].getKey();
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
        if (kj.class == 0) {
            // goto LABEL_4;
        }
        if (kj.b == 0) {
            // goto LABEL_4;
        }
        v315 = kj.b(v315);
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
                if (kj.class == 0) {
                    // goto LABEL_4;
                }
                if (kj.b == 0) {
                    // goto LABEL_4;
                }
                v315 = kj.b(v315);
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
        if (kj.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (kj.a == 0) {
                // goto LABEL_4;
            }
            v315 = kj.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(31757, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31757, v105);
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
                v315 = kj.b(&0x2C4851DF4FBF8);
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
                            if (kj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kj.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = kj.b(v315);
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
                        if (kj.b == 0) {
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
                        if (kj.b == 0) {
                            // goto LABEL_289;
                        }
                        kj.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31758, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31758, v172);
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
                        if (((int)(NativeSupport.raw(31759, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31759, v197);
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
                        if (kj.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kj.b[0].getName();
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
                        if (kj.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kj.b[0].getName();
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
                                if (((int)(NativeSupport.raw(31760, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31760, v223);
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
                        if (kj.class == 0) {
                            // goto LABEL_4;
                        }
                        if (kj.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = kj.b(&0x2C4851DF4FBF8);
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
            if (kj.class == 0) {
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

    // native EA: 0x46ef3bad9a70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 202) {
            if ((((int)v138) != 67) && (((int)v138) != 102)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 255) || (((int)v138) == 203)) {
            // label LABEL_11:
            if (kj.class == 0) {
                // goto LABEL_22;
            }
            if (kj.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (kj.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, kj.class, kj.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (kj.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, kj.class, kj.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (kj.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, kj.class, kj.a, arg4);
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
                        case 102:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 255:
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
        if (kj.class == 0) {
            // goto LABEL_22;
        }
        if (kj.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, kj.class, kj.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (kj.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, kj.class, kj.b);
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
        if (kj.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, kj.class, kj.a, arg4);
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
                                if (v138 == 201) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 83) {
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
        if (((int)(NativeSupport.raw(31817, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 31817, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31818, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 31818, v110);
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
        if (((int)(NativeSupport.raw(31819, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 31819, v113);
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

    // native EA: 0x46ef3badb890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = kj.a(arg0);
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

    // native EA: 0x46ef3badbf40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kj.class == 0) {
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
        if (kj.class == 0) {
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
        if (((int)(NativeSupport.raw(31795, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31795, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31796, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31796, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31797, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31797, v79);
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
            super.<init>(v86, kj.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3badd0f0  (()V)
    // lift confidence: medium
    private static void _a25b4860824214de2ba78ee156ca0f70() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v49;
            long v51;
            long v58;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.Ej(v120);
            kj.a = v120;
            v13 = kj.a ^ 0x1BB2160F6934;
            v120 = (int)(((kj.a ^ 0x1BB2160F6934) >> 32) >>> 32);
            v120 = 22;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                kj.b = v120;
                v120 = 22;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    kj.c = v120;
                    kj.b();
                    if (((int)(NativeSupport.raw(31798, v119))) == 0) {
                        v49 = Object.lookup();
                        return;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        v123 = v49.findStatic();
                        return;
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v49;
                        v73[1] = "\u00c9";
                        v73[2] = v71;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 31798, v79);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 2;
                    v120 = new String[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(31799, v119))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v81;
                            v108[1] = "\u00c9";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 31799, v114);
                        }
                        v37 = new Object[3];
                        v37[0] = v120;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
