package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/NX
public class NX {

    public static NX z; // La/NX;
    private static int x; // I
    private long[] a; // [J
    private long[] J; // [J
    private boolean[] X; // [Z
    private int[] U; // [I
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public NX(long[] arg0, long[] arg1, boolean[] arg2, int[] arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d5c9260  (()Z)
    // lift confidence: low
    public boolean o() {
            long v8;
            long v13;
            long v14;
            long v19;
            long v20;
            long v22;
            long v24;
            long v31;
            long v36;
            long v42;
            long v45;
            long v47;
            long v48;
            long v53;
            long v55;
            long v59;
            long v61;
            long v67;
            long v68;
            long v72;
            long v73;
            long v77;
            long v79;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v105;
            long v110;
            long v117;
            long v118;

        if (((int)(NativeSupport.raw(73313, v117))) == 0) {
            v22 = Object.lookup();
            return false;
            v24 = new Class[3];
            v24[0] = MethodHandles.Lookup.class;
            v24[1] = String.class;
            v24[2] = MethodType.class;
            v31 = MethodType.methodType();
            v118 = v22.findStatic();
            return false;
            v36 = new Class[2];
            v42 = GetStaticObjectField(Long.class);
            v36[0] = v42;
            v36[1] = Long.TYPE;
            v45 = MethodType.methodType();
            v47 = new Object[3];
            v47[0] = v22;
            v48 = &aBxes[3];
            v47[1] = v48;
            v47[2] = v45;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 73313, v53);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        InternalUtil.invokeSpread();
        // goto LABEL_102;
        v19 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_52;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_102:
        v19 = env;
        if (self.J == 0) {
            // goto LABEL_52;
        }
        v20 = NativeSupport.raw(a1, self, self.J);
        if (v20 != 0) {
            return false;
        }
        v19 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_49;
        // label LABEL_52:
        v55 = NativeSupport.raw(a1);
        // label LABEL_53:
        v59 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v55, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(73314, v117))) == 0) {
                    v77 = Object.lookup();
                    return false;
                    v79 = new Class[3];
                    v79[0] = MethodHandles.Lookup.class;
                    v79[1] = String.class;
                    v79[2] = MethodType.class;
                    v86 = MethodType.methodType();
                    return false;
                    v77.findStatic();
                    return false;
                    v91 = new Class[3];
                    v94 = env;
                    NativeSupport.raw(a1, v91, 0, Object.class);
                    v91[1] = Long.TYPE;
                    v91[2] = Long.TYPE;
                    v102 = MethodType.methodType();
                    v104 = new Object[3];
                    v104[0] = v77;
                    v105 = &aBxes[3];
                    v104[1] = v105;
                    v104[2] = v102;
                    v117 = InternalUtil.invokeMethodHandle();
                    v117 = InternalUtil.spreadOf();
                    v110 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(a1, 73314, v110);
                }
                v61 = new Object[3];
                v61[0] = v55;
                v67 = Long.valueOf();
                v61[1] = v67;
                v68 = Long.valueOf();
                v61[2] = v68;
                v72 = InternalUtil.invokeSpread();
                if (v72 == 0) {
                    return false;
                }
                v73 = env;
                // label LABEL_69:
                NativeSupport.raw(a1, v72);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v73 = env;
        // goto LABEL_69;
        // label LABEL_49:
        v55 = NativeSupport.exceptionOccurred();
        // goto LABEL_53;
    }

    // native EA: 0x46ef3d5ca5d0  ((IIIIII)Z)
    // lift confidence: low
    public boolean i(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v28;
            long v34;
            long v35;
            long v37;
            long v38;
            long v43;
            long v44;
            long v48;
            long v50;
            int v51;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v67;
            long v68;
            long v70;
            byte v71;
            long v73;
            long v75;
            long v77;
            long v80;
            long v81;
            long v87;
            long v91;
            long v98;
            long v103;
            long v111;
            long v114;
            long v116;
            long v117;
            long v122;
            long v124;
            long v125;
            long v131;
            long v132;
            long v133;
            long v138;
            long v139;
            long v143;
            long v145;
            long v148;
            long v151;
            long v156;
            long v160;
            long v166;
            long v169;
            long v171;
            long v172;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            long v204;
            long v206;
            long v209;
            long v213;
            long v215;
            long v220;
            long v221;
            long v226;
            long v228;
            long v232;
            long v233;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v251;
            long v258;
            long v263;
            long v266;
            long v274;
            long v276;
            long v277;
            long v282;
            long v287;
            long v290;
            long v295;
            long v301;
            long v307;
            long v310;
            long v319;
            long v321;
            long v322;
            long v327;
            long v330;
            long v332;
            long v333;
            long v338;
            long v340;
            long v342;
            long v344;
            byte v348;
            long v349;
            long v357;
            long v360;
            long v361;
            long v367;
            long v368;
            long v372;
            long v374;
            long v375;
            long v377;
            long v380;
            long v384;
            long v385;
            long v391;
            long v392;
            long v396;
            long v398;
            long v399;
            long v400;
            byte v404;
            long v406;
            long v414;
            long v415;
            long v421;
            long v422;
            long v426;
            long v428;
            long v429;
            long v431;
            long v432;
            long v435;
            long v442;
            long v444;
            long v449;
            long v450;
            long v455;
            long v458;
            long v461;
            long v463;
            long v464;
            long v469;
            long v475;
            long v476;
            long v479;
            long v483;
            long v485;
            long v490;
            long v491;
            long v496;
            long v498;
            long v502;
            long v504;
            long v505;
            long v510;
            long v512;
            long v519;
            long v521;
            long v526;
            long v527;
            long v532;
            long v534;
            long v538;
            long v540;
            long v541;
            long v546;
            long v549;
            long v555;
            long v556;
            long v561;
            long v563;
            long v570;
            long v575;
            long v578;
            long v587;
            long v589;
            long v590;
            long v595;
            long v597;
            long v600;
            long v602;
            long v609;
            long v614;
            long v617;
            long v625;
            long v627;
            long v628;
            long v635;
            long v637;
            long v638;
            long v640;
            long v642;
            long v645;
            long v650;
            long v652;
            long v654;
            long v663;
            long v664;
            long v665;
            long v668;
            long v669;
            long v670;
            long v671;
            long v675;

        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(73318, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v663 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v148 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v148[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v148[2] = MethodType.class;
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
            v663 = v663.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v160 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v166 = GetStaticObjectField(Long.class);
            v160[0] = v166;
            v160[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v171 = new Object[3];
            v171[0] = v663;
            v172 = &aBxes[3];
            v171[1] = v172;
            v171[2] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v177 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 73318, v177);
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
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (self == 0) {
            v24 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_162:
                v179 = NativeSupport.exceptionOccurred();
                v181 = env;
                if (Pl.class == 0) {
                    // goto LABEL_498;
                }
                if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                    // goto LABEL_574;
                }
                // label LABEL_171:
                if (((int)(NativeSupport.raw(73320, v664))) != 0) {
                    // goto LABEL_172;
                }
                if (Object.class == 0) {
                    // goto LABEL_186;
                }
                if (lookup == 0) {
                    // goto LABEL_186;
                }
                v204 = Object.lookup();
                // goto LABEL_186;
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v206 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                // label LABEL_206:
                v202 = NativeSupport.raw(a1);
                // goto LABEL_207;
                NativeSupport.raw(a1, v206, 2, v209);
                if (methodType == 0) {
                    // goto LABEL_186;
                }
                v213 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                // goto LABEL_186;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_186;
                }
                v215 = env;
                if (self.findStatic == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v645 = NativeSupport.raw(a1, aBxes);
                v204.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                if (Pl.class == 0) {
                    v247 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v220 = env;
                v221 = NativeSupport.raw(a1, 3, Class.class, 0, v645, v213, MethodHandles.Lookup.class);
                v220 = env;
                NativeSupport.raw(a1, v221, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_205:
                    v233 = NativeSupport.exceptionOccurred();
                    // goto LABEL_299;
                }
                v226 = env;
                if (Long.TYPE == 0) {
                    v233 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v221[1] = v228;
                v221[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_205;
                }
                v232 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v220 = env;
                v332 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
                v332[0] = v204;
                v333 = &aBxes[3];
                v332[1] = v333;
                v332[2] = v232;
                v664 = InternalUtil.invokeMethodHandle();
                v664 = InternalUtil.spreadOf();
                v338 = NewGlobalRef(v664);
                v664 = sub_46EF4360ED20(a1, 73320, v338);
                // label LABEL_172:
                v187 = env;
                v188 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                v188[0] = v179;
                v194 = Long.valueOf();
                v188[1] = v194;
                v195 = Long.valueOf();
                v188[2] = v195;
                v199 = InternalUtil.invokeSpread();
                v201 = env;
                if (NativeSupport.hasException()) {
                    v202 = NativeSupport.raw(a1);
                    // label LABEL_207:
                    v185 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_573;
                    }
                    if ((NativeSupport.raw(a1, v202, Pl.class)) == 0) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_209;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v199 != 0) {
                        Throw(v199);
                    } else {
                        v330 = env;
                        if (NullPointerException.class == 0) {
                            v202 = NativeSupport.raw(a1);
                            // goto LABEL_207;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_186:
                v202 = NativeSupport.exceptionOccurred();
                // goto LABEL_207;
                // goto LABEL_206;
                // goto LABEL_205;
                v233 = NativeSupport.raw(a1);
                // label LABEL_299:
                if ((v233 instanceof Pl) == 0) {
                    // goto LABEL_574;
                }
                // label LABEL_209:
                if (((int)(NativeSupport.raw(73324, v664))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v249 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v251 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v251[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v251[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v251[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v258 = MethodType.methodType();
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
                    v249.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v263 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v266 = env;
                    NativeSupport.raw(a1, v263, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v263[1] = Long.TYPE;
                    v263[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v274 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v276 = new Object[3];
                    v276[0] = v249;
                    v277 = &aBxes[3];
                    v276[1] = v277;
                    v276[2] = v274;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v664 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v664 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v282 = NewGlobalRef(v664);
                    // goto LABEL_249;
                }
                // label LABEL_210:
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v236 = new Object[3];
                v236[0] = v233;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v242 = Long.valueOf();
                v236[1] = v242;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v243 = Long.valueOf();
                v236[2] = v243;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v247 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_4;
                }
                if (v247 != 0) {
                    // goto LABEL_220;
                }
                // label LABEL_284:
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // label LABEL_285:
                // goto LABEL_4;
            }
        }
        if (NX.class == 0) {
            // label LABEL_167:
            v183 = NativeSupport.exceptionOccurred();
            // label LABEL_169:
            v185 = env;
            if (Pl.class == 0) {
                // goto LABEL_573;
            }
            if ((NativeSupport.raw(a1, v183, Pl.class)) == 0) {
                // goto LABEL_574;
            }
            // goto LABEL_171;
        }
        v24 = env;
        if (self.J == 0) {
            // label LABEL_168:
            v183 = NativeSupport.raw(a1);
            // goto LABEL_169;
        }
        v25 = NativeSupport.raw(a1, self, self.J);
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (v25 == 0) {
            v24 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_167;
            // goto LABEL_168;
        }
        if (v22 != 0) {
            if (v25.length == 0) {
                // goto LABEL_4;
            }
        }
        v663 = arg3;
        if (((int)(NativeSupport.raw(73325, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v665 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v287 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v290 = env;
            NativeSupport.raw(a1, v287, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v287[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v287[2] = MethodType.class;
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
            v668 = v665.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v301 = new Class[5];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v307 = GetStaticObjectField(Integer.class);
            v301[0] = v307;
            v301[1] = Integer.TYPE;
            v310 = env;
            NativeSupport.raw(a1, v301, 2, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v301[3] = Long.TYPE;
            v301[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v319 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v321 = new Object[3];
            v321[0] = v665;
            v322 = &aBxes[3];
            v321[1] = v322;
            v321[2] = v319;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v327 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 73325, v327);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v28 = new Object[5];
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        v34 = Integer.valueOf();
        v35 = env;
        NativeSupport.raw(a1, v28, 0, v34);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v37 = Integer.valueOf();
        v28[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v38 = Integer.valueOf();
        v28[2] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v43 = Long.valueOf();
        v28[3] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v44 = Long.valueOf();
        v28[4] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (self.longValue == 0) {
            // goto LABEL_4;
        }
        v668 = v48.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        while (1) {
            v671 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (NX.class == 0) {
                // goto LABEL_4;
            }
            if (self.J == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (self.J == 0) {
                // goto LABEL_284;
            }
            if (0 >= self.J.length) {
                // goto LABEL_4;
            }
            if (v22 != 0) {
                break;
            }
            // label LABEL_61:
            if (self == 0) {
                v65 = env;
                if (NullPointerException.class == 0) {
                    v179 = NativeSupport.raw(a1);
                    v185 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_573;
                    }
                    if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
                        // goto LABEL_574;
                    }
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
            }
            if (NX.class == 0) {
                // goto LABEL_312;
            }
            v67 = env;
            if (self.X == 0) {
                // goto LABEL_313;
            }
            v68 = NativeSupport.raw(a1, self, self.X);
            if (NativeSupport.hasException()) {
                // goto LABEL_312;
            }
            if (v68 == 0) {
                // label LABEL_310:
                v67 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_312:
                    v357 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_313:
                    v357 = NativeSupport.raw(a1);
                }
                v181 = env;
                if (Pl.class == 0) {
                    // goto LABEL_498;
                }
                if ((NativeSupport.raw(a1, v357, Pl.class)) == 0) {
                    // goto LABEL_574;
                }
                // label LABEL_316:
                if (((int)(NativeSupport.raw(73330, v664))) != 0) {
                    // label LABEL_317:
                    v360 = env;
                    if (Object.class == 0) {
                        v179 = NativeSupport.raw(a1);
                        v185 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_573;
                        }
                        if ((NativeSupport.raw(a1, v179, Pl.class)) != 0) {
                            // goto LABEL_370;
                        }
                        // goto LABEL_574;
                    }
                    v361 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v361[0] = v179;
                    v367 = Long.valueOf();
                    v361[1] = v367;
                    v368 = Long.valueOf();
                    v361[2] = v368;
                    v372 = InternalUtil.invokeSpread();
                    v374 = env;
                    if (NativeSupport.hasException()) {
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_332;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v372 != 0) {
                            Throw(v372);
                            // goto LABEL_331;
                        }
                        v635 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_331;
                        v375 = NativeSupport.raw(a1);
                        // label LABEL_332:
                        v181 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_498;
                        }
                        if ((NativeSupport.raw(a1, v375, Pl.class)) != 0) {
                            // goto LABEL_370;
                        }
                        // goto LABEL_574;
                    }
                    // label LABEL_331:
                    v375 = NativeSupport.exceptionOccurred();
                    // goto LABEL_332;
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v377 = Object.lookup();
                // goto LABEL_331;
                v475 = env;
                if (Class.class == 0) {
                    // goto LABEL_528;
                }
                v476 = NativeSupport.raw(a1, 3, Class.class, 0);
                v475 = env;
                // label LABEL_528:
                v375 = NativeSupport.raw(a1);
                // goto LABEL_332;
                NativeSupport.raw(a1, v476, 2, v479);
                if (methodType == 0) {
                    // goto LABEL_331;
                }
                v483 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v485 = env;
                if (self.findStatic == 0) {
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_332;
                }
                v652 = NativeSupport.raw(a1, aBxes);
                v377.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (Pl.class == 0) {
                    // goto LABEL_575;
                }
                v490 = env;
                v491 = NativeSupport.raw(a1, 3, Class.class, 0, v652, v483, MethodHandles.Lookup.class);
                v490 = env;
                NativeSupport.raw(a1, v491, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_455;
                }
                v496 = env;
                if (Long.TYPE == 0) {
                    v510 = NativeSupport.raw(a1);
                    // goto LABEL_594;
                }
                v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v491[1] = v498;
                v491[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_455;
                }
                v502 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_455;
                }
                v490 = env;
                v504 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                v504[0] = v377;
                v505 = &aBxes[3];
                v504[1] = v505;
                v504[2] = v502;
                v664 = InternalUtil.invokeMethodHandle();
                v664 = InternalUtil.spreadOf();
                v640 = NewGlobalRef(v664);
                v664 = sub_46EF4360ED20(a1, 73330, v640);
                // goto LABEL_317;
                // label LABEL_455:
                v510 = NativeSupport.exceptionOccurred();
                // label LABEL_594:
                if ((v510 instanceof Pl) != 0) {
                    // goto LABEL_370;
                }
                // goto LABEL_574;
                v510 = NativeSupport.raw(a1);
                // goto LABEL_594;
            }
            if (v491 >= v68.length) {
                // goto LABEL_310;
            }
            v70 = GetPrimitiveArrayCritical(v68, 0);
            v71 = *(v70 + v491);
            ReleasePrimitiveArrayCritical(v68, v70, 2);
            if ((v22 == 0) || (v71 != 0)) {
                // label LABEL_360:
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return false;
            }
            if (Pl.class == 0) {
                v73 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_367;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
            }
            if (NX.class == 0) {
                // goto LABEL_366;
            }
            v73 = env;
            if (self.a == 0) {
                // goto LABEL_367;
            }
            v75 = NativeSupport.raw(a1, Pl.class, self.a);
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            if (v75 == 0) {
                // label LABEL_364:
                v73 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_366:
                    v349 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_367:
                    v349 = NativeSupport.raw(a1);
                }
                // label LABEL_368:
                v342 = env;
                if ((NativeSupport.raw(a1, v349, Pl.class)) != 0) {
                    // goto LABEL_370;
                }
                if ((v349 instanceof Pl) == 0) {
                    // goto LABEL_574;
                }
                // goto LABEL_544;
                // goto LABEL_429;
            }
            if (v491 >= v75.length) {
                // goto LABEL_364;
            }
            v77 = GetPrimitiveArrayCritical(v75, 0);
            v669 = *(v77 + (8 * v491));
            ReleasePrimitiveArrayCritical(v75, v77, 2);
            if (((int)(NativeSupport.raw(73332, v664))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_366;
                }
                if (lookup == 0) {
                    // goto LABEL_366;
                }
                v670 = Object.lookup();
                // goto LABEL_366;
                v80 = env;
                if (Class.class == 0) {
                    // goto LABEL_306;
                }
                v81 = NativeSupport.raw(a1, 3, Class.class, 0);
                v80 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
                v80 = env;
                if (String.class == 0) {
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, v81, 1, String.class);
                v80 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_306;
                }
                NativeSupport.raw(a1, v81, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_366;
                }
                v87 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                if (NX.class == 0) {
                    // goto LABEL_366;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_366;
                }
                v91 = env;
                if (self.findStatic == 0) {
                    v349 = NativeSupport.raw(a1);
                    // goto LABEL_368;
                }
                NativeSupport.raw(a1, aBxes);
                v670 = v670.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                if (Long.class == 0) {
                    // goto LABEL_366;
                }
                v73 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_367;
                }
                v675 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v80 = env;
                if (Class.class == 0) {
                    // label LABEL_306:
                    v349 = NativeSupport.raw(a1);
                    // goto LABEL_368;
                }
                v98 = NativeSupport.raw(a1, 5, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_366;
                }
                v73 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_367;
                }
                v103 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v98[0] = v103;
                v98[1] = Integer.TYPE;
                v98[2] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_366;
                }
                v73 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_367;
                }
                v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v98[3] = v111;
                v98[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_366;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                v80 = env;
                if (Object.class == 0) {
                    // goto LABEL_306;
                }
                v116 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v87);
                v116[0] = v670;
                v117 = &aBxes[3];
                v116[1] = v117;
                v116[2] = v114;
                if (InternalUtil.class == 0) {
                    // goto LABEL_366;
                }
                // label LABEL_301:
                v340 = NativeSupport.exceptionOccurred();
                // goto LABEL_302;
                v122 = NewGlobalRef(v664);
                v664 = sub_46EF4360ED20(a1, 73332, v122);
            }
            v124 = env;
            if (Object.class == 0) {
                v340 = NativeSupport.raw(a1);
                // label LABEL_302:
                v342 = env;
                if ((NativeSupport.raw(a1, v340, Pl.class)) == 0) {
                    v344 = env;
                    // goto LABEL_305;
                }
                // label LABEL_370:
                if (((int)(NativeSupport.raw(73335, v664))) != 0) {
                    // label LABEL_371:
                    v414 = env;
                    v415 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v415[0] = v340;
                    v421 = Long.valueOf();
                    v415[1] = v421;
                    v422 = Long.valueOf();
                    v415[2] = v422;
                    v426 = InternalUtil.invokeSpread();
                    v428 = env;
                    if (NativeSupport.hasException()) {
                        v429 = NativeSupport.raw(a1);
                        // goto LABEL_542;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v426 != 0) {
                            Throw(v426);
                            // goto LABEL_541;
                        }
                        v597 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_541;
                        v429 = NativeSupport.raw(a1);
                        // label LABEL_542:
                        v185 = env;
                        if ((NativeSupport.raw(a1, v429, Pl.class)) != 0) {
                            // goto LABEL_544;
                        }
                        // label LABEL_574:
                        Throw(v429);
                        // goto LABEL_4;
                        // label LABEL_573:
                        NativeSupport.raw(a1);
                        // goto LABEL_574;
                    }
                    // label LABEL_541:
                    v429 = NativeSupport.exceptionOccurred();
                    // goto LABEL_542;
                    // label LABEL_417:
                    v429 = NativeSupport.raw(a1);
                    // goto LABEL_542;
                }
                if (Object.class == 0) {
                    // goto LABEL_541;
                }
                if (lookup == 0) {
                    // goto LABEL_541;
                }
                v431 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                // goto LABEL_541;
                v414 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v435 = NativeSupport.raw(a1, 3, Class.class, 0);
                v414 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v435, 0, MethodHandles.Lookup.class);
                v414 = env;
                if (String.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v435, 1, String.class);
                v414 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v435, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_541;
                }
                v442 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                // goto LABEL_541;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_385;
                }
                v444 = env;
                if (self.findStatic != 0) {
                    v650 = NativeSupport.raw(a1, aBxes);
                    v431.findStatic();
                    v449 = env;
                    if (Class.class == 0) {
                        // goto LABEL_579;
                    }
                    v450 = NativeSupport.raw(a1, 3, Class.class, 0, v650, v442, MethodHandles.Lookup.class);
                    v449 = env;
                    if (Object.class == 0) {
                        // goto LABEL_579;
                    }
                    NativeSupport.raw(a1, v450, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_416;
                    }
                    v455 = env;
                    if (Long.TYPE == 0) {
                        v469 = NativeSupport.raw(a1);
                        // goto LABEL_580;
                    }
                    v458 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v450[1] = v458;
                    v450[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_416;
                    }
                    v461 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    v449 = env;
                    if (Object.class != 0) {
                        v463 = NativeSupport.raw(a1, 3, Object.class, 0, v450);
                        v463[0] = v431;
                        v464 = &aBxes[3];
                        v463[1] = v464;
                        v463[2] = v461;
                        v664 = InternalUtil.invokeMethodHandle();
                        v664 = InternalUtil.spreadOf();
                        v638 = NewGlobalRef(v664);
                        v664 = sub_46EF4360ED20(a1, 73335, v638);
                        // goto LABEL_371;
                        // label LABEL_416:
                        v469 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_579:
                        v469 = NativeSupport.raw(a1);
                    }
                    // label LABEL_580:
                    v344 = env;
                    // label LABEL_305:
                    v348 = NativeSupport.raw(a1, v469, Pl.class);
                    // label LABEL_388:
                    if (v348 == 0) {
                        // goto LABEL_574;
                    }
                    // label LABEL_544:
                    if (((int)(NativeSupport.raw(73338, v664))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v600 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v602 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v602[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v602[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v602[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v609 = MethodType.methodType();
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
                        v600.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v614 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v617 = env;
                        NativeSupport.raw(a1, v614, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v614[1] = Long.TYPE;
                        v614[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v625 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v627 = new Object[3];
                        v627[0] = v600;
                        v628 = &aBxes[3];
                        v627[1] = v628;
                        v627[2] = v625;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v664 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v664 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v282 = NewGlobalRef(v664);
                        // label LABEL_249:
                        v664 = sub_46EF4360ED20(a1, 73338, v282);
                    }
                    // goto LABEL_210;
                    // label LABEL_575:
                    v247 = NativeSupport.exceptionOccurred();
                    // label LABEL_220:
                    Throw(v247);
                    // goto LABEL_4;
                    // label LABEL_385:
                    v432 = NativeSupport.exceptionOccurred();
                } else {
                    v432 = NativeSupport.raw(a1);
                }
                v181 = env;
                if (Pl.class == 0) {
                    // goto LABEL_498;
                }
                v348 = NativeSupport.raw(a1, v432, Pl.class);
                // goto LABEL_388;
                // label LABEL_429:
                NativeSupport.raw(a1);
                // goto LABEL_574;
            }
            v125 = NativeSupport.raw(a1, 5, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_301;
            }
            if (Integer.class == 0) {
                // goto LABEL_301;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_301;
            }
            v131 = Integer.valueOf();
            v125[0] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v132 = Integer.valueOf();
            v125[1] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v133 = Integer.valueOf();
            v125[2] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_301;
            }
            v138 = Long.valueOf();
            v125[3] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v139 = Long.valueOf();
            v125[4] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_301;
            }
            v143 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (self.longValue == 0) {
                // goto LABEL_301;
            }
            v145 = v143.longValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (v669 == v145) {
                // goto LABEL_360;
            }
            // label LABEL_130:
            if (((int)v671) >= 0xFF) {
            } else {
                v51 = v671 + 1;
            }
            v50 = Long.TYPE + 1;
        }
        if (v614 == 0) {
            v57 = env;
            if (NullPointerException.class == 0) {
                v179 = NativeSupport.raw(a1);
                v342 = env;
                if (Pl.class == 0) {
                    // goto LABEL_429;
                }
                if ((NativeSupport.raw(a1, v179, Pl.class)) != 0) {
                    // goto LABEL_342;
                }
                if ((v179 instanceof Pl) == 0) {
                    // goto LABEL_574;
                }
                // goto LABEL_485;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_338;
            }
        }
        if (NX.class == 0) {
            // goto LABEL_338;
        }
        v59 = env;
        if (self.J == 0) {
            // goto LABEL_339;
        }
        v60 = NativeSupport.raw(a1, v614, self.J);
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        if (v60 == 0) {
            // goto LABEL_336;
        }
        if (Long.TYPE < v60.length) {
            v62 = GetPrimitiveArrayCritical(v60, 0);
            v63 = *(v62 + (8 * Long.TYPE));
            ReleasePrimitiveArrayCritical(v60, v62, 2);
            if (v63 != v668) {
                // goto LABEL_130;
            }
            // goto LABEL_61;
        }
        // label LABEL_336:
        v59 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_338:
            v380 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_339:
            v380 = NativeSupport.raw(a1);
        }
        v342 = env;
        if (Pl.class == 0) {
            // goto LABEL_429;
        }
        if ((NativeSupport.raw(a1, v380, Pl.class)) != 0) {
            // label LABEL_342:
            if (((int)(NativeSupport.raw(73327, v664))) != 0) {
                // goto LABEL_343;
            }
            if (Object.class == 0) {
                // goto LABEL_359;
            }
            if (lookup == 0) {
                // goto LABEL_359;
            }
            v406 = Object.lookup();
            // goto LABEL_359;
            v384 = env;
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v512 = NativeSupport.raw(a1, 3, Class.class, 0);
            v384 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            NativeSupport.raw(a1, v512, 0, MethodHandles.Lookup.class);
            v384 = env;
            if (String.class == 0) {
                // goto LABEL_481;
            }
            NativeSupport.raw(a1, v512, 1, String.class);
            v384 = env;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            NativeSupport.raw(a1, v512, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_359;
            }
            v519 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            // goto LABEL_359;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            v521 = env;
            if (self.findStatic == 0) {
                v399 = NativeSupport.raw(a1);
                // goto LABEL_482;
            }
            v654 = NativeSupport.raw(a1, aBxes);
            v406.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (Pl.class == 0) {
                // goto LABEL_575;
            }
            v526 = env;
            if (Class.class == 0) {
                // goto LABEL_588;
            }
            v527 = NativeSupport.raw(a1, 3, Class.class, 0, v654, v519, MethodHandles.Lookup.class);
            v526 = env;
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            NativeSupport.raw(a1, v527, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_480;
            }
            v532 = env;
            if (Long.TYPE != 0) {
                v534 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v527[1] = v534;
                v527[2] = Long.TYPE;
                if ((MethodType.class == 0) || (, v538 = MethodType.methodType(), NativeSupport.hasException())) {
                    // label LABEL_480:
                } else {
                    v526 = env;
                    v540 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
                    v540[0] = v406;
                    v541 = &aBxes[3];
                    v540[1] = v541;
                    v540[2] = v538;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_480;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_480;
                    }
                    v664 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_480;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_480;
                    }
                    v664 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_480;
                    }
                    v642 = NewGlobalRef(v664);
                    v664 = sub_46EF4360ED20(a1, 73327, v642);
                    // label LABEL_343:
                    v384 = env;
                    v385 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v385[0] = v380;
                    v391 = Long.valueOf();
                    v385[1] = v391;
                    v392 = Long.valueOf();
                    v385[2] = v392;
                    v396 = InternalUtil.invokeSpread();
                    v398 = env;
                    if (NativeSupport.hasException()) {
                        v399 = NativeSupport.raw(a1);
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v396 != 0) {
                            Throw(v396);
                            // goto LABEL_359;
                        }
                        v637 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_359;
                        v399 = NativeSupport.raw(a1);
                        // label LABEL_482:
                        v181 = env;
                        v404 = NativeSupport.raw(a1, v399, Pl.class);
                        // goto LABEL_484;
                        // label LABEL_498:
                        NativeSupport.raw(a1);
                        // goto LABEL_574;
                    }
                    // label LABEL_359:
                    v399 = NativeSupport.exceptionOccurred();
                    // goto LABEL_482;
                    // label LABEL_481:
                    v399 = NativeSupport.raw(a1);
                    // goto LABEL_482;
                    // label LABEL_588:
                    v546 = NativeSupport.raw(a1);
                }
            } else {
                v546 = NativeSupport.raw(a1);
            }
            v400 = env;
        } else {
            v400 = env;
        }
        v404 = NativeSupport.raw(a1, v546, Pl.class);
        // label LABEL_484:
        if (v404 == 0) {
            // goto LABEL_574;
        }
        // label LABEL_485:
        if (((int)(NativeSupport.raw(73329, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v561 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v563 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v563[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v563[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v563[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v570 = MethodType.methodType();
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
            v663 = v561.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v575 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v578 = env;
            NativeSupport.raw(a1, v575, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v575[1] = Long.TYPE;
            v575[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v587 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v589 = new Object[3];
            v589[0] = v561;
            v590 = &aBxes[3];
            v589[1] = v590;
            v589[2] = v587;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v595 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 73329, v595);
        }
        v549 = new Object[3];
        v549[0] = v546;
        v555 = Long.valueOf();
        v549[1] = v555;
        v556 = Long.valueOf();
        v549[2] = v556;
        v247 = InternalUtil.invokeSpread();
        if (v247 != 0) {
            // goto LABEL_220;
        }
        if (NullPointerException.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_285;
        // label LABEL_4:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d5d11e0  ((La/wX;La/wX;I)La/NX;)
    // lift confidence: low
    public NX a(wX arg0, wX arg1, int arg2) {
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v48;
            long v52;
            long v57;
            long v62;
            long v63;
            long v66;
            long v69;
            long v75;
            long v86;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v110;
            long v119;
            long v125;
            long v127;
            long v131;
            long v137;
            long v138;
            long v140;
            long v141;
            long v142;
            long v144;

        v138 = Objects.requireNonNull(arg0);
        v138 = Objects.requireNonNull(arg1);
        if (((int)(NativeSupport.raw(73319, v137))) == 0) {
            v66 = Object.lookup();
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            v141 = v66.findStatic();
            v144 = GetStaticObjectField(Long.class);
            v86 = new Class[3];
            v86[0] = Object.class;
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v66;
            v93[1] = "\u00e4";
            v93[2] = v91;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 73319, v99);
        }
        v18 = new Object[3];
        v18[0] = arg0;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(73322, v137))) == 0) {
            v101 = Object.lookup();
            return null;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v110 = MethodType.methodType();
            return null;
            v142 = v101.findStatic();
            v119 = new Class[3];
            v119[0] = Object.class;
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v101;
            v127[1] = "\u00e4";
            v127[2] = v125;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 73322, v131);
        }
        v31 = new Object[3];
        v31[0] = arg1;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        v140 = 4;
        v48 = Integer.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_112;
        }
        arg2[0] = /*value unresolved*/ null;
        v52 = Long.valueOf(NX.b ^ 0x5C8BFDC4FD7D);
        // [invalid target] NX.b ^ 0x5C8BFDC4FD7D[0] = /*value unresolved*/ null;
        v57 = Boolean.valueOf(0);
        if (0 == 0) {
            // label LABEL_112:
            return null;
        }
        0[0] = /*value unresolved*/ null;
        v62 = Long.valueOf(v41.longValue());
        v41.longValue()[0] = /*value unresolved*/ null;
        v63 = Long.valueOf(v28.longValue());
        v28.longValue()[0] = /*value unresolved*/ null;
        v138 = self.e(v28.longValue());
        return null;
        // goto LABEL_112;
    }

    // native EA: 0x46ef3d5d2d00  ((La/wX;I)La/NX;)
    // lift confidence: low
    public NX Q(wX arg0, int arg1) {
            long v16;
            long v21;
            long v22;
            long v26;
            long v33;
            long v37;
            long v42;
            long v47;
            long v48;
            long v51;
            long v53;
            long v60;
            long v69;
            long v75;
            long v77;
            long v83;
            long v88;
            long v90;
            Object[] v91 = new Object[11];

        v88 = Objects.requireNonNull(arg0);
        if (((int)(NativeSupport.raw(73328, stack))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            return null;
            v69 = new Class[3];
            v69[0] = Object.class;
            v69[1] = Long.TYPE;
            v69[2] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v51;
            v77[1] = "\u00e4";
            v77[2] = v75;
            v83 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v16 = new Object[3];
        v16[0] = arg0;
        v21 = Long.valueOf();
        v16[1] = v21;
        v22 = Long.valueOf();
        v16[2] = v22;
        v26 = InternalUtil.invokeSpread();
        v90 = 4;
        v33 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_73;
        }
        arg1[0] = /*value unresolved*/ null;
        v37 = Long.valueOf(NX.b ^ 0x5C8BFDC4FD7D);
        // [invalid target] NX.b ^ 0x5C8BFDC4FD7D[0] = /*value unresolved*/ null;
        v42 = Boolean.valueOf(1);
        if (1 == 0) {
            // label LABEL_73:
            return null;
        }
        1[0] = /*value unresolved*/ null;
        v47 = Long.valueOf(v26.longValue());
        v26.longValue()[0] = /*value unresolved*/ null;
        v48 = Long.valueOf(0);
        0[0] = /*value unresolved*/ null;
        v88 = self.e(0);
        return null;
        // goto LABEL_73;
    }

    // native EA: 0x46ef3d5d3da0  ((I)La/NX;)
    // lift confidence: low
    public NX J(int arg0) {
        Object[] stack = new Object[256];
            long v12;
            long v17;
            long v18;
            long v22;
            long v23;
            long v24;
            int v28;
            int v30;
            long v33;
            long v35;
            long v38;
            long v43;
            long v49;
            long v55;
            long v58;
            long v60;
            long v61;
            long v66;
            int v67;
            long v73;
            int v79;
            long v81;
            long v85;
            long v89;
            long v93;
            int v95;
            long v101;
            long v103;
            long v110;
            long v118;
            long v125;
            long v127;
            long v133;
            long v135;
            long v139;
            long v143;
            long v147;
            int v149;
            int v150;
            long v155;
            long v157;
            long v158;
            long v165;
            long v167;
            long v172;
            long v175;
            long v180;
            long v182;
            long v184;
            long v190;
            long v192;
            long v196;
            long v200;
            long v207;
            long v209;
            long v216;
            long v224;
            long v231;
            long v233;
            long v239;
            long v241;
            long v245;
            long v249;
            long v253;
            long v258;
            long v259;
            long v263;
            long v267;
            long v271;
            long v274;
            long v276;
            long v279;
            long v284;
            long v294;
            long v302;
            long v304;
            long v310;
            long v312;
            long v313;
            long v315;
            long v321;
            long v325;
            long v330;
            long v333;
            long v339;
            long v341;
            long v343;
            long v349;
            long v352;
            long v354;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v375;
            long v380;
            long v383;
            long v392;
            long v394;
            long v395;
            long v400;
            long v402;
            long v405;
            long v410;
            long v411;
            long v415;
            long v416;
            long v418;
            long v420;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            int v428;
            long v429;
            int v430;
            int i;
            long v435;
            long v439;
            long v441;
            long v445;
            long v452;
            long v459;
            long v466;
            long v473;
            long v475;
            long v482;
            long v487;
            long v490;
            long v499;
            long v501;
            long v502;
            long v507;
            long v517;
            long v519;
            long v522;
            long v523;
            long v529;
            long v530;
            long v534;
            long v539;
            long v541;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v569;
            long v576;
            long v582;
            long v583;
            byte v584;
            long v586;
            long v587;
            long v593;
            long v600;
            long v602;
            long v608;
            long v609;
            long v614;
            long v616;
            long v619;
            long v621;
            long v622;
            long v627;
            long v630;
            long v631;
            long v637;
            long v638;
            long v642;
            long v644;
            long v646;
            long v653;
            long v655;
            long v661;
            long v662;
            long v667;
            long v669;
            long v672;
            long v674;
            long v675;
            long v680;
            long v681;
            long v683;
            long v686;
            long v688;
            long v691;
            long v702;
            long v704;
            Object[] v709 = new Object[4];
            long v710;
            Object[] v711 = new Object[2];
            int v726;
            long v727;
            long v729;
            long v730;
            long v731;
            long v732;
            byte v733;
            long v735;
            long v736;
            long v737;
            long v738;
            Object[] v739 = new Object[3];
            long v740;
            long v743;

        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.b == 0) {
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
        if (self.U == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // goto LABEL_479;
        }
        v731 = self.U.length;
        v729 = NX.b ^ 0x378A05B73531;
        if (((int)(NativeSupport.raw(73334, v743))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v33 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v35 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v35[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v35[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v43 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NX.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v736 = v33.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v49 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Object[3];
            v60[0] = v33;
            v61 = &aBxes[3];
            v60[1] = v61;
            v60[2] = v58;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v743 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v743 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v66 = NewGlobalRef(v743);
            v743 = sub_46EF4360ED20(a1, 73334, v66);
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
        if (((int)v731) > 0) {
            v735 = v731;
            while (1) {
                v737 = 0;
                if (self.U == 0) {
                    // goto LABEL_479;
                }
                if ((((int)0) >= self.U.length) || (((int)0) < 0)) {
                    break;
                }
                v73 = GetPrimitiveArrayCritical(self.U, 0);
                ReleasePrimitiveArrayCritical(self.U, v73, 2);
                if (v22 == 0) {
                    // goto LABEL_64;
                }
                LOBYTE(v736) = ((int)(*(v73 + (4 * ((int)0))))) > arg0;
                if (0 < 0xFF) {
                    v67 = 0 + 1;
        }
                v30 = ((int)v736) + ((int)v737);
                if (((int)v731) == 0) {
                    // goto LABEL_62;
                }
            }
            // label LABEL_447:
            // label LABEL_480:
            // goto LABEL_4;
        }
        v23 = ++v28;
        v24 = 0;
        // label LABEL_62:
        // label LABEL_64:
        v731 = v24;
        v736 = 0;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // label LABEL_479:
            // goto LABEL_480;
        }
        v79 = jni_558(a1);
        if (v23 == 0) {
            // label LABEL_227:
            if (0 == 0) {
                return null;
            }
            // label LABEL_228:
            PopLocalFrame();
            return null;
        }
        v735 = v79;
        if (((int)(jni_558(a1))) == v79) {
            if (((int)(NativeSupport.raw(73342, v743))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v274 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v276 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v279 = env;
                NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v276[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v276[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v284 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NX.class == 0) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v274.findStatic();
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
                v294 = new Class[2];
                v294[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v294[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v302 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v304 = new Object[3];
                v304[0] = v274;
                v304[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v304[2] = v302;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v743 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v743 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v310 = NewGlobalRef(v743);
                v743 = sub_46EF4360ED20(a1, 73342, v310);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v81 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v85 = Integer.valueOf();
            v81[0] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v89 = Long.valueOf();
            v81[1] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v93 = InternalUtil.invokeSpread();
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
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(73343, v743))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_278;
            }
            if (lookup == 0) {
                // goto LABEL_278;
            }
            v312 = Object.lookup();
            // goto LABEL_278;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v258 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
            v258 = env;
            if (String.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v315, 1, String.class);
            v258 = env;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v315, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_278;
            }
            v321 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NX.class == 0) {
                // goto LABEL_278;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v325 = env;
            if (self.findStatic == 0) {
                v313 = NativeSupport.raw(a1);
                // goto LABEL_305;
            }
            NativeSupport.raw(a1, "a");
            v312.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (Integer.class == 0) {
                // goto LABEL_278;
            }
            v330 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_350;
            }
            v730 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v333 = NativeSupport.raw(a1, 2, Class.class, 0);
            v333[0] = Integer.TYPE;
            if (Long.class == 0) {
                // label LABEL_278:
                v313 = NativeSupport.exceptionOccurred();
                // label LABEL_305:
                v352 = env;
                if (Pl.class == 0) {
                    // goto LABEL_366;
                }
                if ((NativeSupport.raw(a1, v313, Pl.class)) == 0) {
                    // goto LABEL_367;
                }
                if (((int)(NativeSupport.raw(73344, v743))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v366 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v368 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v368[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v368[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v368[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v375 = MethodType.methodType();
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
                    v366.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v380 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v383 = env;
                    NativeSupport.raw(a1, v380, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v380[1] = Long.TYPE;
                    v380[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v392 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v394 = new Object[3];
                    v394[0] = v366;
                    v395 = &aBxes[3];
                    v394[1] = v395;
                    v394[2] = v392;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v743 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v743 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v400 = NewGlobalRef(v743);
                    v743 = sub_46EF4360ED20(a1, 73344, v400);
                }
                v354 = new Object[3];
                v354[0] = v313;
                v359 = Long.valueOf();
                v354[1] = v359;
                v360 = Long.valueOf();
                v354[2] = v360;
                v364 = InternalUtil.invokeSpread();
                if (v364 != 0) {
                    Throw();
        }
                // label LABEL_4:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return null;
            }
            v330 = env;
            if (Long.TYPE == 0) {
                // label LABEL_350:
                v313 = NativeSupport.raw(a1);
                // goto LABEL_305;
            }
            v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v333[1] = v339;
            if (MethodType.class == 0) {
                // goto LABEL_278;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v258 = env;
            if (Object.class == 0) {
                // label LABEL_304:
                v313 = NativeSupport.raw(a1);
                // goto LABEL_305;
            }
            v343 = NativeSupport.raw(a1, 3, Object.class, 0, v333, v321);
            v343[0] = v312;
            v343[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v343[2] = v341;
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_278;
            }
            v743 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_278;
            }
            v743 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v349 = NewGlobalRef(v743);
            v743 = sub_46EF4360ED20(a1, 73343, v349);
        }
        v258 = env;
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        v259 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_278;
        }
        if (Integer.class == 0) {
            // goto LABEL_278;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_278;
        }
        v263 = Integer.valueOf();
        v259[0] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_278;
        }
        v267 = Long.valueOf();
        v259[1] = v267;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_278;
        }
        v271 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (Integer.class == 0) {
            // goto LABEL_278;
        }
        if (self.intValue == 0) {
            // goto LABEL_278;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        // label LABEL_85:
        v95 = ((int)v364) ^ ((int)(v271.intValue()));
        v732 = v380 ^ 0x298295F3C18A6F1F;
        v730 = v380 ^ 0x48B7544ADED88462;
        while (1) {
            v738 = v731;
            if (((int)(NativeSupport.raw(73368, v743))) == 0) {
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
                v727 = v101.findStatic();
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
                v118 = new Class[2];
                v118[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v118[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v125 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v127 = new Object[3];
                v127[0] = v101;
                v127[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v127[2] = v125;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v743 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v743 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v743);
                v743 = sub_46EF4360ED20(a1, 73368, v133);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v135 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v139 = Integer.valueOf();
            v135[0] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v143 = Long.valueOf();
            v135[1] = v143;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v147 = InternalUtil.invokeSpread();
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
            v149 = ((int)(v95 ^ v735)) ^ ((int)(v147.intValue()));
            if (((int)v738) >= 0xFF) {
                v149 = (int)(v147.intValue());
            } else {
                v150 = v738 + 1;
            }
            v735 = v150;
            if (v149 != 2) {
                break;
            }
            if (v23 == 0) {
                // label LABEL_483:
                if (NX.class == 0) {
                    // goto LABEL_4;
                }
                if (NX.z == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_486;
            }
            v731 = NX.z;
            if (((int)NX.z) != 0) {
                if (((int)(NativeSupport.raw(73349, v743))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_351;
                    }
                    if (lookup == 0) {
                        // goto LABEL_351;
                    }
                    v155 = Object.lookup();
                    // goto LABEL_351;
                    v157 = env;
                    if (Class.class == 0) {
                        // goto LABEL_476;
                    }
                    v158 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v157 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_476;
                    }
                    NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
                    v157 = env;
                    if (String.class == 0) {
                        // goto LABEL_476;
                    }
                    NativeSupport.raw(a1, v158, 1, String.class);
                    v157 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_476;
                    }
                    NativeSupport.raw(a1, v158, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_351;
                    }
                    v165 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    // goto LABEL_351;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_351;
                    }
                    v167 = env;
                    if (self.findStatic == 0) {
                        v402 = NativeSupport.raw(a1);
                        // label LABEL_352:
                        v352 = env;
                        if ((NativeSupport.raw(a1, v402, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(73352, v743))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v473 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v475 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v475[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v475[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v475[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v482 = MethodType.methodType();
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
                                v473.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v487 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v490 = env;
                                NativeSupport.raw(a1, v487, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v487[1] = Long.TYPE;
                                v487[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v499 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v501 = new Object[3];
                                v501[0] = v473;
                                v502 = &aBxes[3];
                                v501[1] = v502;
                                v501[2] = v499;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v743 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v743 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v507 = NewGlobalRef(v743);
                                // label LABEL_549:
                                v743 = sub_46EF4360ED20(a1, 73352, v507);
                            }
                            // label LABEL_355:
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v405 = new Object[3];
                            v405[0] = v402;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v410 = Long.valueOf();
                            v405[1] = v410;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v411 = Long.valueOf();
                            v405[2] = v411;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v415 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v415 != 0) {
                                Throw();
                                // goto LABEL_4;
                            }
                            // goto LABEL_479;
                        }
                        // label LABEL_367:
                        Throw(v402);
                        // goto LABEL_4;
                        // label LABEL_366:
                        NativeSupport.raw(a1);
                        // goto LABEL_367;
                    }
                    NativeSupport.raw(a1, "a");
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_351;
                    }
                    v172 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_493;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v157 = env;
                    if (Class.class == 0) {
                        // label LABEL_476:
                        v402 = NativeSupport.raw(a1);
                        // goto LABEL_352;
                    }
                    v175 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v175[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_351;
                    }
                    v172 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_493:
                        v402 = NativeSupport.raw(a1);
                        // goto LABEL_352;
                    }
                    v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v175[1] = v180;
                    if (MethodType.class == 0) {
                        // goto LABEL_351;
                    }
                    v182 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    v157 = env;
                    if (Object.class == 0) {
                        // goto LABEL_476;
                    }
                    v184 = NativeSupport.raw(a1, 3, Object.class, 0, v175, v165);
                    v184[0] = v155;
                    v184[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v184[2] = v182;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_351;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_351;
                    }
                    v743 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_351;
                    }
                    v743 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    v190 = NewGlobalRef(v743);
                    v743 = sub_46EF4360ED20(a1, 73349, v190);
                }
                v157 = env;
                if (Object.class == 0) {
                    // goto LABEL_476;
                }
                v192 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_351;
                }
                if (Integer.class == 0) {
                    // goto LABEL_351;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_351;
                }
                v196 = Integer.valueOf();
                v192[0] = v196;
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                if (Long.class == 0) {
                    // goto LABEL_351;
                }
                if (Long.class == 0) {
                    // goto LABEL_351;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_351;
                }
                v200 = Long.valueOf();
                v192[1] = v200;
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                // label LABEL_351:
                v402 = NativeSupport.exceptionOccurred();
                // goto LABEL_352;
            } else {
                if (((int)(NativeSupport.raw(73347, v743))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v207 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v209 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v209[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v209[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v209[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v216 = MethodType.methodType();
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
                    v727 = v207.findStatic();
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
                    v224 = new Class[2];
                    v224[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v224[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v231 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v233 = new Object[3];
                    v233[0] = v207;
                    v233[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                    v233[2] = v231;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v743 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v743 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v239 = NewGlobalRef(v743);
                    v743 = sub_46EF4360ED20(a1, 73347, v239);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v241 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_4;
                }
                v245 = Integer.valueOf();
                v241[0] = v245;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v249 = Long.valueOf();
                v241[1] = v249;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v253 = InternalUtil.invokeSpread();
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
            }
            v95 = ((int)0) ^ ((int)(v253.intValue()));
        }
        if (v149 == 3) {
            // goto LABEL_483;
        }
        if (v149 == 1) {
            // goto LABEL_227;
        }
        if (v149 != 0) {
            // goto LABEL_479;
        }
        if (((int)v736) < 0) {
            sub_46EF43746ED0(stack, (int)v736);
            if (v709[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        v416 = new long[(int)v736];
        if (v416 == 0) {
            // goto LABEL_4;
        }
        v418 = new long[0];
        if (v418 == 0) {
            // goto LABEL_4;
        }
        v420 = new boolean[0];
        if (v420 == 0) {
            // goto LABEL_4;
        }
        v422 = new int[0];
        if (v422 == 0) {
            // goto LABEL_4;
        }
        // [for] for ( i = 0; ; ++i )   {     LODWORD(v731) = v428;     v735 = v423;     v736 = v426;     v737 = v425;     v738 = v424;     LODWORD(v739[0]) = i;     v739[1] = v429;     if ( v429 == 0 )     {       v4
        v731 = v735;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // goto LABEL_479;
        }
        if (((int)i) >= ((int)(jni_558(a1)))) {
            break;
        }
        if (v487 == 0) {
            // goto LABEL_487;
        }
        if (self == 0) {
            v435 = env;
            if (NullPointerException.class == 0) {
                v517 = NativeSupport.raw(a1);
                v519 = env;
                if (Pl.class == 0) {
                    // goto LABEL_573;
                }
                if ((NativeSupport.raw(a1, v517, Pl.class)) == 0) {
                    if ((v517 instanceof Pl) == 0) {
                        // goto LABEL_665;
                    }
                    // goto LABEL_604;
                }
                // label LABEL_497:
                if (((int)(NativeSupport.raw(73357, v743))) != 0) {
                    // label LABEL_498:
                    v522 = env;
                    v523 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v523[0] = v517;
                    v529 = Long.valueOf();
                    v523[1] = v529;
                    v530 = Long.valueOf();
                    v523[2] = v530;
                    v534 = InternalUtil.invokeSpread();
                    if (v534 != 0) {
                        Throw();
                        // goto LABEL_563;
                    }
                    v683 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_563;
                    v587 = NativeSupport.raw(a1);
                    // label LABEL_601:
                    v541 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_664;
                    }
                    v584 = NativeSupport.raw(a1, v587, Pl.class);
                    // goto LABEL_603;
                    // label LABEL_563:
                    v587 = NativeSupport.exceptionOccurred();
                    // goto LABEL_601;
                    // label LABEL_600:
                    v587 = NativeSupport.raw(a1);
                    // goto LABEL_601;
                }
                if (Object.class == 0) {
                    // goto LABEL_563;
                }
                if (lookup == 0) {
                    // goto LABEL_563;
                }
                v586 = Object.lookup();
                // goto LABEL_563;
                v522 = env;
                if (Class.class == 0) {
                    // goto LABEL_600;
                }
                v593 = NativeSupport.raw(a1, 3, Class.class, 0);
                v522 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_600;
                }
                NativeSupport.raw(a1, v593, 0, MethodHandles.Lookup.class);
                v522 = env;
                if (String.class == 0) {
                    // goto LABEL_600;
                }
                NativeSupport.raw(a1, v593, 1, String.class);
                v522 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_600;
                }
                NativeSupport.raw(a1, v593, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_563;
                }
                v600 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_563;
                }
                // goto LABEL_563;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_563;
                }
                v602 = env;
                if (self.findStatic == 0) {
                    v587 = NativeSupport.raw(a1);
                    // goto LABEL_601;
                }
                v702 = NativeSupport.raw(a1, aBxes);
                v738 = v586.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_563;
                }
                if (Pl.class == 0) {
                    // goto LABEL_650;
                }
                v608 = env;
                v609 = NativeSupport.raw(a1, 3, Class.class, 0, v702, v600);
                v608 = env;
                NativeSupport.raw(a1, v609, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_599;
                }
                v614 = env;
                if (Long.TYPE == 0) {
                    v627 = NativeSupport.raw(a1);
                    // goto LABEL_655;
                }
                v616 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v609[1] = v616;
                v609[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_599;
                }
                v619 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_599;
                }
                v608 = env;
                v621 = NativeSupport.raw(a1, 3, Object.class, 0, v609);
                v621[0] = v586;
                v622 = &aBxes[3];
                v621[1] = v622;
                v621[2] = v619;
                v743 = InternalUtil.invokeMethodHandle();
                v743 = InternalUtil.spreadOf();
                v686 = NewGlobalRef(v743);
                v743 = sub_46EF4360ED20(a1, 73357, v686);
                // goto LABEL_498;
                // label LABEL_599:
                v627 = NativeSupport.exceptionOccurred();
                // label LABEL_655:
                if ((v627 instanceof Pl) != 0) {
                    // goto LABEL_605;
                }
                // goto LABEL_670;
                v627 = NativeSupport.raw(a1);
                // goto LABEL_655;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_495;
            }
        }
        // label LABEL_495:
        v517 = NativeSupport.exceptionOccurred();
        v519 = env;
        if ((NativeSupport.raw(a1, v517, Pl.class)) != 0) {
            // goto LABEL_497;
        }
        v584 = v517 instanceof Pl;
        // label LABEL_603:
        if (v584 == 0) {
            // goto LABEL_665;
        }
        // label LABEL_604:
        // label LABEL_605:
        if (((int)(NativeSupport.raw(73363, v743))) != 0) {
            // label LABEL_606:
            v630 = env;
            v631 = NativeSupport.raw(a1, 3, Object.class, 0);
            v631[0] = v517;
            v637 = Long.valueOf();
            v631[1] = v637;
            v638 = Long.valueOf();
            v631[2] = v638;
            v642 = InternalUtil.invokeSpread();
            if (v642 != 0) {
                Throw();
                // goto LABEL_660;
            }
            v688 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_660;
            v681 = NativeSupport.raw(a1);
            // label LABEL_661:
            v541 = env;
            if (Pl.class == 0) {
                // goto LABEL_664;
            }
            if ((NativeSupport.raw(a1, v681, Pl.class)) == 0) {
                // goto LABEL_665;
            }
            // label LABEL_519:
            // label LABEL_520:
            if (((int)(NativeSupport.raw(73367, v743))) != 0) {
                // goto LABEL_355;
            }
            v543 = Object.lookup();
            v545 = new Class[3];
            v545[0] = MethodHandles.Lookup.class;
            v545[1] = String.class;
            v545[2] = MethodType.class;
            v552 = MethodType.methodType();
            v738 = v543.findStatic();
            v557 = new Class[3];
            v557[0] = Object.class;
            v557[1] = Long.TYPE;
            v557[2] = Long.TYPE;
            v566 = MethodType.methodType();
            v568 = new Object[3];
            v568[0] = v543;
            v569 = &aBxes[3];
            v568[1] = v569;
            v568[2] = v566;
            v743 = InternalUtil.invokeMethodHandle();
            v743 = InternalUtil.spreadOf();
            v507 = NewGlobalRef(v743);
            // goto LABEL_549;
            // goto LABEL_4;
            // label LABEL_660:
            v681 = NativeSupport.exceptionOccurred();
            // goto LABEL_661;
            // label LABEL_647:
            v681 = NativeSupport.raw(a1);
            // goto LABEL_661;
        }
        if (Object.class == 0) {
            // goto LABEL_660;
        }
        if (lookup == 0) {
            // goto LABEL_660;
        }
        v644 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_515;
        }
        // goto LABEL_660;
        v630 = env;
        if (Class.class == 0) {
            // goto LABEL_647;
        }
        v646 = NativeSupport.raw(a1, 3, Class.class, 0);
        v630 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v646, 0, MethodHandles.Lookup.class);
        v630 = env;
        if (String.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v646, 1, String.class);
        v630 = env;
        if (MethodType.class == 0) {
            // goto LABEL_647;
        }
        NativeSupport.raw(a1, v646, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_660;
        }
        v653 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_515;
        }
        // goto LABEL_660;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_660;
        }
        v655 = env;
        if (self.findStatic == 0) {
            v681 = NativeSupport.raw(a1);
            // goto LABEL_661;
        }
        v704 = NativeSupport.raw(a1, aBxes);
        v738 = v644.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_515:
            v539 = NativeSupport.exceptionOccurred();
            // goto LABEL_517;
        }
        v661 = env;
        if (Class.class == 0) {
            // goto LABEL_649;
        }
        v662 = NativeSupport.raw(a1, 3, Class.class, 0, v704, v653);
        v661 = env;
        if (Object.class == 0) {
            // goto LABEL_649;
        }
        NativeSupport.raw(a1, v662, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_646;
        }
        v667 = env;
        if (Long.TYPE == 0) {
            v680 = NativeSupport.raw(a1);
            // goto LABEL_668;
        }
        v669 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v662[1] = v669;
        v662[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_646;
        }
        v672 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_646;
        }
        v661 = env;
        if (Object.class != 0) {
            v674 = NativeSupport.raw(a1, 3, Object.class, 0, v662);
            v674[0] = v644;
            v675 = &aBxes[3];
            v674[1] = v675;
            v674[2] = v672;
            v743 = InternalUtil.invokeMethodHandle();
            v743 = InternalUtil.spreadOf();
            v691 = NewGlobalRef(v743);
            v743 = sub_46EF4360ED20(a1, 73363, v691);
            // goto LABEL_606;
            // label LABEL_646:
            v680 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_649:
            v680 = NativeSupport.raw(a1);
        }
        // label LABEL_668:
        if ((v680 instanceof Pl) != 0) {
            // goto LABEL_520;
        }
        // label LABEL_670:
        Throw(v680);
        // goto LABEL_4;
        // label LABEL_650:
        v517 = NativeSupport.exceptionOccurred();
        // label LABEL_574:
        // goto LABEL_665;
        // label LABEL_573:
        NativeSupport.raw(a1);
        // goto LABEL_574;
        if (v680 == 0) {
            // goto LABEL_557;
        }
        if ((((int)i) >= v680.length) || (((int)i) < 0)) {
            // label LABEL_557:
            v582 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                v583 = NativeSupport.exceptionOccurred();
            } else {
                v583 = NativeSupport.raw(a1);
            }
            v519 = env;
            if ((NativeSupport.raw(a1, v583, Pl.class)) != 0) {
                // goto LABEL_604;
            }
            if ((v583 instanceof Pl) == 0) {
                // goto LABEL_665;
            }
            // goto LABEL_519;
            // goto LABEL_573;
        }
        v439 = GetPrimitiveArrayCritical(v680, 0);
        ReleasePrimitiveArrayCritical(v680, v439, 2);
        if (((int)(*(v439 + (4 * ((int)i))))) > arg0) {
            if (self == 0) {
                v441 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
            }
            if (NX.class == 0) {
                // goto LABEL_515;
            }
            if (self.a == 0) {
                // goto LABEL_515;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_515;
            }
            v740 = i;
            if (self.a == 0) {
                // goto LABEL_511;
            }
            if ((((int)v740) >= self.a.length) || (((int)v740) < 0)) {
                // goto LABEL_512;
            }
            v445 = GetPrimitiveArrayCritical(self.a, 0);
            ReleasePrimitiveArrayCritical(self.a, v445, 2);
            if (v738 == 0) {
                // goto LABEL_511;
            }
            if ((((int)0) >= v738.length) || (((int)0) < 0)) {
                // goto LABEL_512;
            }
            v710 = *(v445 + (8 * ((int)v740)));
            SetLongArrayRegion(v738, (int)0, 1, v710);
            if (self == 0) {
                v441 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
            }
            if (self.J == 0) {
                // goto LABEL_515;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_515;
            }
            v740 = i;
            if (self.J == 0) {
                // goto LABEL_511;
            }
            if ((((int)v740) >= self.J.length) || (((int)v740) < 0)) {
                // goto LABEL_512;
            }
            v452 = GetPrimitiveArrayCritical(self.J, 0);
            ReleasePrimitiveArrayCritical(self.J, v452, 2);
            if (v418 == 0) {
                // goto LABEL_511;
            }
            if ((((int)0) >= v418.length) || (((int)0) < 0)) {
                // goto LABEL_512;
            }
            SetLongArrayRegion(v418, (int)0, 1, stack);
            if (self == 0) {
                v441 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_516;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_515;
                }
            }
            if (self.X == 0) {
                // goto LABEL_515;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_515;
            }
            v740 = i;
            if (self.X == 0) {
                // goto LABEL_511;
            }
            if ((((int)v740) >= self.X.length) || (((int)v740) < 0)) {
                // label LABEL_512:
                // label LABEL_513:
                v441 = env;
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // goto LABEL_515;
                // label LABEL_516:
                v539 = NativeSupport.raw(a1);
                // label LABEL_517:
                v541 = env;
                if ((NativeSupport.raw(a1, v539, Pl.class)) != 0) {
                    // goto LABEL_519;
                }
                // label LABEL_665:
                Throw(v539);
                // goto LABEL_4;
                // label LABEL_664:
                NativeSupport.raw(a1);
                // goto LABEL_665;
            }
            v459 = GetPrimitiveArrayCritical(self.X, 0);
            ReleasePrimitiveArrayCritical(self.X, v459, 2);
            if (v420 == 0) {
                // label LABEL_511:
                // goto LABEL_513;
            }
            if ((((int)0) >= v420.length) || (((int)0) < 0)) {
                // goto LABEL_512;
            }
            v733 = *(v459 + ((int)v740));
            NativeSupport.setByteArrayRegion(v420, (int)0, 1, v733);
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (NX.class == 0) {
                // goto LABEL_4;
            }
            if (self.U == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v740 = i;
            if (self.U == 0) {
                // goto LABEL_479;
            }
            if ((((int)v740) >= self.U.length) || (((int)v740) < 0)) {
                // goto LABEL_447;
            }
            v466 = GetPrimitiveArrayCritical(self.U, 0);
            ReleasePrimitiveArrayCritical(self.U, v466, 2);
            if (v422 == 0) {
                // goto LABEL_479;
            }
            if ((((int)0) >= v422.length) || (((int)0) < 0)) {
                // goto LABEL_447;
            }
            v726 = *(v466 + (4 * ((int)v740)));
            NativeSupport.setIntArrayRegion(v422, (int)0, 1, v726);
            ++v430;
        }
        if (((int)v731) >= 0xFF) {
        } else {
            v428 = v731 + 1;
        }
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        v576 = new NX();
        if (v576 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v576 == 0) {
            // goto LABEL_479;
        }
        super.<init>(v738, stack[3], stack[4], stack[5]);
        // label LABEL_486:
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_487:
        if (0 != 0) {
            // goto LABEL_228;
        }
    }

    // native EA: 0x46ef3d5dbef0  (([Ljava/lang/Object;)La/NX;)
    // lift confidence: low
    private NX e(Object[] arg0) {
            byte v11;
            byte v18;
            byte v31;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            int v51;
            long v53;
            long v54;
            long v58;
            long v62;
            long v66;
            long v68;
            long v71;
            long v74;
            long v79;
            long v83;
            long v89;
            long v92;
            long v94;
            long v95;
            long v100;
            long v102;
            long v103;
            long v106;
            long v108;
            long v109;
            long v115;
            long v116;
            long v120;
            long v122;
            long v123;
            long v126;
            long v133;
            long v135;
            long v141;
            long v142;
            long v147;
            long v149;
            long v152;
            long v154;
            long v155;
            long v160;
            long v163;
            long v168;
            long v169;
            long v173;
            long v174;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v203;
            long v208;
            int v210;
            long v238;
            long v242;
            long v243;
            long v246;
            long v253;
            long v257;
            long v262;
            long v265;
            long v270;
            long v272;
            long v274;
            long v280;
            long v282;
            long v289;
            long v292;
            long v294;
            long v299;
            long v300;
            long v301;
            long v302;
            long v305;
            long v306;
            long v308;
            long v309;
            long v310;
            Object[] v314 = new Object[9];

        v301 = 4;
        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_259;
        }
        v11 = arg0[4] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_77;
        }
        if (arg0[4] == 0) {
            // goto LABEL_258;
        }
        v300 = arg0[4].intValue();
        v301 = 1;
        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v301) >= arg0.length) || (((int)v301) < 0)) {
            // goto LABEL_3;
        }
        v300 = arg0[v301];
        v18 = v300 instanceof Long;
        if (v18 == 0) {
            // goto LABEL_77;
        }
        if (v300 == 0) {
            // goto LABEL_258;
        }
        v300 = v300.longValue();
        v301 = 3;
        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v301) >= arg0.length) || (((int)v301) < 0)) {
            // goto LABEL_3;
        }
        v300 = arg0[v301];
        if ((v300 instanceof Long) == 0) {
            // goto LABEL_79;
        }
        if (v300 == 0) {
            // goto LABEL_258;
        }
        v300 = v300.longValue();
        v301 = 0;
        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v301) >= arg0.length) || (((int)v301) < 0)) {
            // goto LABEL_3;
        }
        v300 = arg0[v301];
        if ((v300 instanceof Long) == 0) {
            // label LABEL_79:
            // goto LABEL_78;
        }
        if (v300 == 0) {
            // goto LABEL_258;
        }
        v300 = v300.longValue();
        v301 = 2;
        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v301) >= arg0.length) || (((int)v301) < 0)) {
            // goto LABEL_3;
        }
        v300 = arg0[v301];
        v31 = v300 instanceof Boolean;
        if (v31 == 0) {
            // label LABEL_77:
            // label LABEL_78:
            // goto LABEL_259;
        }
        if (v300 == 0) {
            // goto LABEL_258;
        }
        v300 = (int)(v300.booleanValue());
        v36 = NX.b ^ v300;
        if (((int)(NativeSupport.raw(73331, v305))) == 0) {
            v306 = Object.lookup();
            return null;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v79 = MethodType.methodType();
            v306 = v306.findStatic();
            return null;
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v306;
            v95 = &aBxes[3];
            v94[1] = v95;
            v94[2] = v92;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 73331, v100);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (self == 0) {
            v102 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_108:
                v103 = NativeSupport.exceptionOccurred();
                // label LABEL_109:
                v106 = env;
                if (Pl.class == 0) {
                    // goto LABEL_173;
                }
                if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                    // goto LABEL_174;
                }
                // goto LABEL_111;
            }
        }
        if (NX.class == 0) {
            // goto LABEL_108;
        }
        if (self.J == 0) {
            // goto LABEL_108;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if (self.J == 0) {
            v102 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_108;
            // label LABEL_131:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v51 = jni_558(a1);
        v299 = v51;
        if (v48 != 0) {
            v300 = 19088;
            v301 = v36 ^ 0x104D2F929C5E8852;
            if (((int)(NativeSupport.raw(73333, v305))) != 0) {
                // goto LABEL_60;
            }
            v242 = Object.lookup();
            v53 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v246 = NativeSupport.raw(a1, 3, Class.class, 0);
            v53 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
            v53 = env;
            if (String.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v246, 1, String.class);
            v53 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v246, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_265;
            }
            v253 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (NX.class == 0) {
                // goto LABEL_265;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_265;
            }
            v257 = env;
            if (self.findStatic == 0) {
                v243 = NativeSupport.raw(a1);
                // goto LABEL_295;
            }
            NativeSupport.raw(a1, "a");
            v306 = v242.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (Integer.class == 0) {
                // goto LABEL_265;
            }
            v262 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_309;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v53 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v265 = NativeSupport.raw(a1, 2, Class.class, 0);
            v265[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_265;
            }
            v262 = env;
            if (Long.TYPE == 0) {
                // label LABEL_309:
                v243 = NativeSupport.raw(a1);
                // goto LABEL_295;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v265[1] = v270;
            v272 = MethodType.methodType();
            v53 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v274 = NativeSupport.raw(a1, 3, Object.class, 0, v265, v253);
            v274[0] = v242;
            v274[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v274[2] = v272;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 73333, v280);
            // label LABEL_60:
            v53 = env;
            v54 = NativeSupport.raw(a1, 2, Object.class, 0);
            v58 = Integer.valueOf();
            v54[0] = v58;
            v62 = Long.valueOf();
            v54[1] = v62;
            v66 = InternalUtil.invokeSpread();
            v300 = v66.intValue();
            v68 = v299 == v300;
            // goto LABEL_205;
            // goto LABEL_265;
            // label LABEL_294:
            v243 = NativeSupport.raw(a1);
            // goto LABEL_295;
            // label LABEL_265:
            v243 = NativeSupport.exceptionOccurred();
            // label LABEL_295:
            v282 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                if ((v243 instanceof Pl) == 0) {
                    // goto LABEL_174;
                }
                // goto LABEL_160;
            }
            // label LABEL_111:
            if (((int)(NativeSupport.raw(73336, v305))) != 0) {
                // goto LABEL_112;
            }
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v122 = Object.lookup();
            // goto LABEL_128;
            v108 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v108 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            v108 = env;
            if (String.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v126, 1, String.class);
            v108 = env;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v126, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_128;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v135 = env;
            if (self.findStatic == 0) {
                v123 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            v294 = NativeSupport.raw(a1, aBxes);
            v122.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v141 = env;
            v142 = NativeSupport.raw(a1, 3, Class.class, 0, v294, v133);
            v141 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            v147 = env;
            if (Long.TYPE == 0) {
                v160 = NativeSupport.raw(a1);
                // goto LABEL_315;
            }
            v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v142[1] = v149;
            v142[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_156;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            v141 = env;
            v154 = NativeSupport.raw(a1, 3, Object.class, 0, v142);
            v154[0] = v122;
            v155 = &aBxes[3];
            v154[1] = v155;
            v154[2] = v152;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 73336, v292);
            // label LABEL_112:
            v108 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0);
            v109[0] = v243;
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_128;
            }
            v115 = Long.valueOf();
            v109[1] = v115;
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v116 = Long.valueOf();
            v109[2] = v116;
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
            v120 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (v120 != 0) {
                Throw();
                // label LABEL_128:
                v123 = NativeSupport.exceptionOccurred();
                // goto LABEL_158;
            }
            v289 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_128;
            v123 = NativeSupport.raw(a1);
            // label LABEL_158:
            v106 = env;
            if ((NativeSupport.raw(a1, v123, Pl.class)) != 0) {
                // label LABEL_160:
                // goto LABEL_161;
            }
            // label LABEL_174:
            v174 = env;
            // goto LABEL_175;
            // label LABEL_173:
            NativeSupport.raw(a1);
            // goto LABEL_174;
            // label LABEL_157:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_158;
            // label LABEL_156:
            v160 = NativeSupport.exceptionOccurred();
            // label LABEL_315:
            if ((v160 instanceof Pl) == 0) {
                v174 = env;
                // goto LABEL_175;
            }
            // label LABEL_161:
            if (((int)(NativeSupport.raw(73339, v305))) == 0) {
                v177 = Object.lookup();
                return null;
                v179 = new Class[3];
                v179[0] = MethodHandles.Lookup.class;
                v179[1] = String.class;
                v179[2] = MethodType.class;
                v186 = MethodType.methodType();
                return null;
                v177.findStatic();
                return null;
                v191 = new Class[3];
                v191[0] = Object.class;
                v191[1] = Long.TYPE;
                v191[2] = Long.TYPE;
                v200 = MethodType.methodType();
                v202 = new Object[3];
                v202[0] = v177;
                v203 = &aBxes[3];
                v202[1] = v203;
                v202[2] = v200;
                v305 = InternalUtil.invokeMethodHandle();
                v305 = InternalUtil.spreadOf();
                v208 = NewGlobalRef(v305);
                v305 = sub_46EF4360ED20(a1, 73339, v208);
            }
            v163 = new Object[3];
            v163[0] = v160;
            v168 = Long.valueOf();
            v163[1] = v168;
            v169 = Long.valueOf();
            v163[2] = v169;
            v173 = InternalUtil.invokeSpread();
            if (v173 != 0) {
                v174 = env;
                // label LABEL_175:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_258:
            // label LABEL_259:
            // goto LABEL_260;
            v160 = NativeSupport.raw(a1);
            // goto LABEL_315;
            NativeSupport.exceptionOccurred();
            // label LABEL_300:
            // goto LABEL_174;
        }
        // label LABEL_205:
        if (self == 0) {
        }
        if (self.J == 0) {
            // goto LABEL_258;
        }
        v210 = jni_558(a1);
        v300 = 1;
        if (self == 0) {
        }
        v310 = v210 - v51;
        v300 = v51;
        v308 = (v210 - v51) + 1;
        v302 = v308;
        v309 = v210 + 1;
        v301 = v210 + 1;
        v299 = Arrays.copyOfRange(self.a);
        if (self == 0) {
        }
        v300 = v51;
        v302 = v308;
        v301 = v309;
        v299 = Arrays.copyOfRange(self.J);
        if (self == 0) {
        }
        v300 = v51;
        v302 = v308;
        v301 = v309;
        v299 = Arrays.copyOfRange(self.X);
        if (self == 0) {
        }
        v300 = v51;
        v302 = v308;
        v301 = v309;
        v299 = Arrays.copyOfRange(self.U);
        v300 = v310;
        if (v299 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v300) >= v299.length) || (((int)v300) < 0)) {
            // goto LABEL_3;
        }
        SetLongArrayRegion(v299, (int)v300, 1, stack);
        v300 = v310;
        if (v299 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v300) >= v299.length) || (((int)v300) < 0)) {
            // goto LABEL_3;
        }
        SetLongArrayRegion(v299, (int)v300, 1, v300);
        v300 = v310;
        v301 = v300;
        if (v299 == 0) {
            // goto LABEL_258;
        }
        if ((((int)v300) >= v299.length) || (((int)v300) < 0)) {
            // goto LABEL_305;
        }
        NativeSupport.setByteArrayRegion(v299, (int)v300, 1, v301);
        v300 = v310;
        v301 = v300;
        if (v299 != 0) {
            if ((((int)v300) < v299.length) && (((int)v300) >= 0)) {
                NativeSupport.setIntArrayRegion(v299, (int)v300, 1, v301);
                v238 = new NX();
                if (v238 == 0) {
                    return null;
                }
                if (v238 != 0) {
                    super.<init>(v299);
                    return null;
                }
                // goto LABEL_306;
            }
            // label LABEL_305:
            // goto LABEL_307;
        }
        // label LABEL_306:
        // label LABEL_307:
        // label LABEL_260:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d5df6f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d5df700  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3FBA;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (NX.d == 0) {
            // goto LABEL_206;
        }
        v158 = NX.d.get(v9);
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
        if (NX.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= NX.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(NX.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(NX.c, v40, 2);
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
        if (NX.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = NX.e.get(v158);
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
            if (((int)(NativeSupport.raw(73345, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 73345, v119);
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
            if (((int)(NativeSupport.raw(73348, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 73348, v125);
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
                        if (((int)(NativeSupport.raw(73354, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x58004E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 73354, v155);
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
            if (NX.class == 0) {
                // goto LABEL_185;
            }
            if (NX.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (NX.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, NX.class, NX.e);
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
        if (NX.d == 0) {
            // goto LABEL_206;
        }
        v158 = NX.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3d5e19e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3d5e1ae0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = NX.a(v73);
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

    // native EA: 0x46ef3d5e26e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (NX.class == 0) {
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
        if (((int)(NativeSupport.raw(73350, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 73350, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(73351, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 73351, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(73353, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 73353, v86);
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

    // native EA: 0x46ef3d5e3950  ((JJ)I)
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
        if (NX.class == 0) {
            // goto LABEL_138;
        }
        if (NX.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NX.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= NX.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (NX.g[0] != 0) {
            // goto LABEL_7;
        }
        if (NX.class == 0) {
            // goto LABEL_138;
        }
        if (NX.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (NX.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= NX.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((NX.f[0] != 0) && ((NX.f[0] instanceof String) != 0)) {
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
                    v62 = ((-38) + ((v5 >> 35) & 0x7F)) + ((((-38) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = NX.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (NX.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = NX.f[0].toCharArray();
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
                        if (NX.class == 0) {
                            break;
                        }
                        if (NX.g == 0) {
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
                        if (NX.g == 0) {
                            // goto LABEL_135;
                        }
                        NX.g[(int)v6] = v50;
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

    // native EA: 0x46ef3d5e4810  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v81 = new Object[13];
            Object[] v86 = new Object[3];
            Object[] v88 = new Object[4];
            Object[] v90 = new Object[4];
            Object[] v91 = new Object[8];
            Object[] v93 = new Object[6];
            Object[] v94 = new Object[6];
            Object[] v95 = new Object[14];

        if (((int)(NativeSupport.raw(73355, v80))) != 0) {
            if (NX.f == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x45003F0010000D);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 73355, v33);
            if (NX.f == 0) {
                // goto LABEL_59;
            }
        }
        NX.f[0] = v80;
        if (((int)(NativeSupport.raw(73356, v79))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1D0014006D004D);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 73356, v37);
        }
        NX.f[1] = v79;
        if (((int)(NativeSupport.raw(73358, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x40021004F007A);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 73358, v40);
        }
        NX.f[2] = v78;
        if (((int)(NativeSupport.raw(73359, v77))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 73359, v43);
        }
        NX.f[3] = v77;
        if (((int)(NativeSupport.raw(73360, v76))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0xF001C00270009);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 73360, v46);
        }
        NX.f[4] = v76;
        NX.f[5] = Long.TYPE;
        if (((int)(NativeSupport.raw(73361, v75))) != 0) {
            if (NX.g == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            v75 = v47.intern();
            v49 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 73361, v49);
            if (NX.g == 0) {
                // goto LABEL_59;
            }
        }
        NX.g[5] = v75;
        NX.f[6] = Integer.TYPE;
        if (((int)(NativeSupport.raw(73362, v74))) != 0) {
            if (NX.g != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(stack);
            v74 = v50.intern();
            v52 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 73362, v52);
            if (NX.g != 0) {
                // label LABEL_39:
                NX.g[6] = v74;
                if (((int)(NativeSupport.raw(73364, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 73364, v55);
                }
                NX.f[7] = v73;
                if (((int)(NativeSupport.raw(73365, v72))) != 0) {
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
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 73365, v58);
                }
                NX.f[8] = v72;
                if (((int)(NativeSupport.raw(73366, v71))) != 0) {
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
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 73366, v61);
                }
                NX.f[9] = v71;
                if (((int)(NativeSupport.raw(73369, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 73369, v64);
                }
                NX.f[10] = v70;
                if (((int)(NativeSupport.raw(73370, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 73370, v67);
                }
                NX.f[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef3d5e5d80  ((JJ)Ljava/lang/Class;)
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

        v53 = NX.a(arg0);
        v54 = v53;
        if (NX.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= NX.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((NX.f[0] == 0) || (v15 = NX.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((NX.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (NX.class == 0) {
            // goto LABEL_41;
        }
        if (NX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (NX.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, NX.class, NX.g);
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
        if (NX.class == 0) {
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
        if (NX.class == 0) {
            // goto LABEL_41;
        }
        if (NX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, NX.class, NX.f);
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

    // native EA: 0x46ef3d5e6560  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d5e69e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.a == 0) {
            // goto LABEL_4;
        }
        v30 = NX.a(arg0);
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
                if (NX.class == 0) {
                    // goto LABEL_4;
                }
                if (NX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = NX.b(v30);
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

    // native EA: 0x46ef3d5e6dc0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.a == 0) {
            // goto LABEL_4;
        }
        v150 = NX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NX.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (NX.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= NX.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (NX.f[0] != 0) {
            v16 = NX.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (NX.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (NX.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < NX.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (NX.g[0] != 0) {
                        v150 = NX.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (NX.g[0] != 0) {
                            v150 = NX.g[0].substring(v151);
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
                            if (NX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = NX.b(v150);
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
                            if (NX.g[0] != 0) {
                                v150 = NX.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (NX.g[0] != 0) {
                                    v150 = NX.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (NX.g[0] != 0) {
                                        v150 = NX.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = NX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (NX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = NX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (NX.f == 0) {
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
                                                if (NX.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                NX.f[(int)v151] = v124;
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
                                                        if (NX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (NX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = NX.b(v150);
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
                                            if (NX.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NX.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73371, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 73371, v94);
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
                                                if (((int)(NativeSupport.raw(73372, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 73372, v148);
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
                                            if (NX.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = NX.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = NX.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (NX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = NX.b(&0x1F5026A24E817);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = NX.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (NX.class == 0) {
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
        v108 = NX.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (NX.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = NX.f[0].getKey();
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

    // native EA: 0x46ef3d5e8da0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d5e9520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.a == 0) {
            // goto LABEL_4;
        }
        v37 = NX.a(arg0);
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
                if (NX.class == 0) {
                    // goto LABEL_4;
                }
                if (NX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = NX.b(v37);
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

    // native EA: 0x46ef3d5e9980  ((JJ)Ljava/lang/reflect/Method;)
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

        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.a == 0) {
            // goto LABEL_4;
        }
        v315 = NX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NX.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (NX.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= NX.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((NX.f[0] == 0) || (v16 = NX.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = NX.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (NX.f[0] != 0) {
                v315 = NX.f[0].getKey();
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
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.b == 0) {
            // goto LABEL_4;
        }
        v315 = NX.b(v315);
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
                if (NX.class == 0) {
                    // goto LABEL_4;
                }
                if (NX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = NX.b(v315);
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
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (NX.a == 0) {
                // goto LABEL_4;
            }
            v315 = NX.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(73373, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 73373, v105);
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
                v315 = NX.b(&0x1F5026A24E817);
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
                            if (NX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (NX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = NX.b(v315);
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
                        if (NX.f == 0) {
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
                        if (NX.f == 0) {
                            // goto LABEL_289;
                        }
                        NX.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(73374, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 73374, v172);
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
                        if (((int)(NativeSupport.raw(73377, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 73377, v197);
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
                        if (NX.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NX.f[0].getName();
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
                        if (NX.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = NX.f[0].getName();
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
                                if (((int)(NativeSupport.raw(73379, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 73379, v223);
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
                        if (NX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = NX.b(&0x1F5026A24E817);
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
            if (NX.class == 0) {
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

    // native EA: 0x46ef3d5ecea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 109) {
            if ((((int)v138) != 36) && (((int)v138) != 106)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 205) || (((int)v138) == 110)) {
            // label LABEL_11:
            if (NX.class == 0) {
                // goto LABEL_22;
            }
            if (NX.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (NX.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, NX.class, NX.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (NX.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, NX.class, NX.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (NX.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, NX.class, NX.a, arg4);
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
                        case '$':
                            // [stmt char_literal] '$'
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 'j':
                            // [stmt char_literal] 'j'
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 'n':
                            // [stmt char_literal] 'n'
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
        if (NX.class == 0) {
            // goto LABEL_22;
        }
        if (NX.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, NX.class, NX.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (NX.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, NX.class, NX.f);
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
        if (NX.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, NX.class, NX.a, arg4);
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
                                if (v138 == 115) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 228) {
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
        if (((int)(NativeSupport.raw(73380, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 73380, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73381, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 73381, v110);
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
        if (((int)(NativeSupport.raw(73382, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 73382, v113);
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

    // native EA: 0x46ef3d5eecb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = NX.a(arg0);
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

    // native EA: 0x46ef3d5ef330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (NX.class == 0) {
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
        if (NX.class == 0) {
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
        if (((int)(NativeSupport.raw(73375, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 73375, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(73376, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 73376, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(73378, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 73378, v79);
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
            super.<init>(v86, NX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d5f04e0  (()V)
    // lift confidence: low
    private static void _1aa8065ca166bba99993adcf17db1166() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v164;
            int v169;
            long v170;
            long v172;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v199;
            long v208;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v257;
            long v261;
            long v267;
            long v276;
            long v277;
            long v278;
            long v279;
            long v293;
            long v294;
            long v295;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            int v333;
            Object[] v334 = new Object[2];
            Object[] v336 = new Object[2];
            Object[] v338 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v341 = new Object[17];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v276 == 0) {
            // goto LABEL_290;
        }
        v276 = v276.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wj == 0) {
            // goto LABEL_4;
        }
        v276 = odd.wj(v276);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.b == 0) {
            // goto LABEL_4;
        }
        NX.b = v276;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v276 = new Object[(int)v276];
        if (v276 == 0) {
            // goto LABEL_4;
        }
        if (NX.f == 0) {
            // goto LABEL_4;
        }
        NX.f = v276;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v276 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v276 = new String[(int)v276];
        if (v276 == 0) {
            // goto LABEL_4;
        }
        if (NX.g == 0) {
            // goto LABEL_4;
        }
        NX.g = v276;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NX.a == 0) {
            // goto LABEL_4;
        }
        NX.a();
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
        v278.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_290;
        }
        super.<init>(v278);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NX.class == 0) {
            // goto LABEL_4;
        }
        if (NX.e == 0) {
            // goto LABEL_4;
        }
        NX.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = NX.b ^ 0x7C63399B3081;
        if (((int)(NativeSupport.raw(73383, v303))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v303 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v303);
            v30 = sub_46EF4360ED20(env, 73383, v49);
        }
        v276 = Cipher.getInstance(v30);
        v277 = (int)(((int)(v276 >>> 32)) >>> 32);
        v277 = 2;
        if (((int)(NativeSupport.raw(73384, v302))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v302 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v302);
            v35 = sub_46EF4360ED20(env, 73384, v52);
        }
        v278.m256i_i64[0] = v35;
        v278.m256i_i64[0] = SecretKeyFactory.getInstance(v278);
        v278.m256i_i32[2] = 8;
        v39 = new byte[8];
        v278.m256i_i64[1] = v39;
        if (v39 != 0) {
            v278.m256i_i64[2] = v39;
            v278.m256i_i32[6] = 0;
            v279 = (int)(SHIBYTE(NX.b));
            if ((v278.m256i_i32[6] >= v39.length) || (v278.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_291;
            }
            NativeSupport.setByteArrayRegion(v39, v278.m256i_u32[6], 1, v279);
            while (1) {
                v278.m256i_i64[2] = v278.m256i_i64[1];
                v278.m256i_i32[6] = 1;
                v279 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v278.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v278.m256i_i64[1].length;
                if ((v278.m256i_i32[6] >= v57) || (v278.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v279);
                if (0 >= 0xFF) {
                    v333 = *v278.m256i_i8;
                    *v278.m256i_i8 = v333;
                } else {
                    v54 = 0 + 1;
                }
                v278.m256i_i32[4] = ++v44;
                v278.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v278.m256i_i64[2] = new DESKeySpec();
                    if (v278.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v278.m256i_u64[2]) = *(v278.m256i_u64[1]);
                    v278.m256i_i64[1] = v278.m256i_i64[3];
                    v278.m256i_i64[2] = v278.m256i_i64[3];
                    v278.m256i_i64[3] = v278.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v278.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v278.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v278.m256i_i64[0] == 0) {
                        break;
                    }
                    v278.m256i_i64[0] = v278.m256i_i64[0].generateSecret(v278.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v278.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v278.m256i_i64[2] = v64;
                    v278.m256i_i32[6] = 8;
                    v278.m256i_i64[3] = new byte[8];
                    if (v278.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v278.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v278.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v276 == 0) {
                        break;
                    }
                    v276.init(v277);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v276 = 6;
                    v69 = new long[6];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v276 = 0;
                    if (((int)(NativeSupport.raw(73385, v301))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v301 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v301);
                        v71 = sub_46EF4360ED20(env, 73385, v74);
                    }
                    v276 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v277 = 0;
                    v278.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v293 = v54;
                    v295 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v276 = v71.substring(v277);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(73387, v300))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v300 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v300);
                        v81 = sub_46EF4360ED20(env, 73387, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v276 != 0) {
                        v276 = v276.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v277 = 0;
                        v278.m256i_i64[0] = v276;
                        v278.m256i_i32[2] = 0;
                        if (v276 != 0) {
                            if ((v278.m256i_i32[2] < v276.length) && (v278.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v276, 0);
                                v278.m256i_i32[0] = *(v88 + v278.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v276, v88, 2);
                                v278.m256i_i64[0] = ((long)v278.m256i_u32[0]) << 56;
                                v278.m256i_i64[1] = v276;
                                v278.m256i_i32[4] = 1;
                                if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v276, 0);
                                    v278.m256i_i32[2] = *(v90 + v278.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v276, v90, 2);
                                    v278.m256i_i64[2] = 2;
                                    v278.m256i_i64[0] = ((long)v278.m256i_u8[8]) << 48;
                                    v278.m256i_i64[1] = v276;
                                    if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v276, 0);
                                        v278.m256i_i32[2] = *(v92 + v278.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v276, v92, 2);
                                        v278.m256i_i64[2] = 3;
                                        v278.m256i_i64[0] = ((long)v278.m256i_u8[8]) << 40;
                                        v278.m256i_i64[1] = v276;
                                        if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v276, 0);
                                            v278.m256i_i32[2] = *(v94 + v278.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v276, v94, 2);
                                            v278.m256i_i64[2] = 4;
                                            v278.m256i_i64[0] = ((long)v278.m256i_u8[8]) << 32;
                                            v278.m256i_i64[1] = v276;
                                            if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v276, 0);
                                                v278.m256i_i32[2] = *(v96 + v278.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v276, v96, 2);
                                                v278.m256i_i64[2] = 5;
                                                v278.m256i_i64[0] = (int)(v278.m256i_i32[2] << 24);
                                                v278.m256i_i64[1] = v276;
                                                if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v276, 0);
                                                    v278.m256i_i32[2] = *(v98 + v278.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v276, v98, 2);
                                                    v278.m256i_i64[2] = 6;
                                                    v278.m256i_i64[0] = v278.m256i_u8[8] << 16;
                                                    v278.m256i_i64[1] = v276;
                                                    if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v276, 0);
                                                        v278.m256i_i32[2] = *(v100 + v278.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v276, v100, 2);
                                                        v278.m256i_i64[2] = 7;
                                                        v278.m256i_i64[0] = (int)(v278.m256i_i16[4] << 8);
                                                        v278.m256i_i64[1] = v276;
                                                        if ((v278.m256i_i32[4] < v276.length) && (v278.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v276, 0);
                                                            v278.m256i_i32[2] = *(v102 + v278.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v276, v102, 2);
                                                            v278.m256i_i64[0] = v278.m256i_u8[8];
                                                            v278.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v278.m256i_u64[1]) = *v278.m256i_i8;
                                                            v278.m256i_i64[0] = v278.m256i_i64[2];
                                                            v278.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v278.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v294 = v295;
                                                                v295 = v276;
                                                                v278.m256i_i64[2] = v104;
                                                                v278.m256i_i32[6] = 0;
                                                                v279 = (int)(SHIBYTE(v278.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v278.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v278.m256i_u32[6], 1, v279);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 1;
                                                                v279 = (int)(SBYTE6(v278.m256i_u64[1]));
                                                                v120 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v279);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 2;
                                                                v279 = (int)(SBYTE5(v278.m256i_u64[1]));
                                                                v122 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v279);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 3;
                                                                v124 = (int)(v278.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v278.m256i_u64[1]);
                                                                v125 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v124);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 4;
                                                                v127 = v278.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v278.m256i_u64[1]);
                                                                v128 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v127);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 5;
                                                                v130 = v278.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v278.m256i_u64[1]);
                                                                v131 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v130);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 6;
                                                                v133 = v278.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v278.m256i_u64[1]);
                                                                v134 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v133);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 7;
                                                                v279 = (int)(((int)(v278.m256i_u64[1] >>> 32)) >>> 32);
                                                                v279 = (byte)v278.m256i_u64[1];
                                                                v136 = v278.m256i_i64[1].length;
                                                                if ((v278.m256i_i32[6] >= v136) || (v278.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v278.m256i_i64[1], v278.m256i_u32[6], 1, v279);
                                                                v278.m256i_i64[1] = v276;
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v278.m256i_i64[1] == 0) {
                                                                    // goto LABEL_290;
                                                                }
                                                                v278.m256i_i64[1] = v278.m256i_i64[1].doFinal(v278.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v278.m256i_i32[4] = 0;
                                                                if (v278.m256i_i64[1] == 0) {
                                                                    // goto LABEL_290;
                                                                }
                                                                v140 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[2] = *(v141 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v141, 2);
                                                                v278.m256i_i64[1] = ((long)v278.m256i_u32[2]) << 56;
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v278.m256i_i32[6] = 1;
                                                                v142 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v143 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v143, 2);
                                                                v278.m256i_i64[3] = 2;
                                                                v278.m256i_i64[1] = ((long)v278.m256i_u8[16]) << 48;
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v144 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v145 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v145, 2);
                                                                v278.m256i_i64[3] = 3;
                                                                v278.m256i_i64[1] = ((long)v278.m256i_u8[16]) << 40;
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v146 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v147 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v147, 2);
                                                                v278.m256i_i64[3] = 4;
                                                                v278.m256i_i64[1] = ((long)v278.m256i_u8[16]) << 32;
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v148 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v149 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v149, 2);
                                                                v278.m256i_i64[3] = 5;
                                                                v278.m256i_i64[1] = (int)(v278.m256i_i32[4] << 24);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v150 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v151 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v151, 2);
                                                                v278.m256i_i64[3] = 6;
                                                                v278.m256i_i64[1] = v278.m256i_u8[16] << 16;
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v152 = v278.m256i_i64[1].length;
                                                                if (v278.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v278.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v153 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v153, 2);
                                                                v278.m256i_i64[3] = 7;
                                                                v278.m256i_i64[1] = (int)(v278.m256i_i16[8] << 8);
                                                                v278.m256i_i64[2] = v278.m256i_i64[1];
                                                                v154 = v278.m256i_i64[1].length;
                                                                if ((v278.m256i_i32[6] >= v154) || (v278.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v278.m256i_i64[1], 0);
                                                                v278.m256i_i32[4] = *(v155 + v278.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v278.m256i_i64[1], v155, 2);
                                                                v278.m256i_i64[3] = 255;
                                                                v278.m256i_i64[1] = v278.m256i_u8[16];
                                                                *(v278.m256i_u64[1]) = *v278.m256i_i8;
                                                                v278.m256i_i64[0] = v278.m256i_i64[2];
                                                                if (v293 >= 0xFF) {
                                                                } else {
                                                                    v156 = v293 + 1;
                                                                }
                                                                v293 = v156;
                                                                if (v278.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_290;
                                                                    }
                                                                    if ((((int)v277) >= v69.length) || (((int)v277) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v277, 1, v278.m256i_i64[0]);
                                                                    v276 = v294;
                                                                    v277 = v295;
                                                                    if (((int)v294) < ((int)v295)) {
                                                                        if (((int)v293) == 255) {
                                                                        } else {
                                                                            v54 = v293 + 1;
                                                                        }
                                                                        v277 = v294;
                                                                        v199 = v294 + 8;
                                                                        v278.m256i_i32[0] = v294 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(73389, v299))) != 0) {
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
                                                                        v299 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v299);
                                                                        v164 = sub_46EF4360ED20(env, 73389, v172);
                                                                    }
                                                                    v276 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v276 == 0) {
                                                                        // goto LABEL_290;
                                                                    }
                                                                    if ((((int)v164) >= v276.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v164, 1, v278.m256i_i64[0]);
                                                                    v276 = v294;
                                                                    v277 = v295;
                                                                    if (((int)v294) >= ((int)v295)) {
                                                                        NX.c = v69;
                                                                        v208 = new ConcurrentHashMap();
                                                                        if (v208 != 0) {
                                                                            if (v208 == 0) {
                                                                                // goto LABEL_290;
                                                                            }
                                                                            super.<init>();
                                                                            NX.d = v208;
                                                                            v276 = 10503;
                                                                            v278.m256i_i64[0] = 0x3E5A797079B6CBE8;
                                                                            v277 = NX.b ^ 0x3E5A0513402DFB69;
                                                                            if (((int)(NativeSupport.raw(73392, v297))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214.findStatic();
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
                                                                                v232 = new Class[2];
                                                                                v232[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v232[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = new Object[3];
                                                                                v241[0] = v214;
                                                                                v241[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                                                                                v241[2] = v239;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v297 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v297 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = NewGlobalRef(v297);
                                                                                v297 = sub_46EF4360ED20(env, 73392, v247);
                                                                            }
                                                                            v249 = new Object[2];
                                                                            v253 = Integer.valueOf();
                                                                            v249[0] = v253;
                                                                            v257 = Long.valueOf();
                                                                            v249[1] = v257;
                                                                            v261 = InternalUtil.invokeSpread();
                                                                            v276 = v261.intValue();
                                                                            NX.x = (int)v276;
                                                                            v267 = new NX();
                                                                            if (v267 != 0) {
                                                                                v278.m256i_i32[0] = 0;
                                                                                v278.m256i_i64[0] = new long[0];
                                                                                if (v278.m256i_i64[0] != 0) {
                                                                                    v278.m256i_i32[2] = 0;
                                                                                    v278.m256i_i64[1] = new long[0];
                                                                                    if (v278.m256i_i64[1] != 0) {
                                                                                        v278.m256i_i32[4] = 0;
                                                                                        v278.m256i_i64[2] = new boolean[0];
                                                                                        if (v278.m256i_i64[2] != 0) {
                                                                                            v278.m256i_i32[6] = 0;
                                                                                            v278.m256i_i64[3] = new int[0];
                                                                                            if (v278.m256i_i64[3] != 0) {
                                                                                                if (v267 == 0) {
                                                                                                    // goto LABEL_290;
                                                                                                }
                                                                                                super.<init>(v278);
                                                                                                NX.z = v267;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v293) == 255) {
                                                                    } else {
                                                                        v169 = v293 + 1;
                                                                    }
                                                                }
                                                                v294 = v169;
                                                                v277 = v294;
                                                                v112 = v294 + 8;
                                                                v278.m256i_i32[0] = v294 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_290;
                                                                }
                                                                v276 = v71.substring(v277);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(73390, v298))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v298 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v298);
                                                                    v176 = sub_46EF4360ED20(env, 73390, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v276 == 0) {
                                                                    // goto LABEL_290;
                                                                }
                                                                v276 = v276.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v277 = v105;
                                                                v278.m256i_i64[0] = v276;
                                                                v278.m256i_i32[2] = 0;
                                                                if (v276 == 0) {
                                                                    // goto LABEL_290;
                                                                }
                                                                if (v278.m256i_i32[2] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[0] = *(v182 + v278.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v276, v182, 2);
                                                                v278.m256i_i64[0] = ((long)v278.m256i_u32[0]) << 56;
                                                                v278.m256i_i64[1] = v276;
                                                                v278.m256i_i32[4] = 1;
                                                                if (v278.m256i_i32[4] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v184 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v184, 2);
                                                                v278.m256i_i64[2] = 2;
                                                                v278.m256i_i64[0] = ((long)v278.m256i_u8[8]) << 48;
                                                                v278.m256i_i64[1] = v276;
                                                                if (v278.m256i_i32[4] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v186 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v186, 2);
                                                                v278.m256i_i64[2] = 3;
                                                                v278.m256i_i64[0] = ((long)v278.m256i_u8[8]) << 40;
                                                                v278.m256i_i64[1] = v276;
                                                                if (v278.m256i_i32[4] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v188 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v188, 2);
                                                                v278.m256i_i64[2] = 4;
                                                                v278.m256i_i64[0] = ((long)v278.m256i_u8[8]) << 32;
                                                                v278.m256i_i64[1] = v276;
                                                                if (v278.m256i_i32[4] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v190 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v190, 2);
                                                                v278.m256i_i64[2] = 5;
                                                                v278.m256i_i64[0] = (int)(v278.m256i_i32[2] << 24);
                                                                v278.m256i_i64[1] = v276;
                                                                if (v278.m256i_i32[4] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v192 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v192, 2);
                                                                v278.m256i_i64[2] = 6;
                                                                v278.m256i_i64[0] = v278.m256i_u8[8] << 16;
                                                                v278.m256i_i64[1] = v276;
                                                                if (v278.m256i_i32[4] >= v276.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v278.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v194 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v194, 2);
                                                                v278.m256i_i64[2] = 7;
                                                                v278.m256i_i64[0] = (int)(v278.m256i_i16[4] << 8);
                                                                v278.m256i_i64[1] = v276;
                                                                if ((v278.m256i_i32[4] >= v276.length) || (v278.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v276, 0);
                                                                v278.m256i_i32[2] = *(v196 + v278.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v276, v196, 2);
                                                                *v278.m256i_i8 = v278.m256i_u8[8] | ((int)v278.m256i_u64[0]);
                                                                *(v278.m256i_u64[1]) = *v278.m256i_i8;
                                                                v278.m256i_i64[0] = v278.m256i_i64[2];
                                                                v278.m256i_i32[2] = 8;
                                                                v278.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v278.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_290:
            // label LABEL_291:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
