package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C06
public class C06 {

    private static Comparator f; // Ljava/util/Comparator;
    private db Q; // La/db;
    private LongSupplier K; // Ljava/util/function/LongSupplier;
     Lu d; // La/Lu;
     Lu m; // La/Lu;
     LM T; // La/LM;
     LM U; // La/LM;
     LM V; // La/LM;
     HO x; // La/HO;
     HO e; // La/HO;
     HO I; // La/HO;
     HO N; // La/HO;
     LA A; // La/LA;
     Lu q; // La/Lu;
     Lu c; // La/Lu;
     HO p; // La/HO;
     iG X; // La/iG;
    private List D; // Ljava/util/List;
    private Set n; // Ljava/util/Set;
    private boolean B; // Z
    private long i; // J
    private nB E; // La/nB;
    private long G; // J
    private boolean M; // Z
    private int u; // I
    private int v; // I
    private int j; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap l; // Ljava/util/concurrent/ConcurrentMap;
    private static Map o; // Ljava/util/Map;
    private static Object[] r; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public C06(Uj arg0, db arg1, LongSupplier arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3693cb00  ((La/bX;Ljava/lang/String;)V)
    // lift confidence: low
    public void Z(bX arg0, String arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x174, ExceptionClear x14, ExceptionOccurred x22, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x12, NewGlobalRef x14, NewObjectArray x61, NewStringUTF x29, PopLocalFrame x1, SetBooleanField x1, SetIntField x1, SetLongField x1, SetObjectArrayElement x176, Th
        return;
    }

    // native EA: 0x46ef36946960  (()V)
    // lift confidence: low
    public void K() {
            long v7;
            int v8;
            int v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v30;
            long v31;
            long v32;
            long v35;
            long v37;
            long v38;
            long v42;
            long v48;
            long v49;
            long v54;
            long v55;
            long v57;
            long v59;
            long v62;
            long v68;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v141;
            long v143;
            long v145;
            long v146;
            long v152;
            long v156;
            long v161;
            long v163;
            long v168;
            long v174;
            long v177;
            long v179;
            long v185;
            long v189;
            long v195;
            long v205;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v225;
            long v231;
            long v232;
            long v236;
            long v244;
            long v250;
            long v260;
            long v269;
            long v271;
            long v277;
            long v279;
            long v284;
            long v285;
            long v289;
            byte v292;
            long v303;
            long v305;
            long v306;
            long v312;
            long v314;
            long v320;
            long v322;
            long v323;
            long v327;
            long v332;
            long v335;
            long v337;
            long v343;
            long v345;
            long v349;
            long v355;
            long v356;
            long v361;
            int v362;
            long v375;
            long v376;
            long v379;
            long v384;
            long v386;
            long v393;
            long v401;
            long v414;
            long v416;
            long v422;
            long v424;
            long v428;
            long v433;
            long v434;
            long v438;
            long v440;
            long v443;
            long v448;
            long v450;
            long v457;
            long v465;
            long v475;
            long v477;
            long v483;
            long v485;
            long v489;
            long v493;
            long v497;
            long v502;
            long v504;
            long v511;
            long v520;
            long v527;
            long v529;
            long v535;
            long v537;
            long v541;
            long v545;
            long v549;
            long v555;
            long v557;
            long v561;
            long v563;
            long v570;
            long v575;
            long v584;
            long v586;
            long v592;
            long v594;
            long v599;
            long v600;
            long v604;
            long v608;
            long v610;
            long v617;
            long v622;
            long v631;
            long v633;
            long v639;
            long v641;
            long v646;
            long v647;
            long v651;
            long v667;
            long v668;
            Object[] v669 = new Object[6];
            long v670;
            long v671;
            long v672;
            long v673;
            long v676;
            long v677;
            long v679;

        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = C06.a ^ 0x6E6069815663;
        v8 = (WORD2(C06.a)) ^ 0x6551;
        v9 = C06.a ^ 0x568C63F;
        if (((int)(NativeSupport.raw(94433, v667))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v57 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v59 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v59[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v59[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v671 = v57.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "\u00f3";
            v82[2] = v80;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v667 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v667 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v88 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 94433, v88);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v670 = 2;
        v28 = Integer.valueOf(v9);
        if (v9 == 0) {
            // goto LABEL_642;
        }
        v9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Integer.valueOf(v8);
        if (v8 == 0) {
            // goto LABEL_642;
        }
        v8[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v31 = C06.a >> 48;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = Integer.valueOf(v31);
        if (C06.a <= > 48) {
            // goto LABEL_642;
        }
        C06.a >> 48[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (self.o == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            // label LABEL_642:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_598:
            // goto LABEL_4;
        }
        self.o(C06.a >> 48);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            v91 = env;
            if (NullPointerException.class == 0) {
                v89 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
        }
        // label LABEL_80:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        v668 = NativeSupport.getField(self, v35);
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (((int)(NativeSupport.raw(94438, v667))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            if (lookup == 0) {
                // goto LABEL_83;
            }
            v143 = Object.lookup();
            // goto LABEL_83;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_342;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
            v145 = env;
            if (String.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v146, 1, String.class);
            v145 = env;
            if (MethodType.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v146, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_83;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (C06.class == 0) {
                // goto LABEL_83;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v156 = env;
            if (self.findStatic == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, "c");
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (Void.class == 0) {
                // goto LABEL_83;
            }
            v161 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_344;
            }
            v672 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_342;
            }
            v163 = NativeSupport.raw(a1, 4, Class.class, 0);
            v145 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v163, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_83;
            }
            v161 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_344;
            }
            v168 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v163[1] = v168;
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            v161 = env;
            if (Long.TYPE == 0) {
                // label LABEL_344:
                v55 = NativeSupport.raw(a1);
                // label LABEL_84:
                v94 = env;
                if (Pl.class == 0) {
                    // label LABEL_594:
                    NativeSupport.raw(a1);
                    // goto LABEL_645;
                }
                if ((NativeSupport.raw(a1, v55, Pl.class)) == 0) {
                    // label LABEL_645:
                    Throw(v55);
                    // goto LABEL_4;
                }
                // label LABEL_90:
                if (((int)(NativeSupport.raw(94440, v667))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v110 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v112 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v112[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v112[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v112[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v119 = MethodType.methodType();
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
                    v110.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v124 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v124[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v124[1] = Long.TYPE;
                    v124[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v133 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v135 = new Object[3];
                    v135[0] = v110;
                    v135[1] = "\u00f3";
                    v135[2] = v133;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v667 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v667 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v141 = NewGlobalRef(v667);
                    v667 = sub_46EF4360ED20(a1, 94440, v141);
                }
                v98 = new Object[3];
                v98[0] = v55;
                v103 = Long.valueOf();
                v98[1] = v103;
                v104 = Long.valueOf();
                v98[2] = v104;
                v108 = InternalUtil.invokeSpread();
                if (v108 != 0) {
                    // goto LABEL_641;
                }
                // goto LABEL_642;
                // goto LABEL_4;
            }
            v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v163[2] = v174;
            v163[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v145 = env;
            if (Object.class == 0) {
                // goto LABEL_342;
            }
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v163, v152);
            v179[0] = v143;
            v179[1] = "\u00eb";
            v179[2] = v177;
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_83;
            }
            v667 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_83;
            }
            v667 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v185 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 94438, v185);
        }
        v37 = env;
        if (Object.class == 0) {
            v89 = NativeSupport.raw(a1);
            // label LABEL_88:
            v96 = env;
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                // goto LABEL_645;
            }
            // goto LABEL_90;
            // goto LABEL_545;
        }
        v38 = NativeSupport.raw(a1, 4, Object.class, 0);
        v38[0] = v108;
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        if (Boolean.class == 0) {
            // goto LABEL_80;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_80;
        }
        v42 = Boolean.valueOf();
        v38[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_80;
        }
        v48 = Long.valueOf();
        v38[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v49 = Long.valueOf();
        v38[3] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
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
        InternalUtil.invokeSpread();
        v54 = env;
        if (NativeSupport.hasException()) {
            v55 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_83;
        }
        if (v21 == 0) {
            // label LABEL_346:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (C06.class == 0) {
                // goto LABEL_4;
            }
            if (self.E == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (0 == 0) {
                // goto LABEL_4;
            }
            if (self.E == 0) {
                // goto LABEL_370;
            }
            // goto LABEL_550;
            if (Boolean.class == 0) {
                // goto LABEL_550;
            }
            if (Boolean.class == 0) {
                // goto LABEL_550;
            }
            v375 = env;
            if (Boolean.valueOf == 0) {
                v557 = NativeSupport.raw(a1);
                // goto LABEL_600;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_550;
            }
            v376 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+2);
            if (0 == 0) {
                // goto LABEL_548;
            }
            0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_550;
            }
            if (nB.class == 0) {
                // goto LABEL_550;
            }
            if (self.A == 0) {
                // goto LABEL_550;
            }
            if (self.E != 0) {
                self.E.A(0);
                if (NativeSupport.hasException()) {
                    // goto LABEL_550;
                }
                // label LABEL_367:
                self.E = 0;
                // label LABEL_370:
                if (((int)(NativeSupport.raw(94448, v667))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v384 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v386 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v386[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v386[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v386[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v393 = MethodType.methodType();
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
                    v384.findStatic();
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
                    v401 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v401[0] = Object.class;
                    if (Boolean.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v401[1] = Boolean.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v401[2] = Long.TYPE;
                    v401[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v414 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v416 = new Object[3];
                    v416[0] = v384;
                    v416[1] = "\u00eb";
                    v416[2] = v414;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v667 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v667 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v422 = NewGlobalRef(v667);
                    v667 = sub_46EF4360ED20(a1, 94448, v422);
                }
                v424 = new Object[4];
                v424[0] = self.p;
                v428 = Boolean.valueOf();
                v424[1] = v428;
                v433 = Long.valueOf();
                v424[2] = v433;
                v434 = Long.valueOf();
                v424[3] = v434;
                InternalUtil.invokeSpread();
                // goto LABEL_4;
                // goto LABEL_550;
                v379 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_367;
                // label LABEL_550:
                v557 = NativeSupport.exceptionOccurred();
                // goto LABEL_600;
            } else {
                // label LABEL_548:
                v379 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_550;
            }
            v557 = NativeSupport.raw(a1);
            // label LABEL_600:
            v443 = env;
            if ((NativeSupport.raw(a1, v557, Pl.class)) == 0) {
                // goto LABEL_645;
            }
            // label LABEL_602:
            if (((int)(NativeSupport.raw(94447, v667))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v608 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v610 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v610[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v610[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v610[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v617 = MethodType.methodType();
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
                v608.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v622 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v622[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v622[1] = Long.TYPE;
                v622[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v631 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v633 = new Object[3];
                v633[0] = v608;
                v633[1] = "\u00f3";
                v633[2] = v631;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v667 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v667 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v639 = NewGlobalRef(v667);
                v667 = sub_46EF4360ED20(a1, 94447, v639);
            }
            v641 = new Object[3];
            v641[0] = v557;
            v646 = Long.valueOf();
            v641[1] = v646;
            v647 = Long.valueOf();
            v641[2] = v647;
            v651 = InternalUtil.invokeSpread();
            if (v651 != 0) {
                // label LABEL_641:
                Throw();
                // goto LABEL_4;
            }
            // goto LABEL_642;
            // goto LABEL_4;
            // label LABEL_644:
            NativeSupport.raw(a1);
            // goto LABEL_645;
            v92 = NativeSupport.exceptionOccurred();
            v96 = env;
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                // goto LABEL_645;
            }
            // goto LABEL_602;
            // label LABEL_545:
            NativeSupport.raw(a1);
            // goto LABEL_645;
        }
        if (self == 0) {
            v440 = env;
            if (NullPointerException.class == 0) {
                v438 = NativeSupport.raw(a1);
                // goto LABEL_428;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
        }
        if (C06.class == 0) {
            // goto LABEL_420;
        }
        if (self.p == 0) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_83:
            v55 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(94439, v667))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            if (lookup == 0) {
                // goto LABEL_83;
            }
            v671 = Object.lookup();
            // goto LABEL_83;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_342;
            }
            v189 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
            v145 = env;
            if (String.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v189, 1, String.class);
            v145 = env;
            if (MethodType.class == 0) {
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, v189, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_83;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (C06.class == 0) {
                // goto LABEL_83;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v156 = env;
            NativeSupport.raw(a1, "c");
            v671 = v671.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (Boolean.class == 0) {
                // goto LABEL_83;
            }
            v161 = env;
            v676 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v145 = env;
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            NativeSupport.raw(a1, v205, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_83;
            }
            v161 = env;
            v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v205[1] = v211;
            v205[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v145 = env;
            v216 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v195);
            v216[0] = v671;
            v216[1] = "\u00eb";
            v216[2] = v214;
            if (InternalUtil.class == 0) {
                // goto LABEL_83;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_83;
            }
            v667 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_83;
            }
            v667 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            v222 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 94439, v222);
            // goto LABEL_198;
            // goto LABEL_342;
            // goto LABEL_344;
            // label LABEL_342:
            v55 = NativeSupport.raw(a1);
            // goto LABEL_84;
            // goto LABEL_344;
            // label LABEL_343:
            v55 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        // label LABEL_198:
        v224 = env;
        if (Object.class == 0) {
            v438 = NativeSupport.raw(a1);
            // label LABEL_428:
            v443 = env;
            if ((NativeSupport.raw(a1, v438, Pl.class)) == 0) {
                // goto LABEL_645;
            }
            // goto LABEL_90;
            // goto LABEL_644;
        }
        v225 = NativeSupport.raw(a1, 3, Object.class, 0);
        v225[0] = self.p;
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_420;
        }
        v231 = Long.valueOf();
        v225[1] = v231;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v232 = Long.valueOf();
        v225[2] = v232;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_420;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_420;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_420;
        }
        v236 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // label LABEL_420:
        v438 = NativeSupport.exceptionOccurred();
        // goto LABEL_428;
        v668 = (int)(v236.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (((int)v668) == 0) {
            // label LABEL_435:
            if (((int)(NativeSupport.raw(94444, v667))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v448 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v450 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v450[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v450[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v450[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v457 = MethodType.methodType();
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
                v673 = v448.findStatic();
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
                v465 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                v465[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v465[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v475 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v477 = new Object[3];
                v477[0] = v448;
                v477[1] = "v";
                v477[2] = v475;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v667 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v667 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v483 = NewGlobalRef(v667);
                v667 = sub_46EF4360ED20(a1, 94444, v483);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v485 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v489 = Integer.valueOf();
            v485[0] = v489;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v493 = Long.valueOf();
            v485[1] = v493;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v497 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (self.longValue == 0) {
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
            if (C06.class == 0) {
                // goto LABEL_4;
            }
            if (self.i == 0) {
                // goto LABEL_4;
            }
            self.i = v497.longValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(94445, v667))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v502 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v504 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v504[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v504[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v504[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v511 = MethodType.methodType();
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
                v677 = v502.findStatic();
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
                v520 = new Class[2];
                v520[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v520[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v527 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v529 = new Object[3];
                v529[0] = v502;
                v529[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v529[2] = v527;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v667 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v667 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v535 = NewGlobalRef(v667);
                v667 = sub_46EF4360ED20(a1, 94445, v535);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v537 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v541 = Integer.valueOf();
            v537[0] = v541;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v545 = Long.valueOf();
            v537[1] = v545;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v549 = InternalUtil.invokeSpread();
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
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (C06.class == 0) {
                // goto LABEL_4;
            }
            if (self.M == 0) {
                // goto LABEL_4;
            }
            self.M = LOBYTE(v549.intValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_346;
        }
        if (((int)(NativeSupport.raw(94441, v667))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v671 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v244 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v244[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v244[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v244[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C06.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v671 = v671.findStatic();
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
            v260 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v260[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v260[1] = Long.TYPE;
            v260[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v271 = new Object[3];
            v271[0] = v671;
            v271[1] = "\u00eb";
            v271[2] = v269;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v667 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v667 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v277 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 94441, v277);
        }
        v279 = new Object[3];
        v279[0] = self.d;
        v284 = Long.valueOf();
        v279[1] = v284;
        v285 = Long.valueOf();
        v279[2] = v285;
        v289 = InternalUtil.invokeSpread();
        if (self.D != 0) {
            v668 = self.D.get(v289.intValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v292 = v668 instanceof List;
            if (v292 != 0) {
                if (self.iterator == 0) {
                    // goto LABEL_4;
                }
                if (v668 != 0) {
                    v668 = v668.iterator();
                    while (1) {
                        v676 = 0;
                        if (self.hasNext == 0) {
                            // goto LABEL_4;
                        }
                        if (v668 == 0) {
                            // goto LABEL_596;
                        }
                        v668 = (int)(v668.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)v668) == 0) {
                            // goto LABEL_435;
                        }
                        if (self.next == 0) {
                            // goto LABEL_4;
                        }
                        if (v668 == 0) {
                            // goto LABEL_596;
                        }
                        v668 = v668.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (nB.class == 0) {
                            // goto LABEL_4;
                        }
                        if ((v668 instanceof nB) == 0) {
                            // goto LABEL_597;
                        }
                        if (v21 == 0) {
                            // goto LABEL_346;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_538;
                        }
                        // goto LABEL_538;
                        if (nB.class == 0) {
                            // goto LABEL_538;
                        }
                        if (self.S == 0) {
                            // goto LABEL_538;
                        }
                        if (v668 == 0) {
                            break;
                        }
                        v668 = v668.S(new Object[(int)0]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        if (((int)(NativeSupport.raw(94442, v667))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_538;
                            }
                            if (lookup == 0) {
                                // goto LABEL_538;
                            }
                            v303 = Object.lookup();
                            // goto LABEL_538;
                            v305 = env;
                            if (Class.class == 0) {
                                // goto LABEL_540;
                            }
                            v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v305 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_540;
                            }
                            NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
                            v305 = env;
                            if (String.class == 0) {
                                // goto LABEL_540;
                            }
                            NativeSupport.raw(a1, v306, 1, String.class);
                            v305 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_540;
                            }
                            NativeSupport.raw(a1, v306, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_538;
                            }
                            v312 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            // goto LABEL_538;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_538;
                            }
                            v314 = env;
                            if (self.findStatic == 0) {
                                v555 = NativeSupport.raw(a1);
                                // goto LABEL_552;
                            }
                            NativeSupport.raw(a1, "c");
                            v679 = v303.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            if (Void.class == 0) {
                                // goto LABEL_538;
                            }
                            v320 = env;
                            if (Void.TYPE == 0) {
                                // goto LABEL_551;
                            }
                            NativeSupport.raw(a1, Void.class, Void.TYPE);
                            v305 = env;
                            // label LABEL_540:
                            v555 = NativeSupport.raw(a1);
                            // goto LABEL_552;
                            NativeSupport.raw(a1, v322, 0, v323);
                            if (Boolean.class == 0) {
                                // goto LABEL_538;
                            }
                            v320 = env;
                            if (Boolean.TYPE == 0) {
                                // goto LABEL_551;
                            }
                            v327 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                            v322[1] = v327;
                            if (Long.class == 0) {
                                // goto LABEL_538;
                            }
                            v320 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_551;
                            }
                            v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v322[2] = v332;
                            v322[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_538;
                            }
                            v335 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            v305 = env;
                            if (Object.class == 0) {
                                // goto LABEL_540;
                            }
                            v337 = NativeSupport.raw(a1, 3, Object.class, 0, v322, v312);
                            v337[0] = v303;
                            v337[1] = "\u00eb";
                            v337[2] = v335;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_538;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_538;
                            }
                            v667 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_538;
                            }
                            v667 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            v343 = NewGlobalRef(v667);
                            v667 = sub_46EF4360ED20(a1, 94442, v343);
                        }
                        v305 = env;
                        if (Object.class == 0) {
                            // goto LABEL_540;
                        }
                        v345 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v345[0] = v668;
                        if (Boolean.class == 0) {
                            // goto LABEL_538;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_538;
                        }
                        if (Boolean.valueOf == 0) {
                            // goto LABEL_538;
                        }
                        v349 = Boolean.valueOf();
                        v345[1] = v349;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_538;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_538;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_538;
                        }
                        v355 = Long.valueOf();
                        v345[2] = v355;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        v356 = Long.valueOf();
                        v345[3] = v356;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_538;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_538;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_538;
                        }
                        InternalUtil.invokeSpread();
                        v361 = env;
                        if (NativeSupport.hasException()) {
                            v555 = NativeSupport.raw(a1);
                            // goto LABEL_552;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_538;
                        }
                        if (((int)v676) >= 0xFF) {
                        } else {
                            v362 = v676 + 1;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_4;
                        }
                    }
                    v320 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_538:
                        v555 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_551:
                        v555 = NativeSupport.raw(a1);
                    }
                    // label LABEL_552:
                    v94 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_594;
                    }
                    if ((NativeSupport.raw(a1, v555, Pl.class)) == 0) {
                        // goto LABEL_645;
                    }
                    if (((int)(NativeSupport.raw(94443, v667))) == 0) {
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
                        v561.findStatic();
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
                        v575[0] = Object.class;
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
                        v584 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v586 = new Object[3];
                        v586[0] = v561;
                        v586[1] = "\u00f3";
                        v586[2] = v584;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v667 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v667 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v592 = NewGlobalRef(v667);
                        v667 = sub_46EF4360ED20(a1, 94443, v592);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v594 = new Object[3];
                    v594[0] = v555;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v599 = Long.valueOf();
                    v594[1] = v599;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v600 = Long.valueOf();
                    v594[2] = v600;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v604 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v604 == 0) {
                        // goto LABEL_596;
                    }
                    // goto LABEL_641;
                    // goto LABEL_4;
                }
                // label LABEL_596:
        }
        }
        // label LABEL_597:
        if (NullPointerException.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_598;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public void d() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3694e8d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void q(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v52;
            long v53;
            long v59;
            long v60;
            long v62;
            long v64;
            long v69;
            long v71;
            long v73;
            long v79;
            long v84;
            long v93;
            long v95;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v118;
            long v120;
            long v121;
            long v128;
            long v130;
            long v133;
            long v138;
            long v140;
            long v143;
            long v145;
            long v151;
            long v153;
            long v159;
            long v161;
            long v168;
            long v173;
            long v179;
            long v182;
            long v184;
            long v190;
            long v191;
            long v193;
            byte v195;
            long v197;
            long v198;
            long v204;
            long v205;
            long v211;
            long v212;
            long v216;
            long v218;
            long v219;
            long v221;
            long v223;
            long v224;
            long v230;
            long v234;
            long v239;
            long v241;
            long v242;
            long v247;
            long v250;
            long v252;
            long v258;
            long v260;
            long v263;
            long v267;
            long v269;
            long v275;
            long v276;
            long v281;
            long v283;
            long v286;
            long v288;
            long v294;
            long v296;
            long v298;
            long v303;
            long v304;
            long v308;
            long v310;
            long v312;
            long v319;
            long v324;
            long v333;
            long v335;
            long v341;
            long v344;
            long v345;
            long v347;
            long v348;
            long v354;
            long v355;
            long v359;
            long v365;
            long v367;
            long v374;
            long v378;
            long v387;
            long v389;
            long v395;
            long v397;
            long v402;
            long v403;
            long v407;
            long v415;
            long v417;
            long v424;
            long v432;
            long v445;
            long v447;
            long v453;
            long v455;
            long v459;
            long v464;
            long v465;
            long v474;
            long v477;
            byte v480;
            long v485;
            long v487;
            long v488;
            long v491;
            long v495;
            long v497;
            byte v501;
            long v502;
            long v506;
            long v507;
            long v512;
            long v514;
            long v517;
            long v519;
            long v525;
            long v528;
            long v530;
            long v537;
            long v542;
            long v551;
            long v553;
            long v559;
            long v561;
            long v567;
            long v568;
            long v572;
            long v574;
            long v578;
            long v581;
            long v585;
            long v591;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v598;
            long v599;
            long v600;
            long v601;

        v594.m256i_i32[0] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_451;
        }
        v593 = arg0[1].longValue();
        v594.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_451;
        }
        if ((v594.m256i_i32[0] >= arg0.length) || (v594.m256i_i32[0] < 0)) {
            // goto LABEL_452;
        }
        v593 = arg0[length];
        v18 = v593 instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_452;
        }
        if (v593 == 0) {
            // goto LABEL_451;
        }
        v593 = v593.intValue();
        v600 = v593;
        v24 = C06.a ^ v593;
        v594.m256i_i64[0] = 0xAD8992D6DD9;
        if (((int)(NativeSupport.raw(94449, v591))) == 0) {
            v159 = Object.lookup();
            return;
            v161 = new Class[3];
            v161[0] = MethodHandles.Lookup.class;
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v168 = MethodType.methodType();
            v596 = v159.findStatic();
            return;
            v173 = new Class[2];
            v179 = GetStaticObjectField(Long.class);
            v173[0] = v179;
            v173[1] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v159;
            v184[1] = "\u00f3";
            v184[2] = v182;
            v591 = InternalUtil.invokeMethodHandle();
            v591 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v591);
            v591 = sub_46EF4360ED20(a1, 94449, v190);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v594.m256i_i64[0] = v24 ^ 0xAD8992D6DD9;
        v594.m256i_i32[2] = v600;
        v594.m256i_i32[4] = 2;
        v594.m256i_i64[2] = new Object[v594.m256i_u32[4]];
        if (v594.m256i_i64[2] == 0) {
            return;
        }
        *(v594.m256i_u64[2]) = *(v594.m256i_u64[1]);
        v594.m256i_i64[1] = v594.m256i_i64[3];
        v594.m256i_i64[2] = v594.m256i_i64[3];
        v594.m256i_i64[3] = v594.m256i_i64[2];
        v594.m256i_i64[3] = Integer.valueOf(v594.m256i_u64[3]);
        v595 = 1;
        v594.m256i_i64[3] = v595;
        if (v594.m256i_i64[2] == 0) {
            // goto LABEL_451;
        }
        v594.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v594.m256i_u64[1]) = *v594.m256i_i8;
        v594.m256i_i64[0] = v594.m256i_i64[2];
        *(v594.m256i_u64[2]) = *(v594.m256i_u64[1]);
        v594.m256i_i64[1] = v594.m256i_i64[3];
        v594.m256i_i64[2] = Long.valueOf(v594.m256i_u64[2]);
        v594.m256i_i32[6] = 0;
        v594.m256i_i64[2] = v594.m256i_i64[3];
        v594.m256i_i64[3] = v594.m256i_i64[2];
        v594.m256i_i64[1][0] = /*value unresolved*/ null;
        v593 = self.D(v594);
        if (v593 == 0) {
            return;
        }
        if (self == 0) {
            v197 = env;
            if (NullPointerException.class == 0) {
                v151 = NativeSupport.raw(a1);
                v193 = env;
                if (Pl.class == 0) {
                    // goto LABEL_467;
                }
                if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
                    if ((v151 instanceof Pl) == 0) {
                        // goto LABEL_573;
                    }
                    // label LABEL_273:
                    // goto LABEL_274;
                }
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
        }
        if (C06.class == 0) {
            // goto LABEL_182;
        }
        if (self.q == 0) {
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v594.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(94450, v591))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_188;
        }
        if (lookup == 0) {
            // goto LABEL_188;
        }
        v221 = Object.lookup();
        // goto LABEL_188;
        v223 = env;
        if (Class.class == 0) {
            // goto LABEL_315;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v223 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_315;
        }
        NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
        v223 = env;
        if (String.class == 0) {
            // goto LABEL_315;
        }
        NativeSupport.raw(a1, v224, 1, String.class);
        v223 = env;
        if (MethodType.class == 0) {
            // goto LABEL_315;
        }
        NativeSupport.raw(a1, v224, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_188;
        }
        v230 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (C06.class == 0) {
            // goto LABEL_188;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_188;
        }
        v234 = env;
        if (self.findStatic == 0) {
            v198 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        NativeSupport.raw(a1, "c");
        v598 = v221.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (Integer.class == 0) {
            // goto LABEL_188;
        }
        v239 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_458;
        }
        v601 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v223 = env;
        // label LABEL_315:
        v198 = NativeSupport.raw(a1);
        // goto LABEL_189;
        NativeSupport.raw(a1, v241, 0, v242);
        if (Long.class == 0) {
            // goto LABEL_188;
        }
        v239 = env;
        if (Long.TYPE == 0) {
            // label LABEL_458:
            v198 = NativeSupport.raw(a1);
            // label LABEL_189:
            v153 = env;
            if (Pl.class == 0) {
                // goto LABEL_493;
            }
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                if ((v198 instanceof Pl) == 0) {
                    // goto LABEL_573;
                }
                // goto LABEL_273;
            }
            // goto LABEL_195;
        }
        v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v241[1] = v247;
        v241[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        v250 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v223 = env;
        if (Object.class == 0) {
            // goto LABEL_315;
        }
        v252 = NativeSupport.raw(a1, 3, Object.class, 0, v241, v230);
        v252[0] = v221;
        v252[1] = "\u00eb";
        v252[2] = v250;
        if (InternalUtil.class == 0) {
            // goto LABEL_188;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_188;
        }
        v591 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_188;
        }
        v591 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v258 = NewGlobalRef(v591);
        v591 = sub_46EF4360ED20(a1, 94450, v258);
        // label LABEL_56:
        v52 = env;
        if (Object.class == 0) {
            v191 = NativeSupport.raw(a1);
            // label LABEL_183:
            v193 = env;
            if (Pl.class == 0) {
                // goto LABEL_467;
            }
            if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                v195 = v191 instanceof Pl;
                // label LABEL_272:
                if (v195 == 0) {
                    // goto LABEL_573;
                }
                // goto LABEL_273;
            }
            // label LABEL_195:
            v594.m256i_i64[0] = v24;
            if (((int)(NativeSupport.raw(94451, v591))) != 0) {
                // goto LABEL_196;
            }
            // label LABEL_212:
            v219 = NativeSupport.exceptionOccurred();
            // label LABEL_270:
            v296 = env;
            if (Pl.class == 0) {
                // goto LABEL_572;
            }
            v195 = NativeSupport.raw(a1, v219, Pl.class);
            // goto LABEL_272;
            v204 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v260 = NativeSupport.raw(a1, 3, Class.class, 0);
            v204 = env;
            // label LABEL_269:
            v219 = NativeSupport.raw(a1);
            // goto LABEL_270;
            NativeSupport.raw(a1, v260, 2, v263);
            if (methodType == 0) {
                // goto LABEL_212;
            }
            v267 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            v269 = env;
            if (self.findStatic == 0) {
                v219 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v581 = NativeSupport.raw(a1, "c");
            v218.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (Pl.class == 0) {
                // label LABEL_514:
                v151 = NativeSupport.exceptionOccurred();
                // goto LABEL_468;
            }
            v275 = env;
            v276 = NativeSupport.raw(a1, 3, Class.class, 0, v581, v267, MethodHandles.Lookup.class);
            v275 = env;
            NativeSupport.raw(a1, v276, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            v281 = env;
            if (Long.TYPE == 0) {
                v294 = NativeSupport.raw(a1);
                // goto LABEL_461;
            }
            v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v276[1] = v283;
            v276[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v286 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v275 = env;
            v288 = NativeSupport.raw(a1, 3, Object.class, 0, v276);
            v288[0] = v218;
            v288[1] = "\u00f3";
            v288[2] = v286;
            v591 = InternalUtil.invokeMethodHandle();
            v591 = InternalUtil.spreadOf();
            v477 = NewGlobalRef(v591);
            v591 = sub_46EF4360ED20(a1, 94451, v477);
            // label LABEL_196:
            v204 = env;
            v205 = NativeSupport.raw(a1, 3, Object.class, 0);
            v205[0] = v191;
            v211 = Long.valueOf();
            v205[1] = v211;
            v212 = Long.valueOf();
            v205[2] = v212;
            v216 = InternalUtil.invokeSpread();
            if (v216 != 0) {
                Throw();
            } else {
                v474 = env;
                if (NullPointerException.class == 0) {
                    v219 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_212;
            // goto LABEL_269;
            // label LABEL_268:
            v294 = NativeSupport.exceptionOccurred();
            // label LABEL_461:
            if ((v294 instanceof Pl) == 0) {
                // goto LABEL_548;
            }
            // label LABEL_274:
            v594.m256i_i64[0] = v24;
            if (((int)(NativeSupport.raw(94452, v591))) != 0) {
                // goto LABEL_275;
            }
            v310 = Object.lookup();
            return;
            v312 = new Class[3];
            v312[0] = MethodHandles.Lookup.class;
            v312[1] = String.class;
            v312[2] = MethodType.class;
            v319 = MethodType.methodType();
            return;
            v310.findStatic();
            return;
            v324 = new Class[3];
            v324[0] = Object.class;
            v324[1] = Long.TYPE;
            v324[2] = Long.TYPE;
            v333 = MethodType.methodType();
            v335 = new Object[3];
            v335[0] = v310;
            v335[1] = "\u00f3";
            v335[2] = v333;
            v591 = InternalUtil.invokeMethodHandle();
            v591 = InternalUtil.spreadOf();
            v341 = NewGlobalRef(v591);
            // goto LABEL_547;
            v294 = NativeSupport.raw(a1);
            // goto LABEL_461;
        }
        v53 = NativeSupport.raw(a1, 3, Object.class, 0);
        v53[0] = v294;
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_182;
        }
        v59 = Long.valueOf();
        v53[1] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v60 = Long.valueOf();
        v53[2] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        // label LABEL_182:
        v191 = NativeSupport.exceptionOccurred();
        // goto LABEL_183;
        v64 = v62.method();
        if (NativeSupport.hasException()) {
            // label LABEL_188:
            v198 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        if (Integer.class == 0) {
            // goto LABEL_182;
        }
        if (self.intValue == 0) {
            // goto LABEL_182;
        }
        v592 = v64.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (((int)v592) == ((int)v600)) {
            return;
        }
        v593 = 0;
        v593 = new Object[(int)v593];
        if (v593 == 0) {
            return;
        }
        if (v593 == 0) {
            // goto LABEL_451;
        }
        v592 = v593.S(v593);
        v69 = new ArrayList();
        if (v69 == 0) {
            return;
        }
        v594.m256i_i64[0] = v69;
        v594.m256i_i64[1] = v592;
        v594.m256i_i64[2] = 0x7D5C5C8222C92233;
        v594.m256i_i64[3] = v24;
        if (((int)(NativeSupport.raw(94453, v591))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v79 = MethodType.methodType();
            return;
            v598 = v71.findStatic();
            return;
            v84 = new Class[3];
            v84[0] = Object.class;
            v84[1] = Long.TYPE;
            v84[2] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v71;
            v95[1] = "\u00eb";
            v95[2] = v93;
            v591 = InternalUtil.invokeMethodHandle();
            v591 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v591);
            v591 = sub_46EF4360ED20(a1, 94453, v101);
        }
        v103 = new Object[3];
        v103[0] = v594.m256i_i64[1];
        v108 = Long.valueOf();
        v103[1] = v108;
        v109 = Long.valueOf();
        v103[2] = v109;
        v113 = InternalUtil.invokeSpread();
        v594.m256i_i64[1] = v113;
        if (v594.m256i_i64[0] == 0) {
            // goto LABEL_451;
        }
        super.<init>(v594.m256i_u64[1]);
        return;
        v594.m256i_i64[0] = 0x7D59B9E0ED8B79A4;
        v594.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(94454, v591))) != 0) {
            // goto LABEL_320;
        }
        if (Object.class == 0) {
            // goto LABEL_471;
        }
        if (lookup == 0) {
            // goto LABEL_471;
        }
        v118 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_471;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_318;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_318;
        }
        NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
        v120 = env;
        if (String.class == 0) {
            // goto LABEL_318;
        }
        NativeSupport.raw(a1, v121, 1, String.class);
        v120 = env;
        if (MethodType.class == 0) {
            // goto LABEL_318;
        }
        NativeSupport.raw(a1, v121, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_471;
        }
        v128 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_471;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_471;
        }
        v130 = env;
        if (self.findStatic == 0) {
            v344 = NativeSupport.raw(a1);
            // label LABEL_474:
            v153 = env;
            if (Pl.class == 0) {
                // goto LABEL_493;
            }
            if ((NativeSupport.raw(a1, v344, Pl.class)) == 0) {
                v501 = v344 instanceof Pl;
                // label LABEL_495:
                if (v501 == 0) {
                    // goto LABEL_573;
                }
                // goto LABEL_571;
            }
            // label LABEL_476:
            v594.m256i_i64[0] = v24;
            if (((int)(NativeSupport.raw(94455, v591))) != 0) {
                // goto LABEL_550;
            }
            if (Object.class == 0) {
                // goto LABEL_566;
            }
            if (lookup == 0) {
                // goto LABEL_566;
            }
            v485 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            // goto LABEL_566;
            v487 = env;
            if (Class.class == 0) {
                // goto LABEL_563;
            }
            v488 = NativeSupport.raw(a1, 3, Class.class, 0);
            v487 = env;
            // label LABEL_563:
            v502 = NativeSupport.raw(a1);
            // goto LABEL_568;
            NativeSupport.raw(a1, v488, 2, v491);
            if (methodType == 0) {
                // goto LABEL_566;
            }
            v495 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            // goto LABEL_566;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_566;
            }
            v497 = env;
            if (self.findStatic == 0) {
                v502 = NativeSupport.raw(a1);
                // goto LABEL_568;
            }
            v585 = NativeSupport.raw(a1, "c");
            v485.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_491:
                v151 = NativeSupport.exceptionOccurred();
                v296 = env;
                v501 = NativeSupport.raw(a1, v151, Pl.class);
                // goto LABEL_495;
                // goto LABEL_572;
            }
            v506 = env;
            v507 = NativeSupport.raw(a1, 3, Class.class, 0, v585, v495, MethodHandles.Lookup.class);
            v506 = env;
            NativeSupport.raw(a1, v507, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_511:
                v525 = NativeSupport.exceptionOccurred();
                // goto LABEL_516;
            }
            v512 = env;
            if (Long.TYPE == 0) {
                v525 = NativeSupport.raw(a1);
                // label LABEL_516:
                if ((v525 instanceof Pl) != 0) {
                    // label LABEL_518:
                    v594.m256i_i64[0] = v24;
                    if (((int)(NativeSupport.raw(94456, v591))) == 0) {
                        v528 = Object.lookup();
                        return;
                        v530 = new Class[3];
                        v530[0] = MethodHandles.Lookup.class;
                        v530[1] = String.class;
                        v530[2] = MethodType.class;
                        v537 = MethodType.methodType();
                        return;
                        v528.findStatic();
                        return;
                        v542 = new Class[3];
                        v542[0] = Object.class;
                        v542[1] = Long.TYPE;
                        v542[2] = Long.TYPE;
                        v551 = MethodType.methodType();
                        v553 = new Object[3];
                        v553[0] = v528;
                        v553[1] = "\u00f3";
                        v553[2] = v551;
                        v591 = InternalUtil.invokeMethodHandle();
                        v591 = InternalUtil.spreadOf();
                        v341 = NewGlobalRef(v591);
                        // label LABEL_547:
                        v591 = sub_46EF4360ED20(a1, 94456, v341);
                    }
                    // label LABEL_275:
                    v298 = new Object[3];
                    v298[0] = v525;
                    v303 = Long.valueOf();
                    v298[1] = v303;
                    v304 = Long.valueOf();
                    v298[2] = v304;
                    v308 = InternalUtil.invokeSpread();
                    if (v308 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_451;
                }
                // label LABEL_548:
                Throw(v525);
                return;
            }
            v514 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v507[1] = v514;
            v507[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_511;
            }
            v517 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
            v506 = env;
            v519 = NativeSupport.raw(a1, 3, Object.class, 0, v507);
            v519[0] = v485;
            v519[1] = "\u00f3";
            v519[2] = v517;
            if (InternalUtil.class == 0) {
                // goto LABEL_511;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_511;
            }
            v591 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_511;
            }
            v591 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_511;
            }
            v559 = NewGlobalRef(v591);
            v591 = sub_46EF4360ED20(a1, 94455, v559);
            // label LABEL_550:
            v487 = env;
            v561 = NativeSupport.raw(a1, 3, Object.class, 0);
            v561[0] = v308;
            v567 = Long.valueOf();
            v561[1] = v567;
            v568 = Long.valueOf();
            v561[2] = v568;
            v572 = InternalUtil.invokeSpread();
            if (v572 != 0) {
                Throw();
            } else {
                v574 = env;
                if (NullPointerException.class == 0) {
                    v502 = NativeSupport.raw(a1);
                    // label LABEL_568:
                    v296 = env;
                    v480 = NativeSupport.raw(a1, v502, Pl.class);
                    // label LABEL_570:
                    if (v480 != 0) {
                        // label LABEL_571:
                        // goto LABEL_518;
                    }
                    // label LABEL_573:
                    Throw(v502);
                    return;
                    // label LABEL_572:
                    NativeSupport.raw(a1);
                    // goto LABEL_573;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_566:
            v502 = NativeSupport.exceptionOccurred();
            // goto LABEL_568;
            // goto LABEL_563;
            v525 = NativeSupport.raw(a1);
            // goto LABEL_516;
            // goto LABEL_514;
        }
        v578 = NativeSupport.raw(a1, "c");
        v599 = v118.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_471;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_318;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0, v578, v128, InternalUtil.class);
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        NativeSupport.raw(a1, v133, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_471;
        }
        v138 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_473;
        }
        v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v133[1] = v140;
        v133[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // label LABEL_471:
            v344 = NativeSupport.exceptionOccurred();
            // goto LABEL_474;
        }
        v143 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v120 = env;
        if (Object.class == 0) {
            // label LABEL_318:
            v344 = NativeSupport.raw(a1);
            // goto LABEL_474;
        }
        v145 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
        v145[0] = v118;
        v145[1] = "\u00eb";
        v145[2] = v143;
        // label LABEL_149:
        v151 = NativeSupport.exceptionOccurred();
        v153 = env;
        if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
            if ((v151 instanceof Pl) == 0) {
                // goto LABEL_573;
            }
            // goto LABEL_571;
        }
        // goto LABEL_476;
        // label LABEL_493:
        NativeSupport.raw(a1);
        // goto LABEL_573;
        v345 = NewGlobalRef(v591);
        v591 = sub_46EF4360ED20(a1, 94454, v345);
        // label LABEL_320:
        v347 = env;
        if (Object.class == 0) {
            v151 = NativeSupport.raw(a1);
            v193 = env;
            if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
                v480 = v151 instanceof Pl;
                // goto LABEL_570;
            }
            // goto LABEL_476;
            // label LABEL_467:
            NativeSupport.raw(a1);
            // label LABEL_468:
            // goto LABEL_573;
        }
        v348 = NativeSupport.raw(a1, 3, Object.class, 0);
        v348[0] = 0x7D43719BB3258459;
        if (Long.class == 0) {
            // goto LABEL_471;
        }
        if (Long.class == 0) {
            // goto LABEL_471;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_471;
        }
        v354 = Long.valueOf();
        v348[1] = v354;
        if (NativeSupport.hasException()) {
            // goto LABEL_471;
        }
        v355 = Long.valueOf();
        v348[2] = v355;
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
        v359 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_471;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_471;
        }
        if (List.class == 0) {
            // goto LABEL_471;
        }
        if (self.remove == 0) {
            // goto LABEL_471;
        }
        if (v502 == 0) {
            // goto LABEL_469;
        }
        v592 = v502.remove(v359);
        if (NativeSupport.hasException()) {
            // goto LABEL_471;
        }
        if (v24 <= 0) {
            return;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_471;
        }
        if (v69 == 0) {
            // label LABEL_469:
            v138 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_471;
            // label LABEL_473:
            v344 = NativeSupport.raw(a1);
            // goto LABEL_474;
        }
        v592 = (int)(v69.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_471;
        }
        if (((int)v592) == 0) {
            v594.m256i_i64[0] = 0x7D54BE2AB1AE9FE6;
            v594.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(94457, v591))) == 0) {
                v365 = Object.lookup();
                return;
                v367 = new Class[3];
                v367[0] = MethodHandles.Lookup.class;
                v367[1] = String.class;
                v367[2] = MethodType.class;
                v374 = MethodType.methodType();
                return;
                v596 = v365.findStatic();
                return;
                v378 = new Class[3];
                v378[0] = Object.class;
                v378[1] = Long.TYPE;
                v378[2] = Long.TYPE;
                v387 = MethodType.methodType();
                v389 = new Object[3];
                v389[0] = v365;
                v389[1] = "\u00eb";
                v389[2] = v387;
                v591 = InternalUtil.invokeMethodHandle();
                v591 = InternalUtil.spreadOf();
                v395 = NewGlobalRef(v591);
                v591 = sub_46EF4360ED20(a1, 94457, v395);
            }
            v397 = new Object[3];
            v397[0] = v592;
            v402 = Long.valueOf();
            v397[1] = v402;
            v403 = Long.valueOf();
            v397[2] = v403;
            v407 = InternalUtil.invokeSpread();
            v593 = List.of(v407);
            v594.m256i_i64[0] = v69;
            if (self.X == 0) {
                // goto LABEL_451;
            }
            self.X.l(v593);
            v593 = v600;
            v594.m256i_i64[0] = 0x7D5FB73200431BAB;
            v594.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(94458, v591))) == 0) {
                v415 = Object.lookup();
                return;
                v417 = new Class[3];
                v417[0] = MethodHandles.Lookup.class;
                v417[1] = String.class;
                v417[2] = MethodType.class;
                v424 = MethodType.methodType();
                return;
                v600 = v415.findStatic();
                v432 = new Class[4];
                v432[0] = Object.class;
                v432[1] = Integer.TYPE;
                v432[2] = Long.TYPE;
                v432[3] = Long.TYPE;
                v445 = MethodType.methodType();
                v447 = new Object[3];
                v447[0] = v415;
                v447[1] = "\u00eb";
                v447[2] = v445;
                v591 = InternalUtil.invokeMethodHandle();
                v591 = InternalUtil.spreadOf();
                v453 = NewGlobalRef(v591);
                v591 = sub_46EF4360ED20(a1, 94458, v453);
            }
            v455 = new Object[4];
            v455[0] = self.q;
            v459 = Integer.valueOf();
            v455[1] = v459;
            v464 = Long.valueOf();
            v455[2] = v464;
            v465 = Long.valueOf();
            v455[3] = v465;
            InternalUtil.invokeSpread();
            if (self.X != 0) {
                self.X.y();
                return;
            }
            // goto LABEL_451;
        }
    }

    // native EA: 0x46ef36955570  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void o(Object[] arg0) {
            byte v11;
            long v27;
            long v31;
            long v37;
            long v38;
            long v49;
            long v52;
            long v57;
            long v63;
            long v66;
            long v78;
            long v80;
            long v85;
            long v90;
            long v91;
            long v94;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_50;
        }
        arg0[1].intValue();
        if (arg0.length <= 2) {
            // label LABEL_14:
            // goto LABEL_51;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_54;
        }
        if (arg0[2] == 0) {
            // label LABEL_50:
            // goto LABEL_51;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // label LABEL_54:
            // label LABEL_51:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_50;
        }
        arg0[0].intValue();
        if (((int)(NativeSupport.raw(94459, v91))) == 0) {
            v94 = Object.lookup();
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v90 = v94.findStatic();
            v63 = new Class[4];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, Object.class);
            v63[1] = Integer.TYPE;
            v63[2] = Long.TYPE;
            v63[3] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v94;
            v80[1] = "\u00eb";
            v80[2] = v78;
            v91 = InternalUtil.invokeMethodHandle();
            v91 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(a1, 94459, v85);
        }
        v27 = new Object[4];
        v27[0] = self.q;
        v31 = Integer.valueOf();
        v27[1] = v31;
        v37 = Long.valueOf();
        v27[2] = v37;
        v38 = Long.valueOf();
        v27[3] = v38;
        InternalUtil.invokeSpread();
        if (self.X != 0) {
            self.X.P();
            return;
        }
        // goto LABEL_50;
    }

    // native EA: 0x46ef36956560  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void g(Object[] arg0) {
        return;
    }

    // native EA: 0x46ef36956570  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void M(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x4, CallObjectMethodA x5, CallStaticObjectMethodA x8, CallVoidMethodA x2, ExceptionCheck x311, ExceptionClear x26, ExceptionOccurred x50, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x68, IsInstanceOf x26, NewGlobalRef x25, NewObjectArray x107, NewStringUTF x50, PopLocalFrame x1, SetObjectArrayElemen
        return;
    }

    // native EA: 0x46ef36968290  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void y(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v34;
            long v44;
            long v50;
            long v52;
            long v55;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v87;
            long v89;
            long v94;
            long v95;
            long v99;
            long v100;
            long v104;
            long v106;
            long v113;
            long v118;
            long v127;
            long v129;
            long v135;
            long v142;
            long v145;

        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_106;
        }
        v11 = arg0[0].longValue();
        v15 = C06.a ^ v11;
        if (((int)(NativeSupport.raw(94476, v142))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v61 = MethodType.methodType();
            v145 = v50.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00f3";
            v75[2] = v73;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 94476, v81);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        return;
        v32 = Long.valueOf(v15 ^ 0x56AC8D0698A4);
        // [invalid target] v15 ^ 0x56AC8D0698A4[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_106;
        }
        v34 = self.Z(v15 ^ 0x56AC8D0698A4);
        if (self == 0) {
            v83 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
        }
        if (C06.class == 0) {
            // goto LABEL_91;
        }
        if (self.Q == 0) {
            // goto LABEL_91;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (self == 0) {
            v83 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (db.class == 0) {
            // goto LABEL_91;
        }
        if (self.j == 0) {
            // goto LABEL_91;
        }
        if (self.Q == 0) {
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_91;
            // label LABEL_145:
            v84 = NativeSupport.raw(a1);
            // label LABEL_92:
            v87 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v84, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(94478, v142))) == 0) {
                        v104 = Object.lookup();
                        return;
                        v106 = new Class[3];
                        v106[0] = MethodHandles.Lookup.class;
                        v106[1] = String.class;
                        v106[2] = MethodType.class;
                        v113 = MethodType.methodType();
                        return;
                        v104.findStatic();
                        return;
                        v118 = new Class[3];
                        v118[0] = Object.class;
                        v118[1] = Long.TYPE;
                        v118[2] = Long.TYPE;
                        v127 = MethodType.methodType();
                        v129 = new Object[3];
                        v129[0] = v104;
                        v129[1] = "\u00f3";
                        v129[2] = v127;
                        v142 = InternalUtil.invokeMethodHandle();
                        v142 = InternalUtil.spreadOf();
                        v135 = NewGlobalRef(v142);
                        v142 = sub_46EF4360ED20(a1, 94478, v135);
                    }
                    v89 = new Object[3];
                    v89[0] = v84;
                    v94 = Long.valueOf();
                    v89[1] = v94;
                    v95 = Long.valueOf();
                    v89[2] = v95;
                    v99 = InternalUtil.invokeSpread();
                    if (v99 == 0) {
                        // goto LABEL_106;
                    }
                    v100 = env;
                    // label LABEL_111:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v100 = env;
            // goto LABEL_111;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_91:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_92;
        }
        if (v27 != 0) {
        }
        if (v99 == 0) {
            // label LABEL_106:
            return;
        }
        v99.x(0x417B50AD4A86B861, ((int)(v15.j(v34))) == 0);
        v44 = Long.valueOf(v15 ^ 0x707E48A360A2);
        // [invalid target] v15 ^ 0x707E48A360A2[0] = /*value unresolved*/ null;
        self.Y(v15 ^ 0x707E48A360A2);
        return;
        // goto LABEL_106;
    }

    // native EA: 0x46ef36969d60  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Q(Object[] arg0) {
            byte v8;
            int v11;
            byte v15;
            float v18;
            byte v22;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v46;
            long v50;
            long v53;
            long v60;
            long v62;
            int v63;
            long v65;
            long v69;
            long v73;
            long v74;
            long v80;
            long v84;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v116;
            long v117;
            long v121;
            long v125;
            long v131;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v163;
            long v164;
            long v168;
            long v171;
            long v177;
            long v187;
            long v188;
            long v193;
            long v196;
            long v198;
            long v210;
            long v212;
            long v219;
            long v224;
            long v230;
            long v233;
            long v235;
            long v241;
            long v242;
            long v243;
            long v245;
            long v248;
            long v249;
            long v253;
            long v255;
            long v256;
            long v258;
            long v260;
            long v262;
            long v266;
            long v268;
            long v274;
            long v275;
            long v276;
            long v280;
            long v282;
            long v285;
            long v287;
            long v288;
            long v294;
            long v297;
            long v299;
            long v301;
            long v307;
            long v308;
            long v312;
            long v317;
            long v319;
            long v320;
            long v326;
            long v328;
            long v335;
            long v337;
            long v342;
            long v347;
            long v350;
            long v352;
            long v355;
            long v357;
            long v358;
            long v364;
            long v368;
            long v370;
            long v377;
            long v382;
            long v391;
            long v393;
            long v399;
            long v401;
            long v406;
            long v407;
            long v411;
            long v412;
            long v414;
            long v420;
            long v422;
            long v426;
            long v432;
            long v433;
            long v438;
            long v439;
            long v442;
            long v444;
            long v446;
            long v453;
            long v458;
            long v467;
            long v469;
            long v475;
            long v477;
            long v482;
            long v483;
            long v487;
            long v488;
            long v493;
            long v498;
            long v502;
            long v505;
            long v508;
            long v516;
            long v517;
            Object[] v518 = new Object[5];
            long v519;
            long v520;
            long v523;
            long v524;

        if (arg0 == 0) {
            // goto LABEL_208;
        }
        if (arg0.length <= 0) {
            // goto LABEL_208;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_208:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_520;
        }
        v11 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_520;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_210;
        }
        v15 = arg0[2] instanceof Float;
        if (v15 == 0) {
            // label LABEL_211:
            // goto LABEL_521;
        }
        if (arg0[2] == 0) {
            // goto LABEL_520;
        }
        v18 = arg0[2].floatValue();
        if (arg0 == 0) {
            // goto LABEL_520;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_210:
            // goto LABEL_521;
        }
        v22 = arg0[1] instanceof Long;
        if (v22 == 0) {
            // goto LABEL_211;
        }
        if (arg0[1] == 0) {
            // goto LABEL_520;
        }
        v24 = arg0[1].longValue();
        v28 = C06.a ^ v24;
        if (((int)(NativeSupport.raw(94481, v516))) == 0) {
            v210 = Object.lookup();
            return;
            v212 = new Class[3];
            v212[0] = MethodHandles.Lookup.class;
            v212[1] = String.class;
            v212[2] = MethodType.class;
            v219 = MethodType.methodType();
            v523 = v210.findStatic();
            return;
            v224 = new Class[2];
            v230 = GetStaticObjectField(Long.class);
            v224[0] = v230;
            v224[1] = Long.TYPE;
            v233 = MethodType.methodType();
            v235 = new Object[3];
            v235[0] = v210;
            v235[1] = "\u00f3";
            v235[2] = v233;
            v516 = InternalUtil.invokeMethodHandle();
            v516 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 94481, v241);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        return;
        v519 = 1;
        v46 = Integer.valueOf(v11);
        if (v11 == 0) {
            // goto LABEL_520;
        }
        v11[0] = /*value unresolved*/ null;
        v50 = Long.valueOf(v28 ^ 0x130F7E3A566);
        // [invalid target] v28 ^ 0x130F7E3A566[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_520;
        }
        v53 = self.D(v28 ^ 0x130F7E3A566);
        v517 = self.D(v28 ^ 0x130F7E3A566);
        if ((v40 == 0) || (v53 != 0)) {
            if (v517 == 0) {
                // goto LABEL_520;
            }
            v517 = v517.S(new Object[(int)0]);
            return;
            v60 = Long.valueOf(v28 ^ 0x7C721A6B6C23);
        // [invalid target] v28 ^ 0x7C721A6B6C23[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_520;
            }
            v62 = self.Z(v28 ^ 0x7C721A6B6C23);
            if (v28 > 0) {
                v63 = -(v28 != 1);
            }
            if (v28 <= 0) {
                // goto LABEL_304;
            }
            if (v40 == 0) {
                // goto LABEL_304;
            }
            // goto LABEL_546;
            v65 = env;
            if (NullPointerException.class == 0) {
                v243 = NativeSupport.raw(a1);
                v245 = env;
                if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                    if ((v243 instanceof Pl) == 0) {
                        // goto LABEL_449;
                    }
                    // label LABEL_448:
                    // goto LABEL_378;
                }
                // goto LABEL_249;
                // label LABEL_282:
                NativeSupport.raw(a1);
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_546:
            if (v243.Q != 0) {
                v517 = v243.Q.j(v62);
                if (((int)v517) == 0) {
                    // goto LABEL_305;
                }
                if (self == 0) {
                    v69 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_418;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                }
                if (C06.class == 0) {
                    // goto LABEL_374;
                }
                if (self.Q == 0) {
                    // goto LABEL_374;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (((int)(NativeSupport.raw(94488, v516))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_374;
                    }
                    if (lookup == 0) {
                        // goto LABEL_374;
                    }
                    v520 = Object.lookup();
                    // goto LABEL_374;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v74 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
                    v73 = env;
                    if (String.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v74, 1, String.class);
                    v73 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v74, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_374;
                    }
                    v80 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (C06.class == 0) {
                        // goto LABEL_374;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_374;
                    }
                    v84 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_238;
                    }
                    NativeSupport.raw(a1, "c");
                    v520 = v520.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_374;
                    }
                    v69 = env;
                    if (Float.TYPE == 0) {
                        // goto LABEL_418;
                    }
                    v524 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v91, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_374;
                    }
                    v69 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_418;
                    }
                    v97 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v91[1] = v97;
                    v91[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_374;
                    }
                    v100 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v73 = env;
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    v102 = NativeSupport.raw(a1, 3, Object.class, 0, v91, v80);
                    v102[0] = v520;
                    v102[1] = "\u00eb";
                    v102[2] = v100;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_374;
                    }
                    v516 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_374;
                    }
                    v516 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v108 = NewGlobalRef(v516);
                    v516 = sub_46EF4360ED20(a1, 94488, v108);
                }
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                v110 = NativeSupport.raw(a1, 3, Object.class, 0);
                v110[0] = v517;
                if (Long.class == 0) {
                    // goto LABEL_374;
                }
                if (Long.class == 0) {
                    // goto LABEL_374;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_374;
                }
                v116 = Long.valueOf();
                v110[1] = v116;
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                v117 = Long.valueOf();
                v110[2] = v117;
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_374;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_374;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_374;
                }
                v121 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (Float.class == 0) {
                    // goto LABEL_374;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_374;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                v518 = v18;
                if (((int)(NativeSupport.raw(94491, v516))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_374;
                    }
                    if (lookup == 0) {
                        // goto LABEL_374;
                    }
                    v520 = Object.lookup();
                    // goto LABEL_374;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
                    v73 = env;
                    if (String.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v125, 1, String.class);
                    v73 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v125, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_374;
                    }
                    v131 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (C06.class == 0) {
                        // goto LABEL_374;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_374;
                    }
                    v84 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_238;
                    }
                    v505 = NativeSupport.raw(a1, "c");
                    v520 = v520.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (bN.class == 0) {
                        // goto LABEL_374;
                    }
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v138 = NativeSupport.raw(a1, 3, Class.class, 0, v505, v131, MethodHandles.Lookup.class, v516);
                    v73 = env;
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v138, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_374;
                    }
                    v69 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_418;
                    }
                    v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v138[1] = v144;
                    v138[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_374;
                    }
                    v147 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v73 = env;
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    v149 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
                    v149[0] = v520;
                    v149[1] = "\u00eb";
                    v149[2] = v147;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_374;
                    }
                    v516 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_374;
                    }
                    v516 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v155 = NewGlobalRef(v516);
                    v516 = sub_46EF4360ED20(a1, 94491, v155);
                }
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                v157 = NativeSupport.raw(a1, 3, Object.class, 0);
                v157[0] = v517;
                if (Long.class == 0) {
                    // goto LABEL_374;
                }
                if (Long.class == 0) {
                    // goto LABEL_374;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_374;
                }
                v163 = Long.valueOf();
                v157[1] = v163;
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                v164 = Long.valueOf();
                v157[2] = v164;
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_374;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_374;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_374;
                }
                v168 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (((int)(NativeSupport.raw(94494, v516))) != 0) {
                    // label LABEL_287:
                    v73 = env;
                    v301 = NativeSupport.raw(a1, 3, Object.class, 0, v157);
                    v301[0] = v168;
                    if (Long.class == 0) {
                        // goto LABEL_374;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_374;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_374;
                    }
                    v307 = Long.valueOf();
                    v301[1] = v307;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v308 = Long.valueOf();
                    v301[2] = v308;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_374;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_374;
                    }
                    v312 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_374;
                    }
                    if (self.doubleValue == 0) {
                        // goto LABEL_374;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v518 = v518;
                    v518 = v518 * v518;
                    v518 = v518 + v518;
                    if (db.class == 0) {
                        // goto LABEL_374;
                    }
                    if (self.Y == 0) {
                        // goto LABEL_374;
                    }
                    if (self.Q != 0) {
                        self.Q.Y(v62, v121.floatValue());
                        // label LABEL_304:
                        if (v40 != 0) {
                            // goto LABEL_510;
                        }
                        // label LABEL_305:
                        v62 = v18;
                        if (((int)(NativeSupport.raw(94497, v516))) != 0) {
                            // goto LABEL_428;
                        }
                        v317 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_330;
                        }
                        v319 = env;
                        if (Class.class == 0) {
                            // goto LABEL_459;
                        }
                        v320 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v319 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
                        v319 = env;
                        if (String.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v320, 1, String.class);
                        v319 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v320, 2, MethodType.class);
                        v326 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_330;
                        }
                        v328 = env;
                        if (self.findStatic == 0) {
                            v412 = NativeSupport.raw(a1);
                            // goto LABEL_462;
                        }
                        NativeSupport.raw(a1, "c");
                        v523 = v317.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_330;
                        }
                        v335 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_420;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v319 = env;
                        if (Class.class == 0) {
                            // goto LABEL_459;
                        }
                        v337 = NativeSupport.raw(a1, 4, Class.class, 0);
                        v319 = env;
                        if (Object.class == 0) {
                            // goto LABEL_459;
                        }
                        NativeSupport.raw(a1, v337, 0, Object.class);
                        if (Double.class == 0) {
                            // goto LABEL_461;
                        }
                        v335 = env;
                        if (Double.TYPE == 0) {
                            // goto LABEL_420;
                        }
                        v342 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                        v337[1] = v342;
                        if (Long.class == 0) {
                            // goto LABEL_461;
                        }
                        v335 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_420:
                            v412 = NativeSupport.raw(a1);
                            // goto LABEL_462;
                        }
                        v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v337[2] = v347;
                        v337[3] = Long.TYPE;
                        v350 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // label LABEL_330:
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                                // goto LABEL_449;
                            }
                            // goto LABEL_464;
                            // goto LABEL_445;
                        }
                        v319 = env;
                        if (Object.class == 0) {
                            // goto LABEL_459;
                        }
                        v414 = NativeSupport.raw(a1, 3, Object.class, 0, v337, v326);
                        v414[0] = v317;
                        v414[1] = "\u00eb";
                        v414[2] = v350;
                        v516 = InternalUtil.invokeMethodHandle();
                        v516 = InternalUtil.spreadOf();
                        v420 = NewGlobalRef(v516);
                        v516 = sub_46EF4360ED20(a1, 94497, v420);
                        // label LABEL_428:
                        v319 = env;
                        v422 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v422[0] = v517;
                        if (Double.class == 0) {
                            // goto LABEL_461;
                        }
                        if (Double.class == 0) {
                            // goto LABEL_461;
                        }
                        if (Double.valueOf == 0) {
                            // goto LABEL_461;
                        }
                        v426 = Double.valueOf();
                        v422[1] = v426;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_461;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_461;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_461;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_461;
                        }
                        v432 = Long.valueOf();
                        v422[2] = v432;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_461;
                        }
                        v433 = Long.valueOf();
                        v422[3] = v433;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_461;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_461;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_461;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_461;
                        }
                        InternalUtil.invokeSpread();
                        v438 = env;
                        if (NativeSupport.hasException()) {
                            v412 = NativeSupport.raw(a1);
                            // goto LABEL_462;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_461;
                        }
                        // label LABEL_510:
                        return;
                        v498 = Long.valueOf(v28 ^ 0x5AA0DFCE9425);
        // [invalid target] v28 ^ 0x5AA0DFCE9425[0] = /*value unresolved*/ null;
                        self.Y(v28 ^ 0x5AA0DFCE9425);
                        return;
                        // goto LABEL_520;
                        // label LABEL_459:
                        v412 = NativeSupport.raw(a1);
                        // goto LABEL_462;
                        // label LABEL_461:
                        v412 = NativeSupport.exceptionOccurred();
                        // label LABEL_462:
                        v442 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v412, Pl.class)) != 0) {
                                // label LABEL_464:
                                if (((int)(NativeSupport.raw(94500, v516))) == 0) {
                                    v444 = Object.lookup();
                                    return;
                                    v446 = new Class[3];
                                    v446[0] = MethodHandles.Lookup.class;
                                    v446[1] = String.class;
                                    v446[2] = MethodType.class;
                                    v453 = MethodType.methodType();
                                    return;
                                    v444.findStatic();
                                    return;
                                    v458 = new Class[3];
                                    v458[0] = Object.class;
                                    v458[1] = Long.TYPE;
                                    v458[2] = Long.TYPE;
                                    v467 = MethodType.methodType();
                                    v469 = new Object[3];
                                    v469[0] = v444;
                                    v469[1] = "\u00f3";
                                    v469[2] = v467;
                                    v516 = InternalUtil.invokeMethodHandle();
                                    v516 = InternalUtil.spreadOf();
                                    v475 = NewGlobalRef(v516);
                                    v516 = sub_46EF4360ED20(a1, 94500, v475);
                                }
                                v477 = new Object[3];
                                v477[0] = v412;
                                v482 = Long.valueOf();
                                v477[1] = v482;
                                v483 = Long.valueOf();
                                v477[2] = v483;
                                v487 = InternalUtil.invokeSpread();
                                if (v487 != 0) {
                                    v488 = env;
                                    // label LABEL_526:
                                    NativeSupport.raw(a1);
                                    return;
                                }
                                // label LABEL_520:
                                // label LABEL_521:
                                return;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        v488 = env;
                        // goto LABEL_526;
                        // goto LABEL_374;
                    }
                    v69 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_374;
                    // label LABEL_418:
                    v242 = NativeSupport.raw(a1);
                    // label LABEL_375:
                    v352 = env;
                    if ((NativeSupport.raw(a1, v242, Pl.class)) != 0) {
                        // label LABEL_377:
                        // goto LABEL_378;
                    }
                    // label LABEL_449:
                    Throw(v242);
                    return;
                    // label LABEL_445:
                    NativeSupport.raw(a1);
                    // goto LABEL_449;
                    // goto LABEL_333;
                }
                if (Object.class == 0) {
                    // goto LABEL_374;
                }
                if (lookup == 0) {
                    // goto LABEL_374;
                }
                v520 = Object.lookup();
                // goto LABEL_374;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_333;
                }
                v171 = NativeSupport.raw(a1, 3, Class.class, 0);
                v73 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
                v73 = env;
                if (String.class == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, v171, 1, String.class);
                v73 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, v171, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_374;
                }
                v177 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (C06.class == 0) {
                    // goto LABEL_374;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_374;
                }
                v84 = env;
                NativeSupport.raw(a1, "c");
                v520 = v520.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (Double.class == 0) {
                    // goto LABEL_374;
                }
                v69 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_418;
                }
                v524 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                v73 = env;
                // label LABEL_333:
                v242 = NativeSupport.raw(a1);
                // goto LABEL_375;
                NativeSupport.raw(a1, v187, 0, v188);
                v69 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_418;
                }
                v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v187[1] = v193;
                v187[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_374;
                }
                v196 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                v198 = NativeSupport.raw(a1, 3, Object.class, 0, v187, v177);
                v198[0] = v520;
                v198[1] = "\u00eb";
                v198[2] = v196;
                if (InternalUtil.class == 0) {
                    // goto LABEL_374;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_374;
                }
                v516 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_374;
                }
                v516 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_374;
                }
                v299 = NewGlobalRef(v516);
                v516 = sub_46EF4360ED20(a1, 94494, v299);
                // goto LABEL_287;
                // label LABEL_374:
                v242 = NativeSupport.exceptionOccurred();
                // goto LABEL_375;
                // label LABEL_238:
                v242 = NativeSupport.raw(a1);
                // goto LABEL_375;
            } else {
                v248 = env;
                if (NullPointerException.class == 0) {
                    v249 = NativeSupport.raw(a1);
                    // label LABEL_247:
                    v245 = env;
                    if ((NativeSupport.raw(a1, v249, Pl.class)) == 0) {
                        if ((v249 instanceof Pl) == 0) {
                            // goto LABEL_449;
                        }
                        // goto LABEL_377;
                    }
                    // label LABEL_249:
                    if (((int)(NativeSupport.raw(94485, v516))) != 0) {
                        // goto LABEL_365;
                    }
                    if (Object.class == 0) {
                        v243 = NativeSupport.exceptionOccurred();
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    if (lookup == 0) {
                        v243 = NativeSupport.exceptionOccurred();
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    v253 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v243 = NativeSupport.exceptionOccurred();
                    v352 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_445;
                    }
                    // goto LABEL_447;
                    v255 = env;
                    if (Class.class == 0) {
                        v243 = NativeSupport.raw(a1);
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    v256 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v258 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        v243 = NativeSupport.raw(a1);
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
                    v260 = env;
                    if (String.class == 0) {
                        v243 = NativeSupport.raw(a1);
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    NativeSupport.raw(a1, v256, 1, String.class);
                    v262 = env;
                    if (MethodType.class == 0) {
                        v243 = NativeSupport.raw(a1);
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    NativeSupport.raw(a1, v256, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        v243 = NativeSupport.exceptionOccurred();
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    v266 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v243 = NativeSupport.exceptionOccurred();
                    v352 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_445;
                    }
                    // goto LABEL_447;
                    if (MethodHandles.Lookup.class == 0) {
                        v243 = NativeSupport.exceptionOccurred();
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    v268 = env;
                    if (self.findStatic == 0) {
                        v243 = NativeSupport.raw(a1);
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                    }
                    v508 = NativeSupport.raw(a1, "c");
                    v253.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_374;
                    }
                    v274 = env;
                    NativeSupport.raw(a1, v275, 0, v276);
                    if (Long.class != 0) {
                        v280 = env;
                        v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v275[1] = v282;
                        v275[2] = Long.TYPE;
                        v285 = MethodType.methodType();
                        v287 = env;
                        if (Object.class == 0) {
                            v294 = NativeSupport.raw(a1);
                            // label LABEL_278:
                            if ((v294 instanceof Pl) != 0) {
                                // label LABEL_378:
                                if (((int)(NativeSupport.raw(94496, v516))) == 0) {
                                    v368 = Object.lookup();
                                    return;
                                    v370 = new Class[3];
                                    v370[0] = MethodHandles.Lookup.class;
                                    v370[1] = String.class;
                                    v370[2] = MethodType.class;
                                    v377 = MethodType.methodType();
                                    return;
                                    v368.findStatic();
                                    return;
                                    v382 = new Class[3];
                                    v382[0] = Object.class;
                                    v382[1] = Long.TYPE;
                                    v382[2] = Long.TYPE;
                                    v391 = MethodType.methodType();
                                    v393 = new Object[3];
                                    v393[0] = v368;
                                    v393[1] = "\u00f3";
                                    v393[2] = v391;
                                    v516 = InternalUtil.invokeMethodHandle();
                                    v516 = InternalUtil.spreadOf();
                                    v399 = NewGlobalRef(v516);
                                    v516 = sub_46EF4360ED20(a1, 94496, v399);
                                }
                                v401 = new Object[3];
                                v401[0] = v294;
                                v406 = Long.valueOf();
                                v401[1] = v406;
                                v407 = Long.valueOf();
                                v401[2] = v407;
                                v411 = InternalUtil.invokeSpread();
                                if (v411 != 0) {
                                    Throw();
        }
                                return;
                            }
                            // goto LABEL_443;
                        }
                        v288 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                        v288[0] = v253;
                        v288[1] = "\u00f3";
                        v288[2] = v285;
                        v516 = InternalUtil.invokeMethodHandle();
                        v516 = InternalUtil.spreadOf();
                        v355 = NewGlobalRef(v516);
                        v516 = sub_46EF4360ED20(a1, 94485, v355);
                        // label LABEL_365:
                        v357 = env;
                        if (Object.class == 0) {
                            v243 = NativeSupport.raw(a1);
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        v358 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v358[0] = v411;
                        if (Long.class == 0) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (Long.class == 0) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (Long.valueOf == 0) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        v364 = Long.valueOf();
                        v358[1] = v364;
                        if (NativeSupport.hasException()) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        v439 = Long.valueOf();
                        v358[2] = v439;
                        if (NativeSupport.hasException()) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (InternalUtil.class == 0) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (InternalUtil.class == 0) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        v493 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (NativeSupport.hasException()) {
                            v243 = NativeSupport.exceptionOccurred();
                            v352 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_445;
                            }
                            // goto LABEL_447;
                        }
                        if (v493 != 0) {
                            Throw();
                        } else {
                            v502 = env;
                            if (NullPointerException.class == 0) {
                                v243 = NativeSupport.raw(a1);
                                v352 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_445;
                                }
                                // label LABEL_447:
                                if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                                    // goto LABEL_449;
                                }
                                // goto LABEL_448;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v243 = NativeSupport.exceptionOccurred();
                        v352 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_445;
                        }
                        // goto LABEL_447;
                        v294 = NativeSupport.exceptionOccurred();
                        // goto LABEL_278;
                        v297 = NativeSupport.raw(a1);
                    } else {
                        v297 = NativeSupport.exceptionOccurred();
                    }
                    if ((v297 instanceof Pl) != 0) {
                        // goto LABEL_378;
                    }
                    // label LABEL_443:
                    Throw(v297);
                    return;
                    v243 = NativeSupport.exceptionOccurred();
                    // label LABEL_358:
                    // goto LABEL_449;
                    // goto LABEL_282;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v249 = NativeSupport.exceptionOccurred();
            // goto LABEL_247;
        }
    }

    // native EA: 0x46ef36970310  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void v(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(94498, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00eb";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.I;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36971010  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void b(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(94499, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00eb";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.I;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36971d10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void m(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            long v46;
            long v48;
            boolean v49;
            long v54;
            long v55;
            long v56;
            long v58;
            long v64;
            long v66;
            long v73;
            long v78;
            long v86;
            long v88;
            long v94;
            long v98;
            long v102;
            long v107;
            long v108;
            long v112;
            long v118;
            long v120;
            long v126;
            long v134;
            long v147;
            long v149;
            long v155;
            long v157;
            long v161;
            long v166;
            long v167;
            long v175;
            long v178;
            long v180;
            long v182;
            long v187;
            long v193;
            long v205;
            long v206;
            long v212;
            long v220;
            long v226;
            long v236;
            long v249;
            long v251;
            long v257;
            long v259;
            long v263;
            long v268;
            long v269;
            long v277;
            long v283;
            long v293;
            long v306;
            long v308;
            long v314;
            long v316;
            long v320;
            long v325;
            long v326;
            long v331;
            long v333;
            long v336;
            long v337;
            long v343;
            long v344;
            long v348;
            byte v349;
            long v351;
            long v352;
            long v354;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            long v390;
            long v392;
            long v397;
            long v398;
            long v402;
            long v404;
            long v406;
            long v413;
            long v418;
            long v427;
            long v429;
            long v435;
            long v437;
            long v440;
            long v447;
            long v454;
            long v455;
            Object[] v456 = new Object[5];
            long v457;
            long v458;
            long v463;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_176;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_177;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_177;
        }
        if (arg0[0] == 0) {
            // goto LABEL_176;
        }
        v463 = arg0[0].intValue();
        v24 = C06.a ^ v15;
        if (((int)(NativeSupport.raw(94501, v454))) == 0) {
            v64 = Object.lookup();
            return;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v458 = v64.findStatic();
            return;
            v78 = new Class[2];
            v78[0] = Long.TYPE;
            v78[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v64;
            v88[1] = "\u00f3";
            v88[2] = v86;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 94501, v94);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        return;
        v457 = 1;
        v42 = Integer.valueOf(v463);
        if (v463 == 0) {
            // goto LABEL_176;
        }
        v463[0] = /*value unresolved*/ null;
        v46 = Long.valueOf(v24 ^ 0x71207537720B);
        // [invalid target] v24 ^ 0x71207537720B[0] = /*value unresolved*/ null;
        v48 = self.D(v24 ^ 0x71207537720B);
        v49 = v36 == 0;
        v455 = self.D(v24 ^ 0x71207537720B);
        if (v49) {
            // goto LABEL_93;
        }
        if (0 == 0) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        // goto LABEL_324;
        if (Long.class == 0) {
            // goto LABEL_324;
        }
        if (Long.class == 0) {
            // goto LABEL_324;
        }
        v54 = env;
        if (Long.valueOf == 0) {
            v178 = NativeSupport.raw(a1);
            // label LABEL_325:
            v333 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_342:
                // goto LABEL_182;
            }
            if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
                v349 = v178 instanceof Pl;
                // goto LABEL_376;
            }
            // label LABEL_327:
            if (((int)(NativeSupport.raw(94505, v454))) != 0) {
                // goto LABEL_328;
            }
            // label LABEL_347:
            v352 = NativeSupport.exceptionOccurred();
            // label LABEL_374:
            v390 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            v349 = NativeSupport.raw(a1, v352, Pl.class);
            // label LABEL_376:
            if (v349 == 0) {
                // goto LABEL_182;
            }
            // label LABEL_377:
            // label LABEL_378:
            if (((int)(NativeSupport.raw(94507, v454))) == 0) {
                v404 = Object.lookup();
                return;
                v406 = new Class[3];
                v406[0] = MethodHandles.Lookup.class;
                v406[1] = String.class;
                v406[2] = MethodType.class;
                v413 = MethodType.methodType();
                return;
                v404.findStatic();
                return;
                v418 = new Class[3];
                v418[0] = Object.class;
                v418[1] = Long.TYPE;
                v418[2] = Long.TYPE;
                v427 = MethodType.methodType();
                v429 = new Object[3];
                v429[0] = v404;
                v429[1] = "\u00f3";
                v429[2] = v427;
                v454 = InternalUtil.invokeMethodHandle();
                v454 = InternalUtil.spreadOf();
                v435 = NewGlobalRef(v454);
                v454 = sub_46EF4360ED20(a1, 94507, v435);
            }
            v392 = new Object[3];
            v392[0] = v352;
            v397 = Long.valueOf();
            v392[1] = v397;
            v398 = Long.valueOf();
            v392[2] = v398;
            v402 = InternalUtil.invokeSpread();
            if (v402 != 0) {
                Throw();
        }
            return;
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v354 = NativeSupport.raw(a1, 3, Class.class, 0);
            v336 = env;
            // label LABEL_373:
            v352 = NativeSupport.raw(a1);
            // goto LABEL_374;
            NativeSupport.raw(a1, v354, 2, v357);
            if (methodType == 0) {
                // goto LABEL_347;
            }
            v361 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_347;
            }
            // goto LABEL_347;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_347;
            }
            v363 = env;
            if (self.findStatic == 0) {
                v352 = NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            v447 = NativeSupport.raw(a1, "c");
            v351.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_347;
            }
            v369 = env;
            v370 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v361, MethodHandles.Lookup.class, v454);
            v369 = env;
            NativeSupport.raw(a1, v370, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            v375 = env;
            if (Long.TYPE == 0) {
                v388 = NativeSupport.raw(a1);
                // goto LABEL_427;
            }
            v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v370[1] = v377;
            v370[2] = Long.TYPE;
            // label LABEL_372:
            // label LABEL_427:
            if ((v388 instanceof Pl) == 0) {
                Throw(v388);
                return;
            }
            // goto LABEL_378;
            v369 = env;
            v382 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
            v382[0] = v351;
            v382[1] = "\u00f3";
            v382[2] = v380;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v440 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 94505, v440);
            // label LABEL_328:
            v336 = env;
            v337 = NativeSupport.raw(a1, 3, Object.class, 0);
            v337[0] = v388;
            v343 = Long.valueOf();
            v337[1] = v343;
            v344 = Long.valueOf();
            v337[2] = v344;
            v348 = InternalUtil.invokeSpread();
            if (v348 != 0) {
                Throw();
            } else {
                v437 = env;
                if (NullPointerException.class == 0) {
                    v352 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_347;
            // goto LABEL_373;
            // goto LABEL_372;
            v388 = NativeSupport.raw(a1);
            // goto LABEL_427;
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_342;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v55 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v24[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // label LABEL_324:
        v178 = NativeSupport.exceptionOccurred();
        // goto LABEL_325;
        if (v348 == 0) {
            v331 = env;
            if (NullPointerException.class == 0) {
                v178 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_324;
        }
        v455 = v348.method(0x62910A635F3F9B8B, v24, 0, v55, v46);
        if (NativeSupport.hasException()) {
            // label LABEL_59:
            v56 = NativeSupport.exceptionOccurred();
            v58 = env;
            if ((NativeSupport.raw(a1, v56, Pl.class)) == 0) {
                if ((v56 instanceof Pl) == 0) {
                    // goto LABEL_182;
                }
                // goto LABEL_377;
            }
            // goto LABEL_327;
        }
        if (((int)v455) != 0) {
            return;
        }
        if (self == 0) {
        }
        self.v = (int)v463;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(94508, v454))) == 0) {
            v458 = Object.lookup();
            return;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v226 = MethodType.methodType();
            v458 = v458.findStatic();
            v236 = new Class[4];
            v236[0] = Object.class;
            v236[1] = Boolean.TYPE;
            v236[2] = Long.TYPE;
            v236[3] = Long.TYPE;
            v249 = MethodType.methodType();
            v251 = new Object[3];
            v251[0] = v458;
            v251[1] = "\u00eb";
            v251[2] = v249;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 94508, v257);
        }
        v259 = new Object[4];
        v259[0] = self.x;
        v263 = Boolean.valueOf();
        v259[1] = v263;
        v268 = Long.valueOf();
        v259[2] = v268;
        v269 = Long.valueOf();
        v259[3] = v269;
        InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(94509, v454))) == 0) {
            v458 = Object.lookup();
            return;
            v277 = new Class[3];
            v277[0] = MethodHandles.Lookup.class;
            v277[1] = String.class;
            v277[2] = MethodType.class;
            v283 = MethodType.methodType();
            v458 = v458.findStatic();
            v293 = new Class[4];
            v293[0] = Object.class;
            v293[1] = Boolean.TYPE;
            v293[2] = Long.TYPE;
            v293[3] = Long.TYPE;
            v306 = MethodType.methodType();
            v308 = new Object[3];
            v308[0] = v458;
            v308[1] = "\u00eb";
            v308[2] = v306;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v314 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 94509, v314);
        }
        v316 = new Object[4];
        v316[0] = self.e;
        v320 = Boolean.valueOf();
        v316[1] = v320;
        v325 = Long.valueOf();
        v316[2] = v325;
        v326 = Long.valueOf();
        v316[3] = v326;
        InternalUtil.invokeSpread();
        // label LABEL_93:
        return;
        if (v48 == 0) {
            // goto LABEL_176;
        }
        v455 = v48.S(new Object[(int)0]);
        if (((int)(NativeSupport.raw(94510, v454))) == 0) {
            v180 = Object.lookup();
            return;
            v182 = new Class[3];
            v182[0] = MethodHandles.Lookup.class;
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v187 = MethodType.methodType();
            v458 = v180.findStatic();
            v193 = new Class[4];
            v193[0] = Object.class;
            v193[1] = Boolean.TYPE;
            v193[2] = Long.TYPE;
            v193[3] = Long.TYPE;
            v205 = MethodType.methodType();
            v206 = new Object[3];
            v206[0] = v180;
            v206[1] = "\u00eb";
            v206[2] = v205;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v212 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 94510, v212);
        }
        v98 = new Object[4];
        v98[0] = v455;
        v102 = Boolean.valueOf();
        v98[1] = v102;
        v107 = Long.valueOf();
        v98[2] = v107;
        v108 = Long.valueOf();
        v98[3] = v108;
        v112 = InternalUtil.invokeSpread();
        self.j = (int)v463;
        if (((int)(NativeSupport.raw(94511, v454))) == 0) {
            v118 = Object.lookup();
            return;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v126 = MethodType.methodType();
            return;
            v463 = v118.findStatic();
            v134 = new Class[4];
            v134[0] = Object.class;
            v134[1] = Boolean.TYPE;
            v134[2] = Long.TYPE;
            v134[3] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v118;
            v149[1] = "\u00eb";
            v149[2] = v147;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 94511, v155);
        }
        v157 = new Object[4];
        v157[0] = self.I;
        v161 = Boolean.valueOf();
        v157[1] = v161;
        v166 = Long.valueOf();
        v157[2] = v166;
        v167 = Long.valueOf();
        v157[3] = v167;
        InternalUtil.invokeSpread();
        return;
        v175 = Long.valueOf(v24 ^ 0x2AB05D1A4348);
        // [invalid target] v24 ^ 0x2AB05D1A4348[0] = /*value unresolved*/ null;
        self.Y(v24 ^ 0x2AB05D1A4348);
        return;
        // goto LABEL_176;
    }

    // native EA: 0x46ef36977220  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void i(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v52;
            long v53;
            long v57;
            long v63;
            long v64;
            long v69;
            long v70;
            long v75;
            long v77;
            long v80;
            long v86;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v126;
            long v128;
            long v135;
            long v140;
            long v149;
            long v151;
            long v157;
            long v160;
            long v162;
            long v169;
            long v171;
            long v174;
            long v178;
            long v183;
            long v188;
            long v191;
            long v193;
            long v199;
            long v202;
            long v206;
            long v211;
            long v212;
            long v218;
            long v220;
            long v227;
            long v235;
            long v248;
            long v250;
            long v256;
            long v263;
            long v265;
            long v266;
            long v267;
            long v268;

        v266.m256i_i32[0] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_121;
        }
        v265 = arg0[1].longValue();
        v266.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_121;
        }
        if ((v266.m256i_i32[0] >= arg0.length) || (v266.m256i_i32[0] < 0)) {
            // goto LABEL_122;
        }
        v265 = arg0[length];
        v18 = v265 instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_122;
        }
        if (v265 == 0) {
            // goto LABEL_121;
        }
        v265 = v265.intValue();
        v25 = C06.a ^ v265;
        v266.m256i_i64[0] = 0x22E93255A9A8;
        if (((int)(NativeSupport.raw(94503, v263))) == 0) {
            v75 = Object.lookup();
            return;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v86 = MethodType.methodType();
            v268 = v75.findStatic();
            return;
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "\u00f3";
            v100[2] = v98;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 94503, v106);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v266.m256i_i64[0] = v25 ^ 0x22E93255A9A8;
        v266.m256i_i32[2] = v265;
        v266.m256i_i32[4] = 2;
        v266.m256i_i64[2] = new Object[v266.m256i_u32[4]];
        if (v266.m256i_i64[2] == 0) {
            return;
        }
        *(v266.m256i_u64[2]) = *(v266.m256i_u64[1]);
        v266.m256i_i64[1] = v266.m256i_i64[3];
        v266.m256i_i64[2] = v266.m256i_i64[3];
        v266.m256i_i64[3] = v266.m256i_i64[2];
        v266.m256i_i64[3] = Integer.valueOf(v266.m256i_u64[3]);
        v267 = 1;
        v266.m256i_i64[3] = v267;
        if (v266.m256i_i64[2] == 0) {
            // goto LABEL_121;
        }
        v266.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v266.m256i_u64[1]) = *v266.m256i_i8;
        v266.m256i_i64[0] = v266.m256i_i64[2];
        *(v266.m256i_u64[2]) = *(v266.m256i_u64[1]);
        v266.m256i_i64[1] = v266.m256i_i64[3];
        v266.m256i_i64[2] = Long.valueOf(v266.m256i_u64[2]);
        v266.m256i_i32[6] = 0;
        v266.m256i_i64[2] = v266.m256i_i64[3];
        v266.m256i_i64[3] = v266.m256i_i64[2];
        v266.m256i_i64[1][0] = /*value unresolved*/ null;
        v265 = self.D(v266);
        if (v37 == 0) {
            // goto LABEL_192;
        }
        if (v265 == 0) {
            return;
        }
        v265 = v265;
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
        }
        if (C06.class == 0) {
            // goto LABEL_106;
        }
        if (self.v == 0) {
            // goto LABEL_106;
        }
        self.v = (int)v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
        }
        if (self.x == 0) {
            // goto LABEL_106;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v265 = 1;
        v266.m256i_i64[0] = 0xB925FC7D6C65DF1F;
        v266.m256i_i64[1] = v25;
        if (((int)(NativeSupport.raw(94506, v263))) != 0) {
            // goto LABEL_60;
        }
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        if (lookup == 0) {
            // goto LABEL_106;
        }
        v160 = Object.lookup();
        // goto LABEL_106;
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_190;
        }
        v162 = NativeSupport.raw(a1, 3, Class.class, 0);
        v52 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
        v52 = env;
        if (String.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v162, 1, String.class);
        v52 = env;
        if (MethodType.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v162, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_106;
        }
        v169 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        // goto LABEL_106;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v171 = env;
        if (self.findStatic == 0) {
            v70 = NativeSupport.raw(a1);
            // label LABEL_107:
            v111 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v70, Pl.class)) != 0) {
                    v266.m256i_i64[0] = v25;
                    if (((int)(NativeSupport.raw(94512, v263))) == 0) {
                        v126 = Object.lookup();
                        return;
                        v128 = new Class[3];
                        v128[0] = MethodHandles.Lookup.class;
                        v128[1] = String.class;
                        v128[2] = MethodType.class;
                        v135 = MethodType.methodType();
                        return;
                        v126.findStatic();
                        return;
                        v140 = new Class[3];
                        v140[0] = Object.class;
                        v140[1] = Long.TYPE;
                        v140[2] = Long.TYPE;
                        v149 = MethodType.methodType();
                        v151 = new Object[3];
                        v151[0] = v126;
                        v151[1] = "\u00f3";
                        v151[2] = v149;
                        v263 = InternalUtil.invokeMethodHandle();
                        v263 = InternalUtil.spreadOf();
                        v157 = NewGlobalRef(v263);
                        v263 = sub_46EF4360ED20(a1, 94512, v157);
                    }
                    v113 = new Object[3];
                    v113[0] = v70;
                    v118 = Long.valueOf();
                    v113[1] = v118;
                    v119 = Long.valueOf();
                    v113[2] = v119;
                    v123 = InternalUtil.invokeSpread();
                    if (v123 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_121;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v70);
            return;
        }
        NativeSupport.raw(a1, "c");
        v268 = v160.findStatic();
        // label LABEL_106:
        v70 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        v108 = env;
        if (TYPE == 0) {
            // goto LABEL_189;
        }
        NativeSupport.raw(a1, v174, TYPE);
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_190;
        }
        v178 = NativeSupport.raw(a1, 4, Class.class, 0);
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v178, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        v108 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_189;
        }
        v183 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v178[1] = v183;
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        v108 = env;
        if (Long.TYPE == 0) {
            // label LABEL_189:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v178[2] = v188;
        v178[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        v191 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        v193 = NativeSupport.raw(a1, 3, Object.class, 0, v178, v169);
        v193[0] = v160;
        v193[1] = "\u00eb";
        v193[2] = v191;
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_106;
        }
        v263 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_106;
        }
        v263 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v199 = NewGlobalRef(v263);
        v263 = sub_46EF4360ED20(a1, 94506, v199);
        // label LABEL_60:
        v52 = env;
        if (Object.class == 0) {
            // label LABEL_190:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v53 = NativeSupport.raw(a1, 4, Object.class, 0);
        v53[0] = v123;
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_106;
        }
        v57 = Boolean.valueOf();
        v53[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_106;
        }
        v63 = Long.valueOf();
        v53[2] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v64 = Long.valueOf();
        v53[3] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_106;
        }
        InternalUtil.invokeSpread();
        v69 = env;
        if (NativeSupport.hasException()) {
            v70 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_106;
        }
        // label LABEL_192:
        v265 = 0;
        v266.m256i_i64[0] = 0xB925FC7D6C65DF1F;
        v266.m256i_i64[1] = v25;
        if (((int)(NativeSupport.raw(94514, v263))) == 0) {
            v218 = Object.lookup();
            return;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v227 = MethodType.methodType();
            return;
            v218.findStatic();
            v235 = new Class[4];
            v235[0] = Object.class;
            v235[1] = Boolean.TYPE;
            v235[2] = Long.TYPE;
            v235[3] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v218;
            v250[1] = "\u00eb";
            v250[2] = v248;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 94514, v256);
        }
        v202 = new Object[4];
        v202[0] = self.e;
        v206 = Boolean.valueOf();
        v202[1] = v206;
        v211 = Long.valueOf();
        v202[2] = v211;
        v212 = Long.valueOf();
        v202[3] = v212;
        InternalUtil.invokeSpread();
    }

     void z(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3697a1b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void a(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v35;
            long v41;
            long v44;
            long v45;
            long v51;
            long v52;
            long v56;
            long v62;
            long v63;
            long v69;
            long v73;
            long v77;
            long v82;
            long v83;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v102;
            long v106;
            long v112;
            long v113;
            long v117;
            long v123;
            int v124;
            long v127;
            long v133;
            long v135;
            long v141;
            long v143;
            long v152;
            long v156;
            long v160;
            long v162;
            long v164;
            long v170;
            long v171;
            long v173;
            long v178;
            long v180;
            long v187;
            long v192;
            long v200;
            long v202;
            long v208;
            long v211;
            long v212;
            long v214;
            long v217;
            long v224;
            long v225;
            long v231;
            long v234;
            long v239;
            long v241;
            long v242;
            long v248;
            long v252;
            long v257;
            long v259;
            long v260;
            long v265;
            long v268;
            long v270;
            long v276;
            long v281;
            long v282;
            long v284;
            long v286;
            long v288;
            long v292;
            long v299;
            long v311;
            long v319;
            long v338;
            long v339;
            long v344;
            long v346;
            long v349;
            long v351;
            long v357;
            long v359;
            long v370;
            long v379;
            long v380;
            long v382;
            long v386;
            long v390;
            long v394;
            long v403;
            long v407;
            long v411;
            long v416;
            long v417;
            long v423;
            long v425;
            long v432;
            long v440;
            long v453;
            long v455;
            long v461;
            long v464;
            long v468;
            long v473;
            long v474;
            long v478;
            long v481;
            long v483;
            long v490;
            long v495;
            long v504;
            long v506;
            long v512;
            long v513;
            long v516;
            long v523;
            Object[] v524 = new Object[5];
            long v525;
            long v526;
            long v527;
            long v528;
            long v530;

        if (arg0 == 0) {
            // goto LABEL_179;
        }
        if (arg0.length <= 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_179:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_580;
        }
        v11 = arg0[0].longValue();
        v15 = C06.a ^ v11;
        if (((int)(NativeSupport.raw(94513, v526))) == 0) {
            v178 = Object.lookup();
            return;
            v180 = new Class[3];
            v180[0] = MethodHandles.Lookup.class;
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v187 = MethodType.methodType();
            v527 = v178.findStatic();
            return;
            v192 = new Class[2];
            v192[0] = Long.TYPE;
            v192[1] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v178;
            v202[1] = "\u00f3";
            v202[2] = v200;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 94513, v208);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v525 = 1;
        v35 = Integer.valueOf(self.v);
        if (self.v == 0) {
            // goto LABEL_580;
        }
        self.v[0] = /*value unresolved*/ null;
        self.v[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_580;
        }
        return;
        v41 = self.D(self.v);
        if ((self.D(self.v)) == 0) {
            // goto LABEL_492;
        }
        if (v27 == 0) {
            // goto LABEL_503;
        }
        if (self == 0) {
            v211 = env;
            if (NullPointerException.class == 0) {
                v171 = NativeSupport.raw(a1);
                v214 = env;
                if (Pl.class == 0) {
                    // goto LABEL_242;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    if ((v171 instanceof Pl) == 0) {
                        // goto LABEL_612;
                    }
                    // goto LABEL_567;
                }
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_212:
                v212 = NativeSupport.exceptionOccurred();
                // goto LABEL_213;
            }
        }
        if (C06.class == 0) {
            v171 = NativeSupport.exceptionOccurred();
            v217 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                if ((v171 instanceof Pl) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            // goto LABEL_227;
        }
        if (self.e == 0) {
            v171 = NativeSupport.exceptionOccurred();
            v217 = env;
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                if ((v171 instanceof Pl) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            // goto LABEL_227;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (((int)(NativeSupport.raw(94518, v526))) != 0) {
            // label LABEL_49:
            v44 = env;
            if (Object.class != 0) {
                v45 = NativeSupport.raw(a1, 3, Object.class, 0);
                v45[0] = self.e;
                if (Long.class != 0) {
                    if (Long.class != 0) {
                        if (Long.valueOf != 0) {
                            v51 = Long.valueOf();
                            v45[1] = v51;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            v52 = Long.valueOf();
                            v45[2] = v52;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            if (InternalUtil.class != 0) {
                                if (InternalUtil.class != 0) {
                                    if (InternalUtil.invokeSpread != 0) {
                                        v56 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_212;
                                        }
                                        v523 = (int)(v56.booleanValue());
                                        if (((int)v523) == 0) {
                                            // goto LABEL_492;
                                        }
                                        if (Object.class == 0) {
                                            v171 = NativeSupport.exceptionOccurred();
                                            v173 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_611;
                                            }
                                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                // goto LABEL_612;
                                            }
                                            // goto LABEL_567;
                                        }
                                        v171 = NativeSupport.exceptionOccurred();
                                        v173 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_611;
                                        }
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                            // goto LABEL_612;
                                        }
                                        // goto LABEL_567;
                                        if (nB.class == 0) {
                                            v171 = NativeSupport.exceptionOccurred();
                                            v173 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_611;
                                            }
                                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                // goto LABEL_612;
                                            }
                                            // goto LABEL_567;
                                        }
                                        if (self.S == 0) {
                                            v171 = NativeSupport.exceptionOccurred();
                                            v173 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_611;
                                            }
                                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                // goto LABEL_612;
                                            }
                                            // goto LABEL_567;
                                        }
                                        if (v41 != 0) {
                                            v523 = v41.S(new Object[(int)0]);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_172;
                                            }
                                            if (((int)(NativeSupport.raw(94521, v526))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v527 = Object.lookup();
                                                // goto LABEL_172;
                                                v62 = env;
                                                if (Class.class == 0) {
                                                    // goto LABEL_383;
                                                }
                                                v63 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                v62 = env;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_383;
                                                }
                                                NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
                                                v62 = env;
                                                if (String.class == 0) {
                                                    // goto LABEL_383;
                                                }
                                                NativeSupport.raw(a1, v63, 1, String.class);
                                                v62 = env;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_383;
                                                }
                                                NativeSupport.raw(a1, v63, 2, MethodType.class);
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v69 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_172;
                                                }
                                                if (C06.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v73 = env;
                                                if (self.findStatic == 0) {
                                                    v170 = NativeSupport.raw(a1);
                                                    // label LABEL_173:
                                                    v173 = env;
                                                    if ((NativeSupport.raw(a1, v170, Pl.class)) == 0) {
                                                        // goto LABEL_612;
                                                    }
                                                    // goto LABEL_216;
                                                    // goto LABEL_611;
                                                }
                                                v513 = NativeSupport.raw(a1, "c");
                                                v527 = v527.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_172;
                                                }
                                                if (x5.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v62 = env;
                                                if (Class.class == 0) {
                                                    // goto LABEL_383;
                                                }
                                                v77 = NativeSupport.raw(a1, 4, Class.class, 0, v513, v69);
                                                v62 = env;
                                                if (Object.class == 0) {
                                                    // goto LABEL_383;
                                                }
                                                NativeSupport.raw(a1, v77, 0, Object.class);
                                                if (Boolean.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v82 = env;
                                                if (Boolean.TYPE == 0) {
                                                    // goto LABEL_394;
                                                }
                                                v83 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                                v77[1] = v83;
                                                if (Long.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v82 = env;
                                                if (Long.TYPE == 0) {
                                                    // label LABEL_394:
                                                    v170 = NativeSupport.raw(a1);
                                                    // goto LABEL_173;
                                                }
                                                v88 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                v77[2] = v88;
                                                v77[3] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v91 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_172;
                                                }
                                                v62 = env;
                                                if (Object.class == 0) {
                                                    // label LABEL_383:
                                                    v170 = NativeSupport.raw(a1);
                                                    // goto LABEL_173;
                                                }
                                                v93 = NativeSupport.raw(a1, 3, Object.class, 0, v77);
                                                v93[0] = v527;
                                                v93[1] = "\u00eb";
                                                v93[2] = v91;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_172;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v526 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_172;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_172;
                                                }
                                                v526 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_172;
                                                }
                                                v99 = NewGlobalRef(v526);
                                                v526 = sub_46EF4360ED20(a1, 94521, v99);
                                            }
                                            v101 = env;
                                            if (Object.class != 0) {
                                                v102 = NativeSupport.raw(a1, 4, Object.class, 0);
                                                v102[0] = v523;
                                                if (Boolean.class != 0) {
                                                    if (Boolean.class != 0) {
                                                        if (Boolean.valueOf != 0) {
                                                            v106 = Boolean.valueOf();
                                                            v102[1] = v106;
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_172;
                                                            }
                                                            if (Long.class != 0) {
                                                                if (Long.class != 0) {
                                                                    v112 = Long.valueOf();
                                                                    v102[2] = v112;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    v113 = Long.valueOf();
                                                                    v102[3] = v113;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    v117 = InternalUtil.invokeSpread();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    // goto LABEL_488;
                                                                    if (Boolean.class == 0) {
                                                                        // goto LABEL_488;
                                                                    }
                                                                    if (Boolean.class == 0) {
                                                                        // goto LABEL_488;
                                                                    }
                                                                    v123 = env;
                                                                    if (Boolean.valueOf == 0) {
                                                                        // goto LABEL_555;
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_172;
                                                                    }
                                                                    v124 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+2);
                                                                    if (1 != 0) {
                                                                        1[0] = /*value unresolved*/ null;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_172;
                                                                        }
                                                                        if (nB.class == 0) {
                                                                            // goto LABEL_488;
                                                                        }
                                                                        if (self.A == 0) {
                                                                            // goto LABEL_488;
                                                                        }
                                                                        if (v41 != 0) {
                                                                            v41.A(1);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_172;
                                                                            }
                                                                            if (self == 0) {
                                                                                v127 = env;
                                                                                if (NullPointerException.class == 0) {
                                                                                    // goto LABEL_554;
                                                                                }
                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                            }
                                                                            if (C06.class == 0) {
                                                                                // goto LABEL_488;
                                                                            }
                                                                            if (self.E == 0) {
                                                                                // goto LABEL_488;
                                                                            }
                                                                            self.E = v41;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_172;
                                                                            }
                                                                            if (self == 0) {
                                                                                v127 = env;
                                                                                if (NullPointerException.class == 0) {
                                                                                    // goto LABEL_554;
                                                                                }
                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                            }
                                                                            if (self.K == 0) {
                                                                                // goto LABEL_488;
                                                                            }
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_172;
                                                                            }
                                                                            if (LongSupplier.class == 0) {
                                                                                // goto LABEL_488;
                                                                            }
                                                                            if (self.getAsLong == 0) {
                                                                                // goto LABEL_488;
                                                                            }
                                                                            if (self.K != 0) {
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(94526, v526))) != 0) {
                                                                                    // goto LABEL_466;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v133 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                // goto LABEL_488;
                                                                                v123 = env;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_555;
                                                                                }
                                                                                v135 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                v123 = env;
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_555;
                                                                                }
                                                                                NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
                                                                                v123 = env;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_555;
                                                                                }
                                                                                NativeSupport.raw(a1, v135, 1, String.class);
                                                                                v123 = env;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_555;
                                                                                }
                                                                                NativeSupport.raw(a1, v135, 2, MethodType.class);
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v141 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                // goto LABEL_488;
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v143 = env;
                                                                                if (self.findStatic == 0) {
                                                                                    v379 = NativeSupport.raw(a1);
                                                                                    // goto LABEL_489;
                                                                                }
                                                                                NativeSupport.raw(a1, aBxes);
                                                                                v528 = v133.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v127 = env;
                                                                                NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                v123 = env;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_555;
                                                                                }
                                                                                v152 = NativeSupport.raw(a1, 2, Class.class, 0);
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v127 = env;
                                                                                v156 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                                                                v152[0] = v156;
                                                                                v82 = env;
                                                                                v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                v152[1] = v160;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                v162 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                v62 = env;
                                                                                v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v141);
                                                                                v164[0] = v133;
                                                                                v164[1] = "v";
                                                                                v164[2] = v162;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                v526 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                v526 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_172;
                                                                                }
                                                                                v380 = NewGlobalRef(v526);
                                                                                v526 = sub_46EF4360ED20(a1, 94526, v380);
                                                                                // label LABEL_466:
                                                                                v123 = env;
                                                                                v382 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (Integer.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (Integer.valueOf == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v386 = Integer.valueOf();
                                                                                v382[0] = v386;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (Long.valueOf == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v390 = Long.valueOf();
                                                                                v382[1] = v390;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (InternalUtil.invokeSpread == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                v394 = InternalUtil.invokeSpread();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (self.longValue == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                // label LABEL_485:
                                                                                if (C06.class == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                if (self.G == 0) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                self.G = v394.longValue();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_488;
                                                                                }
                                                                                // label LABEL_492:
                                                                                return;
                                                                                v403 = Long.valueOf(v15 ^ 0x1B530450C41B);
        // [invalid target] v15 ^ 0x1B530450C41B[0] = /*value unresolved*/ null;
                                                                                self.W(v15 ^ 0x1B530450C41B);
                                                                                // label LABEL_503:
                                                                                if (((int)(NativeSupport.raw(94530, v526))) == 0) {
                                                                                    v423 = Object.lookup();
                                                                                    return;
                                                                                    v425 = new Class[3];
                                                                                    v425[0] = MethodHandles.Lookup.class;
                                                                                    v425[1] = String.class;
                                                                                    v425[2] = MethodType.class;
                                                                                    v432 = MethodType.methodType();
                                                                                    return;
                                                                                    v423.findStatic();
                                                                                    v440 = new Class[4];
                                                                                    v440[0] = Object.class;
                                                                                    v440[1] = Boolean.TYPE;
                                                                                    v440[2] = Long.TYPE;
                                                                                    v440[3] = Long.TYPE;
                                                                                    v453 = MethodType.methodType();
                                                                                    v455 = new Object[3];
                                                                                    v455[0] = v423;
                                                                                    v455[1] = "\u00eb";
                                                                                    v455[2] = v453;
                                                                                    v526 = InternalUtil.invokeMethodHandle();
                                                                                    v526 = InternalUtil.spreadOf();
                                                                                    v461 = NewGlobalRef(v526);
                                                                                    v526 = sub_46EF4360ED20(a1, 94530, v461);
                                                                                }
                                                                                v407 = new Object[4];
                                                                                v407[0] = self.I;
                                                                                v411 = Boolean.valueOf();
                                                                                v407[1] = v411;
                                                                                v416 = Long.valueOf();
                                                                                v407[2] = v416;
                                                                                v417 = Long.valueOf();
                                                                                v407[3] = v417;
                                                                                InternalUtil.invokeSpread();
                                                                                return;
                                                                                // label LABEL_580:
                                                                                return;
                                                                                v127 = env;
                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                // goto LABEL_485;
                                                                                // label LABEL_488:
                                                                                v379 = NativeSupport.exceptionOccurred();
                                                                                // goto LABEL_489;
                                                                                // goto LABEL_554;
                                                                                // label LABEL_555:
                                                                                v379 = NativeSupport.raw(a1);
                                                                                // label LABEL_489:
                                                                                v173 = env;
                                                                                if ((NativeSupport.raw(a1, v379, Pl.class)) == 0) {
                                                                                    // goto LABEL_612;
                                                                                }
                                                                                // goto LABEL_216;
                                                                                // label LABEL_611:
                                                                                NativeSupport.raw(a1);
                                                                                // goto LABEL_612;
                                                                                // goto LABEL_383;
                                                                                // goto LABEL_394;
                                                                                // label LABEL_172:
                                                                                v170 = NativeSupport.exceptionOccurred();
                                                                                // goto LABEL_173;
                                                                                // label LABEL_554:
                                                                                v379 = NativeSupport.raw(a1);
                                                                                // goto LABEL_489;
                                                                            }
                                                                        }
                                                                    }
                                                                    v127 = env;
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    // goto LABEL_488;
                                                                    // goto LABEL_554;
                                                                    v171 = NativeSupport.exceptionOccurred();
                                                                    v173 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_611;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                                        // goto LABEL_612;
                                                                    }
                                                                } else {
                                                                    v171 = NativeSupport.exceptionOccurred();
                                                                    v173 = env;
                                                                    if (Pl.class == 0) {
                                                                        // goto LABEL_611;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                                        // goto LABEL_612;
                                                                    }
                                                                }
                                                            } else {
                                                                v171 = NativeSupport.exceptionOccurred();
                                                                v173 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_611;
                                                                }
                                                                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                                    // goto LABEL_612;
                                                                }
                                                            }
                                                        } else {
                                                            v171 = NativeSupport.exceptionOccurred();
                                                            v173 = env;
                                                            if (Pl.class == 0) {
                                                                // goto LABEL_611;
                                                            }
                                                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                                // goto LABEL_612;
                                                            }
                                                        }
                                                    } else {
                                                        v171 = NativeSupport.exceptionOccurred();
                                                        v173 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_611;
                                                        }
                                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                            // goto LABEL_612;
                                                        }
                                                    }
                                                } else {
                                                    v171 = NativeSupport.exceptionOccurred();
                                                    v173 = env;
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_611;
                                                    }
                                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                        // goto LABEL_612;
                                                    }
                                                }
                                            } else {
                                                v171 = NativeSupport.raw(a1);
                                                v173 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_611;
                                                }
                                                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                    // goto LABEL_612;
                                                }
                                            }
                                            // goto LABEL_567;
                                        }
                                        v370 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        v171 = NativeSupport.exceptionOccurred();
                                        v173 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_611;
                                        }
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                            // goto LABEL_612;
                                        }
                                        // goto LABEL_567;
                                        v171 = NativeSupport.raw(a1);
                                        v173 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_611;
                                        }
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) != 0) {
                                            // goto LABEL_567;
                                        }
                                        // label LABEL_612:
                                        Throw(v171);
                                        return;
                                        // goto LABEL_212;
                                        v171 = NativeSupport.exceptionOccurred();
                                        v217 = env;
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                            if ((v171 instanceof Pl) == 0) {
                                                // goto LABEL_612;
                                            }
                                            // goto LABEL_567;
                                        }
                                        // goto LABEL_227;
                                        // label LABEL_424:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_425;
                                        v171 = NativeSupport.exceptionOccurred();
                                        v217 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_424;
                                        }
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                            if ((v171 instanceof Pl) == 0) {
                                                // goto LABEL_612;
                                            }
                                            // goto LABEL_567;
                                        }
                                    } else {
                                        v171 = NativeSupport.exceptionOccurred();
                                        v217 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_424;
                                        }
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                            if ((v171 instanceof Pl) == 0) {
                                                // goto LABEL_612;
                                            }
                                            // goto LABEL_567;
                                        }
                                    }
                                } else {
                                    v171 = NativeSupport.exceptionOccurred();
                                    v217 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_424;
                                    }
                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                        if ((v171 instanceof Pl) == 0) {
                                            // goto LABEL_612;
                                        }
                                        // goto LABEL_567;
                                    }
                                }
                            } else {
                                v171 = NativeSupport.exceptionOccurred();
                                v217 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_424;
                                }
                                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                    if ((v171 instanceof Pl) == 0) {
                                        // goto LABEL_612;
                                    }
                                    // goto LABEL_567;
                                }
                            }
                        } else {
                            v171 = NativeSupport.exceptionOccurred();
                            v217 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_424;
                            }
                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                if ((v171 instanceof Pl) == 0) {
                                    // goto LABEL_612;
                                }
                                // goto LABEL_567;
                            }
                        }
                    } else {
                        v171 = NativeSupport.exceptionOccurred();
                        v217 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_424;
                        }
                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                            if ((v171 instanceof Pl) == 0) {
                                // goto LABEL_612;
                            }
                            // goto LABEL_567;
                        }
                    }
                } else {
                    v171 = NativeSupport.exceptionOccurred();
                    v217 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_424;
                    }
                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                        if ((v171 instanceof Pl) == 0) {
                            // goto LABEL_612;
                        }
                        // goto LABEL_567;
                    }
                }
            } else {
                v171 = NativeSupport.raw(a1);
                v217 = env;
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    if ((v171 instanceof Pl) == 0) {
                        // goto LABEL_612;
                    }
                    // goto LABEL_567;
                }
            }
            // label LABEL_227:
            if (((int)(NativeSupport.raw(94519, v526))) != 0) {
                // goto LABEL_228;
            }
            if (Object.class == 0) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            if (lookup == 0) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v234 = Object.lookup();
            if (NativeSupport.hasException()) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v171 = NativeSupport.exceptionOccurred();
            v173 = env;
            if (Pl.class == 0) {
                // goto LABEL_611;
            }
            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                // goto LABEL_612;
            }
            // goto LABEL_567;
            v281 = env;
            if (Class.class == 0) {
                v171 = NativeSupport.raw(a1);
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v282 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            if (MethodHandles.Lookup.class == 0) {
                v171 = NativeSupport.raw(a1);
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
            v286 = env;
            if (String.class == 0) {
                v171 = NativeSupport.raw(a1);
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            NativeSupport.raw(a1, v282, 1, String.class);
            v288 = env;
            if (MethodType.class == 0) {
                v171 = NativeSupport.raw(a1);
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            NativeSupport.raw(a1, v282, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v171 = NativeSupport.exceptionOccurred();
            v173 = env;
            if (Pl.class == 0) {
                // goto LABEL_611;
            }
            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                // goto LABEL_612;
            }
            // goto LABEL_567;
            if (MethodHandles.Lookup.class == 0) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v319 = env;
            if (self.findStatic == 0) {
                v171 = NativeSupport.raw(a1);
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v516 = NativeSupport.raw(a1, "c");
            v234.findStatic();
            if (NativeSupport.hasException()) {
                v171 = NativeSupport.exceptionOccurred();
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
                // goto LABEL_567;
            }
            v338 = env;
            v339 = NativeSupport.raw(a1, 3, Class.class, 0, v516, v292);
            v338 = env;
            NativeSupport.raw(a1, v339, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_408;
            }
            v344 = env;
            if (Long.TYPE == 0) {
                v357 = NativeSupport.raw(a1);
                // goto LABEL_559;
            }
            v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v339[1] = v346;
            v339[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_408;
            }
            v349 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_408;
            }
            v338 = env;
            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
            v351[0] = v234;
            v351[1] = "\u00f3";
            v351[2] = v349;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v464 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 94519, v464);
            // label LABEL_228:
            v224 = env;
            if (Object.class != 0) {
                v225 = NativeSupport.raw(a1, 3, Object.class, 0);
                v225[0] = v171;
                if (Long.class != 0) {
                    if (Long.class != 0) {
                        if (Long.valueOf != 0) {
                            v231 = Long.valueOf();
                            v225[1] = v231;
                            if (NativeSupport.hasException()) {
                                v171 = NativeSupport.exceptionOccurred();
                                v173 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_611;
                                }
                                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                    // goto LABEL_612;
                                }
                            } else {
                                v299 = Long.valueOf();
                                v225[2] = v299;
                                if (NativeSupport.hasException()) {
                                    v171 = NativeSupport.exceptionOccurred();
                                    v173 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_611;
                                    }
                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                        // goto LABEL_612;
                                    }
                                } else {
                                    if (InternalUtil.class != 0) {
                                        if (InternalUtil.class != 0) {
                                            if (InternalUtil.invokeSpread != 0) {
                                                v311 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    v171 = NativeSupport.exceptionOccurred();
                                                    v173 = env;
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_611;
                                                    }
                                                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                        // goto LABEL_612;
                                                    }
                                                } else {
                                                    if (NativeSupport.hasException()) {
                                                        v171 = NativeSupport.exceptionOccurred();
                                                        v173 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_611;
                                                        }
                                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                            // goto LABEL_612;
                                                        }
                                                    } else {
                                                        if (v311 != 0) {
                                                            Throw();
                                                        } else {
                                                            v359 = env;
                                                            if (NullPointerException.class == 0) {
                                                                v171 = NativeSupport.raw(a1);
                                                                v173 = env;
                                                                if (Pl.class == 0) {
                                                                    // goto LABEL_611;
                                                                }
                                                                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                                    // goto LABEL_612;
                                                                }
                                                                // goto LABEL_567;
                                                            }
                                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                        }
                                                        v171 = NativeSupport.exceptionOccurred();
                                                        v173 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_611;
                                                        }
                                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                            // goto LABEL_612;
                                                        }
                                                    }
                                                }
                                            } else {
                                                v171 = NativeSupport.exceptionOccurred();
                                                v173 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_611;
                                                }
                                                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                    // goto LABEL_612;
                                                }
                                            }
                                        } else {
                                            v171 = NativeSupport.exceptionOccurred();
                                            v173 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_611;
                                            }
                                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                                // goto LABEL_612;
                                            }
                                        }
                                    } else {
                                        v171 = NativeSupport.exceptionOccurred();
                                        v173 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_611;
                                        }
                                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                            // goto LABEL_612;
                                        }
                                    }
                                }
                            }
                        } else {
                            v171 = NativeSupport.exceptionOccurred();
                            v173 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_611;
                            }
                            if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                                // goto LABEL_612;
                            }
                        }
                    } else {
                        v171 = NativeSupport.exceptionOccurred();
                        v173 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_611;
                        }
                        if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                            // goto LABEL_612;
                        }
                    }
                } else {
                    v171 = NativeSupport.exceptionOccurred();
                    v173 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_611;
                    }
                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                        // goto LABEL_612;
                    }
                }
            } else {
                v171 = NativeSupport.raw(a1);
                v173 = env;
                if (Pl.class == 0) {
                    // goto LABEL_611;
                }
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    // goto LABEL_612;
                }
            }
            // label LABEL_567:
            // goto LABEL_568;
            // label LABEL_408:
            v357 = NativeSupport.exceptionOccurred();
            // label LABEL_559:
            if ((v357 instanceof Pl) == 0) {
                Throw(v357);
                return;
            }
            // goto LABEL_568;
            v357 = NativeSupport.raw(a1);
            // goto LABEL_559;
            v171 = NativeSupport.exceptionOccurred();
            // label LABEL_425:
            // goto LABEL_612;
        }
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        if (lookup == 0) {
            // goto LABEL_212;
        }
        v239 = Object.lookup();
        // goto LABEL_212;
        v241 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v242 = NativeSupport.raw(a1, 3, Class.class, 0);
        v241 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
        v241 = env;
        if (String.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v242, 1, String.class);
        v241 = env;
        if (MethodType.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v242, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_212;
        }
        v248 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (C06.class == 0) {
            // goto LABEL_212;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        v252 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v528 = v239.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (Boolean.class == 0) {
                // goto LABEL_212;
            }
            v257 = env;
            v530 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v241 = env;
            // label LABEL_338:
            v212 = NativeSupport.raw(a1);
            // goto LABEL_213;
            NativeSupport.raw(a1, v259, 0, v260);
            if (Long.class == 0) {
                // goto LABEL_212;
            }
            v257 = env;
            v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v265;
            v259[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            v268 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v241 = env;
            v270 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v248);
            v270[0] = v239;
            v270[1] = "\u00eb";
            v270[2] = v268;
            if (InternalUtil.class == 0) {
                // goto LABEL_212;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_212;
            }
            v526 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_212;
            }
            v526 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v276 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 94518, v276);
            // goto LABEL_49;
            // goto LABEL_338;
            v212 = NativeSupport.raw(a1);
        } else {
            v212 = NativeSupport.raw(a1);
        }
        // label LABEL_213:
        v214 = env;
        if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
            if ((v212 instanceof Pl) != 0) {
                // label LABEL_216:
                // label LABEL_568:
                if (((int)(NativeSupport.raw(94528, v526))) == 0) {
                    v481 = Object.lookup();
                    return;
                    v483 = new Class[3];
                    v483[0] = MethodHandles.Lookup.class;
                    v483[1] = String.class;
                    v483[2] = MethodType.class;
                    v490 = MethodType.methodType();
                    return;
                    v481.findStatic();
                    return;
                    v495 = new Class[3];
                    v495[0] = Object.class;
                    v495[1] = Long.TYPE;
                    v495[2] = Long.TYPE;
                    v504 = MethodType.methodType();
                    v506 = new Object[3];
                    v506[0] = v481;
                    v506[1] = "\u00f3";
                    v506[2] = v504;
                    v526 = InternalUtil.invokeMethodHandle();
                    v526 = InternalUtil.spreadOf();
                    v512 = NewGlobalRef(v526);
                    v526 = sub_46EF4360ED20(a1, 94528, v512);
                }
                v468 = new Object[3];
                v468[0] = v212;
                v473 = Long.valueOf();
                v468[1] = v473;
                v474 = Long.valueOf();
                v468[2] = v474;
                v478 = InternalUtil.invokeSpread();
                if (v478 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_580;
                return;
            }
            // goto LABEL_612;
        }
        // goto LABEL_227;
        // label LABEL_242:
        NativeSupport.raw(a1);
        // goto LABEL_612;
    }

    // native EA: 0x46ef36980c90  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void B(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(94517, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00eb";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.e;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36981990  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void f(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v43;
            long v44;
            long v48;
            long v54;
            long v55;
            long v59;
            long v64;
            long v70;
            long v72;
            long v79;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v104;
            long v105;
            long v108;
            long v110;
            long v115;
            long v116;
            long v120;
            long v123;
            long v125;
            long v132;
            long v137;
            long v146;
            long v148;
            long v154;
            long v157;
            long v163;
            long v167;
            long v170;
            long v171;
            long v175;
            long v180;
            long v184;
            long v186;
            long v192;
            long v196;
            long v199;
            long v200;
            long v202;
            long v203;
            long v207;

        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if (arg0.length <= 0) {
            // goto LABEL_78;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_78:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_126;
        }
        v11 = arg0[0].longValue();
        v15 = C06.a ^ v11;
        if (((int)(NativeSupport.raw(94520, v199))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v203 = v70.findStatic();
            return;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v70;
            v95[1] = "\u00f3";
            v95[2] = v93;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 94520, v101);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v202 = 1;
        v34 = Integer.valueOf(self.j);
        if (self.j != 0) {
            self.j[0] = /*value unresolved*/ null;
            self.j[0] = /*value unresolved*/ null;
            return;
            if ((self.D(self.j)) == 0) {
                // goto LABEL_65;
            }
            v200 = self.D(self.j);
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            // goto LABEL_111;
            if (nB.class == 0) {
                // goto LABEL_111;
            }
            if (self.S == 0) {
                // goto LABEL_111;
            }
            if (v200 != 0) {
                v200 = v200.S(new Object[(int)0]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (((int)(NativeSupport.raw(94523, v199))) != 0) {
                    // goto LABEL_50;
                }
                // label LABEL_111:
                v105 = NativeSupport.exceptionOccurred();
                // goto LABEL_112;
                v43 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                v43 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
                v43 = env;
                if (String.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v157, 1, String.class);
                v43 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v157, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_111;
                }
                v163 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (C06.class == 0) {
                    // goto LABEL_111;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_111;
                }
                v167 = env;
                if (self.findStatic == 0) {
                    v105 = NativeSupport.raw(a1);
                    // label LABEL_112:
                    v108 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v105, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(94524, v199))) == 0) {
                                v123 = Object.lookup();
                                return;
                                v125 = new Class[3];
                                v125[0] = MethodHandles.Lookup.class;
                                v125[1] = String.class;
                                v125[2] = MethodType.class;
                                v132 = MethodType.methodType();
                                return;
                                v123.findStatic();
                                return;
                                v137 = new Class[3];
                                v137[0] = Object.class;
                                v137[1] = Long.TYPE;
                                v137[2] = Long.TYPE;
                                v146 = MethodType.methodType();
                                v148 = new Object[3];
                                v148[0] = v123;
                                v148[1] = "\u00f3";
                                v148[2] = v146;
                                v199 = InternalUtil.invokeMethodHandle();
                                v199 = InternalUtil.spreadOf();
                                v154 = NewGlobalRef(v199);
                                v199 = sub_46EF4360ED20(a1, 94524, v154);
                            }
                            v110 = new Object[3];
                            v110[0] = v105;
                            v115 = Long.valueOf();
                            v110[1] = v115;
                            v116 = Long.valueOf();
                            v110[2] = v116;
                            v120 = InternalUtil.invokeSpread();
                            if (v120 != 0) {
                                Throw();
                                return;
                            }
                            // goto LABEL_126;
                            return;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v105);
                    return;
                }
                v196 = NativeSupport.raw(a1, "c");
                v207 = v203.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (x5.class == 0) {
                    // goto LABEL_111;
                }
                v43 = env;
                // label LABEL_190:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_112;
                NativeSupport.raw(a1, v170, 0, v171);
                if (Boolean.class == 0) {
                    // goto LABEL_111;
                }
                v104 = env;
                v175 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v170[1] = v175;
                if (Long.class == 0) {
                    // goto LABEL_111;
                }
                v104 = env;
                v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v170[2] = v180;
                v170[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_111;
                }
                v184 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v43 = env;
                v186 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
                v186[0] = v203;
                v186[1] = "\u00eb";
                v186[2] = v184;
                v199 = InternalUtil.invokeMethodHandle();
                v199 = InternalUtil.spreadOf();
                v192 = NewGlobalRef(v199);
                v199 = sub_46EF4360ED20(a1, 94523, v192);
                // label LABEL_50:
                v43 = env;
                v44 = NativeSupport.raw(a1, 4, Object.class, 0);
                v44[0] = v120;
                v48 = Boolean.valueOf();
                v44[1] = v48;
                v54 = Long.valueOf();
                v44[2] = v54;
                v55 = Long.valueOf();
                v44[3] = v55;
                v59 = InternalUtil.invokeSpread();
                // label LABEL_65:
                v64 = Long.valueOf(v15 ^ 0x57DED26F33E1);
        // [invalid target] v15 ^ 0x57DED26F33E1[0] = /*value unresolved*/ null;
                self.W(v15 ^ 0x57DED26F33E1);
                return;
                // goto LABEL_126;
                return;
                // goto LABEL_111;
                // goto LABEL_190;
                // goto LABEL_111;
                // goto LABEL_190;
            } else {
                v104 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_111;
            }
            v105 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        // label LABEL_126:
    }

    // native EA: 0x46ef36983f30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void W(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v18;
            long v22;
            long v26;
            long v30;
            int v32;
            long v35;
            long v39;
            long v43;
            long v47;
            int v49;
            long v55;
            long v59;
            long v64;
            long v65;
            long v72;
            long v74;
            long v80;
            long v88;
            long v101;
            long v103;
            long v109;
            long v112;
            long v116;
            long v121;
            long v122;
            long v130;
            long v137;
            long v139;
            long v142;
            long v147;
            long v155;
            long v162;
            long v164;
            long v170;
            long v173;
            long v175;
            long v181;
            long v190;
            long v198;
            long v200;
            long v206;
            long v210;
            long v212;
            long v218;
            long v226;
            long v239;
            long v241;
            long v247;
            long v254;
            long v256;
            long v257;
            long v260;

        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length <= 0) {
            // goto LABEL_127;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_127:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_129:
            return;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ C06.a;
        v260 = v16 ^ 0x7310F8697C4A;
        if (((int)(NativeSupport.raw(94525, v254))) == 0) {
            v137 = Object.lookup();
            return;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v147 = MethodType.methodType();
            v257 = v137.findStatic();
            v155 = new Class[2];
            v155[0] = Integer.TYPE;
            v155[1] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v137;
            v164[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v164[2] = v162;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 94525, v170);
        }
        v18 = new Object[2];
        v22 = Integer.valueOf();
        v18[0] = v22;
        v26 = Long.valueOf();
        v18[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.intValue();
        self.v = v32;
        if (((int)(NativeSupport.raw(94527, v254))) == 0) {
            v173 = Object.lookup();
            return;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v181 = MethodType.methodType();
            return;
            v173.findStatic();
            v190 = new Class[2];
            v190[0] = Integer.TYPE;
            v190[1] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v173;
            v200[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v200[2] = v198;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 94527, v206);
        }
        v35 = new Object[2];
        v39 = Integer.valueOf();
        v35[0] = v39;
        v43 = Long.valueOf();
        v35[1] = v43;
        v47 = InternalUtil.invokeSpread();
        v49 = v47.intValue();
        self.j = v49;
        if (((int)(NativeSupport.raw(94529, v254))) == 0) {
            v210 = Object.lookup();
            return;
            v212 = new Class[3];
            v212[0] = MethodHandles.Lookup.class;
            v212[1] = String.class;
            v212[2] = MethodType.class;
            v218 = MethodType.methodType();
            return;
            v256 = v210.findStatic();
            v226 = new Class[4];
            v226[0] = Object.class;
            v226[1] = Boolean.TYPE;
            v226[2] = Long.TYPE;
            v226[3] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v210;
            v241[1] = "\u00eb";
            v241[2] = v239;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 94529, v247);
        }
        v55 = new Object[4];
        v55[0] = self.x;
        v59 = Boolean.valueOf();
        v55[1] = v59;
        v64 = Long.valueOf();
        v55[2] = v64;
        v65 = Long.valueOf();
        v55[3] = v65;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(94531, v254))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v80 = MethodType.methodType();
            return;
            v256 = v72.findStatic();
            v88 = new Class[4];
            v88[0] = Object.class;
            v88[1] = Boolean.TYPE;
            v88[2] = Long.TYPE;
            v88[3] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v72;
            v103[1] = "\u00eb";
            v103[2] = v101;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 94531, v109);
        }
        v112 = new Object[4];
        v112[0] = self.e;
        v116 = Boolean.valueOf();
        v112[1] = v116;
        v121 = Long.valueOf();
        v112[2] = v121;
        v122 = Long.valueOf();
        v112[3] = v122;
        InternalUtil.invokeSpread();
        v130 = Long.valueOf(v260);
        v260[0] = /*value unresolved*/ null;
        self.Y(v260);
        return;
        // goto LABEL_129;
    }

    // native EA: 0x46ef36986d70  (([Ljava/lang/Object;)La/nx;)
    // lift confidence: low
    private nx Z(Object[] arg0) {
            byte v8;
            long v17;
            long v22;
            long v27;
            long v28;
            long v32;
            int v34;
            long v42;
            long v44;
            long v47;
            long v52;
            long v61;
            long v64;
            long v72;
            long v74;
            long v80;
            long v84;

        if (arg0 == 0) {
            // goto LABEL_35;
        }
        if (arg0.length <= 0) {
            // label LABEL_36:
            // goto LABEL_38;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_38:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_35;
        }
        arg0[0].longValue();
        v17 = nx.values();
        if (((int)(NativeSupport.raw(94532, v84))) == 0) {
            v42 = Object.lookup();
            return null;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v42.findStatic();
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v42;
            v74[1] = "\u00eb";
            v74[2] = v72;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 94532, v80);
        }
        v22 = new Object[3];
        v22[0] = self.d;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = v32.intValue();
        if (v17 != 0) {
            if ((v34 >= 0) && (v34 < v17.length)) {
                v17[(int)v34];
                return null;
            }
            // goto LABEL_36;
        }
        // label LABEL_35:
        // goto LABEL_38;
    }

    // native EA: 0x46ef36987aa0  (([Ljava/lang/Object;)La/nB;)
    // lift confidence: low
    private nB D(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v45;
            long v46;
            long v50;
            int v67;
            long v69;
            long v71;
            long v74;
            long v80;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v104;
            long v106;
            long v112;
            long v120;
            long v123;
            long v132;
            long v134;
            long v140;
            long v141;
            long v145;
            long v146;
            long v147;
            long v149;
            long v152;
            long v154;
            long v155;
            long v158;
            long v162;
            long v164;
            long v170;
            long v171;
            long v176;
            long v178;
            long v181;
            long v183;
            long v189;
            byte v190;
            long v191;
            long v194;
            long v196;
            long v202;
            long v203;
            long v207;
            long v208;
            long v212;
            long v214;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v249;
            long v254;
            long v255;
            long v259;
            long v263;
            long v268;
            long v269;
            long v270;
            long v272;

        if (arg0 == 0) {
            // goto LABEL_263;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_264;
        }
        if (Integer.class == 0) {
            // goto LABEL_266;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_145;
        }
        if (Integer.class == 0) {
            // goto LABEL_266;
        }
        if (self.intValue == 0) {
            // goto LABEL_266;
        }
        if (arg0[1] == 0) {
            // goto LABEL_263;
        }
        v270 = arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (arg0 == 0) {
            // goto LABEL_263;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_266;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_145:
            // label LABEL_146:
            // goto LABEL_264;
        }
        if (Long.class == 0) {
            // goto LABEL_266;
        }
        if (self.longValue == 0) {
            // goto LABEL_266;
        }
        if (arg0[0] == 0) {
            // goto LABEL_263;
        }
        v270 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (C06.class == 0) {
            // goto LABEL_266;
        }
        if (C06.a == 0) {
            // goto LABEL_266;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        v24 = C06.a ^ v270;
        if (((int)(NativeSupport.raw(94533, v268))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            if (lookup == 0) {
                // goto LABEL_266;
            }
            v69 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            // goto LABEL_266;
            if (Class.class == 0) {
                // goto LABEL_266;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_266;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            v71[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_266;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            if (self.findStatic == 0) {
                // goto LABEL_266;
            }
            v272 = v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            // goto LABEL_266;
            if (Class.class == 0) {
                // goto LABEL_266;
            }
            v83 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_266;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_266;
            }
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v94 = new Object[3];
            v94[0] = v69;
            v94[1] = "\u00f3";
            v94[2] = v92;
            if (InternalUtil.class == 0) {
                // goto LABEL_266;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_266;
            }
            v268 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_266;
            }
            v268 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v100 = NewGlobalRef(v268);
            v268 = sub_46EF4360ED20(a1, 94533, v100);
        }
        if (Object.class == 0) {
            // goto LABEL_266;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_266;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_266;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_266;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_266;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_266;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
        }
        if (C06.class == 0) {
            // goto LABEL_266;
        }
        if (self.D == 0) {
            // goto LABEL_266;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_266;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
        }
        // label LABEL_266:
        if (0 == 0) {
            return null;
        }
        // goto LABEL_267;
        if (((int)(NativeSupport.raw(94534, v268))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            if (lookup == 0) {
                // goto LABEL_266;
            }
            v104 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            // goto LABEL_266;
            if (Class.class == 0) {
                // goto LABEL_266;
            }
            v106 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            v106[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_266;
            }
            v106[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            v106[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_266;
            }
            v112 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            // goto LABEL_266;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            if (self.findStatic == 0) {
                // goto LABEL_266;
            }
            v104.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (Integer.class == 0) {
                // goto LABEL_266;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_266;
            }
            if (Class.class == 0) {
                // goto LABEL_266;
            }
            v120 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_266;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_266;
            }
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v134 = new Object[3];
            v134[0] = v104;
            v134[1] = "\u00eb";
            v134[2] = v132;
            if (InternalUtil.class == 0) {
                // goto LABEL_266;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_266;
            }
            v268 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_266;
            }
            v268 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            v140 = NewGlobalRef(v268);
            v268 = sub_46EF4360ED20(a1, 94534, v140);
        }
        if (Object.class == 0) {
            // goto LABEL_266;
        }
        v40 = new Object[3];
        v40[0] = self.d;
        if (Long.class == 0) {
            // goto LABEL_266;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_266;
        }
        v45 = Long.valueOf();
        v40[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        v46 = Long.valueOf();
        v40[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_266;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_266;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (Integer.class == 0) {
            // goto LABEL_266;
        }
        if (self.intValue == 0) {
            // goto LABEL_266;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (List.class == 0) {
            // goto LABEL_266;
        }
        if (self.get == 0) {
            // goto LABEL_266;
        }
        if (self.D == 0) {
            // goto LABEL_263;
        }
        v270 = self.D.get(v50.intValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if ((v270 instanceof List) == 0) {
            // goto LABEL_145;
        }
        if (self.iterator == 0) {
            // goto LABEL_266;
        }
        if (v270 == 0) {
            // goto LABEL_263;
        }
        v270 = v270.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (Iterator.class == 0) {
            // goto LABEL_266;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_266;
            }
            if (v270 == 0) {
                // goto LABEL_263;
            }
            v269 = (int)(v270.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (((int)v269) == 0) {
                if (0 == 0) {
                    return null;
                }
                v141 = env;
                // goto LABEL_156;
            }
            if (self.next == 0) {
                // goto LABEL_266;
            }
            if (v270 == 0) {
                // goto LABEL_263;
            }
            v269 = v270.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
            if (nB.class == 0) {
                // goto LABEL_266;
            }
            if ((v269 instanceof nB) == 0) {
                // goto LABEL_146;
            }
            if (v36 == 0) {
                // goto LABEL_154;
            }
            v270 = 0;
            if (Object.class == 0) {
                // goto LABEL_152;
            }
            v270 = new Object[(int)v270];
            if (v270 == 0) {
                // goto LABEL_152;
            }
            if (nB.class == 0) {
                // goto LABEL_152;
            }
            if (self.e == 0) {
                // goto LABEL_152;
            }
            if (v269 == 0) {
                break;
            }
            v269 = v269.e(v270);
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v270 = v270;
            if (((int)v269) == v270) {
                // label LABEL_154:
                if (0 == 0) {
                    return null;
                }
                v141 = env;
                // label LABEL_156:
                NativeSupport.raw(a1, v269);
                return null;
            }
            if (0 >= 0xFF) {
            } else {
                v67 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_266;
            }
        }
        v145 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_152:
            v146 = NativeSupport.exceptionOccurred();
        } else {
            v146 = NativeSupport.raw(a1);
        }
        v149 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_194:
            // goto LABEL_270;
        }
        if ((NativeSupport.raw(a1, v146, Pl.class)) == 0) {
            v190 = v146 instanceof Pl;
            // goto LABEL_221;
        }
        if (((int)(NativeSupport.raw(94535, v268))) != 0) {
            // goto LABEL_200;
        }
        // label LABEL_217:
        v191 = NativeSupport.exceptionOccurred();
        // goto LABEL_219;
        v154 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v155 = NativeSupport.raw(a1, 3, Class.class, 0);
        v154 = env;
        // label LABEL_213:
        v191 = NativeSupport.raw(a1);
        // goto LABEL_219;
        NativeSupport.raw(a1, v155, 2, v158);
        if (methodType == 0) {
            // goto LABEL_217;
        }
        v162 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        // goto LABEL_217;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_217;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v191 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        v263 = NativeSupport.raw(a1, "c");
        v152.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (Pl.class == 0) {
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_194;
        }
        v170 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v171 = NativeSupport.raw(a1, 3, Class.class, 0, v263, v162, MethodHandles.Lookup.class, v268);
        v170 = env;
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        NativeSupport.raw(a1, v171, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_188;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            v189 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v171[1] = v178;
        v171[2] = Long.TYPE;
        // label LABEL_188:
        // label LABEL_197:
        if ((v189 instanceof Pl) != 0) {
            // goto LABEL_223;
        }
        v208 = env;
        // goto LABEL_271;
        v170 = env;
        if (Object.class == 0) {
            // label LABEL_196:
            v189 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
        v183[0] = v152;
        v183[1] = "\u00f3";
        v183[2] = v181;
        if (InternalUtil.class == 0) {
            // goto LABEL_188;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_188;
        }
        v268 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_188;
        }
        v268 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v194 = NewGlobalRef(v268);
        v268 = sub_46EF4360ED20(a1, 94535, v194);
        // label LABEL_200:
        v154 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v196 = NativeSupport.raw(a1, 3, Object.class, 0);
        v196[0] = v189;
        if (Long.class == 0) {
            // goto LABEL_217;
        }
        if (Long.class == 0) {
            // goto LABEL_217;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_217;
        }
        v202 = Long.valueOf();
        v196[1] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        v203 = Long.valueOf();
        v196[2] = v203;
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_217;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_217;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_217;
        }
        v207 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_217;
        }
        if (v207 != 0) {
            Throw();
            // goto LABEL_217;
        }
        v212 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_217;
        v191 = NativeSupport.raw(a1);
        // label LABEL_219:
        v214 = env;
        if (Pl.class != 0) {
            v190 = NativeSupport.raw(a1, v191, Pl.class);
            // label LABEL_221:
            if (v190 != 0) {
                // label LABEL_223:
                if (((int)(NativeSupport.raw(94538, v268))) == 0) {
                    v216 = Object.lookup();
                    v218 = new Class[3];
                    v218[0] = MethodHandles.Lookup.class;
                    v218[1] = String.class;
                    v218[2] = MethodType.class;
                    v225 = MethodType.methodType();
                    v216.findStatic();
                    v230 = new Class[3];
                    v230[0] = Object.class;
                    v230[1] = Long.TYPE;
                    v230[2] = Long.TYPE;
                    v239 = MethodType.methodType();
                    v241 = new Object[3];
                    v241[0] = v216;
                    v241[1] = "\u00f3";
                    v241[2] = v239;
                    v268 = InternalUtil.invokeMethodHandle();
                    v268 = InternalUtil.spreadOf();
                    v247 = NewGlobalRef(v268);
                    v268 = sub_46EF4360ED20(a1, 94538, v247);
                    // goto LABEL_252;
                    // goto LABEL_266;
                }
                // label LABEL_252:
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                v249 = new Object[3];
                v249[0] = v191;
                if (Long.class == 0) {
                    // goto LABEL_266;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_266;
                }
                v254 = Long.valueOf();
                v249[1] = v254;
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v255 = Long.valueOf();
                v249[2] = v255;
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_266;
                }
                v259 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (v259 != 0) {
                    v208 = env;
                    // goto LABEL_271;
                }
                // label LABEL_263:
                // label LABEL_264:
                // goto LABEL_266;
            }
        } else {
            NativeSupport.raw(a1);
        }
        // label LABEL_270:
        v208 = env;
        // label LABEL_271:
        NativeSupport.raw(a1, v191);
        if (0 != 0) {
            // label LABEL_267:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3698a990  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
            byte v13;
            long v17;
            byte v20;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v47;
            long v53;
            long v54;
            long v55;
            long v59;
            int v64;
            int v66;
            int v71;
            long v96;
            long v97;
            long v112;
            long v113;
            int v118;
            long v124;
            long v126;
            long v129;
            long v135;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v160;
            long v163;
            long v168;
            long v178;
            long v181;
            long v189;
            long v191;
            long v197;
            long v218;
            int v220;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v272;
            long v273;
            long v277;
            int v283;
            long v286;
            int v289;
            long v291;
            long v293;
            long v295;
            long v296;
            long v298;
            long v299;
            long v300;
            long v302;
            long v304;
            long v305;
            long v306;
            long v308;
            long v309;
            long v311;
            byte v313;
            long v315;
            long v316;
            long v320;
            long v322;
            long v323;
            long v330;
            long v332;
            long v338;
            long v339;
            long v344;
            long v346;
            long v349;
            long v351;
            long v357;
            long v361;
            long v363;
            long v364;
            long v371;
            long v373;
            long v379;
            long v380;
            long v385;
            long v387;
            long v390;
            long v392;
            long v398;
            byte v399;
            long v401;
            long v403;
            long v405;
            long v412;
            long v417;
            long v426;
            long v428;
            long v434;
            long v439;
            long v441;
            long v442;
            long v449;
            long v451;
            long v457;
            long v458;
            long v463;
            long v465;
            long v468;
            long v470;
            long v476;
            byte v479;
            byte v483;
            long v484;
            long v488;
            long v490;
            long v497;
            long v502;
            long v511;
            long v513;
            long v519;
            long v521;
            long v527;
            long v528;
            long v532;
            long v533;
            long v535;
            long v537;
            long v543;
            long v544;
            long v548;
            long v549;
            long v552;
            long v554;
            long v555;
            long v562;
            long v564;
            long v568;
            long v570;
            long v576;
            long v577;
            long v581;
            long v583;
            long v585;
            long v586;
            long v590;
            long v591;
            long v596;
            long v598;
            long v601;
            long v603;
            long v609;
            long v611;
            long v615;
            long v617;
            long v624;
            long v629;
            long v638;
            long v640;
            long v648;
            long v650;
            long v651;
            long v658;
            long v660;
            long v666;
            long v667;
            long v672;
            long v674;
            long v677;
            long v679;
            long v685;
            long v686;
            long v688;
            long v694;
            long v695;
            long v699;
            long v701;
            long v704;
            long v706;
            long v713;
            long v718;
            long v727;
            long v729;
            long v736;
            long v741;
            long v742;
            long v746;
            long v747;
            long v749;
            long v755;
            long v756;
            long v760;
            long v762;
            long v764;
            long v770;
            long v772;
            long v775;
            long v778;
            long v781;
            long v786;
            Object[] v787 = new Object[4];
            long v788;
            long v789;
            long v793;
            long v794;
            long v795;
            long v796;
            long v797;
            long v798;
            long v799;

        if (arg0 == 0) {
            // goto LABEL_764;
        }
        if (arg0.length <= 0) {
            // goto LABEL_6;
        }
        if (nB.class == 0) {
            // goto LABEL_767;
        }
        if ((arg0[0] instanceof nB) == 0) {
            // label LABEL_166:
            // label LABEL_167:
            // goto LABEL_765;
        }
        if (arg0.length <= 2) {
            // label LABEL_6:
            // goto LABEL_765;
        }
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_230;
        }
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        if (self.longValue == 0) {
            // goto LABEL_767;
        }
        if (arg0[2] == 0) {
            // goto LABEL_764;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v17 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_764;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_6;
        }
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        v20 = arg0[1] instanceof Integer;
        if (v20 == 0) {
            // label LABEL_230:
            // goto LABEL_167;
        }
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        if (self.intValue == 0) {
            // goto LABEL_767;
        }
        if (arg0[1] == 0) {
            // goto LABEL_764;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v795 = (int)(arg0[1].intValue());
        if (C06.class == 0) {
            // goto LABEL_767;
        }
        if (C06.a == 0) {
            // goto LABEL_767;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v25 = C06.a ^ v17;
        if (((int)(NativeSupport.raw(94536, v788))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_767;
            }
            if (lookup == 0) {
                // goto LABEL_767;
            }
            v124 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (Class.class == 0) {
                // goto LABEL_767;
            }
            v126 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            v129 = env;
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_767;
            }
            v126[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_767;
            }
            v126[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_767;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            if (self.findStatic == 0) {
                // goto LABEL_767;
            }
            v789 = v124.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (Class.class == 0) {
                // goto LABEL_767;
            }
            v138 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_767;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_767;
            }
            v144 = GetStaticObjectField(Long.class);
            v138[0] = v144;
            v138[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_767;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (Object.class == 0) {
                // goto LABEL_767;
            }
            v149 = new Object[3];
            v149[0] = v124;
            v149[1] = "\u00f3";
            v149[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_767;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_767;
            }
            v788 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_767;
            }
            v788 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            v155 = NewGlobalRef(v788);
            v788 = sub_46EF4360ED20(a1, 94536, v155);
        }
        if (Object.class == 0) {
            // goto LABEL_767;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_767;
        }
        v32 = Long.valueOf();
        v27[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_767;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_767;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_767;
        }
        v40 = new ArrayList();
        if (v40 == 0) {
            // goto LABEL_767;
        }
        if (self. >= init>) {
            // goto LABEL_767;
        }
        if (v40 == 0) {
            // goto LABEL_764;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_767;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
        }
        if (C06.class == 0) {
            // goto LABEL_767;
        }
        if (self.D == 0) {
            // goto LABEL_767;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_767;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
        }
        if (self.d == 0) {
            // goto LABEL_767;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (((int)(NativeSupport.raw(94537, v788))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_767;
            }
            if (lookup == 0) {
                // goto LABEL_767;
            }
            v789 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (Class.class == 0) {
                // goto LABEL_767;
            }
            v160 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            v163 = env;
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_767;
            }
            v160[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_767;
            }
            v160[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_767;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (C06.class == 0) {
                // goto LABEL_767;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            if (self.findStatic == 0) {
                // goto LABEL_767;
            }
            v789 = v789.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (Integer.class == 0) {
                // goto LABEL_767;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_767;
            }
            if (Class.class == 0) {
                // goto LABEL_767;
            }
            v178 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_767;
            }
            v181 = env;
            NativeSupport.raw(a1, v178, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_767;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_767;
            }
            v178[1] = Long.TYPE;
            v178[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_767;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (Object.class == 0) {
                // goto LABEL_767;
            }
            v191 = new Object[3];
            v191[0] = v789;
            v191[1] = "\u00eb";
            v191[2] = v189;
            if (InternalUtil.class == 0) {
                // goto LABEL_767;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_767;
            }
            v788 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_767;
            }
            v788 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            v197 = NewGlobalRef(v788);
            v788 = sub_46EF4360ED20(a1, 94537, v197);
        }
        if (Object.class == 0) {
            // goto LABEL_767;
        }
        v47 = new Object[3];
        v47[0] = self.d;
        if (Long.class == 0) {
            // goto LABEL_767;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_767;
        }
        v53 = Long.valueOf();
        v54 = env;
        NativeSupport.raw(a1, v47, 1, v53);
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        v55 = Long.valueOf();
        v47[2] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_767;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_767;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (Integer.class == 0) {
            // goto LABEL_767;
        }
        if (self.intValue == 0) {
            // goto LABEL_767;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (List.class == 0) {
            // goto LABEL_767;
        }
        if (self.get == 0) {
            // goto LABEL_767;
        }
        if (self.D == 0) {
            // goto LABEL_764;
        }
        v786 = self.D.get(v59.intValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if ((v786 instanceof List) == 0) {
            // goto LABEL_230;
        }
        if (self.iterator == 0) {
            // goto LABEL_767;
        }
        if (v786 == 0) {
            // goto LABEL_764;
        }
        v786 = v786.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (Iterator.class == 0) {
            // goto LABEL_767;
        }
        v796 = v25 ^ 0x6AE8FB457ED3;
        v799 = v25 ^ 0x6504A107BEA6;
        v64 = -(v25 != 1);
        if (v25 <= 0) {
        }
        v797 = 1;
        v66 = -(v25 != 0);
        if (v25 < 0) {
        }
        v798 = 1;
        if (v25 >= 2) {
        }
        v793 = 1;
        // label LABEL_75:
        if (self.hasNext == 0) {
            // goto LABEL_767;
        }
        if (v786 == 0) {
            // goto LABEL_764;
        }
        v786 = (int)(v786.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (((int)v786) != 0) {
            if (self.next == 0) {
                // goto LABEL_767;
            }
            if (v786 != 0) {
                v786 = v786.next();
                // goto LABEL_88;
                // goto LABEL_767;
            }
            // label LABEL_249:
            if (NullPointerException.class == 0) {
                // goto LABEL_767;
            }
            // goto LABEL_766;
        }
        while (1) {
            v789 = 0;
            if (((int)v798) < 0) {
                if (C06.class == 0) {
                    // goto LABEL_767;
                }
                if (C06.f == 0) {
                    // goto LABEL_767;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_767;
                }
                if (List.class == 0) {
                    // goto LABEL_767;
                }
                if (self.sort == 0) {
                    // goto LABEL_767;
                }
                if (v40 == 0) {
                    // goto LABEL_249;
                }
                v40.sort(C06.f);
                if (NativeSupport.hasException()) {
                    // goto LABEL_767;
                }
                if (self.size == 0) {
                    // goto LABEL_767;
                }
                if (v40 == 0) {
                    // goto LABEL_249;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_767;
                }
                if (Math.class == 0) {
                    // goto LABEL_767;
                }
                if (Math.clamp == 0) {
                    // goto LABEL_767;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_767;
                }
                if (List.class == 0) {
                    // goto LABEL_767;
                }
                if (self.add == 0) {
                    // goto LABEL_767;
                }
                if (v40 == 0) {
                    // goto LABEL_249;
                }
                v40.add(Math.clamp(v795, 0, v40.size()), arg0[0]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_767;
                }
                // goto LABEL_252;
            }
            if (((int)(v789 + 1)) >= 0x100) {
            } else {
                v71 = v789 + 1;
            }
            // label LABEL_88:
            v794 = v71;
            if (nB.class == 0) {
                // goto LABEL_767;
            }
            if ((v40 instanceof nB) == 0) {
                // goto LABEL_166;
            }
            if (v25 >= 0xD620DACBF36B1CD9) {
                if (v37 == 0) {
                    break;
                }
            }
            if (v25 <= 0) {
                // goto LABEL_112;
            }
            if (v37 == 0) {
                if (v25 < 2) {
                    // goto LABEL_124;
                }
                // goto LABEL_111;
            }
            if (v40 == arg0[0]) {
                // goto LABEL_160;
            }
            if (v25 >= 2) {
                if (Object.class == 0) {
                    // goto LABEL_325;
                }
                // goto LABEL_325;
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                v96 = env;
                if (Long.valueOf == 0) {
                    v291 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                v97 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                v799[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (nB.class == 0) {
                    // goto LABEL_325;
                }
                if (self.O == 0) {
                    // goto LABEL_325;
                }
                if (v40 == 0) {
                    v293 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_325:
                        v291 = NativeSupport.exceptionOccurred();
                    } else {
                        v291 = NativeSupport.raw(a1);
                    }
                    // label LABEL_350:
                    v311 = env;
                    if ((NativeSupport.raw(a1, v291, Pl.class)) == 0) {
                        v483 = v291 instanceof Pl;
                        // goto LABEL_630;
                    }
                    if (((int)(NativeSupport.raw(94542, v788))) != 0) {
                        // goto LABEL_531;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_603;
                    }
                    if (lookup == 0) {
                        // goto LABEL_603;
                    }
                    v320 = Object.lookup();
                    // goto LABEL_603;
                    v322 = env;
                    if (Class.class == 0) {
                        // goto LABEL_600;
                    }
                    v323 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v322 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_600;
                    }
                    NativeSupport.raw(a1, v323, 0, MethodHandles.Lookup.class);
                    v322 = env;
                    if (String.class == 0) {
                        // goto LABEL_600;
                    }
                    NativeSupport.raw(a1, v323, 1, String.class);
                    v322 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_600;
                    }
                    NativeSupport.raw(a1, v323, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_603;
                    }
                    v330 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_603;
                    }
                    // goto LABEL_603;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_603;
                    }
                    v332 = env;
                    if (self.findStatic == 0) {
                        v484 = NativeSupport.raw(a1);
                        // goto LABEL_628;
                    }
                    v770 = NativeSupport.raw(a1, "c");
                    v320.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_603;
                    }
                    v338 = env;
                    if (Class.class == 0) {
                        // goto LABEL_381;
                    }
                    v339 = NativeSupport.raw(a1, 3, Class.class, 0, v770, v330);
                    v338 = env;
                    if (Object.class == 0) {
                        // goto LABEL_381;
                    }
                    NativeSupport.raw(a1, v339, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_380;
                    }
                    v344 = env;
                    if (Long.TYPE != 0) {
                        v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v339[1] = v346;
                        v339[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v349 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_380:
                        } else {
                            v338 = env;
                            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
                            v351[0] = v320;
                            v351[1] = "\u00f3";
                            v351[2] = v349;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_380;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_380;
                            }
                            v788 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_380;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_380;
                            }
                            v788 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_380;
                            }
                            v519 = NewGlobalRef(v788);
                            v788 = sub_46EF4360ED20(a1, 94542, v519);
                            // label LABEL_531:
                            v322 = env;
                            v521 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v521[0] = v291;
                            v527 = Long.valueOf();
                            v521[1] = v527;
                            v528 = Long.valueOf();
                            v521[2] = v528;
                            v532 = InternalUtil.invokeSpread();
                            if (v532 != 0) {
                                Throw();
                                // goto LABEL_603;
                            }
                            v583 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_603;
                            v484 = NativeSupport.raw(a1);
                            // label LABEL_628:
                            v401 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_801;
                            }
                            v483 = NativeSupport.raw(a1, v484, Pl.class);
                            // label LABEL_630:
                            if (v483 == 0) {
                                // goto LABEL_802;
                            }
                            // label LABEL_501:
                            if (((int)(NativeSupport.raw(94543, v788))) != 0) {
                                // goto LABEL_753;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_767;
                            }
                            if (lookup == 0) {
                                // goto LABEL_767;
                            }
                            v488 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            // goto LABEL_767;
                            if (Class.class == 0) {
                                // goto LABEL_767;
                            }
                            v490 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_767;
                            }
                            v490[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_767;
                            }
                            v490[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_767;
                            }
                            v490[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_767;
                            }
                            v497 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            // goto LABEL_767;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_767;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_767;
                            }
                            v488.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            // goto LABEL_767;
                            if (Class.class == 0) {
                                // goto LABEL_767;
                            }
                            v502 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_767;
                            }
                            v502[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_767;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_767;
                            }
                            v502[1] = Long.TYPE;
                            v502[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_767;
                            }
                            v511 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_767;
                            }
                            v513 = new Object[3];
                            v513[0] = v488;
                            v513[1] = "\u00f3";
                            v513[2] = v511;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_767;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_767;
                            }
                            v788 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_767;
                            }
                            v788 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            v434 = NewGlobalRef(v788);
                            // label LABEL_752:
                            v788 = sub_46EF4360ED20(a1, 94543, v434);
                            // goto LABEL_753;
                            // label LABEL_603:
                            v484 = NativeSupport.exceptionOccurred();
                            // goto LABEL_628;
                            // label LABEL_600:
                            v484 = NativeSupport.raw(a1);
                            // goto LABEL_628;
                            // label LABEL_381:
                            v357 = NativeSupport.raw(a1);
                        }
                    } else {
                        v357 = NativeSupport.raw(a1);
                    }
                    if ((v357 instanceof Pl) != 0) {
                        // goto LABEL_501;
                    }
                    // label LABEL_770:
                    Throw(v357);
                    // goto LABEL_767;
                    // label LABEL_698:
                    v309 = NativeSupport.exceptionOccurred();
                    // label LABEL_699:
                    // goto LABEL_802;
                    // label LABEL_490:
                    NativeSupport.raw(a1);
                    // goto LABEL_699;
                }
                v786 = v357.O(0xD21C059602712B06);
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (((int)v786) == 0) {
                    // goto LABEL_160;
                }
                // label LABEL_111:
            }
            // label LABEL_112:
            if (v37 != 0) {
                if (Object.class == 0) {
                    // goto LABEL_328;
                }
                // goto LABEL_328;
                if (nB.class == 0) {
                    // goto LABEL_328;
                }
                if (self.S == 0) {
                    // goto LABEL_328;
                }
                if (v40 == 0) {
                    v295 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_328:
                        v296 = NativeSupport.exceptionOccurred();
                    } else {
                        v296 = NativeSupport.raw(a1);
                    }
                    v311 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_490;
                    }
                    if ((NativeSupport.raw(a1, v296, Pl.class)) == 0) {
                        v399 = v296 instanceof Pl;
                        // goto LABEL_635;
                    }
                    if (((int)(NativeSupport.raw(94546, v788))) != 0) {
                        // goto LABEL_549;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_607;
                    }
                    if (lookup == 0) {
                        // goto LABEL_607;
                    }
                    v361 = Object.lookup();
                    // goto LABEL_607;
                    v363 = env;
                    if (Class.class == 0) {
                        // goto LABEL_604;
                    }
                    v364 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v363 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_604;
                    }
                    NativeSupport.raw(a1, v364, 0, MethodHandles.Lookup.class);
                    v363 = env;
                    if (String.class == 0) {
                        // goto LABEL_604;
                    }
                    NativeSupport.raw(a1, v364, 1, String.class);
                    v363 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_604;
                    }
                    NativeSupport.raw(a1, v364, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_607;
                    }
                    v371 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_607;
                    }
                    // goto LABEL_607;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_607;
                    }
                    v373 = env;
                    if (self.findStatic == 0) {
                        v533 = NativeSupport.raw(a1);
                        // goto LABEL_633;
                    }
                    v772 = NativeSupport.raw(a1, "c");
                    v361.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_607;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_698;
                    }
                    v379 = env;
                    if (Class.class == 0) {
                        // goto LABEL_415;
                    }
                    v380 = NativeSupport.raw(a1, 3, Class.class, 0, v772, v371);
                    v379 = env;
                    if (Object.class == 0) {
                        // goto LABEL_415;
                    }
                    NativeSupport.raw(a1, v380, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_413;
                    }
                    v385 = env;
                    if (Long.TYPE != 0) {
                        v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v380[1] = v387;
                        v380[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v390 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_413:
                        } else {
                            v379 = env;
                            v392 = NativeSupport.raw(a1, 3, Object.class, 0, v380);
                            v392[0] = v361;
                            v392[1] = "\u00f3";
                            v392[2] = v390;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_413;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_413;
                            }
                            v788 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_413;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_413;
                            }
                            v788 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_413;
                            }
                            v535 = NewGlobalRef(v788);
                            v788 = sub_46EF4360ED20(a1, 94546, v535);
                            // label LABEL_549:
                            v363 = env;
                            v537 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v537[0] = v296;
                            v543 = Long.valueOf();
                            v537[1] = v543;
                            v544 = Long.valueOf();
                            v537[2] = v544;
                            v548 = InternalUtil.invokeSpread();
                            if (v548 != 0) {
                                Throw();
                                // goto LABEL_607;
                            }
                            v585 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_607;
                            v533 = NativeSupport.raw(a1);
                            // label LABEL_633:
                            v401 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_801;
                            }
                            v399 = NativeSupport.raw(a1, v533, Pl.class);
                            // label LABEL_635:
                            if (v399 == 0) {
                                // goto LABEL_802;
                            }
                            // label LABEL_637:
                            if (((int)(NativeSupport.raw(94548, v788))) != 0) {
                                // goto LABEL_753;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_767;
                            }
                            if (lookup == 0) {
                                // goto LABEL_767;
                            }
                            v615 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            // goto LABEL_767;
                            if (Class.class == 0) {
                                // goto LABEL_767;
                            }
                            v617 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_767;
                            }
                            v617[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_767;
                            }
                            v617[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_767;
                            }
                            v617[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_767;
                            }
                            v624 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            // goto LABEL_767;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_767;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_767;
                            }
                            v615.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            // goto LABEL_767;
                            if (Class.class == 0) {
                                // goto LABEL_767;
                            }
                            v629 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_767;
                            }
                            v629[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_767;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_767;
                            }
                            v629[1] = Long.TYPE;
                            v629[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_767;
                            }
                            v638 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_767;
                            }
                            v640 = new Object[3];
                            v640[0] = v615;
                            v640[1] = "\u00f3";
                            v640[2] = v638;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_767;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_767;
                            }
                            v788 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_767;
                            }
                            v788 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_767;
                            }
                            v434 = NewGlobalRef(v788);
                            // goto LABEL_752;
                            // label LABEL_607:
                            v533 = NativeSupport.exceptionOccurred();
                            // goto LABEL_633;
                            // label LABEL_604:
                            v533 = NativeSupport.raw(a1);
                            // goto LABEL_633;
                            // label LABEL_415:
                            v398 = NativeSupport.raw(a1);
                        }
                    } else {
                        v398 = NativeSupport.raw(a1);
                    }
                    if ((v398 instanceof Pl) == 0) {
                        // goto LABEL_770;
                    }
                    // goto LABEL_637;
                }
                v786 = v398.S(0xD21C059602712B06);
                if (NativeSupport.hasException()) {
                    // goto LABEL_328;
                }
                if (C1.class == 0) {
                    // goto LABEL_328;
                }
                if ((v786 == 0) || ((v786 instanceof C1) == 0)) {
                    // goto LABEL_160;
                }
                if (((int)v797) >= 0) {
                    // goto LABEL_132;
                }
            }
            // label LABEL_124:
            if (nB.class == 0) {
                // goto LABEL_331;
            }
            if (self.w == 0) {
                // goto LABEL_331;
            }
            if (v40 == 0) {
                // goto LABEL_329;
            }
            v786 = v40.w();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (arg0[0] == 0) {
                // label LABEL_329:
                v298 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_331:
                    v299 = NativeSupport.exceptionOccurred();
                } else {
                    v299 = NativeSupport.raw(a1);
                }
                v401 = env;
                if ((NativeSupport.raw(a1, v299, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(94550, v788))) == 0) {
                        v403 = Object.lookup();
                        v405 = new Class[3];
                        v405[0] = MethodHandles.Lookup.class;
                        v405[1] = String.class;
                        v405[2] = MethodType.class;
                        v412 = MethodType.methodType();
                        v403.findStatic();
                        v417 = new Class[3];
                        v417[0] = Object.class;
                        v417[1] = Long.TYPE;
                        v417[2] = Long.TYPE;
                        v426 = MethodType.methodType();
                        v428 = new Object[3];
                        v428[0] = v403;
                        v428[1] = "\u00f3";
                        v428[2] = v426;
                        v788 = InternalUtil.invokeMethodHandle();
                        v788 = InternalUtil.spreadOf();
                        v434 = NewGlobalRef(v788);
                        // goto LABEL_752;
                        // goto LABEL_767;
                    }
                    // label LABEL_753:
                    if (Object.class == 0) {
                        // goto LABEL_767;
                    }
                    v736 = new Object[3];
                    v736[0] = v299;
                    if (Long.class == 0) {
                        // goto LABEL_767;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_767;
                    }
                    v741 = Long.valueOf();
                    v736[1] = v741;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    v742 = Long.valueOf();
                    v736[2] = v742;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_767;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_767;
                    }
                    v746 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_767;
                    }
                    if (v746 != 0) {
                        Throw();
                        // goto LABEL_767;
                    }
                    // label LABEL_764:
                    // label LABEL_765:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_767;
                    }
                    // label LABEL_766:
                    // goto LABEL_767;
                }
                // label LABEL_802:
                Throw(v299);
                // goto LABEL_767;
                // label LABEL_801:
                NativeSupport.raw(a1);
                // goto LABEL_802;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (((int)v746) != ((int)(arg0[0].w()))) {
                // goto LABEL_144;
            }
            // label LABEL_132:
            if (Object.class == 0) {
                // goto LABEL_335;
            }
            // goto LABEL_335;
            if (Long.class == 0) {
                // goto LABEL_335;
            }
            if (Long.class == 0) {
                // goto LABEL_335;
            }
            v112 = env;
            if (Long.valueOf == 0) {
                v300 = NativeSupport.raw(a1);
                // goto LABEL_449;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            v113 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v796[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (nB.class == 0) {
                // goto LABEL_335;
            }
            if (self.n == 0) {
                // goto LABEL_335;
            }
            if (arg0[0] == 0) {
                v302 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_335:
                    v300 = NativeSupport.exceptionOccurred();
                } else {
                    v300 = NativeSupport.raw(a1);
                }
                // label LABEL_449:
                v401 = env;
                if (Pl.class == 0) {
                    // goto LABEL_801;
                }
                if ((NativeSupport.raw(a1, v300, Pl.class)) == 0) {
                    // goto LABEL_802;
                }
                if (((int)(NativeSupport.raw(94551, v788))) != 0) {
                    // goto LABEL_586;
                }
                if (Object.class == 0) {
                    // goto LABEL_626;
                }
                if (lookup == 0) {
                    // goto LABEL_626;
                }
                v439 = Object.lookup();
                // goto LABEL_626;
                v441 = env;
                if (Class.class == 0) {
                    // goto LABEL_599;
                }
                v442 = NativeSupport.raw(a1, 3, Class.class, 0);
                v441 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_599;
                }
                NativeSupport.raw(a1, v442, 0, MethodHandles.Lookup.class);
                v441 = env;
                if (String.class == 0) {
                    // goto LABEL_599;
                }
                NativeSupport.raw(a1, v442, 1, String.class);
                v441 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_599;
                }
                NativeSupport.raw(a1, v442, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_626;
                }
                v449 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_626;
                }
                // goto LABEL_626;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_626;
                }
                v451 = env;
                if (self.findStatic == 0) {
                    v549 = NativeSupport.raw(a1);
                    // goto LABEL_716;
                }
                v775 = NativeSupport.raw(a1, "c");
                v439.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_626;
                }
                if (Pl.class == 0) {
                    // goto LABEL_698;
                }
                v457 = env;
                if (Class.class == 0) {
                    // goto LABEL_480;
                }
                v458 = NativeSupport.raw(a1, 3, Class.class, 0, v775, v449);
                v457 = env;
                if (Object.class == 0) {
                    // goto LABEL_480;
                }
                NativeSupport.raw(a1, v458, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_479;
                }
                v463 = env;
                if (Long.TYPE != 0) {
                    v465 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v458[1] = v465;
                    v458[2] = Long.TYPE;
                    if ((MethodType.class == 0) || (, v468 = MethodType.methodType(), NativeSupport.hasException())) {
                        // label LABEL_479:
                    } else {
                        v457 = env;
                        v470 = NativeSupport.raw(a1, 3, Object.class, 0, v458);
                        v470[0] = v439;
                        v470[1] = "\u00f3";
                        v470[2] = v468;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_479;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_479;
                        }
                        v788 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_479;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_479;
                        }
                        v788 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_479;
                        }
                        v568 = NewGlobalRef(v788);
                        v788 = sub_46EF4360ED20(a1, 94551, v568);
                        // label LABEL_586:
                        v441 = env;
                        v570 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v570[0] = v300;
                        v576 = Long.valueOf();
                        v570[1] = v576;
                        v577 = Long.valueOf();
                        v570[2] = v577;
                        v581 = InternalUtil.invokeSpread();
                        if (v581 != 0) {
                            Throw();
                            // goto LABEL_626;
                        }
                        v611 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_626;
                        v549 = NativeSupport.raw(a1);
                        // label LABEL_716:
                        v401 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_801;
                        }
                        if ((NativeSupport.raw(a1, v549, Pl.class)) == 0) {
                            // goto LABEL_802;
                        }
                        // label LABEL_718:
                        // label LABEL_566:
                        if (((int)(NativeSupport.raw(94553, v788))) != 0) {
                            // goto LABEL_702;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_788;
                        }
                        if (lookup == 0) {
                            // goto LABEL_788;
                        }
                        v552 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_581;
                        }
                        // goto LABEL_788;
                        v554 = env;
                        if (Class.class == 0) {
                            // goto LABEL_785;
                        }
                        v555 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v554 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_785;
                        }
                        NativeSupport.raw(a1, v555, 0, MethodHandles.Lookup.class);
                        v554 = env;
                        if (String.class == 0) {
                            // goto LABEL_785;
                        }
                        NativeSupport.raw(a1, v555, 1, String.class);
                        v554 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_785;
                        }
                        NativeSupport.raw(a1, v555, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_788;
                        }
                        v562 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_581;
                        }
                        // goto LABEL_788;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_788;
                        }
                        v564 = env;
                        if (self.findStatic == 0) {
                            v586 = NativeSupport.raw(a1);
                            // goto LABEL_794;
                        }
                        v778 = NativeSupport.raw(a1, "c");
                        v552.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_581:
                            v309 = NativeSupport.exceptionOccurred();
                            v401 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_801;
                            }
                            v479 = NativeSupport.raw(a1, v309, Pl.class);
                            // goto LABEL_583;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_698;
                        }
                        v590 = env;
                        if (Class.class == 0) {
                            // goto LABEL_623;
                        }
                        v591 = NativeSupport.raw(a1, 3, Class.class, 0, v778, v562);
                        v590 = env;
                        if (Object.class == 0) {
                            // goto LABEL_623;
                        }
                        NativeSupport.raw(a1, v591, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_622;
                        }
                        v596 = env;
                        if (Long.TYPE != 0) {
                            v598 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v591[1] = v598;
                            v591[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v601 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_622:
                            } else {
                                v590 = env;
                                v603 = NativeSupport.raw(a1, 3, Object.class, 0, v591);
                                v603[0] = v552;
                                v603[1] = "\u00f3";
                                v603[2] = v601;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_622;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_622;
                                }
                                v788 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_622;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_622;
                                }
                                v788 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_622;
                                }
                                v686 = NewGlobalRef(v788);
                                v788 = sub_46EF4360ED20(a1, 94553, v686);
                                // label LABEL_702:
                                v554 = env;
                                v688 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v688[0] = v549;
                                v694 = Long.valueOf();
                                v688[1] = v694;
                                v695 = Long.valueOf();
                                v688[2] = v695;
                                v699 = InternalUtil.invokeSpread();
                                if (v699 != 0) {
                                    Throw();
                                    // goto LABEL_788;
                                }
                                v762 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_788;
                                v586 = NativeSupport.raw(a1);
                                // label LABEL_794:
                                v401 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_801;
                                }
                                if ((NativeSupport.raw(a1, v586, Pl.class)) == 0) {
                                    // goto LABEL_802;
                                }
                                // label LABEL_796:
                                // label LABEL_669:
                                if (((int)(NativeSupport.raw(94555, v788))) != 0) {
                                    // goto LABEL_772;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_792;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_792;
                                }
                                v648 = Object.lookup();
                                // goto LABEL_792;
                                v650 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_789;
                                }
                                v651 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v650 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_789;
                                }
                                NativeSupport.raw(a1, v651, 0, MethodHandles.Lookup.class);
                                v650 = env;
                                if (String.class == 0) {
                                    // goto LABEL_789;
                                }
                                NativeSupport.raw(a1, v651, 1, String.class);
                                v650 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_789;
                                }
                                NativeSupport.raw(a1, v651, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_792;
                                }
                                v658 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_792;
                                }
                                // goto LABEL_792;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_792;
                                }
                                v660 = env;
                                if (self.findStatic == 0) {
                                    v701 = NativeSupport.raw(a1);
                                    // goto LABEL_798;
                                }
                                v781 = NativeSupport.raw(a1, "c");
                                v648.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_792;
                                }
                                if (Pl.class == 0) {
                                    // goto LABEL_698;
                                }
                                v666 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_700;
                                }
                                v667 = NativeSupport.raw(a1, 3, Class.class, 0, v781, v658);
                                v666 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_700;
                                }
                                NativeSupport.raw(a1, v667, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_697;
                                }
                                v672 = env;
                                if (Long.TYPE != 0) {
                                    v674 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v667[1] = v674;
                                    v667[2] = Long.TYPE;
                                    if ((MethodType.class == 0) || (, v677 = MethodType.methodType(), NativeSupport.hasException())) {
                                        // label LABEL_697:
                                    } else {
                                        v666 = env;
                                        v679 = NativeSupport.raw(a1, 3, Object.class, 0, v667);
                                        v679[0] = v648;
                                        v679[1] = "\u00f3";
                                        v679[2] = v677;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_697;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_697;
                                        }
                                        v788 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_697;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_697;
                                        }
                                        v788 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_697;
                                        }
                                        v747 = NewGlobalRef(v788);
                                        v788 = sub_46EF4360ED20(a1, 94555, v747);
                                        // label LABEL_772:
                                        v650 = env;
                                        v749 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v749[0] = v586;
                                        v755 = Long.valueOf();
                                        v749[1] = v755;
                                        v756 = Long.valueOf();
                                        v749[2] = v756;
                                        v760 = InternalUtil.invokeSpread();
                                        if (v760 != 0) {
                                            Throw();
                                            // goto LABEL_792;
                                        }
                                        v764 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_792;
                                        v701 = NativeSupport.raw(a1);
                                        // label LABEL_798:
                                        v401 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_801;
                                        }
                                        if ((NativeSupport.raw(a1, v701, Pl.class)) == 0) {
                                            // goto LABEL_802;
                                        }
                                        // label LABEL_800:
                                        // label LABEL_723:
                                        if (((int)(NativeSupport.raw(94557, v788))) != 0) {
                                            // goto LABEL_753;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_767;
                                        }
                                        v704 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_767;
                                        }
                                        // goto LABEL_767;
                                        if (Class.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v706 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v706[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v706[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v706[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_767;
                                        }
                                        v713 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_767;
                                        }
                                        // goto LABEL_767;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_767;
                                        }
                                        v704.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_767;
                                        }
                                        // goto LABEL_767;
                                        if (Class.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v718 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v718[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_767;
                                        }
                                        v718[1] = Long.TYPE;
                                        v718[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v727 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_767;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        v729 = new Object[3];
                                        v729[0] = v704;
                                        v729[1] = "\u00f3";
                                        v729[2] = v727;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_767;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_767;
                                        }
                                        v788 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_767;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_767;
                                        }
                                        v788 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_767;
                                        }
                                        v434 = NewGlobalRef(v788);
                                        // goto LABEL_752;
                                        // label LABEL_792:
                                        v701 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_798;
                                        // label LABEL_789:
                                        v701 = NativeSupport.raw(a1);
                                        // goto LABEL_798;
                                        // label LABEL_700:
                                        v685 = NativeSupport.raw(a1);
                                    }
                                } else {
                                    v685 = NativeSupport.raw(a1);
                                }
                                if ((v685 instanceof Pl) == 0) {
                                    // goto LABEL_770;
                                }
                                // goto LABEL_723;
                                // label LABEL_788:
                                v586 = NativeSupport.exceptionOccurred();
                                // goto LABEL_794;
                                // label LABEL_785:
                                v586 = NativeSupport.raw(a1);
                                // goto LABEL_794;
                                // label LABEL_623:
                                v609 = NativeSupport.raw(a1);
                            }
                        } else {
                            v609 = NativeSupport.raw(a1);
                        }
                        if ((v609 instanceof Pl) == 0) {
                            // goto LABEL_770;
                        }
                        // goto LABEL_669;
                        // label LABEL_626:
                        v549 = NativeSupport.exceptionOccurred();
                        // goto LABEL_716;
                        // label LABEL_599:
                        v549 = NativeSupport.raw(a1);
                        // goto LABEL_716;
                        // label LABEL_480:
                        v476 = NativeSupport.raw(a1);
                    }
                } else {
                    v476 = NativeSupport.raw(a1);
                }
                if ((v476 instanceof Pl) == 0) {
                    // goto LABEL_770;
                }
                // goto LABEL_566;
            }
            v786 = v476.n(0xD21C059602712B06);
            if (NativeSupport.hasException()) {
                // goto LABEL_335;
            }
            if (0 == 0) {
                if (((int)v786) == 0) {
                    // label LABEL_156:
                    if (v40 != 0) {
                        v786 = v40.add(v40);
                        // goto LABEL_160;
                    } else {
                        v315 = env;
                        if (NullPointerException.class == 0) {
                            v316 = NativeSupport.raw(a1);
                            // goto LABEL_492;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v316 = NativeSupport.exceptionOccurred();
                    // label LABEL_492:
                    v401 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_801;
                    }
                    v313 = NativeSupport.raw(a1, v316, Pl.class);
                    // goto LABEL_494;
                }
                if (nB.class == 0) {
                    // goto LABEL_338;
                }
                if (self.X == 0) {
                    // goto LABEL_338;
                }
                if (v40 == 0) {
                    v304 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_338:
                        v305 = NativeSupport.exceptionOccurred();
                    } else {
                        v305 = NativeSupport.raw(a1);
                    }
                    v311 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_490;
                    }
                    if ((NativeSupport.raw(a1, v305, Pl.class)) != 0) {
                        // goto LABEL_718;
                    }
                    v479 = v305 instanceof Pl;
                    // label LABEL_583:
                    if (v479 == 0) {
                        // goto LABEL_802;
                    }
                    // goto LABEL_796;
                }
                v786 = v40.X();
                if (NativeSupport.hasException()) {
                    // goto LABEL_338;
                }
                v306 = NativeSupport.exceptionOccurred();
                // label LABEL_486:
                v311 = env;
                if (Pl.class == 0) {
                    // goto LABEL_490;
                }
                if ((NativeSupport.raw(a1, v306, Pl.class)) != 0) {
                    // goto LABEL_796;
                }
                if ((v306 instanceof Pl) == 0) {
                    // goto LABEL_802;
                }
                // goto LABEL_800;
                if (arg0[0] == 0) {
                    v308 = env;
                    if (NullPointerException.class == 0) {
                        v306 = NativeSupport.raw(a1);
                        // goto LABEL_486;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_342:
                    v309 = NativeSupport.exceptionOccurred();
                    v311 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_490;
                    }
                    if ((NativeSupport.raw(a1, v309, Pl.class)) != 0) {
                        // goto LABEL_796;
                    }
                    v313 = v309 instanceof Pl;
                    // label LABEL_494:
                    if (v313 == 0) {
                        // goto LABEL_802;
                    }
                    // goto LABEL_800;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_342;
                }
                if (((int)v786) == ((int)(arg0[0].method()))) {
                    // goto LABEL_156;
                }
                // label LABEL_160:
                // label LABEL_161:
                v118 = v794 + 1;
                if (((int)(v794 + 1)) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_767;
                }
                // goto LABEL_75;
            }
            // label LABEL_144:
            if (v37 != 0) {
                // goto LABEL_161;
            }
        }
        // label LABEL_252:
        v786 = 0;
        if (List.class == 0) {
            // goto LABEL_767;
        }
        v218 = v786 & 0xFFFFFFFF00000000;
        // label LABEL_254:
        v794 = v794;
        if (self.size == 0) {
            // goto LABEL_767;
        }
        if (v40 == 0) {
            // goto LABEL_321;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (((int)v786) >= ((int)(v40.size()))) {
            while (1) {
                v786 = (int)v797;
                if (v25 > 0) {
                    // goto LABEL_767;
                }
                if (((int)(++v283)) >= 0x100) {
        }
                // label LABEL_315:
                v220 = v218 + 1;
                v286 = v220 | (v218 & 0xFFFFFFFF00000000);
                if (0 != 0) {
                    v289 = 0 + 1;
                    if (v289 >= 0x100) {
                    }
                    v786 = v220;
                    // goto LABEL_254;
                    // goto LABEL_767;
                }
            }
        }
        if (self.get == 0) {
            // goto LABEL_767;
        }
        if (arg0[0] == 0) {
            // goto LABEL_321;
        }
        v786 = arg0[0].get(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (nB.class == 0) {
            // goto LABEL_767;
        }
        if ((v786 instanceof nB) == 0) {
            // goto LABEL_765;
        }
        if (Object.class == 0) {
            // goto LABEL_767;
        }
        v226 = env;
        if ((NativeSupport.raw(a1, (int)0, Object.class, 0)) == 0) {
            // goto LABEL_767;
        }
        if (nB.class == 0) {
            // goto LABEL_767;
        }
        if (self.S == 0) {
            // goto LABEL_767;
        }
        if (v786 == 0) {
            // label LABEL_321:
            // goto LABEL_765;
        }
        v786 = v786.S(NativeSupport.raw(a1, (int)0, Object.class, 0));
        if (NativeSupport.hasException()) {
            // goto LABEL_767;
        }
        if (((int)(NativeSupport.raw(94559, v788))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_767;
            }
            if (lookup == 0) {
                // goto LABEL_767;
            }
            v229 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (Class.class == 0) {
                // goto LABEL_767;
            }
            v231 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            v231[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_767;
            }
            v231[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_767;
            }
            v231[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_767;
            }
            v238 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_767;
            }
            if (self.findStatic == 0) {
                // goto LABEL_767;
            }
            v229.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            // goto LABEL_767;
            if (Class.class == 0) {
                // goto LABEL_767;
            }
            v243 = new Class[4];
            v243[0] = Object.class;
            if (Integer.class == 0) {
                // goto LABEL_767;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_767;
            }
            v243[1] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_767;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_767;
            }
            v243[2] = Long.TYPE;
            v243[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_767;
            }
            v255 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            v256 = new Object[3];
            v256[0] = v229;
            v256[1] = "\u00eb";
            v256[2] = v255;
            if (InternalUtil.class == 0) {
                // goto LABEL_767;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_767;
            }
            v788 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_767;
            }
            v788 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_767;
            }
            v262 = NewGlobalRef(v788);
            v788 = sub_46EF4360ED20(a1, 94559, v262);
        }
        v263 = new Object[4];
        v263[0] = v786;
        v267 = Integer.valueOf();
        v263[1] = v267;
        v272 = Long.valueOf();
        v263[2] = v272;
        v273 = Long.valueOf();
        v263[3] = v273;
        v277 = InternalUtil.invokeSpread();
        // goto LABEL_315;
        // label LABEL_767:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36993700  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x7, CallNonvirtualVoidMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x7, CallStaticVoidMethodA x3, CallVoidMethodA x1, ExceptionCheck x251, ExceptionClear x42, ExceptionOccurred x103, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x9, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x51, IsSameObject x2, NewGlobalRef x19, NewO
        return;
    }

    // native EA: 0x46ef369a2240  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void l(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, ExceptionCheck x163, ExceptionClear x14, ExceptionOccurred x31, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x14, IsSameObject x1, NewGlobalRef x15, NewObjectArray x60, NewStringUTF x30, PopLocalFrame x1, SetObjectArrayElement x194, Throw x6, ThrowNew x5
        return;
    }

    // native EA: 0x46ef369ac620  ((J)V)
    // lift confidence: medium
    private void lambda$show$0(long arg0) {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v44;
            long v51;
            long v53;
            long v59;
            long v63;
            long v66;

        if (((int)(NativeSupport.raw(94578, v63))) == 0) {
            v25 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v66 = v25.findStatic();
            v44 = new Class[2];
            v44[0] = Integer.TYPE;
            v44[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v53[2] = v51;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 94578, v59);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.B = v22;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef369ad0c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef369ad0d0  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7BA6;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (C06.g == 0) {
            // goto LABEL_206;
        }
        v158 = C06.g.get(v9);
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
        if (C06.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= C06.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(C06.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(C06.b, v40, 2);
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
        if (C06.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = C06.h.get(v158);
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
            if (((int)(NativeSupport.raw(94590, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 94590, v119);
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
            if (((int)(NativeSupport.raw(94592, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 94592, v125);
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
                        if (((int)(NativeSupport.raw(94596, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 94596, v155);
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
            if (C06.class == 0) {
                // goto LABEL_185;
            }
            if (C06.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (C06.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, C06.class, C06.h);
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
        if (C06.g == 0) {
            // goto LABEL_206;
        }
        v158 = C06.g.putIfAbsent(v9);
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

    // native EA: 0x46ef369af3c0  ((IJIIJ)I)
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

    // native EA: 0x46ef369af490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = C06.a(v73);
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

    // native EA: 0x46ef369b0090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C06.class == 0) {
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
        if (((int)(NativeSupport.raw(94601, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x300043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 94601, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(94602, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 94602, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(94603, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 94603, v86);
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

    // native EA: 0x46ef369b1300  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v199 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xDE1;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (C06.l == 0) {
            // goto LABEL_214;
        }
        v166 = C06.l.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (C06.k == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= C06.k.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(C06.k, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(C06.k, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (C06.o == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = C06.o.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(94605, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 94605, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(94608, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 94608, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(94613, v189))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x300043002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 94613, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (C06.class == 0) {
                // goto LABEL_193;
            }
            if (C06.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (C06.o == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, C06.class, C06.o);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (C06.l == 0) {
            // goto LABEL_214;
        }
        v166 = C06.l.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef369b37f0  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef369b38c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = C06.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef369b44c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C06.class == 0) {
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
        if (((int)(NativeSupport.raw(94604, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x300043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 94604, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(94606, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 94606, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(94607, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 94607, v86);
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

    // native EA: 0x46ef369b5730  ((JJ)I)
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
        if (C06.class == 0) {
            // goto LABEL_138;
        }
        if (C06.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C06.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C06.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C06.s[0] != 0) {
            // goto LABEL_7;
        }
        if (C06.class == 0) {
            // goto LABEL_138;
        }
        if (C06.r == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C06.r == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C06.r.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C06.r[0] != 0) && ((C06.r[0] instanceof String) != 0)) {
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
                    v62 = ((-16) + ((v5 >> 35) & 0x7F)) + ((((-16) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C06.r[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C06.r[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C06.r[0].toCharArray();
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
                        if (C06.class == 0) {
                            break;
                        }
                        if (C06.s == 0) {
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
                        if (C06.s == 0) {
                            // goto LABEL_135;
                        }
                        C06.s[(int)v6] = v50;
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

    // native EA: 0x46ef369b65f0  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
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
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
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
            long v127;
            long v129;
            long v138;
            long v140;
            long v142;
            long v144;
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
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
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
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            Object[] v464 = new Object[3];
            Object[] v467 = new Object[4];
            Object[] v470 = new Object[3];
            Object[] v472 = new Object[3];
            Object[] v474 = new Object[3];
            Object[] v476 = new Object[4];
            Object[] v478 = new Object[4];
            Object[] v480 = new Object[5];
            Object[] v483 = new Object[5];
            Object[] v486 = new Object[5];
            Object[] v489 = new Object[5];
            Object[] v492 = new Object[4];
            Object[] v494 = new Object[5];
            Object[] v496 = new Object[5];
            Object[] v498 = new Object[8];
            Object[] v501 = new Object[8];
            Object[] v504 = new Object[8];
            Object[] v507 = new Object[8];
            Object[] v510 = new Object[8];
            Object[] v513 = new Object[8];
            Object[] v516 = new Object[8];
            Object[] v519 = new Object[8];
            Object[] v522 = new Object[8];
            Object[] v525 = new Object[8];
            Object[] v528 = new Object[8];
            Object[] v531 = new Object[8];
            Object[] v534 = new Object[8];
            Object[] v537 = new Object[8];
            Object[] v540 = new Object[4];
            Object[] v541 = new Object[4];
            Object[] v542 = new Object[4];
            Object[] v543 = new Object[8];
            Object[] v545 = new Object[8];
            Object[] v547 = new Object[8];
            Object[] v549 = new Object[8];
            Object[] v551 = new Object[8];
            Object[] v553 = new Object[8];
            Object[] v555 = new Object[8];
            Object[] v557 = new Object[6];
            Object[] v558 = new Object[6];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[11];
            Object[] v566 = new Object[11];
            Object[] v568 = new Object[11];

        if (((int)(NativeSupport.raw(94609, v378))) != 0) {
            if (C06.r != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x80064007B004B);
            v378 = v43.intern();
            v45 = NewGlobalRef(v378);
            v378 = sub_46EF4360ED20(env, 94609, v45);
            if (C06.r != 0) {
                // label LABEL_7:
                C06.r[0] = v378;
                if (((int)(NativeSupport.raw(94610, v377))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v377 = v47.intern();
                    v49 = NewGlobalRef(v377);
                    v377 = sub_46EF4360ED20(env, 94610, v49);
                }
                C06.r[1] = v377;
                if (((int)(NativeSupport.raw(94611, v376))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x1F000D00410044);
                    v376 = v50.intern();
                    v52 = NewGlobalRef(v376);
                    v376 = sub_46EF4360ED20(env, 94611, v52);
                }
                C06.r[2] = v376;
                C06.r[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(94612, v375))) != 0) {
                    if (C06.s != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v375 = v53.intern();
                    v55 = NewGlobalRef(v375);
                    v375 = sub_46EF4360ED20(env, 94612, v55);
                    if (C06.s != 0) {
                        // label LABEL_23:
                        C06.s[3] = v375;
                        if (((int)(NativeSupport.raw(94616, v374))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x72005D005D0027);
                            v374 = v56.intern();
                            v58 = NewGlobalRef(v374);
                            v374 = sub_46EF4360ED20(env, 94616, v58);
                        }
                        C06.r[4] = v374;
                        if (((int)(NativeSupport.raw(94617, v373))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&3670109);
                            v373 = v59.intern();
                            v61 = NewGlobalRef(v373);
                            v373 = sub_46EF4360ED20(env, 94617, v61);
                        }
                        C06.r[5] = v373;
                        if (((int)(NativeSupport.raw(94618, v372))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v372 = v62.intern();
                            v64 = NewGlobalRef(v372);
                            v372 = sub_46EF4360ED20(env, 94618, v64);
                        }
                        C06.r[6] = v372;
                        if (((int)(NativeSupport.raw(94619, v371))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x53001400700056);
                            v371 = v65.intern();
                            v67 = NewGlobalRef(v371);
                            v371 = sub_46EF4360ED20(env, 94619, v67);
                        }
                        C06.r[7] = v371;
                        if (((int)(NativeSupport.raw(94620, v370))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x3F00180035000D);
                            v370 = v68.intern();
                            v70 = NewGlobalRef(v370);
                            v370 = sub_46EF4360ED20(env, 94620, v70);
                        }
                        C06.r[8] = v370;
                        if (((int)(NativeSupport.raw(94621, v369))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x3A000300100009);
                            v369 = v71.intern();
                            v73 = NewGlobalRef(v369);
                            v369 = sub_46EF4360ED20(env, 94621, v73);
                        }
                        C06.r[9] = v369;
                        C06.r[10] = Void.TYPE;
                        if (((int)(NativeSupport.raw(94622, v368))) != 0) {
                            if (C06.s != 0) {
                                // label LABEL_51:
                                C06.s[10] = v368;
                                if (((int)(NativeSupport.raw(94623, v367))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x5E006300390001);
                                    v367 = v77.intern();
                                    v79 = NewGlobalRef(v367);
                                    v367 = sub_46EF4360ED20(env, 94623, v79);
                                }
                                C06.r[11] = v367;
                                C06.r[12] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(94624, v366))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v366 = v39.intern();
                                    v41 = NewGlobalRef(v366);
                                    v366 = sub_46EF4360ED20(env, 94624, v41);
                                }
                                if (C06.s != 0) {
                                    C06.s[12] = v366;
                                    if (((int)(NativeSupport.raw(94625, v365))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x1F002100160011);
                                        v365 = v80.intern();
                                        v82 = NewGlobalRef(v365);
                                        v365 = sub_46EF4360ED20(env, 94625, v82);
                                    }
                                    C06.r[13] = v365;
                                    if (((int)(NativeSupport.raw(94626, v364))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x33007A006B0053);
                                        v364 = v84.intern();
                                        v86 = NewGlobalRef(v364);
                                        v364 = sub_46EF4360ED20(env, 94626, v86);
                                    }
                                    C06.r[14] = v364;
                                    if (((int)(NativeSupport.raw(94627, v363))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x5005E00100070);
                                        v363 = v88.intern();
                                        v90 = NewGlobalRef(v363);
                                        v363 = sub_46EF4360ED20(env, 94627, v90);
                                    }
                                    C06.r[15] = v363;
                                    if (((int)(NativeSupport.raw(94628, v362))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(stack);
                                        v362 = v92.intern();
                                        v94 = NewGlobalRef(v362);
                                        v362 = sub_46EF4360ED20(env, 94628, v94);
                                    }
                                    C06.r[16] = v362;
                                    if (((int)(NativeSupport.raw(94629, v361))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x5B0053002A005C);
                                        v361 = v96.intern();
                                        v98 = NewGlobalRef(v361);
                                        v361 = sub_46EF4360ED20(env, 94629, v98);
                                    }
                                    C06.r[17] = v361;
                                    if (((int)(NativeSupport.raw(94630, v360))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x180001001F0014);
                                        v360 = v100.intern();
                                        v102 = NewGlobalRef(v360);
                                        v360 = sub_46EF4360ED20(env, 94630, v102);
                                    }
                                    C06.r[18] = v360;
                                    if (((int)(NativeSupport.raw(94631, v359))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x14001B00390044);
                                        v359 = v104.intern();
                                        v106 = NewGlobalRef(v359);
                                        v359 = sub_46EF4360ED20(env, 94631, v106);
                                    }
                                    C06.r[19] = v359;
                                    if (((int)(NativeSupport.raw(94632, v358))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x61006C00070012);
                                        v358 = v108.intern();
                                        v110 = NewGlobalRef(v358);
                                        v358 = sub_46EF4360ED20(env, 94632, v110);
                                    }
                                    C06.r[20] = v358;
                                    if (((int)(NativeSupport.raw(94633, v357))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x10005004E0029);
                                        v357 = v112.intern();
                                        v114 = NewGlobalRef(v357);
                                        v357 = sub_46EF4360ED20(env, 94633, v114);
                                    }
                                    C06.r[21] = v357;
                                    if (((int)(NativeSupport.raw(94635, v356))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x20007300540046);
                                        v356 = v116.intern();
                                        v118 = NewGlobalRef(v356);
                                        v356 = sub_46EF4360ED20(env, 94635, v118);
                                    }
                                    C06.r[22] = v356;
                                    C06.r[23] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(94637, v355))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v127 = NativeSupport.newString(stack);
                                        v355 = v127.intern();
                                        v129 = NewGlobalRef(v355);
                                        v355 = sub_46EF4360ED20(env, 94637, v129);
                                    }
                                    if (C06.s != 0) {
                                        C06.s[23] = v355;
                                        C06.r[24] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(94639, v354))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v138 = NativeSupport.newString(stack);
                                            v354 = v138.intern();
                                            v140 = NewGlobalRef(v354);
                                            v354 = sub_46EF4360ED20(env, 94639, v140);
                                        }
                                        if (C06.s != 0) {
                                            C06.s[24] = v354;
                                            if (((int)(NativeSupport.raw(94640, v353))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v142 = NativeSupport.newString(stack);
                                                v353 = v142.intern();
                                                v144 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 94640, v144);
                                            }
                                            C06.r[25] = v353;
                                            C06.r[26] = Long.TYPE;
                                            if (((int)(NativeSupport.raw(94641, v352))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v153 = NativeSupport.newString(stack);
                                                v352 = v153.intern();
                                                v155 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 94641, v155);
                                            }
                                            if (C06.s != 0) {
                                                C06.s[26] = v352;
                                                if (((int)(NativeSupport.raw(94642, v351))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v157 = NativeSupport.newString(&0x4C003B004E002C);
                                                    v351 = v157.intern();
                                                    v159 = NewGlobalRef(v351);
                                                    v351 = sub_46EF4360ED20(env, 94642, v159);
                                                }
                                                C06.r[27] = v351;
                                                if (((int)(NativeSupport.raw(94643, v350))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v161 = NativeSupport.newString(stack);
                                                    v350 = v161.intern();
                                                    v163 = NewGlobalRef(v350);
                                                    v350 = sub_46EF4360ED20(env, 94643, v163);
                                                }
                                                C06.r[28] = v350;
                                                if (((int)(NativeSupport.raw(94644, v349))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v165 = NativeSupport.newString(stack);
                                                    v349 = v165.intern();
                                                    v167 = NewGlobalRef(v349);
                                                    v349 = sub_46EF4360ED20(env, 94644, v167);
                                                }
                                                C06.r[29] = v349;
                                                if (((int)(NativeSupport.raw(94647, v348))) != 0) {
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
                                                    v169 = NativeSupport.newString(stack);
                                                    v348 = v169.intern();
                                                    v171 = NewGlobalRef(v348);
                                                    v348 = sub_46EF4360ED20(env, 94647, v171);
                                                }
                                                C06.r[30] = v348;
                                                if (((int)(NativeSupport.raw(94649, v347))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v173 = NativeSupport.newString(stack);
                                                    v347 = v173.intern();
                                                    v175 = NewGlobalRef(v347);
                                                    v347 = sub_46EF4360ED20(env, 94649, v175);
                                                }
                                                C06.r[31] = v347;
                                                if (((int)(NativeSupport.raw(94650, v346))) != 0) {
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
                                                    v177 = NativeSupport.newString(stack);
                                                    v346 = v177.intern();
                                                    v179 = NewGlobalRef(v346);
                                                    v346 = sub_46EF4360ED20(env, 94650, v179);
                                                }
                                                C06.r[32] = v346;
                                                if (((int)(NativeSupport.raw(94651, v345))) != 0) {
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
                                                    v181 = NativeSupport.newString(stack);
                                                    v345 = v181.intern();
                                                    v183 = NewGlobalRef(v345);
                                                    v345 = sub_46EF4360ED20(env, 94651, v183);
                                                }
                                                C06.r[33] = v345;
                                                if (((int)(NativeSupport.raw(94652, v344))) != 0) {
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
                                                    v185 = NativeSupport.newString(stack);
                                                    v344 = v185.intern();
                                                    v187 = NewGlobalRef(v344);
                                                    v344 = sub_46EF4360ED20(env, 94652, v187);
                                                }
                                                C06.r[34] = v344;
                                                if (((int)(NativeSupport.raw(94653, v343))) != 0) {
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
                                                    v189 = NativeSupport.newString(stack);
                                                    v343 = v189.intern();
                                                    v191 = NewGlobalRef(v343);
                                                    v343 = sub_46EF4360ED20(env, 94653, v191);
                                                }
                                                C06.r[35] = v343;
                                                if (((int)(NativeSupport.raw(94655, v342))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v193 = NativeSupport.newString(stack);
                                                    v342 = v193.intern();
                                                    v195 = NewGlobalRef(v342);
                                                    v342 = sub_46EF4360ED20(env, 94655, v195);
                                                }
                                                C06.r[36] = v342;
                                                if (((int)(NativeSupport.raw(94657, v341))) != 0) {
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
                                                    v197 = NativeSupport.newString(stack);
                                                    v341 = v197.intern();
                                                    v199 = NewGlobalRef(v341);
                                                    v341 = sub_46EF4360ED20(env, 94657, v199);
                                                }
                                                C06.r[37] = v341;
                                                if (((int)(NativeSupport.raw(94658, v340))) != 0) {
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
                                                    v201 = NativeSupport.newString(stack);
                                                    v340 = v201.intern();
                                                    v203 = NewGlobalRef(v340);
                                                    v340 = sub_46EF4360ED20(env, 94658, v203);
                                                }
                                                C06.r[38] = v340;
                                                if (((int)(NativeSupport.raw(94661, v339))) != 0) {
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
                                                    v205 = NativeSupport.newString(stack);
                                                    v339 = v205.intern();
                                                    v207 = NewGlobalRef(v339);
                                                    v339 = sub_46EF4360ED20(env, 94661, v207);
                                                }
                                                C06.r[39] = v339;
                                                if (((int)(NativeSupport.raw(94664, v338))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v209 = NativeSupport.newString(stack);
                                                    v338 = v209.intern();
                                                    v211 = NewGlobalRef(v338);
                                                    v338 = sub_46EF4360ED20(env, 94664, v211);
                                                }
                                                C06.r[40] = v338;
                                                if (((int)(NativeSupport.raw(94667, v337))) != 0) {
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
                                                    v213 = NativeSupport.newString(stack);
                                                    v337 = v213.intern();
                                                    v215 = NewGlobalRef(v337);
                                                    v337 = sub_46EF4360ED20(env, 94667, v215);
                                                }
                                                C06.r[41] = v337;
                                                if (((int)(NativeSupport.raw(94668, v336))) != 0) {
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
                                                    v217 = NativeSupport.newString(stack);
                                                    v336 = v217.intern();
                                                    v219 = NewGlobalRef(v336);
                                                    v336 = sub_46EF4360ED20(env, 94668, v219);
                                                }
                                                C06.r[42] = v336;
                                                if (((int)(NativeSupport.raw(94669, v335))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v221 = NativeSupport.newString(stack);
                                                    v335 = v221.intern();
                                                    v223 = NewGlobalRef(v335);
                                                    v335 = sub_46EF4360ED20(env, 94669, v223);
                                                }
                                                C06.r[43] = v335;
                                                if (((int)(NativeSupport.raw(94671, v334))) != 0) {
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
                                                    v225 = NativeSupport.newString(stack);
                                                    v334 = v225.intern();
                                                    v227 = NewGlobalRef(v334);
                                                    v334 = sub_46EF4360ED20(env, 94671, v227);
                                                }
                                                C06.r[44] = v334;
                                                if (((int)(NativeSupport.raw(94674, v333))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v229 = NativeSupport.newString(stack);
                                                    v333 = v229.intern();
                                                    v231 = NewGlobalRef(v333);
                                                    v333 = sub_46EF4360ED20(env, 94674, v231);
                                                }
                                                C06.r[45] = v333;
                                                if (((int)(NativeSupport.raw(94676, v332))) != 0) {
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
                                                    v233 = NativeSupport.newString(stack);
                                                    v332 = v233.intern();
                                                    v235 = NewGlobalRef(v332);
                                                    v332 = sub_46EF4360ED20(env, 94676, v235);
                                                }
                                                C06.r[46] = v332;
                                                if (((int)(NativeSupport.raw(94677, v331))) != 0) {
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
                                                    v237 = NativeSupport.newString(stack);
                                                    v331 = v237.intern();
                                                    v239 = NewGlobalRef(v331);
                                                    v331 = sub_46EF4360ED20(env, 94677, v239);
                                                }
                                                C06.r[47] = v331;
                                                if (((int)(NativeSupport.raw(94679, v330))) != 0) {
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
                                                    v330 = v241.intern();
                                                    v243 = NewGlobalRef(v330);
                                                    v330 = sub_46EF4360ED20(env, 94679, v243);
                                                }
                                                C06.r[48] = v330;
                                                if (((int)(NativeSupport.raw(94681, v329))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v245 = NativeSupport.newString(stack);
                                                    v329 = v245.intern();
                                                    v247 = NewGlobalRef(v329);
                                                    v329 = sub_46EF4360ED20(env, 94681, v247);
                                                }
                                                C06.r[49] = v329;
                                                if (((int)(NativeSupport.raw(94684, v328))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v249 = NativeSupport.newString(stack);
                                                    v328 = v249.intern();
                                                    v251 = NewGlobalRef(v328);
                                                    v328 = sub_46EF4360ED20(env, 94684, v251);
                                                }
                                                C06.r[50] = v328;
                                                if (((int)(NativeSupport.raw(94686, v327))) != 0) {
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
                                                    v327 = v253.intern();
                                                    v255 = NewGlobalRef(v327);
                                                    v327 = sub_46EF4360ED20(env, 94686, v255);
                                                }
                                                C06.r[51] = v327;
                                                if (((int)(NativeSupport.raw(94689, v326))) != 0) {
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
                                                    v257 = NativeSupport.newString(stack);
                                                    v326 = v257.intern();
                                                    v259 = NewGlobalRef(v326);
                                                    v326 = sub_46EF4360ED20(env, 94689, v259);
                                                }
                                                C06.r[52] = v326;
                                                if (((int)(NativeSupport.raw(94691, v325))) != 0) {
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
                                                    v261 = NativeSupport.newString(stack);
                                                    v325 = v261.intern();
                                                    v263 = NewGlobalRef(v325);
                                                    v325 = sub_46EF4360ED20(env, 94691, v263);
                                                }
                                                C06.r[53] = v325;
                                                if (((int)(NativeSupport.raw(94694, v324))) != 0) {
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
                                                    v265 = NativeSupport.newString(stack);
                                                    v324 = v265.intern();
                                                    v267 = NewGlobalRef(v324);
                                                    v324 = sub_46EF4360ED20(env, 94694, v267);
                                                }
                                                C06.r[54] = v324;
                                                if (((int)(NativeSupport.raw(94696, v323))) != 0) {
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
                                                    v269 = NativeSupport.newString(stack);
                                                    v323 = v269.intern();
                                                    v271 = NewGlobalRef(v323);
                                                    v323 = sub_46EF4360ED20(env, 94696, v271);
                                                }
                                                C06.r[55] = v323;
                                                if (((int)(NativeSupport.raw(94700, v322))) != 0) {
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
                                                    v273 = NativeSupport.newString(stack);
                                                    v322 = v273.intern();
                                                    v275 = NewGlobalRef(v322);
                                                    v322 = sub_46EF4360ED20(env, 94700, v275);
                                                }
                                                C06.r[56] = v322;
                                                if (((int)(NativeSupport.raw(94703, v321))) != 0) {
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
                                                    v277 = NativeSupport.newString(stack);
                                                    v321 = v277.intern();
                                                    v279 = NewGlobalRef(v321);
                                                    v321 = sub_46EF4360ED20(env, 94703, v279);
                                                }
                                                C06.r[57] = v321;
                                                if (((int)(NativeSupport.raw(94705, v320))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v281 = NativeSupport.newString(stack);
                                                    v320 = v281.intern();
                                                    v283 = NewGlobalRef(v320);
                                                    v320 = sub_46EF4360ED20(env, 94705, v283);
                                                }
                                                C06.r[58] = v320;
                                                if (((int)(NativeSupport.raw(94707, v319))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v285 = NativeSupport.newString(stack);
                                                    v319 = v285.intern();
                                                    v287 = NewGlobalRef(v319);
                                                    v319 = sub_46EF4360ED20(env, 94707, v287);
                                                }
                                                C06.r[59] = v319;
                                                if (((int)(NativeSupport.raw(94709, v318))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v289 = NativeSupport.newString(stack);
                                                    v318 = v289.intern();
                                                    v291 = NewGlobalRef(v318);
                                                    v318 = sub_46EF4360ED20(env, 94709, v291);
                                                }
                                                C06.r[60] = v318;
                                                if (((int)(NativeSupport.raw(94711, v317))) != 0) {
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
                                                    v293 = NativeSupport.newString(stack);
                                                    v317 = v293.intern();
                                                    v295 = NewGlobalRef(v317);
                                                    v317 = sub_46EF4360ED20(env, 94711, v295);
                                                }
                                                C06.r[61] = v317;
                                                if (((int)(NativeSupport.raw(94713, v316))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v297 = NativeSupport.newString(stack);
                                                    v316 = v297.intern();
                                                    v299 = NewGlobalRef(v316);
                                                    v316 = sub_46EF4360ED20(env, 94713, v299);
                                                }
                                                C06.r[62] = v316;
                                                if (((int)(NativeSupport.raw(94714, v315))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v301 = NativeSupport.newString(stack);
                                                    v315 = v301.intern();
                                                    v303 = NewGlobalRef(v315);
                                                    v315 = sub_46EF4360ED20(env, 94714, v303);
                                                }
                                                C06.r[63] = v315;
                                                if (((int)(NativeSupport.raw(94716, v314))) != 0) {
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
                                                    v305 = NativeSupport.newString(stack);
                                                    v314 = v305.intern();
                                                    v307 = NewGlobalRef(v314);
                                                    v314 = sub_46EF4360ED20(env, 94716, v307);
                                                }
                                                C06.r[64] = v314;
                                                if (((int)(NativeSupport.raw(94719, v313))) != 0) {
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
                                                    v309 = NativeSupport.newString(stack);
                                                    v313 = v309.intern();
                                                    v311 = NewGlobalRef(v313);
                                                    v313 = sub_46EF4360ED20(env, 94719, v311);
                                                }
                                                C06.r[65] = v313;
                                                return;
                                            }
        }
        }
        }
                                // label LABEL_251:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v368 = v74.intern();
                            v76 = NewGlobalRef(v368);
                            v368 = sub_46EF4360ED20(env, 94622, v76);
                            if (C06.s != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_251;
                    }
                }
                // goto LABEL_251;
            }
        }
        // goto LABEL_251;
    }

    // native EA: 0x46ef369bda30  ((JJ)Ljava/lang/Class;)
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

        v53 = C06.a(arg0);
        v54 = v53;
        if (C06.r == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C06.r.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C06.r[0] == 0) || (v15 = C06.r[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C06.r[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C06.class == 0) {
            // goto LABEL_41;
        }
        if (C06.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C06.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C06.class, C06.s);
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
        if (C06.class == 0) {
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
        if (C06.class == 0) {
            // goto LABEL_41;
        }
        if (C06.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C06.class, C06.r);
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

    // native EA: 0x46ef369be210  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef369be690  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        v30 = C06.a(arg0);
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
                if (C06.class == 0) {
                    // goto LABEL_4;
                }
                if (C06.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C06.b(v30);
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

    // native EA: 0x46ef369bea70  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        v150 = C06.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C06.r == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C06.r == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C06.r.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C06.r[0] != 0) {
            v16 = C06.r[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C06.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C06.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C06.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C06.s[0] != 0) {
                        v150 = C06.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C06.s[0] != 0) {
                            v150 = C06.s[0].substring(v151);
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
                            if (C06.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C06.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C06.b(v150);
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
                            if (C06.s[0] != 0) {
                                v150 = C06.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C06.s[0] != 0) {
                                    v150 = C06.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C06.s[0] != 0) {
                                        v150 = C06.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C06.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C06.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C06.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C06.r == 0) {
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
                                                if (C06.r == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C06.r[(int)v151] = v124;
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
                                                        if (C06.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C06.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C06.b(v150);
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
                                            if (C06.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C06.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94614, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 94614, v94);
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
                                                if (((int)(NativeSupport.raw(94615, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 94615, v148);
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
                                            if (C06.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C06.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C06.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C06.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C06.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C06.b(&0x67D917ACAFAC1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C06.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C06.class == 0) {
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
        v108 = C06.r[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C06.r[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C06.r[0].getKey();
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

    // native EA: 0x46ef369c0a50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef369c11d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        v37 = C06.a(arg0);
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
                if (C06.class == 0) {
                    // goto LABEL_4;
                }
                if (C06.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C06.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef369c1630  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x21) || (, !(_bittest64(&0x202004001, (int)(v139 - 65))))) {
            if (C06.class == 0) {
                // goto LABEL_18;
            }
            if (C06.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (C06.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, C06.class, C06.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (C06.r == 0) {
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
            v139 = NativeSupport.raw(a1, C06.class, C06.r);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (C06.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, C06.class, C06.a, arg4);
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
                                if (v139 == 243) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 235) {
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
        if (C06.class == 0) {
            // goto LABEL_18;
        }
        if (C06.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C06.class, C06.c, arg4);
        v20 = env;
        if (C06.r == 0) {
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
        v139 = NativeSupport.raw(a1, C06.class, C06.r);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (C06.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, C06.class, C06.a, arg4);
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
                            case 'b':
                                // [stmt char_literal] 'b'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'Z':
                                // [stmt char_literal] 'Z'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'O':
                                // [stmt char_literal] 'O'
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
        if (((int)(NativeSupport.raw(94645, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 94645, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(94646, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 94646, v111);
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
        if (((int)(NativeSupport.raw(94648, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 94648, v114);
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

    // native EA: 0x46ef369c3440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C06.a(arg0);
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

    // native EA: 0x46ef369c3ac0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C06.class == 0) {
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
        if (C06.class == 0) {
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
        if (((int)(NativeSupport.raw(94634, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 94634, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(94636, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 94636, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(94638, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 94638, v79);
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
            super.<init>(v86, C06.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef369c4c80  (()V)
    // lift confidence: low
    private static void _06b11faf85e5b48822d3953c8c12f396() {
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
            long v86;
            long v87;
            long v89;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            int v110;
            int v118;
            int v123;
            int v125;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            long v138;
            int v139;
            int v141;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v158;
            int v159;
            long v160;
            int v161;
            long v168;
            int v173;
            long v174;
            long v176;
            long v179;
            long v180;
            long v182;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            int v202;
            int v204;
            long v210;
            long v217;
            long v222;
            long v223;
            long v225;
            long v230;
            long v231;
            long v233;
            long v237;
            long v240;
            int v241;
            int v242;
            int v252;
            long v265;
            long v270;
            long v272;
            long v273;
            long v275;
            int v282;
            long v285;
            long v286;
            long v288;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            int v312;
            int v314;
            long v316;
            int v317;
            long v319;
            int v320;
            long v322;
            int v323;
            long v325;
            int v326;
            int v328;
            int v332;
            long v333;
            int v334;
            long v335;
            int v336;
            long v337;
            int v338;
            long v339;
            int v340;
            long v341;
            int v342;
            long v343;
            int v344;
            long v345;
            int v346;
            long v347;
            int v355;
            int v362;
            int v365;
            long v374;
            long v384;
            long v386;
            int v398;
            long v400;
            long v401;
            long v403;
            long v405;
            long v407;
            long v415;
            long v421;
            long v424;
            long v430;
            long v435;
            long v444;
            long v446;
            int v458;
            long v460;
            long v461;
            long v463;
            long v465;
            long v467;
            long v475;
            long v481;
            long v484;
            long v490;
            long v494;
            long v502;
            int v514;
            long v516;
            long v518;
            long v520;
            long v522;
            long v530;
            long v536;
            long v540;
            long v544;
            long v549;
            long v555;
            long v557;
            long v558;
            long v560;
            long v561;
            long v563;
            long v568;
            long v569;
            long v570;
            long v571;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v581;
            long v602;
            long v603;
            long v604;
            long v605;
            long v606;
            long v607;
            long v608;
            long v609;
            long v610;
            long v611;
            long v612;
            long v613;
            long v614;
            int v666;
            int v679;
            Object[] v680 = new Object[2];
            Object[] v682 = new Object[2];
            Object[] v684 = new Object[2];
            Object[] v686 = new Object[4];
            Object[] v688 = new Object[4];
            Object[] v690 = new Object[4];
            Object[] v691 = new Object[4];
            Object[] v692 = new Object[37];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v568 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v568 == 0) {
            // goto LABEL_550;
        }
        v568 = v568.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.DI == 0) {
            // goto LABEL_4;
        }
        v568 = odd.DI(v568);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        C06.a = v568;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v568 = 66;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v568 = new Object[(int)v568];
        if (v568 == 0) {
            // goto LABEL_4;
        }
        if (C06.r == 0) {
            // goto LABEL_4;
        }
        C06.r = v568;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v568 = 66;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v568 = new String[(int)v568];
        if (v568 == 0) {
            // goto LABEL_4;
        }
        if (C06.s == 0) {
            // goto LABEL_4;
        }
        C06.s = v568;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        C06.a();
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
        v570.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_550;
        }
        super.<init>(v570);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C06.class == 0) {
            // goto LABEL_4;
        }
        if (C06.h == 0) {
            // goto LABEL_4;
        }
        C06.h = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C06.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = C06.a ^ 0x26700DD18448;
        if (((int)(NativeSupport.raw(94660, v614))) != 0) {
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
            v614 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v614);
            v31 = sub_46EF4360ED20(a1, 94660, v51);
        }
        v568 = Cipher.getInstance(v31);
        v569 = (int)(((int)(v568 >>> 32)) >>> 32);
        v569 = 2;
        if (((int)(NativeSupport.raw(94662, v613))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v613 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v613);
            v36 = sub_46EF4360ED20(a1, 94662, v54);
        }
        v570.m256i_i64[0] = v36;
        v570.m256i_i64[0] = SecretKeyFactory.getInstance(v570);
        v570.m256i_i32[2] = 8;
        v40 = new byte[8];
        v570.m256i_i64[1] = v40;
        if (v40 != 0) {
            v570.m256i_i64[2] = v40;
            v570.m256i_i32[6] = 0;
            v42 = HIBYTE(C06.a);
            v571 = (int)(((int)(v42 >>> 32)) >>> 32);
            v578 = (byte)v42;
            v571 = (byte)v42;
            if ((v570.m256i_i32[6] >= v40.length) || (v570.m256i_i32[6] < 0)) {
                // label LABEL_378:
                // goto LABEL_551;
            }
            NativeSupport.setByteArrayRegion(v40, v570.m256i_u32[6], 1, v571);
            while (1) {
                v570.m256i_i64[2] = v570.m256i_i64[1];
                v570.m256i_i32[6] = 1;
                v571 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v570.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v570.m256i_i64[1].length;
                if ((v570.m256i_i32[6] >= v59) || (v570.m256i_i32[6] < 0)) {
                    // goto LABEL_378;
                }
                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                if (0 >= 0xFF) {
                    v679 = *v570.m256i_i8;
                    *v570.m256i_i8 = v679;
                } else {
                    v56 = 0 + 1;
                }
                v570.m256i_i32[4] = ++v46;
                v570.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v570.m256i_i64[2] = new DESKeySpec();
                    if (v570.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v570.m256i_u64[2]) = *(v570.m256i_u64[1]);
                    v570.m256i_i64[1] = v570.m256i_i64[3];
                    v570.m256i_i64[2] = v570.m256i_i64[3];
                    v570.m256i_i64[3] = v570.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v570.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v570.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v570.m256i_i64[0] == 0) {
                        break;
                    }
                    v570.m256i_i64[0] = v570.m256i_i64[0].generateSecret(v570.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v66 = new IvParameterSpec();
                    v570.m256i_i64[1] = v66;
                    if (v66 == 0) {
                        // goto LABEL_4;
                    }
                    v570.m256i_i64[2] = v66;
                    v570.m256i_i32[6] = 8;
                    v570.m256i_i64[3] = new byte[8];
                    if (v570.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v570.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v570.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v568 == 0) {
                        break;
                    }
                    v568.init(v569);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v568 = 16;
                    v71 = new long[16];
                    if (v71 == 0) {
                        // goto LABEL_4;
                    }
                    v568 = 0;
                    if (((int)(NativeSupport.raw(94665, v612))) != 0) {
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
                        v74 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v612 = v74.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v76 = NewGlobalRef(v612);
                        v73 = sub_46EF4360ED20(a1, 94665, v76);
                    }
                    v568 = sub_46EF4360F510(a1, v73);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v569 = 0;
                    v570.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v574 = v568;
                    v577 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v73 == 0) {
                        break;
                    }
                    v568 = v73.substring(v569);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(94670, v611))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v87 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v611 = v87.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v89 = NewGlobalRef(v611);
                        v86 = sub_46EF4360ED20(a1, 94670, v89);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v568 != 0) {
                        v568 = v568.getBytes(v86);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v569 = 0;
                        v570.m256i_i64[0] = v568;
                        v570.m256i_i32[2] = 0;
                        if (v568 != 0) {
                            if ((v570.m256i_i32[2] < v568.length) && (v570.m256i_i32[2] >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v568, 0);
                                v570.m256i_i32[0] = *(v93 + v570.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v568, v93, 2);
                                v570.m256i_i64[0] = ((long)v570.m256i_u32[0]) << 56;
                                v570.m256i_i64[1] = v568;
                                v570.m256i_i32[4] = 1;
                                if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v568, 0);
                                    v570.m256i_i32[2] = *(v95 + v570.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v568, v95, 2);
                                    v570.m256i_i64[2] = 2;
                                    v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 48;
                                    v570.m256i_i64[1] = v568;
                                    if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v568, 0);
                                        v570.m256i_i32[2] = *(v97 + v570.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v568, v97, 2);
                                        v570.m256i_i64[2] = 3;
                                        v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 40;
                                        v570.m256i_i64[1] = v568;
                                        if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v568, 0);
                                            v570.m256i_i32[2] = *(v99 + v570.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v568, v99, 2);
                                            v570.m256i_i64[2] = 4;
                                            v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 32;
                                            v570.m256i_i64[1] = v568;
                                            if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v568, 0);
                                                v570.m256i_i32[2] = *(v101 + v570.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v568, v101, 2);
                                                v570.m256i_i64[2] = 5;
                                                v570.m256i_i64[0] = (int)(v570.m256i_i32[2] << 24);
                                                v570.m256i_i64[1] = v568;
                                                if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v568, 0);
                                                    v570.m256i_i32[2] = *(v103 + v570.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v568, v103, 2);
                                                    v570.m256i_i64[2] = 6;
                                                    v570.m256i_i64[0] = v570.m256i_u8[8] << 16;
                                                    v570.m256i_i64[1] = v568;
                                                    if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                                        v105 = GetPrimitiveArrayCritical(v568, 0);
                                                        v570.m256i_i32[2] = *(v105 + v570.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v568, v105, 2);
                                                        v570.m256i_i64[2] = 7;
                                                        v570.m256i_i64[0] = (int)(v570.m256i_i16[4] << 8);
                                                        v570.m256i_i64[1] = v568;
                                                        if ((v570.m256i_i32[4] < v568.length) && (v570.m256i_i32[4] >= 0)) {
                                                            v107 = GetPrimitiveArrayCritical(v568, 0);
                                                            v570.m256i_i32[2] = *(v107 + v570.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v568, v107, 2);
                                                            v570.m256i_i64[0] = v570.m256i_u8[8];
                                                            v570.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v570.m256i_u64[1]) = *v570.m256i_i8;
                                                            v570.m256i_i64[0] = v570.m256i_i64[2];
                                                            v570.m256i_i32[2] = 8;
                                                            v109 = new byte[8];
                                                            v570.m256i_i64[1] = v109;
                                                            if (v109 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v110 = 0 + 1;
                                                            while (1) {
                                                                v577 = v574;
                                                                v581 = v56;
                                                                v603 = v110;
                                                                v570.m256i_i64[2] = v109;
                                                                v570.m256i_i32[6] = 0;
                                                                v571 = (int)(SHIBYTE(v570.m256i_i64[1]));
                                                                v123 = jni_558(a1);
                                                                if (v570.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v109, v570.m256i_u32[6], 1, v571);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 1;
                                                                v571 = (int)(SBYTE6(v570.m256i_i64[1]));
                                                                v125 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 2;
                                                                v571 = (int)(SBYTE5(v570.m256i_i64[1]));
                                                                v127 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v127) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 3;
                                                                v129 = (int)(v570.m256i_i64[1] >>> 32);
                                                                v129 = SBYTE4(v570.m256i_i64[1]);
                                                                v130 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v130) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v129);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 4;
                                                                v132 = v570.m256i_i64[1] >> 24;
                                                                v132 = SBYTE3(v570.m256i_i64[1]);
                                                                v133 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v133) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v132);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 5;
                                                                v135 = v570.m256i_i64[1] >> 16;
                                                                v135 = SBYTE2(v570.m256i_i64[1]);
                                                                v136 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v136) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v135);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 6;
                                                                v138 = v570.m256i_i64[1] >> 8;
                                                                v138 = SBYTE1(v570.m256i_i64[1]);
                                                                v139 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v139) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v138);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 7;
                                                                v571 = (int)(((int)(v570.m256i_i64[1] >>> 32)) >>> 32);
                                                                v571 = (byte)v570.m256i_i64[1];
                                                                v141 = v570.m256i_i64[1].length;
                                                                if ((v570.m256i_i32[6] >= v141) || (v570.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                v570.m256i_i64[1] = v568;
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v570.m256i_i64[1] == 0) {
                                                                    // goto LABEL_550;
                                                                }
                                                                v570.m256i_i64[1] = v570.m256i_i64[1].doFinal(v570.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v570.m256i_i32[4] = 0;
                                                                if (v570.m256i_i64[1] == 0) {
                                                                    // goto LABEL_550;
                                                                }
                                                                v145 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[4] >= v145) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[2] = *(v146 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v146, 2);
                                                                v570.m256i_i64[1] = ((long)v570.m256i_u32[2]) << 56;
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v570.m256i_i32[6] = 1;
                                                                v147 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v148 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v148, 2);
                                                                v570.m256i_i64[3] = 2;
                                                                v570.m256i_i64[1] = ((long)v570.m256i_u8[16]) << 48;
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v149 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v150 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v150, 2);
                                                                v570.m256i_i64[3] = 3;
                                                                v570.m256i_i64[1] = ((long)v570.m256i_u8[16]) << 40;
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v151 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v152 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v152, 2);
                                                                v570.m256i_i64[3] = 4;
                                                                v570.m256i_i64[1] = ((long)v570.m256i_u8[16]) << 32;
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v153 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v154 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v154, 2);
                                                                v570.m256i_i64[3] = 5;
                                                                v570.m256i_i64[1] = (int)(v570.m256i_i32[4] << 24);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v155 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v155) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v156 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v156, 2);
                                                                v570.m256i_i64[3] = 6;
                                                                v570.m256i_i64[1] = v570.m256i_u8[16] << 16;
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v157 = v570.m256i_i64[1].length;
                                                                if (v570.m256i_i32[6] >= v157) {
                                                                    break;
                                                                }
                                                                if (v570.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v158 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v158 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v158, 2);
                                                                v570.m256i_i64[3] = 7;
                                                                v570.m256i_i64[1] = (int)(v570.m256i_i16[8] << 8);
                                                                v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                v159 = v570.m256i_i64[1].length;
                                                                if ((v570.m256i_i32[6] >= v159) || (v570.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v160 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                v570.m256i_i32[4] = *(v160 + v570.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v160, 2);
                                                                v570.m256i_i64[3] = 255;
                                                                v570.m256i_i64[1] = v570.m256i_u8[16];
                                                                *(v570.m256i_u64[1]) = *v570.m256i_i8;
                                                                v570.m256i_i64[0] = v570.m256i_i64[2];
                                                                if (((int)v581) >= 0xFF) {
                                                                } else {
                                                                    v161 = v581 + 1;
                                                                }
                                                                v575 = v161;
                                                                if (v570.m256i_i32[2] != 0) {
                                                                    if (v71 == 0) {
                                                                        // goto LABEL_550;
                                                                    }
                                                                    if ((((int)v569) >= v71.length) || (((int)v569) < 0)) {
                                                                        // goto LABEL_378;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v569, 1, v570.m256i_i64[0]);
                                                                    v568 = v577;
                                                                    v569 = v577;
                                                                    if (v577 < ((int)v577)) {
                                                                        if (((int)v575) == 255) {
                                                                        } else {
                                                                            v202 = v575 + 1;
                                                                        }
                                                                        v569 = v577;
                                                                        v204 = v577 + 8;
                                                                        v570.m256i_i32[0] = v204;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(94672, v610))) != 0) {
                                                                    } else {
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
                                                                        v610 = v174.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v176 = NewGlobalRef(v610);
                                                                        v168 = sub_46EF4360ED20(a1, 94672, v176);
                                                                    }
                                                                    v568 = sub_46EF4360F510(a1, v168);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v568 == 0) {
                                                                        // goto LABEL_550;
                                                                    }
                                                                    if ((((int)v168) >= v568.length) || (((int)v168) < 0)) {
                                                                        // goto LABEL_378;
                                                                    }
                                                                    SetLongArrayRegion(v71, (int)v168, 1, v570.m256i_i64[0]);
                                                                    v568 = v577;
                                                                    v569 = v577;
                                                                    if (v577 >= ((int)v577)) {
                                                                        if (C06.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (C06.b == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        C06.b = v71;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v210 = new ConcurrentHashMap();
                                                                        if (v210 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v210 == 0) {
                                                                            // goto LABEL_550;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (C06.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (C06.g == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        C06.g = v210;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (HashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v217 = new HashMap();
                                                                        if (v217 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v570.m256i_i32[0] = 13;
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v217 == 0) {
                                                                            // goto LABEL_550;
                                                                        }
                                                                        super.<init>(v570);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (C06.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (C06.o == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        C06.o = v217;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(94680, v608))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v223 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v608 = v223.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v225 = NewGlobalRef(v608);
                                                                            v222 = sub_46EF4360ED20(a1, 94680, v225);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v568 = Cipher.getInstance(v222);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v569 = (int)(((int)(v568 >>> 32)) >>> 32);
                                                                        v569 = 2;
                                                                        if (((int)(NativeSupport.raw(94682, v607))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v231 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v607 = v231.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v233 = NewGlobalRef(v607);
                                                                            v230 = sub_46EF4360ED20(a1, 94682, v233);
                                                                        }
                                                                        v570.m256i_i64[0] = v230;
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v570.m256i_i64[0] = SecretKeyFactory.getInstance(v570);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v570.m256i_i32[2] = 8;
                                                                        v237 = new byte[8];
                                                                        v570.m256i_i64[1] = v237;
                                                                        if (v237 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v570.m256i_i64[2] = v237;
                                                                        v570.m256i_i32[6] = 0;
                                                                        v571 = __PAIR64__((int)(v42 >>> 32), v578);
                                                                        if ((v570.m256i_i32[6] >= v237.length) || (v570.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_378;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v237, v570.m256i_u32[6], 1, v571);
                                                                        while (1) {
                                                                            v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                            v577 = 1;
                                                                            v570.m256i_i32[6] = 1;
                                                                            v571 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                            if (v570.m256i_i64[1] == 0) {
                                                                                // goto LABEL_550;
                                                                            }
                                                                            v252 = v570.m256i_i64[1].length;
                                                                            if ((v570.m256i_i32[6] >= v252) || (v570.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_378;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                            if (v575 >= 0xFF) {
                                                                                v666 = *v570.m256i_i8;
                                                                                *v570.m256i_i8 = v666;
                                                                            } else {
                                                                                ++v242;
                                                                            }
                                                                            v241 = v577 + 1;
                                                                            v570.m256i_i32[4] = v577 + 1;
                                                                            v570.m256i_i32[6] = 8;
                                                                            v240 = 8 + 8;
                                                                            v575 = 0;
                                                                            if (v240 == 64) {
                                                                                v570.m256i_i64[2] = new DESKeySpec();
                                                                                if (v570.m256i_i64[2] != 0) {
                                                                                    *(v570.m256i_u64[2]) = *(v570.m256i_u64[1]);
                                                                                    v570.m256i_i64[1] = v570.m256i_i64[3];
                                                                                    v570.m256i_i64[2] = v570.m256i_i64[3];
                                                                                    v570.m256i_i64[3] = v570.m256i_i64[2];
                                                                                    if (v570.m256i_i64[2] == 0) {
                                                                                        // goto LABEL_550;
                                                                                    }
                                                                                    super.<init>(v570.m256i_u64[3]);
                                                                                    if (v570.m256i_i64[0] == 0) {
                                                                                        // goto LABEL_550;
                                                                                    }
                                                                                    v570.m256i_i64[0] = v570.m256i_i64[0].generateSecret(v570.m256i_u64[1]);
                                                                                    v265 = new IvParameterSpec();
                                                                                    v570.m256i_i64[1] = v265;
                                                                                    if (v265 != 0) {
                                                                                        v570.m256i_i64[2] = v265;
                                                                                        v570.m256i_i32[6] = 8;
                                                                                        v570.m256i_i64[3] = new byte[8];
                                                                                        if (v570.m256i_i64[3] != 0) {
                                                                                            if (v570.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_550;
                                                                                            }
                                                                                            super.<init>(v570.m256i_u64[3]);
                                                                                            if (v568 == 0) {
                                                                                                // goto LABEL_550;
                                                                                            }
                                                                                            v568.init(v569);
                                                                                            v568 = 2;
                                                                                            v270 = new long[2];
                                                                                            if (v270 != 0) {
                                                                                                v568 = 0;
                                                                                                if (((int)(NativeSupport.raw(94685, v606))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v273 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v606 = v273.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v275 = NewGlobalRef(v606);
                                                                                                    v272 = sub_46EF4360ED20(a1, 94685, v275);
                                                                                                }
                                                                                                v568 = sub_46EF4360F510(a1, v272);
                                                                                                v604 = v568;
                                                                                                v569 = 0;
                                                                                                v570.m256i_i32[0] = 8;
                                                                                                while (1) {
                                                                                                    v576 = 0;
                                                                                                    v602 = v575;
                                                                                                    v578 = 8;
                                                                                                    if (self.substring == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v272 == 0) {
                                                                                                        // goto LABEL_550;
                                                                                                    }
                                                                                                    v568 = v272.substring(v569);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(94687, v605))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v286 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v605 = v286.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v288 = NewGlobalRef(v605);
                                                                                                        v285 = sub_46EF4360ED20(a1, 94687, v288);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v568 == 0) {
                                                                                                        // goto LABEL_550;
                                                                                                    }
                                                                                                    v568 = v568.getBytes(v285);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v569 = v576;
                                                                                                    v570.m256i_i64[0] = v568;
                                                                                                    v570.m256i_i32[2] = 0;
                                                                                                    if (v568 == 0) {
                                                                                                        // goto LABEL_550;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[2] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v292 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[0] = *(v292 + v570.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v292, 2);
                                                                                                    v570.m256i_i64[0] = ((long)v570.m256i_u32[0]) << 56;
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    v570.m256i_i32[4] = 1;
                                                                                                    if (v570.m256i_i32[4] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v294 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v294 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v294, 2);
                                                                                                    v570.m256i_i64[2] = 2;
                                                                                                    v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 48;
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    if (v570.m256i_i32[4] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v296 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v296 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v296, 2);
                                                                                                    v570.m256i_i64[2] = 3;
                                                                                                    v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 40;
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    if (v570.m256i_i32[4] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v298 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v298 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v298, 2);
                                                                                                    v570.m256i_i64[2] = 4;
                                                                                                    v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 32;
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    if (v570.m256i_i32[4] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v300 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v300 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v300, 2);
                                                                                                    v570.m256i_i64[2] = 5;
                                                                                                    v570.m256i_i64[0] = (int)(v570.m256i_i32[2] << 24);
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    if (v570.m256i_i32[4] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v302 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v302 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v302, 2);
                                                                                                    v570.m256i_i64[2] = 6;
                                                                                                    v570.m256i_i64[0] = v570.m256i_u8[8] << 16;
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    if (v570.m256i_i32[4] >= v568.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v304 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v304 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v304, 2);
                                                                                                    v570.m256i_i64[2] = 7;
                                                                                                    v570.m256i_i64[0] = (int)(v570.m256i_i16[4] << 8);
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    if ((v570.m256i_i32[4] >= v568.length) || (v570.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v306 = GetPrimitiveArrayCritical(v568, 0);
                                                                                                    v570.m256i_i32[2] = *(v306 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v568, v306, 2);
                                                                                                    v570.m256i_i64[0] = v570.m256i_u8[8];
                                                                                                    v570.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                    *(v570.m256i_u64[1]) = *v570.m256i_i8;
                                                                                                    v570.m256i_i64[0] = v570.m256i_i64[2];
                                                                                                    v570.m256i_i32[2] = 8;
                                                                                                    v308 = new byte[8];
                                                                                                    v570.m256i_i64[1] = v308;
                                                                                                    if (v308 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v570.m256i_i64[2] = v308;
                                                                                                    v570.m256i_i32[6] = 0;
                                                                                                    v571 = (int)(SHIBYTE(v570.m256i_u64[1]));
                                                                                                    if (v570.m256i_i32[6] >= v308.length) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v308, v570.m256i_u32[6], 1, v571);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 1;
                                                                                                    v571 = (int)(SBYTE6(v570.m256i_u64[1]));
                                                                                                    v312 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v312) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 2;
                                                                                                    v571 = (int)(SBYTE5(v570.m256i_u64[1]));
                                                                                                    v314 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v314) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 3;
                                                                                                    v316 = (int)(v570.m256i_u64[1] >>> 32);
                                                                                                    v316 = SBYTE4(v570.m256i_u64[1]);
                                                                                                    v317 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v317) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v316);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 4;
                                                                                                    v319 = v570.m256i_u64[1] >> 24;
                                                                                                    v319 = SBYTE3(v570.m256i_u64[1]);
                                                                                                    v320 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v320) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v319);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 5;
                                                                                                    v322 = v570.m256i_u64[1] >> 16;
                                                                                                    v322 = SBYTE2(v570.m256i_u64[1]);
                                                                                                    v323 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v323) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v322);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 6;
                                                                                                    v325 = v570.m256i_u64[1] >> 8;
                                                                                                    v325 = SBYTE1(v570.m256i_u64[1]);
                                                                                                    v326 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v326) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v325);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 7;
                                                                                                    v571 = (int)(((int)(v570.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                    v571 = (byte)v570.m256i_u64[1];
                                                                                                    v328 = v570.m256i_i64[1].length;
                                                                                                    if ((v570.m256i_i32[6] >= v328) || (v570.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v570.m256i_i64[1], v570.m256i_u32[6], 1, v571);
                                                                                                    v570.m256i_i64[1] = v568;
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v570.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_550;
                                                                                                    }
                                                                                                    v570.m256i_i64[1] = v570.m256i_i64[1].doFinal(v570.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v570.m256i_i32[4] = 0;
                                                                                                    if (v570.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_550;
                                                                                                    }
                                                                                                    v332 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[4] >= v332) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v333 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[2] = *(v333 + v570.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v333, 2);
                                                                                                    v570.m256i_i64[1] = ((long)v570.m256i_u32[2]) << 56;
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v570.m256i_i32[6] = 1;
                                                                                                    v334 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v334) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v335 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v335 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v335, 2);
                                                                                                    v570.m256i_i64[3] = 2;
                                                                                                    v570.m256i_i64[1] = ((long)v570.m256i_u8[16]) << 48;
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v336 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v336) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v337 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v337 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v337, 2);
                                                                                                    v570.m256i_i64[3] = 3;
                                                                                                    v570.m256i_i64[1] = ((long)v570.m256i_u8[16]) << 40;
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v338 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v338) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v339 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v339 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v339, 2);
                                                                                                    v570.m256i_i64[3] = 4;
                                                                                                    v570.m256i_i64[1] = ((long)v570.m256i_u8[16]) << 32;
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v340 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v340) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v341 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v341 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v341, 2);
                                                                                                    v570.m256i_i64[3] = 5;
                                                                                                    v570.m256i_i64[1] = (int)(v570.m256i_i32[4] << 24);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v342 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v342) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v343 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v343 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v343, 2);
                                                                                                    v570.m256i_i64[3] = 6;
                                                                                                    v570.m256i_i64[1] = v570.m256i_u8[16] << 16;
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v344 = v570.m256i_i64[1].length;
                                                                                                    if (v570.m256i_i32[6] >= v344) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    if (v570.m256i_i32[6] < 0) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v345 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v345 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v345, 2);
                                                                                                    v570.m256i_i64[3] = 7;
                                                                                                    v570.m256i_i64[1] = (int)(v570.m256i_i16[8] << 8);
                                                                                                    v570.m256i_i64[2] = v570.m256i_i64[1];
                                                                                                    v346 = v570.m256i_i64[1].length;
                                                                                                    if ((v570.m256i_i32[6] >= v346) || (v570.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    v347 = GetPrimitiveArrayCritical(v570.m256i_i64[1], 0);
                                                                                                    v570.m256i_i32[4] = *(v347 + v570.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v570.m256i_i64[1], v347, 2);
                                                                                                    v570.m256i_i64[3] = 255;
                                                                                                    v570.m256i_i64[1] = v570.m256i_u8[16];
                                                                                                    *(v570.m256i_u64[1]) = *v570.m256i_i8;
                                                                                                    v570.m256i_i64[0] = v570.m256i_i64[2];
                                                                                                    if (((int)v602) < 0xFF) {
                                                                                                        v355 = v602 + 1;
        }
                                                                                                    if (v270 == 0) {
                                                                                                        // goto LABEL_550;
                                                                                                    }
                                                                                                    if ((((int)v569) >= v270.length) || (((int)v569) < 0)) {
                                                                                                        // goto LABEL_378;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v270, (int)v569, 1, v570.m256i_i64[0]);
                                                                                                    v568 = v578;
                                                                                                    v569 = v604;
                                                                                                    if (((int)v578) >= ((int)v604)) {
                                                                                                        C06.k = v270;
                                                                                                        v374 = new ConcurrentHashMap();
                                                                                                        if (v374 != 0) {
                                                                                                            if (v374 == 0) {
                                                                                                                // goto LABEL_550;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            C06.l = v374;
                                                                                                            if (((int)(NativeSupport.raw(94693, v579))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v574 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v384 = env;
                                                                                                                NativeSupport.raw(a1, Integer.class);
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v386 = new Class[1];
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v386[0] = Object.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v575 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (nB.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandleNatives.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v398 = ((long)(new Class[0])) >> 32;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v555 = (int)(v398 >>> 32);
                                                                                                                v400 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                v555 = 5;
                                                                                                                v401 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v403 = new Class[1];
                                                                                                                v403[0] = nB.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v405 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407 = new Class[6];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407[2] = MethodType.class;
                                                                                                                v407[3] = MethodType.class;
                                                                                                                if (MethodHandle.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407[4] = MethodHandle.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v407[5] = MethodType.class;
                                                                                                                v415 = MethodType.methodType();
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
                                                                                                                v574.findStatic();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v557 = new Class[0];
                                                                                                                v421 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v424 = new Object[6];
                                                                                                                v424[0] = v574;
                                                                                                                v424[1] = "applyAsInt";
                                                                                                                v424[2] = v421;
                                                                                                                v424[3] = v575;
                                                                                                                v424[4] = v401;
                                                                                                                v424[5] = v405;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v579 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v579 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v430 = NewGlobalRef(v579);
                                                                                                                v579 = sub_46EF4360ED20(a1, 94693, v430);
                                                                                                            }
                                                                                                            new Object[0];
                                                                                                            v435 = InternalUtil.invokeSpread();
                                                                                                            v568 = Comparator.comparingInt(v435);
                                                                                                            if (((int)(NativeSupport.raw(94697, v579))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v574 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v444 = env;
                                                                                                                NativeSupport.raw(a1, Integer.class);
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v446 = new Class[1];
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v446[0] = Object.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v575 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (nB.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandleNatives.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v458 = ((long)(new Class[0])) >> 32;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v558 = (int)(v458 >>> 32);
                                                                                                                v460 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                v558 = 5;
                                                                                                                v461 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v463 = new Class[1];
                                                                                                                v463[0] = nB.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v465 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467 = new Class[6];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467[2] = MethodType.class;
                                                                                                                v467[3] = MethodType.class;
                                                                                                                if (MethodHandle.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467[4] = MethodHandle.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467[5] = MethodType.class;
                                                                                                                v475 = MethodType.methodType();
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
                                                                                                                v574.findStatic();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v560 = new Class[0];
                                                                                                                v481 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v484 = new Object[6];
                                                                                                                v484[0] = v574;
                                                                                                                v484[1] = "applyAsInt";
                                                                                                                v484[2] = v481;
                                                                                                                v484[3] = v575;
                                                                                                                v484[4] = v461;
                                                                                                                v484[5] = v465;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v579 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v579 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v490 = NewGlobalRef(v579);
                                                                                                                v579 = sub_46EF4360ED20(a1, 94697, v490);
                                                                                                            }
                                                                                                            new Object[0];
                                                                                                            v494 = InternalUtil.invokeSpread();
                                                                                                            if (v568 == 0) {
                                                                                                                // goto LABEL_550;
                                                                                                            }
                                                                                                            v568 = v568.thenComparingInt(v494);
                                                                                                            if (((int)(NativeSupport.raw(94699, v579))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v577 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                GetStaticObjectField(Integer.class);
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v502 = new Class[1];
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v502[0] = Object.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v574 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (nB.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandleNatives.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v514 = ((long)(new Class[0])) >> 32;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v561 = (int)(v514 >>> 32);
                                                                                                                v516 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                v561 = 5;
                                                                                                                v575 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v518 = new Class[1];
                                                                                                                v518[0] = nB.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v520 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v522 = new Class[6];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v522[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v522[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v522[2] = MethodType.class;
                                                                                                                v522[3] = MethodType.class;
                                                                                                                if (MethodHandle.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v522[4] = MethodHandle.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v522[5] = MethodType.class;
                                                                                                                v530 = MethodType.methodType();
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
                                                                                                                v577.findStatic();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v563 = new Class[0];
                                                                                                                v536 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v540 = new Object[6];
                                                                                                                v540[0] = v577;
                                                                                                                v540[1] = "applyAsInt";
                                                                                                                v540[2] = v536;
                                                                                                                v540[3] = v574;
                                                                                                                v540[4] = v575;
                                                                                                                v540[5] = v520;
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v579 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v579 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v544 = NewGlobalRef(v579);
                                                                                                                v579 = sub_46EF4360ED20(a1, 94699, v544);
                                                                                                            }
                                                                                                            new Object[0];
                                                                                                            v549 = InternalUtil.invokeSpread();
                                                                                                            if (v568 == 0) {
                                                                                                                // goto LABEL_550;
                                                                                                            }
                                                                                                            v568 = v568.thenComparingInt(v549);
                                                                                                            C06.f = v568;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (0 == 255) {
                                                                                                    } else {
                                                                                                        v362 = 0 + 1;
                                                                                                    }
                                                                                                    v569 = MethodType.methodType;
                                                                                                    v365 = MethodType.methodType + 8;
                                                                                                    v570.m256i_i32[0] = MethodType.methodType + 8;
                                                                                                    v282 = InternalUtil.class + 1;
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
                                                                    }
                                                                    if (((int)v568) == 255) {
                                                                    } else {
                                                                        v173 = v568 + 1;
                                                                    }
                                                                }
                                                                v577 = v173;
                                                                v574 = v577;
                                                                v569 = v577;
                                                                v118 = v577 + 8;
                                                                v570.m256i_i32[0] = v118;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v575 == 0) {
                                                                    // goto LABEL_550;
                                                                }
                                                                v568 = v575.substring(v569);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(94675, v609))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v180 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v609 = v180.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v182 = NewGlobalRef(v609);
                                                                    v179 = sub_46EF4360ED20(a1, 94675, v182);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v568 == 0) {
                                                                    // goto LABEL_550;
                                                                }
                                                                v568 = v568.getBytes(v179);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v569 = v570.m256i_i64[1];
                                                                v570.m256i_i64[0] = v568;
                                                                v570.m256i_i32[2] = 0;
                                                                if (v568 == 0) {
                                                                    // goto LABEL_550;
                                                                }
                                                                if (v570.m256i_i32[2] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[2] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[0] = *(v185 + v570.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v568, v185, 2);
                                                                v570.m256i_i64[0] = ((long)v570.m256i_u32[0]) << 56;
                                                                v570.m256i_i64[1] = v568;
                                                                v570.m256i_i32[4] = 1;
                                                                if (v570.m256i_i32[4] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v187 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v187, 2);
                                                                v570.m256i_i64[2] = 2;
                                                                v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 48;
                                                                v570.m256i_i64[1] = v568;
                                                                if (v570.m256i_i32[4] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v189 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v189, 2);
                                                                v570.m256i_i64[2] = 3;
                                                                v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 40;
                                                                v570.m256i_i64[1] = v568;
                                                                if (v570.m256i_i32[4] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v191 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v191, 2);
                                                                v570.m256i_i64[2] = 4;
                                                                v570.m256i_i64[0] = ((long)v570.m256i_u8[8]) << 32;
                                                                v570.m256i_i64[1] = v568;
                                                                if (v570.m256i_i32[4] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v193 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v193, 2);
                                                                v570.m256i_i64[2] = 5;
                                                                v570.m256i_i64[0] = (int)(v570.m256i_i32[2] << 24);
                                                                v570.m256i_i64[1] = v568;
                                                                if (v570.m256i_i32[4] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v195 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v195, 2);
                                                                v570.m256i_i64[2] = 6;
                                                                v570.m256i_i64[0] = v570.m256i_u8[8] << 16;
                                                                v570.m256i_i64[1] = v568;
                                                                if (v570.m256i_i32[4] >= v568.length) {
                                                                    // goto LABEL_378;
                                                                }
                                                                if (v570.m256i_i32[4] < 0) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v197 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v197, 2);
                                                                v570.m256i_i64[2] = 7;
                                                                v570.m256i_i64[0] = (int)(v570.m256i_i16[4] << 8);
                                                                v570.m256i_i64[1] = v568;
                                                                if ((v570.m256i_i32[4] >= v568.length) || (v570.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_378;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v568, 0);
                                                                v570.m256i_i32[2] = *(v199 + v570.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v568, v199, 2);
                                                                *v570.m256i_i8 = v570.m256i_u8[8] | ((int)v570.m256i_u64[0]);
                                                                *(v570.m256i_u64[1]) = *v570.m256i_i8;
                                                                v570.m256i_i64[0] = v570.m256i_i64[2];
                                                                v570.m256i_i32[2] = 8;
                                                                v570.m256i_i64[1] = new byte[8];
                                                                v110 = v570.m256i_i64[1] + 1;
                                                                if (v570.m256i_i64[1] == 0) {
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
                            // goto LABEL_378;
                        }
                    }
                    break;
                }
            }
            // label LABEL_550:
            // label LABEL_551:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
