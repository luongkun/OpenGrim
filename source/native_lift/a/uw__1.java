package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uw  (readable: ElytraTarget)
// module: Elytra Target
public class uw extends xC {

    private bN J; // La/bN;
    private bZ N; // La/bZ;
    private ri p; // La/ri;
    private ri Z; // La/ri;
    private ri I; // La/ri;
    private bN S; // La/bN;
    private bE G; // La/bE;
    private AQ h; // La/AQ;
    private AQ l; // La/AQ;
    private bN a; // La/bN;
    private aZ q; // La/aZ;
    private boolean r; // Z
    private static long b; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] n; // [Ljava/lang/Object;
    private static String[] o; // [Ljava/lang/String;

    public uw() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef419a55d0  (()V)
    // lift confidence: high
    public void W() {
            long v11;
            long v15;
            long v19;
            long v23;
            int v25;
            long v29;
            long v31;
            long v38;
            long v47;
            long v54;
            long v56;
            long v62;
            Object[] v65 = new Object[10];

        if (self != 0) {
            super.W();
            if (((int)(NativeSupport.raw(10168, stack))) == 0) {
                v29 = Object.lookup();
                return;
                v31 = new Class[3];
                v31[0] = MethodHandles.Lookup.class;
                v31[1] = String.class;
                v31[2] = MethodType.class;
                v38 = MethodType.methodType();
                return;
                v29.findStatic();
                v47 = new Class[2];
                v47[0] = Integer.TYPE;
                v47[1] = Long.TYPE;
                v54 = MethodType.methodType();
                v56 = new Object[3];
                v56[0] = v29;
                v56[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
                v56[2] = v54;
                v62 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v11 = new Object[2];
            v15 = Integer.valueOf();
            v11[0] = v15;
            v19 = Long.valueOf();
            v11[1] = v19;
            v23 = InternalUtil.invokeSpread();
            v25 = v23.intValue();
            self.r = v25;
        }
    }

    // native EA: 0x46ef419a61b0  ((La/Y5;)V)
    // lift confidence: low
    public void j(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, SetBooleanField, ExceptionCheck, ExceptionCheck, NewObjectArray
        return;
    }

    // native EA: 0x46ef419bb090  ((La/Yh;)V)
    // lift confidence: low
    public void b(Yh arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v30;
            long v31;
            long v35;
            byte v37;
            long v39;
            long v40;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            byte v56;
            long v58;
            long v59;
            long v64;
            long v65;
            long v69;
            long v71;
            long v72;
            long v74;
            long v76;
            long v83;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v110;
            long v111;
            long v113;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v133;
            long v135;
            long v137;
            long v138;
            byte v142;
            long v145;
            long v147;
            long v149;
            long v155;
            long v156;
            long v160;
            long v161;
            long v165;
            long v167;
            long v174;
            long v179;
            long v182;
            long v190;
            long v192;
            long v198;
            long v202;
            long v203;
            long v209;
            long v213;
            long v219;
            long v221;
            long v222;
            long v227;
            long v231;
            long v233;
            long v239;
            long v242;
            long v243;
            long v249;
            long v251;
            long v256;
            long v258;
            long v263;
            long v267;
            long v269;
            long v274;
            long v276;
            long v279;
            long v283;
            long v285;
            long v290;
            long v291;
            long v296;
            long v298;
            long v302;
            long v303;
            long v306;
            long v312;
            long v313;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v336;
            long v344;
            long v346;
            long v352;
            long v355;
            long v357;
            long v359;
            long v365;
            long v368;
            long v374;
            long v376;
            long v379;
            long v384;
            long v386;
            long v390;
            long v392;
            long v398;
            long v508;
            long v510;
            long v516;
            long v517;
            long v522;
            long v523;
            long v527;
            long v529;
            long v531;
            long v533;
            long v536;
            long v538;
            long v545;
            long v550;
            long v553;
            long v561;
            long v563;
            long v571;
            long v572;
            long v578;
            long v580;
            long v583;
            long v588;
            long v590;
            long v594;
            long v596;
            long v602;
            long v604;
            long v607;
            long v612;
            long v613;
            long v617;
            byte v619;
            long v620;
            long v623;
            long v625;
            long v631;
            long v639;
            long v644;
            long v646;
            long v648;
            long v654;
            long v656;
            long v660;
            long v664;
            long v668;
            int v670;
            long v677;
            long v683;
            long v690;
            long v696;
            long v699;
            long v701;
            long v707;
            long v714;
            long v718;
            long v726;
            long v730;
            long v736;
            long v738;
            long v739;
            long v740;
            long v741;

        if (((int)(NativeSupport.raw(10198, v736))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v74.findStatic();
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v74;
            v101[1] = "\u00df";
            v101[2] = v99;
            v736 = InternalUtil.invokeMethodHandle();
            v736 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 10198, v107);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (v22 == 0) {
            // label LABEL_33:
            if (self == 0) {
                v39 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
            }
            if (uw.class == 0) {
                // goto LABEL_127;
            }
            v39 = env;
            v40 = NativeSupport.raw(a1, self, self.Z);
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (((int)(NativeSupport.raw(10210, v736))) != 0) {
                // goto LABEL_38;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v738 = Object.lookup();
            // goto LABEL_112;
            v242 = env;
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 1, String.class);
            v242 = env;
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v249 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v251 = env;
            if (self.findStatic == 0) {
                v133 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, "c");
            v740 = v738.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Boolean.class == 0) {
                // goto LABEL_112;
            }
            v256 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_308;
            }
            v741 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v242 = env;
            if (Class.class == 0) {
                // goto LABEL_291;
            }
            v258 = NativeSupport.raw(a1, 3, Class.class, 0);
            v242 = env;
            if (Object.class == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, v258, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            v256 = env;
            if (Long.TYPE == 0) {
                // label LABEL_308:
                v133 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v258[1] = v263;
            v258[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_112;
            }
            v267 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v242 = env;
            v269 = NativeSupport.raw(a1, 3, Object.class, 0, v258, v249);
            v269[0] = v738;
            v269[1] = "\u00ca";
            v269[2] = v267;
            if (InternalUtil.class == 0) {
                // goto LABEL_112;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_112;
            }
            v736 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_112;
            }
            v736 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v274 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 10210, v274);
            // label LABEL_38:
            v42 = env;
            if (Object.class == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_128;
            }
            v44 = NativeSupport.raw(a1, 3, Object.class, 0);
            v44[0] = v40;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v49 = Long.valueOf();
            v44[1] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v50 = Long.valueOf();
            v44[2] = v50;
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v54 = InternalUtil.invokeSpread();
            v56 = v54.booleanValue();
            if (v56 == 0) {
                return;
            }
            if (v22 == 0) {
                // goto LABEL_456;
            }
            if (((int)(NativeSupport.raw(10215, v736))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                if (lookup == 0) {
                    // goto LABEL_312;
                }
                v357 = Object.lookup();
                // goto LABEL_312;
                v58 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v368 = NativeSupport.raw(a1, 3, Class.class, 0);
                v58 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
                v58 = env;
                if (String.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v368, 1, String.class);
                v58 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v368, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_312;
                }
                v374 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                // goto LABEL_312;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_312;
                }
                v376 = env;
                if (self.findStatic == 0) {
                    v72 = NativeSupport.raw(a1);
                    // goto LABEL_348;
                }
                v718 = NativeSupport.raw(a1, "c");
                v739 = v357.findStatic();
                // goto LABEL_312;
                v58 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v379 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v374, MethodHandles.Lookup.class, v736);
                v58 = env;
                if (Object.class == 0) {
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, v379, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                v384 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_452:
                    v72 = NativeSupport.raw(a1);
                    // label LABEL_348:
                    v113 = env;
                    if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
                        if ((v72 instanceof Pl) != 0) {
                            // goto LABEL_397;
                        }
                        // goto LABEL_504;
                    }
                    // goto LABEL_350;
                    // goto LABEL_446;
                }
                v386 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v379[1] = v386;
                v379[2] = Long.TYPE;
                // label LABEL_312:
                // goto LABEL_348;
                v58 = env;
                if (Object.class == 0) {
                    // label LABEL_347:
                    v72 = NativeSupport.raw(a1);
                    // goto LABEL_348;
                }
                v392 = NativeSupport.raw(a1, 3, Object.class, 0, v379);
                v392[0] = v357;
                v392[1] = "\u00ca";
                v392[2] = v390;
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_312;
                }
                v736 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_312;
                }
                v736 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v398 = NewGlobalRef(v736);
                v736 = sub_46EF4360ED20(a1, 10215, v398);
            }
            v58 = env;
            v59 = NativeSupport.raw(a1, 3, Object.class, 0);
            v59[0] = arg0;
            v64 = Long.valueOf();
            v59[1] = v64;
            v65 = Long.valueOf();
            v59[2] = v65;
            v69 = InternalUtil.invokeSpread();
            v71 = env;
            if (NativeSupport.hasException()) {
                v72 = NativeSupport.raw(a1);
                // goto LABEL_348;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                v384 = env;
                v508 = NativeSupport.raw(a1, LD.class, LD.z);
                v510 = env;
                if ((NativeSupport.raw(a1, v69, v508)) == 0) {
                    return;
                }
                // label LABEL_456:
                if (((int)(NativeSupport.raw(10221, v736))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_471;
                    }
                    if (lookup == 0) {
                        // goto LABEL_471;
                    }
                    v533 = Object.lookup();
                    // goto LABEL_471;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v572 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v571 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
                    v571 = env;
                    if (String.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v572, 1, String.class);
                    v571 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v572, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_471;
                    }
                    v578 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_471;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_471;
                    }
                    v580 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_642;
                    }
                    v726 = NativeSupport.raw(a1, "c");
                    v739 = v533.findStatic();
                    // goto LABEL_471;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v583 = NativeSupport.raw(a1, 3, Class.class, 0, v726, v578, MethodHandles.Lookup.class);
                    v571 = env;
                    if (Object.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v583, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    v588 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_643;
                    }
                    v590 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v583[1] = v590;
                    v583[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_471;
                    }
                    v594 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v571 = env;
                    if (Object.class == 0) {
                        // goto LABEL_641;
                    }
                    v596 = NativeSupport.raw(a1, 3, Object.class, 0, v583);
                    v596[0] = v533;
                    v596[1] = "\u00ca";
                    v596[2] = v594;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v602 = NewGlobalRef(v736);
                    v736 = sub_46EF4360ED20(a1, 10221, v602);
                }
                v516 = env;
                v517 = NativeSupport.raw(a1, 3, Object.class, 0);
                v517[0] = arg0;
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_471;
                }
                v522 = Long.valueOf();
                v517[1] = v522;
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v523 = Long.valueOf();
                v517[2] = v523;
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_471;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_471;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_471;
                }
                v527 = InternalUtil.invokeSpread();
                v529 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_467:
                    v531 = NativeSupport.raw(a1);
                    // label LABEL_472:
                    v135 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_503;
                    }
                    if ((NativeSupport.raw(a1, v531, Pl.class)) == 0) {
                        // goto LABEL_504;
                    }
                    // goto LABEL_474;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_471;
                }
                if (self == 0) {
                    v588 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_643;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                }
                if (uw.class == 0) {
                    // goto LABEL_471;
                }
                v588 = env;
                v604 = NativeSupport.raw(a1, self, self.G);
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (((int)(NativeSupport.raw(10223, v736))) != 0) {
                    // label LABEL_542:
                    v571 = env;
                    if (Object.class == 0) {
                        // goto LABEL_641;
                    }
                    v607 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v607[0] = v604;
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_471;
                    }
                    v612 = Long.valueOf();
                    v607[1] = v612;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v613 = Long.valueOf();
                    v607[2] = v613;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_471;
                    }
                    v617 = InternalUtil.invokeSpread();
                    v529 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_467;
                    }
                    v619 = NativeSupport.raw(a1);
                    v620 = env;
                    if (v619 != 0) {
                        // label LABEL_647:
                        v531 = NativeSupport.raw(a1);
                        // goto LABEL_472;
                    }
                    if ((NativeSupport.raw(a1, v527, v617)) == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(10224, v736))) != 0) {
                        // goto LABEL_583;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_471;
                    }
                    if (lookup == 0) {
                        // goto LABEL_471;
                    }
                    v623 = Object.lookup();
                    // goto LABEL_471;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v625 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v571 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v625, 0, MethodHandles.Lookup.class);
                    v571 = env;
                    if (String.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v625, 1, String.class);
                    v571 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_641;
                    }
                    NativeSupport.raw(a1, v625, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_471;
                    }
                    v631 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_471;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_471;
                    }
                    v580 = env;
                    NativeSupport.raw(a1, aBxes);
                    v738 = v623.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    v620 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_646;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_641;
                    }
                    v639 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v639[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    v620 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_646:
                        // goto LABEL_647;
                    }
                    v644 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v639[1] = v644;
                    if (MethodType.class == 0) {
                        // goto LABEL_471;
                    }
                    v646 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v571 = env;
                    if (Object.class == 0) {
                        // label LABEL_641:
                        v531 = NativeSupport.raw(a1);
                        // goto LABEL_472;
                    }
                    v648 = NativeSupport.raw(a1, 3, Object.class, 0, v639, v631);
                    v648[0] = v623;
                    v648[1] = "m";
                    v648[2] = v646;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_471;
                    }
                    v736 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v654 = NewGlobalRef(v736);
                    v736 = sub_46EF4360ED20(a1, 10224, v654);
                    // label LABEL_583:
                    v571 = env;
                    v656 = NativeSupport.raw(a1, 2, Object.class, 0, v607);
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_471;
                    }
                    v660 = Integer.valueOf();
                    v656[0] = v660;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_471;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_471;
                    }
                    v664 = Long.valueOf();
                    v656[1] = v664;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_471;
                    }
                    v668 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_471;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_471;
                    }
                    v670 = v668.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // label LABEL_602:
                    self.r = v670;
                    return;
                    // goto LABEL_471;
                    v620 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_602;
                    // label LABEL_471:
                    v531 = NativeSupport.exceptionOccurred();
                    // goto LABEL_472;
                    // goto LABEL_646;
                    // goto LABEL_641;
                    // label LABEL_642:
                    v531 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                if (lookup == 0) {
                    // goto LABEL_471;
                }
                v738 = Object.lookup();
                // goto LABEL_471;
                v571 = env;
                if (Class.class == 0) {
                    // goto LABEL_641;
                }
                v677 = NativeSupport.raw(a1, 3, Class.class, 0);
                v571 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v677, 0, MethodHandles.Lookup.class);
                v571 = env;
                if (String.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v677, 1, String.class);
                v571 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v677, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_471;
                }
                v683 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (uw.class == 0) {
                    // goto LABEL_471;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                v580 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_642;
                }
                v730 = NativeSupport.raw(a1, "c");
                v738 = v738.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (fS.class == 0) {
                    // goto LABEL_471;
                }
                v571 = env;
                if (Class.class == 0) {
                    // goto LABEL_641;
                }
                v690 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v683, MethodHandles.Lookup.class);
                v571 = env;
                if (Object.class == 0) {
                    // goto LABEL_641;
                }
                NativeSupport.raw(a1, v690, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                v588 = env;
                v696 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v690[1] = v696;
                v690[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                v699 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v571 = env;
                if (Object.class == 0) {
                    // goto LABEL_641;
                }
                v701 = NativeSupport.raw(a1, 3, Object.class, 0, v690);
                v701[0] = v738;
                v701[1] = "\u00ca";
                v701[2] = v699;
                if (InternalUtil.class == 0) {
                    // goto LABEL_471;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_471;
                }
                v736 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_471;
                }
                v736 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v707 = NewGlobalRef(v736);
                v736 = sub_46EF4360ED20(a1, 10223, v707);
                // goto LABEL_542;
                // label LABEL_643:
                v531 = NativeSupport.raw(a1);
                // goto LABEL_472;
                v111 = NativeSupport.raw(a1);
                v147 = env;
                if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
                    // label LABEL_474:
                    if (((int)(NativeSupport.raw(10226, v736))) != 0) {
                        // label LABEL_131:
                        v149 = new Object[3];
                        v149[0] = v111;
                        v155 = Long.valueOf();
                        v149[1] = v155;
                        v156 = Long.valueOf();
                        v149[2] = v156;
                        v160 = InternalUtil.invokeSpread();
                        if (v160 == 0) {
                            // goto LABEL_300;
                        }
                        v161 = env;
                        // label LABEL_510:
                        NativeSupport.raw(a1, v160);
                        return;
                    }
                    v536 = Object.lookup();
                    return;
                    v538 = new Class[3];
                    v538[0] = MethodHandles.Lookup.class;
                    v538[1] = String.class;
                    v538[2] = MethodType.class;
                    v545 = MethodType.methodType();
                    return;
                    v536.findStatic();
                    return;
                    v550 = new Class[3];
                    v553 = env;
                    NativeSupport.raw(a1, v550, 0, Object.class);
                    v550[1] = Long.TYPE;
                    v550[2] = Long.TYPE;
                    v561 = MethodType.methodType();
                    v563 = new Object[3];
                    v563[0] = v536;
                    v563[1] = "\u00df";
                    v563[2] = v561;
                    v736 = InternalUtil.invokeMethodHandle();
                    v736 = InternalUtil.spreadOf();
                    v198 = NewGlobalRef(v736);
                    // label LABEL_170:
                    v736 = sub_46EF4360ED20(a1, 10226, v198);
                    // goto LABEL_131;
                }
                // label LABEL_509:
                v161 = env;
                // goto LABEL_510;
                // label LABEL_508:
                NativeSupport.raw(a1);
                // goto LABEL_509;
                // goto LABEL_452;
            }
            // goto LABEL_312;
            // goto LABEL_347;
            // goto LABEL_112;
            // goto LABEL_127;
            // label LABEL_112:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_503;
            }
            if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
                // goto LABEL_504;
            }
            // goto LABEL_130;
            // label LABEL_127:
            v145 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
            // label LABEL_291:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_113;
            // label LABEL_126:
            v145 = NativeSupport.raw(a1);
            // label LABEL_128:
            v147 = env;
            if (Pl.class == 0) {
                // goto LABEL_508;
            }
            if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                // goto LABEL_509;
            }
            // label LABEL_130:
            if (((int)(NativeSupport.raw(10214, v736))) != 0) {
                // goto LABEL_131;
            }
            v165 = Object.lookup();
            return;
            v167 = new Class[3];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v174 = MethodType.methodType();
            return;
            v165.findStatic();
            return;
            v179 = new Class[3];
            v182 = env;
            NativeSupport.raw(a1, v179, 0, Object.class);
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            v190 = MethodType.methodType();
            v192 = new Object[3];
            v192[0] = v165;
            v192[1] = "\u00df";
            v192[2] = v190;
            v736 = InternalUtil.invokeMethodHandle();
            v736 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v736);
            // goto LABEL_170;
        }
        if (((int)(NativeSupport.raw(10201, v736))) != 0) {
            // goto LABEL_19;
        }
        // label LABEL_95:
        v110 = NativeSupport.exceptionOccurred();
        // goto LABEL_96;
        v202 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v203 = NativeSupport.raw(a1, 3, Class.class, 0);
        v202 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
        v202 = env;
        if (String.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v203, 1, String.class);
        v202 = env;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v203, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (uw.class == 0) {
            // goto LABEL_95;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v213 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v739 = v109.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (Boolean.class == 0) {
                // goto LABEL_95;
            }
            v219 = env;
            v740 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v202 = env;
            // label LABEL_197:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_96;
            NativeSupport.raw(a1, v221, 0, v222);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v219 = env;
            v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[1] = v227;
            v221[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            v231 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v202 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v221, v209);
            v233[0] = v109;
            v233[1] = "\u00ca";
            v233[2] = v231;
            v736 = InternalUtil.invokeMethodHandle();
            v736 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v736);
            v736 = sub_46EF4360ED20(a1, 10201, v239);
            // label LABEL_19:
            v24 = env;
            if (Object.class == 0) {
                v111 = NativeSupport.raw(a1);
                v113 = env;
                if (Pl.class == 0) {
                    // goto LABEL_446;
                }
                if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                    if ((v111 instanceof Pl) == 0) {
                        // goto LABEL_504;
                    }
                    // goto LABEL_250;
                }
                // goto LABEL_98;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = self;
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
            v37 = v35.booleanValue();
            if (v37 == 0) {
                return;
            }
            // goto LABEL_33;
            // goto LABEL_95;
            // goto LABEL_95;
            // goto LABEL_197;
            v110 = NativeSupport.raw(a1);
        } else {
            v110 = NativeSupport.raw(a1);
        }
        // label LABEL_96:
        v113 = env;
        if (Pl.class == 0) {
            // goto LABEL_446;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            v138 = env;
            // label LABEL_121:
            v142 = NativeSupport.raw(a1, v110, Pl.class);
            // label LABEL_249:
            if (v142 == 0) {
                // goto LABEL_504;
            }
            // label LABEL_250:
            if (((int)(NativeSupport.raw(10207, v736))) == 0) {
                v319 = Object.lookup();
                return;
                v321 = new Class[3];
                v321[0] = MethodHandles.Lookup.class;
                v321[1] = String.class;
                v321[2] = MethodType.class;
                v328 = MethodType.methodType();
                return;
                v319.findStatic();
                return;
                v333 = new Class[3];
                v336 = env;
                NativeSupport.raw(a1, v333, 0, Object.class);
                v333[1] = Long.TYPE;
                v333[2] = Long.TYPE;
                v344 = MethodType.methodType();
                v346 = new Object[3];
                v346[0] = v319;
                v346[1] = "\u00df";
                v346[2] = v344;
                v736 = InternalUtil.invokeMethodHandle();
                v736 = InternalUtil.spreadOf();
                v352 = NewGlobalRef(v736);
                v736 = sub_46EF4360ED20(a1, 10207, v352);
            }
            v306 = new Object[3];
            v306[0] = v110;
            v312 = Long.valueOf();
            v306[1] = v312;
            v313 = Long.valueOf();
            v306[2] = v313;
            v317 = InternalUtil.invokeSpread();
            if (v317 == 0) {
                // goto LABEL_300;
            }
            // goto LABEL_261;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(10204, v736))) != 0) {
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        if (lookup == 0) {
            // goto LABEL_119;
        }
        v137 = Object.lookup();
        // goto LABEL_119;
        v116 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v276 = NativeSupport.raw(a1, 3, Class.class, 0);
        v116 = env;
        // label LABEL_246:
        v131 = NativeSupport.raw(a1);
        // goto LABEL_247;
        NativeSupport.raw(a1, v276, 2, v279);
        if (methodType == 0) {
            // goto LABEL_119;
        }
        v283 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        // goto LABEL_119;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        v285 = env;
        if (self.findStatic == 0) {
            v131 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v714 = NativeSupport.raw(a1, "c");
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (Pl.class == 0) {
            // goto LABEL_304;
        }
        v290 = env;
        v291 = NativeSupport.raw(a1, 3, Class.class, 0, v714, v283, MethodHandles.Lookup.class);
        v290 = env;
        NativeSupport.raw(a1, v291, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_245;
        }
        v296 = env;
        if (Long.TYPE == 0) {
            v303 = NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v291[1] = v298;
        v291[2] = Long.TYPE;
        // label LABEL_245:
        // label LABEL_321:
        v138 = env;
        // goto LABEL_121;
        v290 = env;
        v359 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
        v359[0] = v137;
        v359[1] = "\u00df";
        v359[2] = v302;
        v736 = InternalUtil.invokeMethodHandle();
        v736 = InternalUtil.spreadOf();
        v365 = NewGlobalRef(v736);
        v736 = sub_46EF4360ED20(a1, 10204, v365);
        // label LABEL_99:
        v116 = env;
        v117 = NativeSupport.raw(a1, 3, Object.class, 0);
        v117[0] = v303;
        v123 = Long.valueOf();
        v117[1] = v123;
        v124 = Long.valueOf();
        v117[2] = v124;
        v128 = InternalUtil.invokeSpread();
        v130 = env;
        if (NativeSupport.hasException()) {
            v131 = NativeSupport.raw(a1);
            // label LABEL_247:
            v135 = env;
            if (Pl.class == 0) {
                // goto LABEL_503;
            }
            v142 = NativeSupport.raw(a1, v131, Pl.class);
            // goto LABEL_249;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v128 != 0) {
                Throw(v128);
            } else {
                v355 = env;
                if (NullPointerException.class == 0) {
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_119:
        v131 = NativeSupport.exceptionOccurred();
        // goto LABEL_247;
        // goto LABEL_246;
        // goto LABEL_245;
        v303 = NativeSupport.raw(a1);
        // goto LABEL_321;
    }

    // native EA: 0x46ef419c2d50  ((La/zr;)Z)
    // lift confidence: low
    public boolean A(zr arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            byte v25;
            byte v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v45;
            long v48;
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
            long v92;
            long v94;
            byte v96;
            long v98;
            long v99;
            long v101;
            long v103;
            long v109;
            long v110;
            long v115;
            long v116;
            long v118;
            long v119;
            long v120;
            long v122;
            long v128;
            long v130;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v147;
            long v149;
            long v152;
            long v153;
            long v155;
            long v159;
            long v160;
            long v164;
            long v166;
            long v167;
            long v168;
            long v172;
            long v178;
            long v179;
            long v183;
            long v185;
            long v186;
            long v188;
            long v190;
            long v191;
            byte v193;
            long v195;
            byte v199;
            long v201;
            long v202;
            long v208;
            long v212;
            long v217;
            long v219;
            long v220;
            long v224;
            long v228;
            long v230;
            long v236;
            long v238;
            long v239;
            long v242;
            long v246;
            long v248;
            long v253;
            long v254;
            long v259;
            long v261;
            long v265;
            long v266;
            long v268;
            long v275;
            long v277;
            long v282;
            long v283;
            long v288;
            long v290;
            long v294;
            long v295;
            long v309;
            long v346;
            long v347;
            long v353;
            long v354;
            long v355;
            long v359;
            long v360;
            long v367;
            long v369;
            long v374;
            long v375;
            long v380;
            long v382;
            long v386;
            long v387;
            long v389;
            long v390;
            long v392;
            long v393;
            long v397;
            long v403;
            long v405;
            long v411;
            long v413;
            long v419;
            long v423;
            long v425;
            long v431;
            long v434;
            long v440;
            long v441;
            long v446;
            long v448;
            long v455;
            long v460;
            long v463;
            long v471;
            long v473;
            long v479;
            long v481;
            long v482;
            long v485;
            long v489;
            long v493;
            long v496;
            long v497;
            long v501;
            long v504;
            long v507;
            long v509;
            long v515;
            long v519;
            long v521;
            long v524;
            long v527;
            long v541;
            long v584;
            long v590;
            long v591;
            long v595;
            long v599;
            long v605;
            long v606;
            long v610;
            byte v612;
            long v613;
            long v616;
            long v621;
            long v623;
            long v624;
            long v630;
            long v634;
            long v639;
            long v640;
            long v644;
            long v646;
            long v649;
            long v652;
            long v654;
            long v660;
            long v666;
            long v671;
            long v675;
            long v677;
            long v683;
            long v685;
            long v691;
            long v694;
            long v700;
            long v703;
            long v709;
            long v712;
            long v714;
            long v720;
            long v728;
            long v730;
            long v736;
            long v739;
            long v741;
            long v747;
            long v748;
            long v754;
            long v755;
            long v758;
            long v760;
            long v764;
            long v769;
            long v774;
            long v776;
            long v782;
            long v783;
            long v784;
            long v786;

        if (((int)(NativeSupport.raw(10229, v782))) == 0) {
            v45 = Object.lookup();
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v45.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v45;
            v74[1] = "\u00df";
            v74[2] = v72;
            v782 = InternalUtil.invokeMethodHandle();
            v782 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v782);
            v782 = sub_46EF4360ED20(a1, 10229, v80);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (v22 != 0) {
            // label LABEL_18:
            v24 = env;
            v25 = NativeSupport.raw(a1, self, Boolean.class);
            if (v25 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_110;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_110;
                }
                v28 = self.booleanValue();
                if (v22 != 0) {
                    if (v28 == 0) {
                        return false;
                    }
                    // goto LABEL_26;
                }
                if (v28 == 0) {
                    return false;
                }
                if (((int)(NativeSupport.raw(10245, v782))) != 0) {
                    // goto LABEL_290;
                }
                v392 = Object.lookup();
                v481 = env;
                if (Class.class == 0) {
                    // goto LABEL_426;
                }
                v482 = NativeSupport.raw(a1, 3, Class.class, 0);
                v481 = env;
                // label LABEL_426:
                v393 = NativeSupport.raw(a1);
                // label LABEL_327:
                v122 = env;
                if ((NativeSupport.raw(a1, v393, Pl.class)) == 0) {
                    if ((v393 instanceof Pl) == 0) {
                        // goto LABEL_539;
                    }
                    // goto LABEL_452;
                }
                // goto LABEL_132;
                // goto LABEL_538;
                NativeSupport.raw(a1, v482, 2, v485);
                v489 = Object.methodType();
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_296;
                }
                v493 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_594;
                }
                v769 = NativeSupport.raw(a1, "c");
                v783 = v392.findStatic();
                // goto LABEL_296;
                v496 = env;
                if (Class.class == 0) {
                    // goto LABEL_625;
                }
                v497 = NativeSupport.raw(a1, 2, Class.class, 0, v769, v489);
                if (Long.class == 0) {
                    // goto LABEL_296;
                }
                v501 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_627;
                }
                v504 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v497[0] = v504;
                v497[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_296;
                }
                v507 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                v496 = env;
                if (Object.class == 0) {
                    // label LABEL_625:
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v509 = NativeSupport.raw(a1, 3, Object.class, 0, v497);
                v509[0] = v392;
                v509[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v509[2] = v507;
                if (InternalUtil.class == 0) {
                    // goto LABEL_296;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_296;
                }
                v782 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_296;
                }
                v782 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                v515 = NewGlobalRef(v782);
                v782 = sub_46EF4360ED20(a1, 10245, v515);
                // label LABEL_290:
                v346 = env;
                if (Object.class == 0) {
                    // goto LABEL_533;
                }
                v347 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_532;
                }
                if (Long.class == 0) {
                    // goto LABEL_532;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_532;
                }
                v353 = Long.valueOf();
                v347[0] = v353;
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                v354 = Long.valueOf();
                v347[1] = v354;
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_532;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_532;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_532;
                }
                v519 = InternalUtil.invokeSpread();
                v521 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_439:
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_296;
                }
                if (((int)(NativeSupport.raw(10247, v782))) != 0) {
                    // label LABEL_505:
                    v346 = env;
                    v584 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
                    v584[0] = v519;
                    v590 = Long.valueOf();
                    v584[1] = v590;
                    v591 = Long.valueOf();
                    v584[2] = v591;
                    v595 = InternalUtil.invokeSpread();
                    v521 = env;
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (((int)(NativeSupport.raw(10253, v782))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_167;
                            }
                            if (lookup == 0) {
                                // goto LABEL_167;
                            }
                            v712 = Object.lookup();
                            // goto LABEL_167;
                            v359 = env;
                            if (Class.class == 0) {
                                // goto LABEL_660;
                            }
                            v714 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v359 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_660;
                            }
                            NativeSupport.raw(a1, v714, 0, MethodHandles.Lookup.class);
                            v359 = env;
                            if (String.class == 0) {
                                // goto LABEL_660;
                            }
                            NativeSupport.raw(a1, v714, 1, String.class);
                            v359 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_660;
                            }
                            NativeSupport.raw(a1, v714, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_167;
                            }
                            v720 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            if (uw.class == 0) {
                                // goto LABEL_167;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_167;
                            }
                            v369 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_661;
                            }
                            NativeSupport.raw(a1, "c");
                            v784 = v712.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_167;
                            }
                            v728 = env;
                            if (Boolean.TYPE == 0) {
                                // goto LABEL_669;
                            }
                            v786 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v359 = env;
                            if (Class.class == 0) {
                                // goto LABEL_660;
                            }
                            v730 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v359 = env;
                            if (Object.class == 0) {
                                // goto LABEL_660;
                            }
                            NativeSupport.raw(a1, v730, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_167;
                            }
                            v728 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_669:
                                v191 = NativeSupport.raw(a1);
                                // goto LABEL_168;
                            }
                            v736 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v730[1] = v736;
                            v730[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_167;
                            }
                            v739 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            v359 = env;
                            if (Object.class == 0) {
                                // label LABEL_660:
                                v191 = NativeSupport.raw(a1);
                                // goto LABEL_168;
                            }
                            v741 = NativeSupport.raw(a1, 3, Object.class, 0, v730, v720);
                            v741[0] = v712;
                            v741[1] = "\u00ca";
                            v741[2] = v739;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_167;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_167;
                            }
                            v782 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_167;
                            }
                            v782 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            v747 = NewGlobalRef(v782);
                            v782 = sub_46EF4360ED20(a1, 10253, v747);
                        }
                        v359 = env;
                        v599 = NativeSupport.raw(a1, 3, Object.class, 0, v584);
                        v599[0] = v595;
                        v605 = Long.valueOf();
                        v599[1] = v605;
                        v606 = Long.valueOf();
                        v599[2] = v606;
                        v610 = InternalUtil.invokeSpread();
                        v612 = v610.booleanValue();
                        if (v612 == 0) {
                            return false;
                        }
                        // label LABEL_26:
                        if (((int)(NativeSupport.raw(10256, v782))) != 0) {
                            // goto LABEL_27;
                        }
                        // label LABEL_322:
                        v390 = NativeSupport.exceptionOccurred();
                        // goto LABEL_358;
                        v30 = env;
                        v397 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v30 = env;
                        NativeSupport.raw(a1, v397, 0, MethodHandles.Lookup.class);
                        v30 = env;
                        NativeSupport.raw(a1, v397, 1, String.class);
                        v30 = env;
                        NativeSupport.raw(a1, v397, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_322;
                        }
                        v403 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_322;
                        }
                        // goto LABEL_322;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_322;
                        }
                        v405 = env;
                        if (self.findStatic != 0) {
                            NativeSupport.raw(a1, "c");
                            v389.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_322;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_322;
                            }
                            v411 = env;
                            v784 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v30 = env;
                            if (Class.class == 0) {
                                // goto LABEL_357;
                            }
                            v413 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v30 = env;
                            if (Object.class == 0) {
                                // goto LABEL_357;
                            }
                            NativeSupport.raw(a1, v413, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_322;
                            }
                            v411 = env;
                            v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v413[1] = v419;
                            v413[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_322;
                            }
                            v423 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_322;
                            }
                            v30 = env;
                            v425 = NativeSupport.raw(a1, 3, Object.class, 0, v413, v403);
                            v425[0] = v389;
                            v425[1] = "\u00ca";
                            v425[2] = v423;
                            v782 = InternalUtil.invokeMethodHandle();
                            v782 = InternalUtil.spreadOf();
                            v431 = NewGlobalRef(v782);
                            v782 = sub_46EF4360ED20(a1, 10256, v431);
                            // label LABEL_27:
                            v30 = env;
                            v31 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v31[0] = arg0;
                            v37 = Long.valueOf();
                            v31[1] = v37;
                            v38 = Long.valueOf();
                            v31[2] = v38;
                            v42 = InternalUtil.invokeSpread();
                            v42.booleanValue();
                            return false;
                            // goto LABEL_322;
                            // goto LABEL_357;
                            // goto LABEL_322;
                            // goto LABEL_357;
                            v390 = NativeSupport.raw(a1);
                        } else {
                            v390 = NativeSupport.raw(a1);
                        }
                        // label LABEL_358:
                        v130 = env;
                        if ((NativeSupport.raw(a1, v390, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(10258, v782))) == 0) {
                                v446 = Object.lookup();
                                return false;
                                v448 = new Class[3];
                                v448[0] = MethodHandles.Lookup.class;
                                v448[1] = String.class;
                                v448[2] = MethodType.class;
                                v455 = MethodType.methodType();
                                return false;
                                v446.findStatic();
                                return false;
                                v460 = new Class[3];
                                v463 = env;
                                NativeSupport.raw(a1, v460, 0, Object.class);
                                v460[1] = Long.TYPE;
                                v460[2] = Long.TYPE;
                                v471 = MethodType.methodType();
                                v473 = new Object[3];
                                v473[0] = v446;
                                v473[1] = "\u00df";
                                v473[2] = v471;
                                v782 = InternalUtil.invokeMethodHandle();
                                v782 = InternalUtil.spreadOf();
                                v479 = NewGlobalRef(v782);
                                v782 = sub_46EF4360ED20(a1, 10258, v479);
                            }
                            v434 = new Object[3];
                            v434[0] = v390;
                            v440 = Long.valueOf();
                            v434[1] = v440;
                            v441 = Long.valueOf();
                            v434[2] = v441;
                            v309 = InternalUtil.invokeSpread();
                            // label LABEL_462:
                            if (v309 == 0) {
                                return false;
                            }
                            // goto LABEL_463;
                        }
                        // label LABEL_539:
                        v541 = env;
                        // goto LABEL_540;
                        // label LABEL_500:
                        NativeSupport.raw(a1);
                        // goto LABEL_539;
                        // label LABEL_357:
                        v390 = NativeSupport.raw(a1);
                        // goto LABEL_358;
                        // goto LABEL_167;
                        // goto LABEL_660;
                    }
                    // goto LABEL_296;
                    // goto LABEL_439;
                    // goto LABEL_532;
                    // label LABEL_296:
                    v355 = NativeSupport.exceptionOccurred();
                    // goto LABEL_297;
                    // label LABEL_532:
                    v613 = NativeSupport.exceptionOccurred();
                    // goto LABEL_534;
                    // label LABEL_533:
                    v613 = NativeSupport.raw(a1);
                    // label LABEL_534:
                    v122 = env;
                    if ((NativeSupport.raw(a1, v613, Pl.class)) == 0) {
                        v616 = env;
                        // label LABEL_537:
                        v193 = NativeSupport.raw(a1, v613, Pl.class);
                        // label LABEL_170:
                        if (v193 == 0) {
                            // goto LABEL_539;
                        }
                        // goto LABEL_452;
                    }
                    // label LABEL_132:
                    if (((int)(NativeSupport.raw(10250, v782))) != 0) {
                        // label LABEL_133:
                        v152 = env;
                        if (Object.class == 0) {
                            v167 = NativeSupport.raw(a1);
                            // goto LABEL_450;
                        }
                        v153 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v153[0] = v613;
                        // label LABEL_449:
                        v167 = NativeSupport.exceptionOccurred();
                        // goto LABEL_450;
                        v159 = v155.method();
                        v153[1] = v159;
                        v160 = InternalUtil.class.method();
                        v153[2] = v160;
                        v164 = InternalUtil.invokeSpread();
                        v166 = env;
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v164 != 0) {
                                Throw(v164);
                            } else {
                                v527 = env;
                                if (NullPointerException.class == 0) {
                                    v167 = NativeSupport.raw(a1);
                                    // goto LABEL_450;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // goto LABEL_449;
                        // goto LABEL_167;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_167;
                    }
                    if (lookup == 0) {
                        // goto LABEL_167;
                    }
                    v190 = Object.lookup();
                    // goto LABEL_167;
                    v359 = env;
                    v360 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v359 = env;
                    NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
                    v359 = env;
                    NativeSupport.raw(a1, v360, 1, String.class);
                    v359 = env;
                    NativeSupport.raw(a1, v360, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_167;
                    }
                    v367 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_167;
                    }
                    // goto LABEL_167;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_167;
                    }
                    v369 = env;
                    v764 = NativeSupport.raw(a1, "c");
                    v190.findStatic();
                    v374 = env;
                    v375 = NativeSupport.raw(a1, 3, Class.class, 0, v764, v367);
                    v374 = env;
                    NativeSupport.raw(a1, v375, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_318;
                    }
                    v380 = env;
                    if (Long.TYPE == 0) {
                        v387 = NativeSupport.raw(a1);
                        // goto LABEL_624;
                    }
                    v382 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v375[1] = v382;
                    v375[2] = Long.TYPE;
                    // label LABEL_318:
                    // label LABEL_624:
                    v616 = env;
                    // goto LABEL_537;
                    v374 = env;
                    v703 = NativeSupport.raw(a1, 3, Object.class, 0, v375);
                    v703[0] = v190;
                    v703[1] = "\u00df";
                    v703[2] = v386;
                    v782 = InternalUtil.invokeMethodHandle();
                    v782 = InternalUtil.spreadOf();
                    v709 = NewGlobalRef(v782);
                    v782 = sub_46EF4360ED20(a1, 10250, v709);
                    // goto LABEL_133;
                    // goto LABEL_318;
                    v387 = NativeSupport.raw(a1);
                    // goto LABEL_624;
                    // label LABEL_443:
                    v309 = NativeSupport.exceptionOccurred();
                    // label LABEL_463:
                    v541 = env;
                    // label LABEL_540:
                    NativeSupport.raw(a1, v309);
                    return false;
                    // label LABEL_167:
                    v191 = NativeSupport.exceptionOccurred();
                    // label LABEL_168:
                    v130 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_500;
                    }
                    v193 = NativeSupport.raw(a1, v191, Pl.class);
                    // goto LABEL_170;
                    // label LABEL_661:
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                    // goto LABEL_660;
                    // label LABEL_538:
                    NativeSupport.raw(a1);
                    // goto LABEL_539;
                }
                if (Object.class == 0) {
                    // goto LABEL_296;
                }
                if (lookup == 0) {
                    // goto LABEL_296;
                }
                v652 = Object.lookup();
                // goto LABEL_296;
                v496 = env;
                if (Class.class == 0) {
                    // goto LABEL_625;
                }
                v654 = NativeSupport.raw(a1, 3, Class.class, 0);
                v496 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_625;
                }
                NativeSupport.raw(a1, v654, 0, MethodHandles.Lookup.class);
                v496 = env;
                if (String.class == 0) {
                    // goto LABEL_625;
                }
                NativeSupport.raw(a1, v654, 1, String.class);
                v496 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_625;
                }
                NativeSupport.raw(a1, v654, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_296;
                }
                v660 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                if (uw.class == 0) {
                    // goto LABEL_296;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_296;
                }
                v493 = env;
                v776 = NativeSupport.raw(a1, "c");
                v652.findStatic();
                // goto LABEL_296;
                v496 = env;
                v666 = NativeSupport.raw(a1, 3, Class.class, 0, v776, v660);
                v496 = env;
                NativeSupport.raw(a1, v666, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_296;
                }
                v501 = env;
                v671 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v666[1] = v671;
                v666[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_296;
                }
                v675 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                v496 = env;
                v677 = NativeSupport.raw(a1, 3, Object.class, 0, v666);
                v677[0] = v652;
                v677[1] = "\u00ca";
                v677[2] = v675;
                if (InternalUtil.class == 0) {
                    // goto LABEL_296;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_296;
                }
                v782 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_296;
                }
                v782 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                v683 = NewGlobalRef(v782);
                v782 = sub_46EF4360ED20(a1, 10247, v683);
                // goto LABEL_505;
                // goto LABEL_625;
                // label LABEL_627:
                v355 = NativeSupport.raw(a1);
                // label LABEL_297:
                v122 = env;
                if ((NativeSupport.raw(a1, v355, Pl.class)) == 0) {
                    v193 = v355 instanceof Pl;
                    // goto LABEL_170;
                }
                // goto LABEL_132;
                // goto LABEL_538;
                // goto LABEL_625;
                // label LABEL_594:
                v355 = NativeSupport.raw(a1);
                // goto LABEL_297;
                v393 = NativeSupport.exceptionOccurred();
                // goto LABEL_327;
                // goto LABEL_110;
        }
            v24 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_110:
            v128 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
            v128 = NativeSupport.raw(a1);
            // label LABEL_112:
            v130 = env;
            if (Pl.class == 0) {
                // goto LABEL_500;
            }
            if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                // goto LABEL_539;
            }
            if (((int)(NativeSupport.raw(10242, v782))) != 0) {
                // label LABEL_115:
                v132 = env;
                if (Object.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    v130 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_500;
                    }
                    if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                        // goto LABEL_539;
                    }
                    // goto LABEL_132;
                }
                v133 = NativeSupport.raw(a1, 3, Object.class, 0, v755);
                v133[0] = v120;
                v139 = Long.valueOf();
                v133[1] = v139;
                v140 = Long.valueOf();
                v133[2] = v140;
                v144 = InternalUtil.invokeSpread();
                v146 = env;
                if (NativeSupport.hasException()) {
                    v147 = NativeSupport.raw(a1);
                    // label LABEL_130:
                    v130 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_500;
                    }
                    if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                        // goto LABEL_539;
                    }
                    // goto LABEL_132;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v144 != 0) {
                        Throw(v144);
                    } else {
                        v524 = env;
                        if (NullPointerException.class == 0) {
                            v147 = NativeSupport.raw(a1);
                            // goto LABEL_130;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_129:
                v147 = NativeSupport.exceptionOccurred();
                // goto LABEL_130;
            }
            if (Object.class == 0) {
                // goto LABEL_129;
            }
            if (lookup == 0) {
                // goto LABEL_129;
            }
            v149 = Object.lookup();
            // goto LABEL_129;
            v238 = env;
            if (Class.class == 0) {
                // goto LABEL_287;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v238 = env;
            // label LABEL_287:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_130;
            NativeSupport.raw(a1, v239, 2, v242);
            if (methodType == 0) {
                // goto LABEL_129;
            }
            v246 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            // goto LABEL_129;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_129;
            }
            v248 = env;
            if (self.findStatic == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            v758 = NativeSupport.raw(a1, "c");
            v149.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (Pl.class == 0) {
                // goto LABEL_443;
            }
            v253 = env;
            v254 = NativeSupport.raw(a1, 3, Class.class, 0, v758, v246);
            v253 = env;
            NativeSupport.raw(a1, v254, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_223:
                v266 = NativeSupport.exceptionOccurred();
                // goto LABEL_604;
            }
            v259 = env;
            if (Long.TYPE == 0) {
                v266 = NativeSupport.raw(a1);
                // goto LABEL_604;
            }
            v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v254[1] = v261;
            v254[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_223;
            }
            v265 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_223;
            }
            v253 = env;
            v685 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
            v685[0] = v149;
            v685[1] = "\u00df";
            v685[2] = v265;
            v782 = InternalUtil.invokeMethodHandle();
            v782 = InternalUtil.spreadOf();
            v691 = NewGlobalRef(v782);
            v782 = sub_46EF4360ED20(a1, 10242, v691);
            // goto LABEL_115;
            // goto LABEL_223;
            v266 = NativeSupport.raw(a1);
            // label LABEL_604:
            if ((v266 instanceof Pl) == 0) {
                // goto LABEL_539;
            }
            // goto LABEL_132;
        }
        if (((int)(NativeSupport.raw(10231, v782))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_102;
        }
        if (lookup == 0) {
            // goto LABEL_102;
        }
        v118 = Object.lookup();
        // goto LABEL_102;
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_224;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0);
        v201 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
        v201 = env;
        if (String.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v202, 1, String.class);
        v201 = env;
        if (MethodType.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v202, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_102;
        }
        v208 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (uw.class == 0) {
            // goto LABEL_102;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        v212 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v118.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (Boolean.class == 0) {
                // goto LABEL_102;
            }
            v217 = env;
            v784 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v201 = env;
            // label LABEL_224:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_103;
            NativeSupport.raw(a1, v219, 0, v220);
            if (Long.class == 0) {
                // goto LABEL_102;
            }
            v217 = env;
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v219[1] = v224;
            v219[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_102;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v201 = env;
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v219, v208);
            v230[0] = v118;
            v230[1] = "\u00ca";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_102;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_102;
            }
            v782 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_102;
            }
            v782 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v236 = NewGlobalRef(v782);
            v782 = sub_46EF4360ED20(a1, 10231, v236);
            // label LABEL_69:
            v82 = env;
            if (Object.class == 0) {
                v168 = NativeSupport.raw(a1);
                // label LABEL_146:
                v122 = env;
                if (Pl.class == 0) {
                    // goto LABEL_538;
                }
                if ((NativeSupport.raw(a1, v168, Pl.class)) == 0) {
                    v195 = env;
                    // label LABEL_176:
                    v199 = NativeSupport.raw(a1, v168, Pl.class);
                    // label LABEL_247:
                    if (v199 == 0) {
                        // goto LABEL_539;
                    }
                    // goto LABEL_248;
                }
                // label LABEL_148:
                if (((int)(NativeSupport.raw(10235, v782))) != 0) {
                    // goto LABEL_149;
                }
                if (Object.class == 0) {
                    // goto LABEL_163;
                }
                if (lookup == 0) {
                    // goto LABEL_163;
                }
                v188 = Object.lookup();
                // goto LABEL_163;
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_244;
                }
                v268 = NativeSupport.raw(a1, 3, Class.class, 0);
                v101 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v268, 0, MethodHandles.Lookup.class);
                v101 = env;
                if (String.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v268, 1, String.class);
                v101 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v268, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_163;
                }
                v275 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_163;
                }
                // goto LABEL_163;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_163;
                }
                v277 = env;
                if (self.findStatic == 0) {
                    v186 = NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                v760 = NativeSupport.raw(a1, "c");
                v188.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_163;
                }
                if (Pl.class == 0) {
                    // goto LABEL_443;
                }
                v282 = env;
                v283 = NativeSupport.raw(a1, 3, Class.class, 0, v760, v275);
                v282 = env;
                NativeSupport.raw(a1, v283, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_243;
                }
                v288 = env;
                if (Long.TYPE == 0) {
                    v295 = NativeSupport.raw(a1);
                    // goto LABEL_614;
                }
                v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v283[1] = v290;
                v283[2] = Long.TYPE;
                // label LABEL_243:
                // label LABEL_614:
                v195 = env;
                // goto LABEL_176;
                v282 = env;
                v694 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
                v694[0] = v188;
                v694[1] = "\u00df";
                v694[2] = v294;
                v782 = InternalUtil.invokeMethodHandle();
                v782 = InternalUtil.spreadOf();
                v700 = NewGlobalRef(v782);
                v782 = sub_46EF4360ED20(a1, 10235, v700);
                // label LABEL_149:
                v101 = env;
                if (Object.class == 0) {
                    // goto LABEL_244;
                }
                v172 = NativeSupport.raw(a1, 3, Object.class, 0);
                v172[0] = v295;
                v178 = Long.valueOf();
                v172[1] = v178;
                v179 = Long.valueOf();
                v172[2] = v179;
                v183 = InternalUtil.invokeSpread();
                v185 = env;
                if (NativeSupport.hasException()) {
                    v186 = NativeSupport.raw(a1);
                    // label LABEL_245:
                    v130 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_500;
                    }
                    v199 = NativeSupport.raw(a1, v186, Pl.class);
                    // goto LABEL_247;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v183 != 0) {
                        Throw(v183);
                    } else {
                        v98 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_501;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_163:
                v186 = NativeSupport.exceptionOccurred();
                // goto LABEL_245;
                // goto LABEL_243;
                v295 = NativeSupport.raw(a1);
                // goto LABEL_614;
            }
            v83 = NativeSupport.raw(a1, 3, Object.class, 0);
            v83[0] = self;
            if (Long.class == 0) {
                // goto LABEL_144;
            }
            if (Long.class == 0) {
                // goto LABEL_144;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_144;
            }
            v89 = Long.valueOf();
            v83[1] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v90 = Long.valueOf();
            v83[2] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            // label LABEL_144:
            v168 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
            v94 = v92.method();
            v96 = v94.booleanValue();
            if (v96 == 0) {
                return false;
            }
            if (self == 0) {
                v98 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_501;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
            }
            v98 = env;
            v99 = NativeSupport.raw(a1, self, self.l);
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            if (((int)(NativeSupport.raw(10239, v782))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_496;
                }
                if (lookup == 0) {
                    // goto LABEL_496;
                }
                v621 = Object.lookup();
                // goto LABEL_496;
                v623 = env;
                if (Class.class == 0) {
                    // goto LABEL_564;
                }
                v624 = NativeSupport.raw(a1, 3, Class.class, 0);
                v623 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_564;
                }
                NativeSupport.raw(a1, v624, 0, MethodHandles.Lookup.class);
                v623 = env;
                if (String.class == 0) {
                    // goto LABEL_564;
                }
                NativeSupport.raw(a1, v624, 1, String.class);
                v623 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_564;
                }
                NativeSupport.raw(a1, v624, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_496;
                }
                v630 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                if (uw.class == 0) {
                    // goto LABEL_496;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_496;
                }
                v634 = env;
                if (self.findStatic == 0) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_497;
                }
                v774 = NativeSupport.raw(a1, "c");
                v784 = v621.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                if (Object.class == 0) {
                    // goto LABEL_496;
                }
                v623 = env;
                if (Class.class == 0) {
                    // goto LABEL_564;
                }
                v639 = NativeSupport.raw(a1, 3, Class.class, 0, v774, v630);
                v640 = env;
                NativeSupport.raw(a1, v639, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_496;
                }
                v644 = env;
                if (Long.TYPE == 0) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_497;
                }
                v646 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v639[1] = v646;
                v639[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_496;
                }
                v649 = MethodType.methodType();
                v623 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_564:
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_497;
                }
                v748 = NativeSupport.raw(a1, 3, Object.class, 0, v639);
                v748[0] = v621;
                v748[1] = "\u00ca";
                v748[2] = v649;
                // label LABEL_496:
                v116 = NativeSupport.exceptionOccurred();
                // goto LABEL_497;
                v754 = NewGlobalRef(v782);
                v782 = sub_46EF4360ED20(a1, 10239, v754);
            }
            v101 = env;
            v103 = NativeSupport.raw(a1, 3, Object.class, 0);
            v103[0] = v99;
            v109 = Long.valueOf();
            v103[1] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            v110 = Long.valueOf();
            v103[2] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_496;
            }
            a2 = InternalUtil.invokeSpread();
            v115 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_18;
            }
            // goto LABEL_496;
            // goto LABEL_163;
            // label LABEL_244:
            v186 = NativeSupport.raw(a1);
            // goto LABEL_245;
            // label LABEL_501:
            v186 = NativeSupport.raw(a1);
            // goto LABEL_245;
            // goto LABEL_163;
            // goto LABEL_102;
            // goto LABEL_144;
            // label LABEL_102:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
            // goto LABEL_224;
            v119 = NativeSupport.raw(a1);
        } else {
            v119 = NativeSupport.raw(a1);
        }
        // label LABEL_103:
        v122 = env;
        if (Pl.class == 0) {
            // goto LABEL_538;
        }
        if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
            if ((v119 instanceof Pl) == 0) {
                // goto LABEL_539;
            }
            // goto LABEL_248;
        }
        // goto LABEL_148;
    }

    // native EA: 0x46ef419cabf0  (()La/bN;)
    // lift confidence: high
    public bN t() {
            return self.J;
    }

    // native EA: 0x46ef419cacf0  (()La/bZ;)
    // lift confidence: high
    public bZ U() {
            return self.N;
    }

    // native EA: 0x46ef419cadf0  (()La/ri;)
    // lift confidence: high
    public ri X() {
            return self.p;
    }

    // native EA: 0x46ef419caef0  (()La/ri;)
    // lift confidence: high
    public ri M() {
            return self.Z;
    }

    // native EA: 0x46ef419caff0  (()La/ri;)
    // lift confidence: high
    public ri b() {
            return self.I;
    }

    // native EA: 0x46ef419cb0f0  (()La/bN;)
    // lift confidence: high
    public bN Z() {
            return self.S;
    }

    // native EA: 0x46ef419cb1f0  (()La/bE;)
    // lift confidence: high
    public bE w() {
            return self.G;
    }

    // native EA: 0x46ef419cb2f0  (()La/AQ;)
    // lift confidence: high
    public AQ F() {
            return self.h;
    }

    // native EA: 0x46ef419cb3f0  (()La/AQ;)
    // lift confidence: high
    public AQ E() {
            return self.l;
    }

    // native EA: 0x46ef419cb4f0  (()La/bN;)
    // lift confidence: high
    public bN B() {
            return self.a;
    }

    // native EA: 0x46ef419cb5f0  (()La/aZ;)
    // lift confidence: high
    public aZ S() {
            return self.q;
    }

    // native EA: 0x46ef419cb6f0  (()Z)
    // lift confidence: high
    public boolean V() {
            return (self.r != 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef419cb7f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef419cb800  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef419cc0f0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5D62;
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
        if (uw.class == 0) {
            // goto LABEL_186;
        }
        if (uw.d == 0) {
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
        if (uw.d == 0) {
            // goto LABEL_183;
        }
        v129 = uw.d.get(v9);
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
        if (uw.class == 0) {
            // goto LABEL_23;
        }
        if (uw.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (uw.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, uw.class, uw.f);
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
        if (((int)(NativeSupport.raw(10255, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 10255, v84);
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
        if (((int)(NativeSupport.raw(10257, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 10257, v108);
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
                    v129 = NativeSupport.raw(a1, uw.class, uw.f);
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
                                    if (uw.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= uw.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(10262, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 10262, v112);
                                    }
                                    if (uw.c[0] == 0) {
                                        break;
                                    }
                                    v129 = uw.c[0].getBytes(v106);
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
                                    v129 = uw.a(v129);
                                    if (uw.d == 0) {
                                        break;
                                    }
                                    v129 = uw.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(10261, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x770075002F0061);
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
                v30 = sub_46EF4360ED20(a1, 10261, v58);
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

    // native EA: 0x46ef419cde20  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef419cdef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = uw.a(v67);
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

    // native EA: 0x46ef419cea30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uw.class == 0) {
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
        if (uw.class == 0) {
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
        if (((int)(NativeSupport.raw(10303, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 10303, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(10304, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 10304, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(10305, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 10305, v82);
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
            super.<init>(v89, uw.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef419cfbe0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5A9C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uw.j == 0) {
            // goto LABEL_206;
        }
        v158 = uw.j.get(v9);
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
        if (uw.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uw.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uw.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uw.g, v40, 2);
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
        if (uw.k == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uw.k.get(v158);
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
            if (((int)(NativeSupport.raw(10259, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 10259, v119);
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
            if (((int)(NativeSupport.raw(10260, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 10260, v125);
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
                        if (((int)(NativeSupport.raw(10299, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x770075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 10299, v155);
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
            if (uw.class == 0) {
                // goto LABEL_185;
            }
            if (uw.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uw.k == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uw.class, uw.k);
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
        if (uw.j == 0) {
            // goto LABEL_206;
        }
        v158 = uw.j.putIfAbsent(v9);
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

    // native EA: 0x46ef419d1ec0  ((IJIIJ)I)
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

    // native EA: 0x46ef419d1f90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uw.b(v73);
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

    // native EA: 0x46ef419d2b90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uw.class == 0) {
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
        if (((int)(NativeSupport.raw(10263, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 10263, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(10264, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 10264, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(10265, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 10265, v86);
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

    // native EA: 0x46ef419d3e00  ((JJ)I)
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
        if (uw.class == 0) {
            // goto LABEL_138;
        }
        if (uw.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uw.o == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uw.o.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uw.o[0] != 0) {
            // goto LABEL_7;
        }
        if (uw.class == 0) {
            // goto LABEL_138;
        }
        if (uw.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uw.n == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uw.n.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uw.n[0] != 0) && ((uw.n[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uw.n[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uw.n[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uw.n[0].toCharArray();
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
                        if (uw.class == 0) {
                            break;
                        }
                        if (uw.o == 0) {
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
                        if (uw.o == 0) {
                            // goto LABEL_135;
                        }
                        uw.o[(int)v6] = v50;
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

    // native EA: 0x46ef419d4cc0  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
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
            long v82;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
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
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            Object[] v345 = new Object[63];
            Object[] v367 = new Object[3];
            Object[] v369 = new Object[4];
            Object[] v371 = new Object[4];
            Object[] v373 = new Object[6];
            Object[] v376 = new Object[5];
            Object[] v378 = new Object[8];
            Object[] v411 = new Object[8];
            Object[] v454 = new Object[8];
            Object[] v457 = new Object[8];
            Object[] v460 = new Object[4];
            Object[] v461 = new Object[4];
            Object[] v462 = new Object[4];
            Object[] v463 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[6];
            Object[] v470 = new Object[6];
            Object[] v471 = new Object[6];
            Object[] v472 = new Object[6];
            Object[] v473 = new Object[6];
            Object[] v474 = new Object[6];
            Object[] v475 = new Object[6];
            Object[] v476 = new Object[6];
            Object[] v477 = new Object[6];
            Object[] v478 = new Object[6];
            Object[] v479 = new Object[6];
            Object[] v480 = new Object[6];
            Object[] v481 = new Object[6];
            Object[] v482 = new Object[6];
            Object[] v483 = new Object[6];
            Object[] v484 = new Object[11];

        if (((int)(NativeSupport.raw(10266, v344))) != 0) {
            if (uw.n != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x58006200220035);
            v344 = v39.intern();
            v41 = NewGlobalRef(v344);
            v344 = sub_46EF4360ED20(env, 10266, v41);
            if (uw.n != 0) {
                // label LABEL_7:
                uw.n[0] = v344;
                if (((int)(NativeSupport.raw(10267, v343))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x55005700250013);
                    v343 = v43.intern();
                    v45 = NewGlobalRef(v343);
                    v343 = sub_46EF4360ED20(env, 10267, v45);
                }
                uw.n[1] = v343;
                if (((int)(NativeSupport.raw(10268, v342))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x370057002B0011);
                    v342 = v46.intern();
                    v48 = NewGlobalRef(v342);
                    v342 = sub_46EF4360ED20(env, 10268, v48);
                }
                uw.n[2] = v342;
                uw.n[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(10269, v341))) != 0) {
                    if (uw.o != 0) {
                        // label LABEL_23:
                        uw.o[3] = v341;
                        if (((int)(NativeSupport.raw(10270, v340))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x11004D00740033);
                            v340 = v52.intern();
                            v54 = NewGlobalRef(v340);
                            v340 = sub_46EF4360ED20(env, 10270, v54);
                        }
                        uw.n[4] = v340;
                        if (((int)(NativeSupport.raw(10271, v339))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x3C0034004E0000);
                            v339 = v55.intern();
                            v57 = NewGlobalRef(v339);
                            v339 = sub_46EF4360ED20(env, 10271, v57);
                        }
                        uw.n[5] = v339;
                        if (((int)(NativeSupport.raw(10272, v338))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x5F001800760038);
                            v338 = v58.intern();
                            v60 = NewGlobalRef(v338);
                            v338 = sub_46EF4360ED20(env, 10272, v60);
                        }
                        uw.n[6] = v338;
                        if (((int)(NativeSupport.raw(10273, v337))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x1A004200450062);
                            v337 = v61.intern();
                            v63 = NewGlobalRef(v337);
                            v337 = sub_46EF4360ED20(env, 10273, v63);
                        }
                        uw.n[7] = v337;
                        if (((int)(NativeSupport.raw(10274, v336))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v336 = v64.intern();
                            v66 = NewGlobalRef(v336);
                            v336 = sub_46EF4360ED20(env, 10274, v66);
                        }
                        uw.n[8] = v336;
                        if (((int)(NativeSupport.raw(10275, v335))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x1002C00170046);
                            v335 = v67.intern();
                            v69 = NewGlobalRef(v335);
                            v335 = sub_46EF4360ED20(env, 10275, v69);
                        }
                        uw.n[9] = v335;
                        if (((int)(NativeSupport.raw(10276, v334))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x230036000C006C);
                            v334 = v70.intern();
                            v72 = NewGlobalRef(v334);
                            v334 = sub_46EF4360ED20(env, 10276, v72);
                        }
                        uw.n[10] = v334;
                        if (((int)(NativeSupport.raw(10277, v333))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x32003600500001);
                            v333 = v73.intern();
                            v75 = NewGlobalRef(v333);
                            v333 = sub_46EF4360ED20(env, 10277, v75);
                        }
                        uw.n[11] = v333;
                        if (((int)(NativeSupport.raw(10278, v332))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0xD005C001C0000);
                            v332 = v76.intern();
                            v78 = NewGlobalRef(v332);
                            v332 = sub_46EF4360ED20(env, 10278, v78);
                        }
                        uw.n[12] = v332;
                        if (((int)(NativeSupport.raw(10279, v331))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x2E00070053006B);
                            v331 = v79.intern();
                            v81 = NewGlobalRef(v331);
                            v331 = sub_46EF4360ED20(env, 10279, v81);
                        }
                        uw.n[13] = v331;
                        if (((int)(NativeSupport.raw(10280, v330))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x7F000C003A0042);
                            v330 = v82.intern();
                            v84 = NewGlobalRef(v330);
                            v330 = sub_46EF4360ED20(env, 10280, v84);
                        }
                        uw.n[14] = v330;
                        uw.n[15] = Void.TYPE;
                        if (((int)(NativeSupport.raw(10281, v329))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v329 = v35.intern();
                            v37 = NewGlobalRef(v329);
                            v329 = sub_46EF4360ED20(env, 10281, v37);
                        }
                        if (uw.o != 0) {
                            uw.o[15] = v329;
                            if (((int)(NativeSupport.raw(10282, v328))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&0x7E00780057000F);
                                v328 = v85.intern();
                                v87 = NewGlobalRef(v328);
                                v328 = sub_46EF4360ED20(env, 10282, v87);
                            }
                            uw.n[16] = v328;
                            if (((int)(NativeSupport.raw(10283, v327))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x1F00070015005B);
                                v327 = v89.intern();
                                v91 = NewGlobalRef(v327);
                                v327 = sub_46EF4360ED20(env, 10283, v91);
                            }
                            uw.n[17] = v327;
                            if (((int)(NativeSupport.raw(10284, v326))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x4B002600010015);
                                v326 = v93.intern();
                                v95 = NewGlobalRef(v326);
                                v326 = sub_46EF4360ED20(env, 10284, v95);
                            }
                            uw.n[18] = v326;
                            uw.n[19] = Integer.TYPE;
                            if (((int)(NativeSupport.raw(10285, v325))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v104 = NativeSupport.newString(stack);
                                v325 = v104.intern();
                                v106 = NewGlobalRef(v325);
                                v325 = sub_46EF4360ED20(env, 10285, v106);
                            }
                            if (uw.o != 0) {
                                uw.o[19] = v325;
                                if (((int)(NativeSupport.raw(10286, v324))) != 0) {
                                } else {
                                    __rdtsc();
                                    v108 = NativeSupport.newString(&0x6E00180030003A);
                                    v324 = v108.intern();
                                    v110 = NewGlobalRef(v324);
                                    v324 = sub_46EF4360ED20(env, 10286, v110);
                                }
                                uw.n[20] = v324;
                                if (((int)(NativeSupport.raw(10287, v323))) != 0) {
                                } else {
                                    __rdtsc();
                                    v112 = NativeSupport.newString(&0x47001E005F0000);
                                    v323 = v112.intern();
                                    v114 = NewGlobalRef(v323);
                                    v323 = sub_46EF4360ED20(env, 10287, v114);
                                }
                                uw.n[21] = v323;
                                uw.n[22] = Double.TYPE;
                                if (((int)(NativeSupport.raw(10288, v322))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v123 = NativeSupport.newString(stack);
                                    v322 = v123.intern();
                                    v125 = NewGlobalRef(v322);
                                    v322 = sub_46EF4360ED20(env, 10288, v125);
                                }
                                if (uw.o != 0) {
                                    uw.o[22] = v322;
                                    if (((int)(NativeSupport.raw(10289, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v127 = NativeSupport.newString(stack);
                                        v321 = v127.intern();
                                        v129 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 10289, v129);
                                    }
                                    uw.n[23] = v321;
                                    if (((int)(NativeSupport.raw(10290, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v131 = NativeSupport.newString(&0x2B0009002A0033);
                                        v320 = v131.intern();
                                        v133 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 10290, v133);
                                    }
                                    uw.n[24] = v320;
                                    if (((int)(NativeSupport.raw(10291, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v135 = NativeSupport.newString(&0x27006B0003003D);
                                        v319 = v135.intern();
                                        v137 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 10291, v137);
                                    }
                                    uw.n[25] = v319;
                                    if (((int)(NativeSupport.raw(10292, v318))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v139 = NativeSupport.newString(stack);
                                        v318 = v139.intern();
                                        v141 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 10292, v141);
                                    }
                                    uw.n[26] = v318;
                                    if (((int)(NativeSupport.raw(10293, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v143 = NativeSupport.newString(&0x7006700250012);
                                        v317 = v143.intern();
                                        v145 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 10293, v145);
                                    }
                                    uw.n[27] = v317;
                                    if (((int)(NativeSupport.raw(10294, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v147 = NativeSupport.newString(stack);
                                        v316 = v147.intern();
                                        v149 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 10294, v149);
                                    }
                                    uw.n[28] = v316;
                                    if (((int)(NativeSupport.raw(10295, v315))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v315 = v151.intern();
                                        v153 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 10295, v153);
                                    }
                                    uw.n[29] = v315;
                                    if (((int)(NativeSupport.raw(10296, v314))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v155 = NativeSupport.newString(stack);
                                        v314 = v155.intern();
                                        v157 = NewGlobalRef(v314);
                                        v314 = sub_46EF4360ED20(env, 10296, v157);
                                    }
                                    uw.n[30] = v314;
                                    if (((int)(NativeSupport.raw(10297, v313))) != 0) {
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
                                        v159 = NativeSupport.newString(stack);
                                        v313 = v159.intern();
                                        v161 = NewGlobalRef(v313);
                                        v313 = sub_46EF4360ED20(env, 10297, v161);
                                    }
                                    uw.n[31] = v313;
                                    if (((int)(NativeSupport.raw(10298, v312))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v163 = NativeSupport.newString(stack);
                                        v312 = v163.intern();
                                        v165 = NewGlobalRef(v312);
                                        v312 = sub_46EF4360ED20(env, 10298, v165);
                                    }
                                    uw.n[32] = v312;
                                    if (((int)(NativeSupport.raw(10300, v311))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v167 = NativeSupport.newString(stack);
                                        v311 = v167.intern();
                                        v169 = NewGlobalRef(v311);
                                        v311 = sub_46EF4360ED20(env, 10300, v169);
                                    }
                                    uw.n[33] = v311;
                                    if (((int)(NativeSupport.raw(10301, v310))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v171 = NativeSupport.newString(stack);
                                        v310 = v171.intern();
                                        v173 = NewGlobalRef(v310);
                                        v310 = sub_46EF4360ED20(env, 10301, v173);
                                    }
                                    uw.n[34] = v310;
                                    if (((int)(NativeSupport.raw(10302, v309))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v309 = v175.intern();
                                        v177 = NewGlobalRef(v309);
                                        v309 = sub_46EF4360ED20(env, 10302, v177);
                                    }
                                    uw.n[35] = v309;
                                    if (((int)(NativeSupport.raw(10306, v308))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v179 = NativeSupport.newString(stack);
                                        v308 = v179.intern();
                                        v181 = NewGlobalRef(v308);
                                        v308 = sub_46EF4360ED20(env, 10306, v181);
                                    }
                                    uw.n[36] = v308;
                                    if (((int)(NativeSupport.raw(10308, v307))) != 0) {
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
                                        v183 = NativeSupport.newString(stack);
                                        v307 = v183.intern();
                                        v185 = NewGlobalRef(v307);
                                        v307 = sub_46EF4360ED20(env, 10308, v185);
                                    }
                                    uw.n[37] = v307;
                                    if (((int)(NativeSupport.raw(10309, v306))) != 0) {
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
                                        v187 = NativeSupport.newString(&0x68006A005D001C);
                                        v306 = v187.intern();
                                        v189 = NewGlobalRef(v306);
                                        v306 = sub_46EF4360ED20(env, 10309, v189);
                                    }
                                    uw.n[38] = v306;
                                    if (((int)(NativeSupport.raw(10312, v305))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v191 = NativeSupport.newString(stack);
                                        v305 = v191.intern();
                                        v193 = NewGlobalRef(v305);
                                        v305 = sub_46EF4360ED20(env, 10312, v193);
                                    }
                                    uw.n[39] = v305;
                                    if (((int)(NativeSupport.raw(10313, v304))) != 0) {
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
                                        v195 = NativeSupport.newString(&0x630061003D0057);
                                        v304 = v195.intern();
                                        v197 = NewGlobalRef(v304);
                                        v304 = sub_46EF4360ED20(env, 10313, v197);
                                    }
                                    uw.n[40] = v304;
                                    if (((int)(NativeSupport.raw(10315, v303))) != 0) {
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
                                        v199 = NativeSupport.newString(&0x16007B00340022);
                                        v303 = v199.intern();
                                        v201 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 10315, v201);
                                    }
                                    uw.n[41] = v303;
                                    if (((int)(NativeSupport.raw(10317, v302))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v203 = NativeSupport.newString(stack);
                                        v302 = v203.intern();
                                        v205 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(env, 10317, v205);
                                    }
                                    uw.n[42] = v302;
                                    if (((int)(NativeSupport.raw(10318, v301))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v301 = v207.intern();
                                        v209 = NewGlobalRef(v301);
                                        v301 = sub_46EF4360ED20(env, 10318, v209);
                                    }
                                    uw.n[43] = v301;
                                    if (((int)(NativeSupport.raw(10319, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v211 = NativeSupport.newString(stack);
                                        v300 = v211.intern();
                                        v213 = NewGlobalRef(v300);
                                        v300 = sub_46EF4360ED20(env, 10319, v213);
                                    }
                                    uw.n[44] = v300;
                                    if (((int)(NativeSupport.raw(10321, v299))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v215 = NativeSupport.newString(stack);
                                        v299 = v215.intern();
                                        v217 = NewGlobalRef(v299);
                                        v299 = sub_46EF4360ED20(env, 10321, v217);
                                    }
                                    uw.n[45] = v299;
                                    if (((int)(NativeSupport.raw(10322, v298))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v219 = NativeSupport.newString(stack);
                                        v298 = v219.intern();
                                        v221 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 10322, v221);
                                    }
                                    uw.n[46] = v298;
                                    if (((int)(NativeSupport.raw(10336, v297))) != 0) {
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
                                        v223 = NativeSupport.newString(&0x2C007F00730039);
                                        v297 = v223.intern();
                                        v225 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 10336, v225);
                                    }
                                    uw.n[47] = v297;
                                    if (((int)(NativeSupport.raw(10337, v296))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v227 = NativeSupport.newString(stack);
                                        v296 = v227.intern();
                                        v229 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 10337, v229);
                                    }
                                    uw.n[48] = v296;
                                    if (((int)(NativeSupport.raw(10338, v295))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v231 = NativeSupport.newString(stack);
                                        v295 = v231.intern();
                                        v233 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 10338, v233);
                                    }
                                    uw.n[49] = v295;
                                    if (((int)(NativeSupport.raw(10339, v294))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v235 = NativeSupport.newString(stack);
                                        v294 = v235.intern();
                                        v237 = NewGlobalRef(v294);
                                        v294 = sub_46EF4360ED20(env, 10339, v237);
                                    }
                                    uw.n[50] = v294;
                                    if (((int)(NativeSupport.raw(10340, v293))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v239 = NativeSupport.newString(stack);
                                        v293 = v239.intern();
                                        v241 = NewGlobalRef(v293);
                                        v293 = sub_46EF4360ED20(env, 10340, v241);
                                    }
                                    uw.n[51] = v293;
                                    if (((int)(NativeSupport.raw(10341, v292))) != 0) {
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
                                        v243 = NativeSupport.newString(stack);
                                        v292 = v243.intern();
                                        v245 = NewGlobalRef(v292);
                                        v292 = sub_46EF4360ED20(env, 10341, v245);
                                    }
                                    uw.n[52] = v292;
                                    if (((int)(NativeSupport.raw(10342, v291))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v247 = NativeSupport.newString(stack);
                                        v291 = v247.intern();
                                        v249 = NewGlobalRef(v291);
                                        v291 = sub_46EF4360ED20(env, 10342, v249);
                                    }
                                    uw.n[53] = v291;
                                    if (((int)(NativeSupport.raw(10343, v290))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v251 = NativeSupport.newString(stack);
                                        v290 = v251.intern();
                                        v253 = NewGlobalRef(v290);
                                        v290 = sub_46EF4360ED20(env, 10343, v253);
                                    }
                                    uw.n[54] = v290;
                                    if (((int)(NativeSupport.raw(10344, v289))) != 0) {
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
                                        v255 = NativeSupport.newString(&0x4A0050004A003B);
                                        v289 = v255.intern();
                                        v257 = NewGlobalRef(v289);
                                        v289 = sub_46EF4360ED20(env, 10344, v257);
                                    }
                                    uw.n[55] = v289;
                                    if (((int)(NativeSupport.raw(10345, v288))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v259 = NativeSupport.newString(stack);
                                        v288 = v259.intern();
                                        v261 = NewGlobalRef(v288);
                                        v288 = sub_46EF4360ED20(env, 10345, v261);
                                    }
                                    uw.n[56] = v288;
                                    if (((int)(NativeSupport.raw(10346, v287))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v263 = NativeSupport.newString(stack);
                                        v287 = v263.intern();
                                        v265 = NewGlobalRef(v287);
                                        v287 = sub_46EF4360ED20(env, 10346, v265);
                                    }
                                    uw.n[57] = v287;
                                    if (((int)(NativeSupport.raw(10347, v286))) != 0) {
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
                                        v267 = NativeSupport.newString(&0x67007F00600011);
                                        v286 = v267.intern();
                                        v269 = NewGlobalRef(v286);
                                        v286 = sub_46EF4360ED20(env, 10347, v269);
                                    }
                                    uw.n[58] = v286;
                                    if (((int)(NativeSupport.raw(10348, v285))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v271 = NativeSupport.newString(stack);
                                        v285 = v271.intern();
                                        v273 = NewGlobalRef(v285);
                                        v285 = sub_46EF4360ED20(env, 10348, v273);
                                    }
                                    uw.n[59] = v285;
                                    if (((int)(NativeSupport.raw(10349, v284))) != 0) {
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
                                        v275 = NativeSupport.newString(&0x34006B001F005D);
                                        v284 = v275.intern();
                                        v277 = NewGlobalRef(v284);
                                        v284 = sub_46EF4360ED20(env, 10349, v277);
                                    }
                                    uw.n[60] = v284;
                                    if (((int)(NativeSupport.raw(10350, v283))) != 0) {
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
                                        v279 = NativeSupport.newString(stack);
                                        v283 = v279.intern();
                                        v281 = NewGlobalRef(v283);
                                        v283 = sub_46EF4360ED20(env, 10350, v281);
                                    }
                                    uw.n[61] = v283;
                                    return;
                                }
        }
        }
                        // label LABEL_205:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v341 = v49.intern();
                    v51 = NewGlobalRef(v341);
                    v341 = sub_46EF4360ED20(env, 10269, v51);
                    if (uw.o != 0) {
                        // goto LABEL_23;
                    }
                }
                // goto LABEL_205;
            }
        }
        // goto LABEL_205;
    }

    // native EA: 0x46ef419db280  ((JJ)Ljava/lang/Class;)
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

        v53 = uw.a(arg0);
        v54 = v53;
        if (uw.n == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uw.n.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uw.n[0] == 0) || (v15 = uw.n[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uw.n[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uw.class == 0) {
            // goto LABEL_41;
        }
        if (uw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uw.o == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uw.class, uw.o);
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
        if (uw.class == 0) {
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
        if (uw.class == 0) {
            // goto LABEL_41;
        }
        if (uw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uw.class, uw.n);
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

    // native EA: 0x46ef419dba60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef419dbee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.a == 0) {
            // goto LABEL_4;
        }
        v30 = uw.a(arg0);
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
                if (uw.class == 0) {
                    // goto LABEL_4;
                }
                if (uw.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uw.b(v30);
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

    // native EA: 0x46ef419dc2c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.a == 0) {
            // goto LABEL_4;
        }
        v150 = uw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uw.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uw.n == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uw.n.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uw.n[0] != 0) {
            v16 = uw.n[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uw.o == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uw.o == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uw.o.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uw.o[0] != 0) {
                        v150 = uw.o[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uw.o[0] != 0) {
                            v150 = uw.o[0].substring(v151);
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
                            if (uw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uw.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uw.b(v150);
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
                            if (uw.o[0] != 0) {
                                v150 = uw.o[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uw.o[0] != 0) {
                                    v150 = uw.o[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uw.o[0] != 0) {
                                        v150 = uw.o[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uw.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uw.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uw.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uw.n == 0) {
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
                                                if (uw.n == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uw.n[(int)v151] = v124;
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
                                                        if (uw.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uw.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uw.b(v150);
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
                                            if (uw.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uw.o[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(10307, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 10307, v94);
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
                                                if (((int)(NativeSupport.raw(10310, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 10310, v148);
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
                                            if (uw.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uw.o[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uw.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uw.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uw.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uw.b(&0x2393094D4C370);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uw.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uw.class == 0) {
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
        v108 = uw.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uw.n[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uw.n[0].getKey();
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

    // native EA: 0x46ef419de2a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef419dea20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.a == 0) {
            // goto LABEL_4;
        }
        v37 = uw.a(arg0);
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
                if (uw.class == 0) {
                    // goto LABEL_4;
                }
                if (uw.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uw.b(v37);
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

    // native EA: 0x46ef419dee80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.a == 0) {
            // goto LABEL_4;
        }
        v315 = uw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uw.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uw.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uw.n.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uw.n[0] == 0) || (v16 = uw.n[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uw.n[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uw.n[0] != 0) {
                v315 = uw.n[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.o.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.b == 0) {
            // goto LABEL_4;
        }
        v315 = uw.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
                if (uw.class == 0) {
                    // goto LABEL_4;
                }
                if (uw.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uw.b(v315);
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
        if (uw.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uw.a == 0) {
                // goto LABEL_4;
            }
            v315 = uw.a(&AbstractMap.SimpleImmutableEntry.o[0]);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(10311, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 10311, v105);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = uw.b(&0x2393094D4C370);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.o[0].getInterfaces();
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
                            if (uw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uw.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uw.b(v315);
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
                        if (uw.n == 0) {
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
                        if (uw.n == 0) {
                            // goto LABEL_289;
                        }
                        uw.n[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(10314, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 10314, v172);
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
                        if (((int)(NativeSupport.raw(10316, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 10316, v197);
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
                        if (uw.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uw.n[0].getName();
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
                        if (uw.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uw.n[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.o[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.o[0][0];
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
                                if (((int)(NativeSupport.raw(10320, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 10320, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.o[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.o[0].toString();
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
                        if (uw.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uw.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uw.b(&0x2393094D4C370);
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
            if (uw.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.n == 0) {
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
        if (Class.n == 0) {
            // goto LABEL_289;
        }
        Class.n[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef419e23a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 104)) > 0x3B) || (, !(_bittest64(&0x800000000000021, (int)(v139 - 104))))) {
            if (((int)v139) != 214) {
                if (uw.class == 0) {
                    // goto LABEL_19;
                }
                if (uw.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (uw.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, uw.class, uw.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (uw.n == 0) {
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
                v139 = NativeSupport.raw(a1, uw.class, uw.n);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (uw.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, uw.class, uw.a, arg4);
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
                                    if (v139 == 223) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 202) {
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
        if (uw.class == 0) {
            // goto LABEL_19;
        }
        if (uw.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, uw.class, uw.c, arg4);
        v20 = env;
        if (uw.n == 0) {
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
        v139 = NativeSupport.raw(a1, uw.class, uw.n);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (uw.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, uw.class, uw.a, arg4);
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
                            case 104:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 163:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 214:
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
        if (((int)(NativeSupport.raw(10323, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 10323, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(10324, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 10324, v111);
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
        if (((int)(NativeSupport.raw(10325, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 10325, v114);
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

    // native EA: 0x46ef419e41c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uw.a(arg0);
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

    // native EA: 0x46ef419e4840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uw.class == 0) {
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
        if (uw.class == 0) {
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
        if (((int)(NativeSupport.raw(10326, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 10326, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(10327, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 10327, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(10328, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 10328, v79);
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
            super.<init>(v86, uw.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef419e59f0  (()V)
    // lift confidence: low
    private static void _4a1c0497fd65177ca529c067929731c0() {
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
            long v156;
            int v158;
            long v168;
            long v173;
            long v175;
            long v176;
            long v178;
            long v193;
            long v194;
            long v196;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            int v232;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            long v245;
            int v246;
            int v248;
            int v252;
            long v253;
            int v254;
            long v255;
            int v256;
            long v257;
            int v258;
            long v259;
            int v260;
            long v261;
            int v262;
            long v263;
            int v264;
            long v265;
            int v266;
            long v267;
            int v268;
            int v277;
            long v281;
            long v288;
            long v290;
            long v292;
            long v293;
            long v295;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            int v319;
            int v323;
            long v332;
            long v339;
            long v340;
            long v341;
            long v342;
            long v346;
            long v347;
            long v349;
            long v350;
            long v351;
            long v364;
            int v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            int v437;
            int v440;
            Object[] v441 = new Object[2];
            Object[] v443 = new Object[2];
            Object[] v445 = new Object[2];
            Object[] v447 = new Object[4];
            Object[] v449 = new Object[4];
            Object[] v450 = new Object[8];
            Object[] v452 = new Object[6];
            Object[] v453 = new Object[95];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v339 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v339 == 0) {
            // goto LABEL_351;
        }
        v339 = v339.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.YA == 0) {
            // goto LABEL_4;
        }
        v339 = odd.YA(v339);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.b == 0) {
            // goto LABEL_4;
        }
        uw.b = v339;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v339 = 62;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v339 = new Object[(int)v339];
        if (v339 == 0) {
            // goto LABEL_4;
        }
        if (uw.n == 0) {
            // goto LABEL_4;
        }
        uw.n = v339;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v339 = 62;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v339 = new String[(int)v339];
        if (v339 == 0) {
            // goto LABEL_4;
        }
        if (uw.o == 0) {
            // goto LABEL_4;
        }
        uw.o = v339;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uw.a == 0) {
            // goto LABEL_4;
        }
        uw.a();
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
        v341.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v341);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uw.class == 0) {
            // goto LABEL_4;
        }
        if (uw.f == 0) {
            // goto LABEL_4;
        }
        uw.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uw.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = uw.b ^ 0x4AFE00F84853;
        if (((int)(NativeSupport.raw(10329, v375))) != 0) {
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
            v375 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v375);
            v31 = sub_46EF4360ED20(env, 10329, v51);
        }
        v339 = Cipher.getInstance(v31);
        v340 = (int)(((int)(v339 >>> 32)) >>> 32);
        v340 = 2;
        if (((int)(NativeSupport.raw(10330, v374))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v374 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v374);
            v36 = sub_46EF4360ED20(env, 10330, v54);
        }
        v341.m256i_i64[0] = v36;
        v341.m256i_i64[0] = SecretKeyFactory.getInstance(v341);
        v341.m256i_i32[2] = 8;
        v40 = new byte[8];
        v341.m256i_i64[1] = v40;
        if (v40 != 0) {
            v341.m256i_i64[2] = v40;
            v341.m256i_i32[6] = 0;
            v42 = HIBYTE(uw.b);
            v342 = (int)(((int)(v42 >>> 32)) >>> 32);
            v351 = (byte)v42;
            v342 = (byte)v42;
            if ((v341.m256i_i32[6] >= v40.length) || (v341.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v341.m256i_u32[6], 1, v342);
            do {
                v341.m256i_i64[2] = v341.m256i_i64[1];
                v341.m256i_i32[6] = 1;
                v342 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v341.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v341.m256i_i64[1].length;
                if ((v341.m256i_i32[6] >= v58) || (v341.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v342);
                if (0 >= 0xFF) {
                    v440 = *v341.m256i_i8;
                    *v341.m256i_i8 = v440;
                } else {
                    v56 = 0 + 1;
                }
                v341.m256i_i32[4] = ++v46;
                v341.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v341.m256i_i64[2] = new DESKeySpec();
            if (v341.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v341.m256i_u64[2]) = *(v341.m256i_u64[1]);
            v341.m256i_i64[1] = v341.m256i_i64[3];
            v341.m256i_i64[2] = v341.m256i_i64[3];
            v341.m256i_i64[3] = v341.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v341.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v341.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v341.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v341.m256i_i64[0] = v341.m256i_i64[0].generateSecret(v341.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v341.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v341.m256i_i64[2] = v65;
            v341.m256i_i32[6] = 8;
            v341.m256i_i64[3] = new byte[8];
            if (v341.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v341.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v341.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v339 == 0) {
                // goto LABEL_351;
            }
            v339.init(v340);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v339 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v339];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v339 = 0;
            if (((int)(NativeSupport.raw(10331, v373))) != 0) {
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
                v373 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v373);
                v74 = sub_46EF4360ED20(env, 10331, v77);
            }
            v339 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v364 = v339;
            while (1) {
                v347 = v56;
                v349 = 0;
                v83 = (-1) + 1;
                v340 = (-1) + 1;
                v84 = (int)(((int)(v340 >>> 32)) >>> 32);
                v341.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v341.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v339 = v74.substring(v340);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v340 = -1;
                if (((int)(NativeSupport.raw(10332, v372))) != 0) {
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
                    v372 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v372);
                    v87 = sub_46EF4360ED20(env, 10332, v90);
                }
                v341.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v339 == 0) {
                    // goto LABEL_351;
                }
                v340 = v339.getBytes(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v341.m256i_i64[0] = v340;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v339 == 0) {
                    // goto LABEL_351;
                }
                v340 = v339.doFinal(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (uw.class == 0) {
                    // goto LABEL_4;
                }
                if (uw.a == 0) {
                    // goto LABEL_4;
                }
                v340 = uw.a(v340);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v340 == 0) {
                    // goto LABEL_351;
                }
                v340 = v340.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v347) < 0xFF) {
                    v104 = v347 + 1;
        }
                v346 = 0;
                v341.m256i_i32[0] = v349;
                v341.m256i_i64[0] = v340;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v349] = v340;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v339 = 16 + v83;
                v340 = __PAIR64__((int)(v339 >>> 32), v364);
                if ((16 + v83) >= ((int)v364)) {
                    break;
                }
                v340 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v339 = v74.charAt(v340);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v346) == 255) {
                } else {
                    v109 = v346 + 1;
                }
                v81 = v349 + 1;
            }
            if (uw.class == 0) {
                // goto LABEL_4;
            }
            if (uw.c == 0) {
                // goto LABEL_4;
            }
            uw.c = v72;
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
            if (uw.class == 0) {
                // goto LABEL_4;
            }
            if (uw.d == 0) {
                // goto LABEL_4;
            }
            uw.d = v116;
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
            v341.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v341);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (uw.class == 0) {
                // goto LABEL_4;
            }
            if (uw.k == 0) {
                // goto LABEL_4;
            }
            uw.k = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(10333, v371))) != 0) {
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
                v371 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v371);
                v128 = sub_46EF4360ED20(env, 10333, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v339 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v340 = (int)(((int)(v339 >>> 32)) >>> 32);
            v340 = 2;
            if (((int)(NativeSupport.raw(10334, v370))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v370);
                v136 = sub_46EF4360ED20(env, 10334, v139);
            }
            v341.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v341.m256i_i64[0] = SecretKeyFactory.getInstance(v341);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v341.m256i_i32[2] = 8;
            v143 = new byte[8];
            v341.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v341.m256i_i64[2] = v143;
            v341.m256i_i32[6] = 0;
            v342 = __PAIR64__((int)(v42 >>> 32), v351);
            if ((v341.m256i_i32[6] >= v143.length) || (v341.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v341.m256i_u32[6], 1, v342);
            do {
                v341.m256i_i64[2] = v341.m256i_i64[1];
                v346 = 1;
                v341.m256i_i32[6] = 1;
                v156 = ((long)(v30 << 8)) >> 56;
                v342 = (int)(((int)(v156 >>> 32)) >>> 32);
                v342 = (byte)v156;
                if (v341.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v158 = v341.m256i_i64[1].length;
                if ((v341.m256i_i32[6] >= v158) || (v341.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v342);
                if (v346 >= 0xFF) {
                    v437 = *v341.m256i_i8;
                    *v341.m256i_i8 = v437;
                } else {
                    ++v149;
                }
                v148 = v346 + 1;
                v341.m256i_i32[4] = v346 + 1;
                v341.m256i_i32[6] = 8;
                v147 = 8 + 8;
                v347 = 0;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v341.m256i_i64[2] = new DESKeySpec();
            if (v341.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v341.m256i_u64[2]) = *(v341.m256i_u64[1]);
            v341.m256i_i64[1] = v341.m256i_i64[3];
            v341.m256i_i64[2] = v341.m256i_i64[3];
            v341.m256i_i64[3] = v341.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v341.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v341.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v341.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v341.m256i_i64[0] = v341.m256i_i64[0].generateSecret(v341.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v168 = new IvParameterSpec();
            v341.m256i_i64[1] = v168;
            if (v168 == 0) {
                // goto LABEL_4;
            }
            v341.m256i_i64[2] = v168;
            v341.m256i_i32[6] = 8;
            v341.m256i_i64[3] = new byte[8];
            if (v341.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v341.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v341.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v339 == 0) {
                // goto LABEL_351;
            }
            v339.init(v340);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v339 = 45;
            v173 = new long[45];
            if (v173 == 0) {
                // goto LABEL_4;
            }
            v339 = 0;
            if (((int)(NativeSupport.raw(10335, v369))) != 0) {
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
                v176 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v369 = v176.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v178 = NewGlobalRef(v369);
                v175 = sub_46EF4360ED20(env, 10335, v178);
            }
            v339 = sub_46EF4360F510(env, v175);
            v340 = 0;
            v341.m256i_i32[0] = 8;
            // label LABEL_212:
            v350 = v339;
            v346 = 8;
            if (v175 == 0) {
                // goto LABEL_351;
            }
            v339 = v175.substring(v340);
            if (((int)(NativeSupport.raw(10351, v368))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v194 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v194.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v196 = NewGlobalRef(v368);
                v193 = sub_46EF4360ED20(env, 10351, v196);
            }
            if (v339 != 0) {
                v339 = v339.getBytes(v193);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v340 = 0;
                v341.m256i_i64[0] = v339;
                v341.m256i_i32[2] = 0;
                if (v339 != 0) {
                    if ((v341.m256i_i32[2] < v339.length) && (v341.m256i_i32[2] >= 0)) {
                        v200 = GetPrimitiveArrayCritical(v339, 0);
                        v341.m256i_i32[0] = *(v200 + v341.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v339, v200, 2);
                        v341.m256i_i64[0] = ((long)v341.m256i_u32[0]) << 56;
                        v341.m256i_i64[1] = v339;
                        v341.m256i_i32[4] = 1;
                        if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                            v202 = GetPrimitiveArrayCritical(v339, 0);
                            v341.m256i_i32[2] = *(v202 + v341.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v339, v202, 2);
                            v341.m256i_i64[2] = 2;
                            v341.m256i_i64[0] = ((long)v341.m256i_u8[8]) << 48;
                            v341.m256i_i64[1] = v339;
                            if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                                v204 = GetPrimitiveArrayCritical(v339, 0);
                                v341.m256i_i32[2] = *(v204 + v341.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v339, v204, 2);
                                v341.m256i_i64[2] = 3;
                                v341.m256i_i64[0] = ((long)v341.m256i_u8[8]) << 40;
                                v341.m256i_i64[1] = v339;
                                if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                                    v206 = GetPrimitiveArrayCritical(v339, 0);
                                    v341.m256i_i32[2] = *(v206 + v341.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v339, v206, 2);
                                    v341.m256i_i64[2] = 4;
                                    v341.m256i_i64[0] = ((long)v341.m256i_u8[8]) << 32;
                                    v341.m256i_i64[1] = v339;
                                    if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                                        v208 = GetPrimitiveArrayCritical(v339, 0);
                                        v341.m256i_i32[2] = *(v208 + v341.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v339, v208, 2);
                                        v341.m256i_i64[2] = 5;
                                        v341.m256i_i64[0] = (int)(v341.m256i_i32[2] << 24);
                                        v341.m256i_i64[1] = v339;
                                        if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                                            v210 = GetPrimitiveArrayCritical(v339, 0);
                                            v341.m256i_i32[2] = *(v210 + v341.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v339, v210, 2);
                                            v341.m256i_i64[2] = 6;
                                            v341.m256i_i64[0] = v341.m256i_u8[8] << 16;
                                            v341.m256i_i64[1] = v339;
                                            if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                                                v212 = GetPrimitiveArrayCritical(v339, 0);
                                                v341.m256i_i32[2] = *(v212 + v341.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v339, v212, 2);
                                                v341.m256i_i64[2] = 7;
                                                v341.m256i_i64[0] = (int)(v341.m256i_i16[4] << 8);
                                                v341.m256i_i64[1] = v339;
                                                if ((v341.m256i_i32[4] < v339.length) && (v341.m256i_i32[4] >= 0)) {
                                                    v214 = GetPrimitiveArrayCritical(v339, 0);
                                                    v341.m256i_i32[2] = *(v214 + v341.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v339, v214, 2);
                                                    v341.m256i_i64[0] = v341.m256i_u8[8];
                                                    v341.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v341.m256i_u64[1]) = *v341.m256i_i8;
                                                    v341.m256i_i64[0] = v341.m256i_i64[2];
                                                    v341.m256i_i32[2] = 8;
                                                    v216 = new byte[8];
                                                    v341.m256i_i64[1] = v216;
                                                    if (v216 != 0) {
                                                        v365 = 0 + 1;
                                                        while (1) {
                                                            v351 = v346;
                                                            v350 = v350;
                                                            v341.m256i_i64[2] = v216;
                                                            v341.m256i_i32[6] = 0;
                                                            v342 = (int)(SHIBYTE(v341.m256i_i64[1]));
                                                            if (v341.m256i_i32[6] >= v216.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216, v341.m256i_u32[6], 1, v342, String.class);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 1;
                                                            v342 = (int)(SBYTE6(v341.m256i_i64[1]));
                                                            v232 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v232) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v342);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 2;
                                                            v342 = (int)(SBYTE5(v341.m256i_i64[1]));
                                                            v234 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v342);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 3;
                                                            v236 = (int)(v341.m256i_i64[1] >>> 32);
                                                            v236 = SBYTE4(v341.m256i_i64[1]);
                                                            v237 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v236);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 4;
                                                            v239 = v341.m256i_i64[1] >> 24;
                                                            v239 = SBYTE3(v341.m256i_i64[1]);
                                                            v240 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v239);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 5;
                                                            v242 = v341.m256i_i64[1] >> 16;
                                                            v242 = SBYTE2(v341.m256i_i64[1]);
                                                            v243 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v242);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 6;
                                                            v245 = v341.m256i_i64[1] >> 8;
                                                            v245 = SBYTE1(v341.m256i_i64[1]);
                                                            v246 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v246) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v245);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 7;
                                                            v342 = (int)(((int)(v341.m256i_i64[1] >>> 32)) >>> 32);
                                                            v342 = (byte)v341.m256i_i64[1];
                                                            v248 = v341.m256i_i64[1].length;
                                                            if ((v341.m256i_i32[6] >= v248) || (v341.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v341.m256i_i64[1], v341.m256i_u32[6], 1, v342);
                                                            v341.m256i_i64[1] = v339;
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v341.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v341.m256i_i64[1] = v341.m256i_i64[1].doFinal(v341.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v341.m256i_i32[4] = 0;
                                                            if (v341.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v252 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[4] >= v252) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[2] = *(v253 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v253, 2);
                                                            v341.m256i_i64[1] = ((long)v341.m256i_u32[2]) << 56;
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v341.m256i_i32[6] = 1;
                                                            v254 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v254) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v255 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v255, 2);
                                                            v341.m256i_i64[3] = 2;
                                                            v341.m256i_i64[1] = ((long)v341.m256i_u8[16]) << 48;
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v256 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v256) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v257 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v257, 2);
                                                            v341.m256i_i64[3] = 3;
                                                            v341.m256i_i64[1] = ((long)v341.m256i_u8[16]) << 40;
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v258 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v258) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v259 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v259, 2);
                                                            v341.m256i_i64[3] = 4;
                                                            v341.m256i_i64[1] = ((long)v341.m256i_u8[16]) << 32;
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v260 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v260) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v261 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v261, 2);
                                                            v341.m256i_i64[3] = 5;
                                                            v341.m256i_i64[1] = (int)(v341.m256i_i32[4] << 24);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v262 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v262) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v263 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v263, 2);
                                                            v341.m256i_i64[3] = 6;
                                                            v341.m256i_i64[1] = v341.m256i_u8[16] << 16;
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v264 = v341.m256i_i64[1].length;
                                                            if (v341.m256i_i32[6] >= v264) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v265 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v265, 2);
                                                            v341.m256i_i64[3] = 7;
                                                            v341.m256i_i64[1] = (int)(v341.m256i_i16[8] << 8);
                                                            v341.m256i_i64[2] = v341.m256i_i64[1];
                                                            v266 = v341.m256i_i64[1].length;
                                                            if ((v341.m256i_i32[6] >= v266) || (v341.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v341.m256i_i64[1], 0);
                                                            v341.m256i_i32[4] = *(v267 + v341.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v341.m256i_i64[1], v267, 2);
                                                            v341.m256i_i64[3] = 255;
                                                            v341.m256i_i64[1] = v341.m256i_u8[16];
                                                            *(v341.m256i_u64[1]) = *v341.m256i_i8;
                                                            v341.m256i_i64[0] = v341.m256i_i64[2];
                                                            if (v347 >= 0xFF) {
                                                            } else {
                                                                v268 = v347 + 1;
                                                            }
                                                            if (v341.m256i_i32[2] != 0) {
                                                                if (v173 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v340) >= v173.length) || (((int)v340) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v173, (int)v340, 1, v341.m256i_i64[0], Cipher.class);
                                                                v339 = v351;
                                                                v340 = v350;
                                                                if (((int)v351) < ((int)v350)) {
                                                                    if (v268 == 255) {
                                                                    } else {
                                                                        v319 = v268 + 1;
                                                                    }
                                                                    v340 = v351;
                                                                    v323 = v351 + 8;
                                                                    v341.m256i_i32[0] = v351 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(10352, v367))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v288 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v367 = v288.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v290 = NewGlobalRef(v367);
                                                                    v281 = sub_46EF4360ED20(env, 10352, v290);
                                                                }
                                                                v339 = sub_46EF4360F510(env, v281);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v339 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v281) >= v339.length) || (((int)v281) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v173, (int)v281, 1, v341.m256i_i64[0], String.class);
                                                                v339 = v351;
                                                                v340 = v350;
                                                                if (((int)v351) >= ((int)v350)) {
                                                                    uw.g = v173;
                                                                    v332 = new ConcurrentHashMap();
                                                                    if (v332 != 0) {
                                                                        if (v332 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        uw.j = v332;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v268 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v277;
                                                            }
                                                            // label LABEL_303:
                                                            v347 = 0;
                                                            v351 = v350;
                                                            v340 = v351;
                                                            v349 = v351 + 8;
                                                            v341.m256i_i32[0] = v351 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v175 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v339 = v175.substring(v340);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(10353, v366))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v293 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v366 = v293.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v295 = NewGlobalRef(v366);
                                                                v292 = sub_46EF4360ED20(env, 10353, v295);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v339 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v339 = v339.getBytes(v292);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v340 = v365;
                                                            v341.m256i_i64[0] = v339;
                                                            v341.m256i_i32[2] = 0;
                                                            if (v339 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v341.m256i_i32[2] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v298 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[0] = *(v298 + v341.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v339, v298, 2);
                                                            v341.m256i_i64[0] = ((long)v341.m256i_u32[0]) << 56;
                                                            v341.m256i_i64[1] = v339;
                                                            v341.m256i_i32[4] = 1;
                                                            if (v341.m256i_i32[4] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v300 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v300 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v300, 2);
                                                            v341.m256i_i64[2] = 2;
                                                            v341.m256i_i64[0] = ((long)v341.m256i_u8[8]) << 48;
                                                            v341.m256i_i64[1] = v339;
                                                            if (v341.m256i_i32[4] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v302 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v302 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v302, 2);
                                                            v341.m256i_i64[2] = 3;
                                                            v341.m256i_i64[0] = ((long)v341.m256i_u8[8]) << 40;
                                                            v341.m256i_i64[1] = v339;
                                                            if (v341.m256i_i32[4] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v304 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v304 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v304, 2);
                                                            v341.m256i_i64[2] = 4;
                                                            v341.m256i_i64[0] = ((long)v341.m256i_u8[8]) << 32;
                                                            v341.m256i_i64[1] = v339;
                                                            if (v341.m256i_i32[4] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v306 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v306 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v306, 2);
                                                            v341.m256i_i64[2] = 5;
                                                            v341.m256i_i64[0] = (int)(v341.m256i_i32[2] << 24);
                                                            v341.m256i_i64[1] = v339;
                                                            if (v341.m256i_i32[4] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v308 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v308 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v308, 2);
                                                            v341.m256i_i64[2] = 6;
                                                            v341.m256i_i64[0] = v341.m256i_u8[8] << 16;
                                                            v341.m256i_i64[1] = v339;
                                                            if (v341.m256i_i32[4] >= v339.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v341.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v310 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v310, 2);
                                                            v341.m256i_i64[2] = 7;
                                                            v341.m256i_i64[0] = (int)(v341.m256i_i16[4] << 8);
                                                            v341.m256i_i64[1] = v339;
                                                            if ((v341.m256i_i32[4] >= v339.length) || (v341.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v312 = GetPrimitiveArrayCritical(v339, 0);
                                                            v341.m256i_i32[2] = *(v312 + v341.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339, v312, 2);
                                                            *v341.m256i_i8 = v341.m256i_u8[8] | ((int)v341.m256i_u64[0]);
                                                            *(v341.m256i_u64[1]) = *v341.m256i_i8;
                                                            v341.m256i_i64[0] = v341.m256i_i64[2];
                                                            v341.m256i_i32[2] = 8;
                                                            v341.m256i_i64[1] = new byte[8];
                                                            ++v365;
                                                            if (v341.m256i_i64[1] == 0) {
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
