package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uL  (readable: NoClip)
// module: No Clip
public class uL extends xC {

    private bA d; // La/bA;
    private AI G; // La/AI;
    private bZ N; // La/bZ;
    private ri X; // La/ri;
    private ri j; // La/ri;
    private bu D; // La/bu;
    private rR a; // La/rR;
    private rR L; // La/rR;
    private bA J; // La/bA;
    private AI z; // La/AI;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public uL() {
        // non-native constructor; body in original jar
    }

    public void X(J6 arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void w(Jf arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef412ce290  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            byte v30;
            long v32;
            long v33;
            long v34;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            byte v50;
            long v52;
            long v53;
            long v59;
            long v60;
            long v64;
            long v66;
            long v70;
            long v76;
            long v77;
            long v81;
            long v87;
            long v89;
            long v92;
            long v98;
            long v104;
            long v110;
            long v113;
            long v115;
            long v121;
            long v123;
            long v126;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            long v145;
            long v147;
            long v148;
            long v154;
            long v155;
            long v159;
            byte v161;
            long v163;
            long v164;
            long v170;
            long v171;
            long v175;
            long v177;
            long v178;
            long v180;
            long v181;
            long v183;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v203;
            long v205;
            long v209;
            long v210;
            long v232;
            long v233;
            long v277;
            long v292;
            long v329;
            long v335;
            long v337;
            long v343;
            long v345;
            long v351;
            long v355;
            long v357;
            long v363;
            long v366;
            long v372;
            long v373;
            long v377;
            long v379;
            long v381;
            long v413;
            long v419;
            long v423;
            long v428;
            long v430;
            long v435;
            long v439;
            long v441;
            long v447;
            long v449;
            long v452;
            long v459;
            long v461;
            long v466;
            long v467;
            long v472;
            long v474;
            long v478;
            long v479;
            long v487;
            long v488;
            long v496;
            long v498;
            long v500;
            long v502;
            long v509;
            long v514;
            long v519;
            long v522;
            long v524;
            long v530;
            long v532;
            long v538;
            long v550;
            long v557;
            long v561;
            long v564;
            long v567;
            long v568;
            long v571;
            long v573;
            long v579;
            long v590;
            long v596;
            byte v598;
            long v601;
            long v607;
            long v608;
            long v612;
            byte v614;
            long v616;
            long v620;
            long v626;
            long v636;
            long v642;
            long v645;
            long v647;
            long v653;
            long v657;
            long v659;
            long v662;
            long v665;
            long v673;
            long v679;
            long v682;
            long v684;
            long v690;
            long v693;
            long v699;
            long v700;
            long v706;
            long v708;
            long v715;
            long v720;
            long v723;
            long v731;
            long v733;
            long v739;
            long v742;
            long v752;
            long v754;
            long v755;
            long v764;
            long v765;
            long v766;
            long v768;

        if (arg0 == 0) {
            // goto LABEL_634;
        }
        if (arg0.length <= 0) {
            // goto LABEL_635;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_635;
        }
        if (arg0[0] == 0) {
            // goto LABEL_634;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(15322, v765))) == 0) {
            v87 = Object.lookup();
            return false;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v98 = MethodType.methodType();
            v87.findStatic();
            v104 = new Class[2];
            v110 = GetStaticObjectField(Long.class);
            v104[0] = v110;
            v104[1] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v87;
            v115[1] = "\u00e4";
            v115[2] = v113;
            v765 = InternalUtil.invokeMethodHandle();
            v765 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15322, v121);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ uL.b;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (self == 0) {
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
        }
        if (uL.class == 0) {
            // label LABEL_105:
            v123 = NativeSupport.exceptionOccurred();
            // label LABEL_107:
            v126 = env;
            if (Pl.class == 0) {
                // goto LABEL_638;
            }
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                // goto LABEL_639;
            }
            // goto LABEL_109;
        }
        v32 = env;
        if (self.a == 0) {
            // label LABEL_106:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v33 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (v30 != 0) {
            // goto LABEL_30;
        }
        if (((int)(NativeSupport.raw(15325, v765))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            if (lookup == 0) {
                // goto LABEL_197;
            }
            v232 = Object.lookup();
            // goto LABEL_197;
            v147 = env;
            if (Class.class == 0) {
                // goto LABEL_368;
            }
            v413 = NativeSupport.raw(a1, 3, Class.class, 0);
            v147 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v413, 0, MethodHandles.Lookup.class);
            v147 = env;
            if (String.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v413, 1, String.class);
            v147 = env;
            if (MethodType.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v413, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_197;
            }
            v419 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (uL.class == 0) {
                // goto LABEL_197;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v423 = env;
            if (self.findStatic == 0) {
                v233 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, aBxes);
            v232.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Boolean.class == 0) {
                // goto LABEL_197;
            }
            v428 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_435;
            }
            v766 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v147 = env;
            if (Class.class == 0) {
                // goto LABEL_368;
            }
            v430 = NativeSupport.raw(a1, 3, Class.class, 0);
            v147 = env;
            if (Object.class == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, v430, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_197:
                v233 = NativeSupport.exceptionOccurred();
                // label LABEL_369:
                v449 = env;
                if (Pl.class == 0) {
                    // goto LABEL_588;
                }
                if ((NativeSupport.raw(a1, v233, Pl.class)) == 0) {
                    if ((v233 instanceof Pl) == 0) {
                        // goto LABEL_639;
                    }
                    // goto LABEL_178;
                }
                // label LABEL_109:
                if (((int)(NativeSupport.raw(15330, v765))) != 0) {
                    // goto LABEL_110;
                }
                if (Object.class == 0) {
                    // goto LABEL_124;
                }
                if (lookup == 0) {
                    // goto LABEL_124;
                }
                v145 = Object.lookup();
                // goto LABEL_124;
                v128 = env;
                if (Class.class == 0) {
                    // goto LABEL_175;
                }
                v183 = NativeSupport.raw(a1, 3, Class.class, 0);
                v128 = env;
                // label LABEL_175:
                v143 = NativeSupport.raw(a1);
                // goto LABEL_176;
                NativeSupport.raw(a1, v183, 2, v186);
                if (methodType == 0) {
                    // goto LABEL_124;
                }
                v190 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                // goto LABEL_124;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_124;
                }
                v192 = env;
                if (self.findStatic == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_176;
                }
                v742 = NativeSupport.raw(a1, aBxes);
                v145.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                if (Pl.class == 0) {
                    // goto LABEL_411;
                }
                v197 = env;
                v198 = NativeSupport.raw(a1, 3, Class.class, 0, v742, v190);
                v197 = env;
                NativeSupport.raw(a1, v198, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_174:
                    v210 = NativeSupport.exceptionOccurred();
                    // goto LABEL_472;
                }
                v203 = env;
                if (Long.TYPE == 0) {
                    v210 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v198[1] = v205;
                v198[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_174;
                }
                v209 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                v197 = env;
                v532 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
                v532[0] = v145;
                v532[1] = "\u00e4";
                v532[2] = v209;
                v765 = InternalUtil.invokeMethodHandle();
                v765 = InternalUtil.spreadOf();
                v538 = NewGlobalRef(v765);
                v765 = sub_46EF4360ED20(a1, 15330, v538);
                // label LABEL_110:
                v128 = env;
                v129 = NativeSupport.raw(a1, 3, Object.class, 0);
                v129[0] = v233;
                v135 = Long.valueOf();
                v129[1] = v135;
                v136 = Long.valueOf();
                v129[2] = v136;
                v140 = InternalUtil.invokeSpread();
                v142 = env;
                if (NativeSupport.hasException()) {
                    v143 = NativeSupport.raw(a1);
                    // label LABEL_176:
                    v126 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_638;
                    }
                    if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
                        // goto LABEL_639;
                    }
                    // goto LABEL_178;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v140 != 0) {
                        Throw(v140);
                    } else {
                        v487 = env;
                        if (NullPointerException.class == 0) {
                            v143 = NativeSupport.raw(a1);
                            // goto LABEL_176;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_124:
                v143 = NativeSupport.exceptionOccurred();
                // goto LABEL_176;
                // goto LABEL_175;
                // goto LABEL_174;
                v210 = NativeSupport.raw(a1);
                // label LABEL_472:
                if ((v210 instanceof Pl) == 0) {
                    // goto LABEL_639;
                }
                // goto LABEL_178;
            }
            v428 = env;
            if (Long.TYPE == 0) {
                // label LABEL_435:
                v233 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v435 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v430[1] = v435;
            v430[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v439 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v147 = env;
            if (Object.class == 0) {
                // label LABEL_368:
                v233 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v441 = NativeSupport.raw(a1, 3, Object.class, 0, v430, v419);
            v441[0] = v232;
            v441[1] = "\u00c4";
            v441[2] = v439;
            if (InternalUtil.class == 0) {
                // goto LABEL_197;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_197;
            }
            v765 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_197;
            }
            v765 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v447 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15325, v447);
        }
        v147 = env;
        if (Object.class == 0) {
            // goto LABEL_368;
        }
        v148 = NativeSupport.raw(a1, 3, Object.class, 0);
        v148[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_197;
        }
        v154 = Long.valueOf();
        v148[1] = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v155 = Long.valueOf();
        v148[2] = v155;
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
        v159 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (Boolean.class == 0) {
            // goto LABEL_197;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_197;
        }
        v161 = v159.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (v161 == 0) {
            // goto LABEL_545;
        }
        if (((int)(NativeSupport.raw(15332, v765))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_434;
            }
            if (lookup == 0) {
                // goto LABEL_434;
            }
            v498 = Object.lookup();
            // goto LABEL_434;
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_583;
            }
            v550 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v550, 0, MethodHandles.Lookup.class);
            v163 = env;
            if (String.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v550, 1, String.class);
            v163 = env;
            if (MethodType.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v550, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_434;
            }
            v557 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (uL.class == 0) {
                // goto LABEL_434;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_434;
            }
            v561 = env;
            if (self.findStatic == 0) {
                // goto LABEL_589;
            }
            v755 = NativeSupport.raw(a1, aBxes);
            v498.findStatic();
            // goto LABEL_434;
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_583;
            }
            v564 = NativeSupport.raw(a1, 2, Class.class, 0, v755, v557);
            if (Long.class == 0) {
                // goto LABEL_434;
            }
            v567 = env;
            v568 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v564[0] = v568;
            v564[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_434;
            }
            v571 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v163 = env;
            if (Object.class == 0) {
                // goto LABEL_583;
            }
            v573 = NativeSupport.raw(a1, 3, Object.class, 0, v564);
            v573[0] = v498;
            v573[1] = "T";
            v573[2] = v571;
            if (InternalUtil.class == 0) {
                // goto LABEL_434;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_434;
            }
            v765 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_434;
            }
            v765 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v579 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15332, v579);
        }
        v163 = env;
        if (Object.class == 0) {
            // label LABEL_583:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_584;
        }
        v164 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_434;
        }
        v170 = Long.valueOf();
        v164[0] = v170;
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        v171 = Long.valueOf();
        v164[1] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_434;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_434;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_434;
        }
        v175 = InternalUtil.invokeSpread();
        v177 = env;
        if (NativeSupport.hasException()) {
            v178 = NativeSupport.raw(a1);
            // goto LABEL_584;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_434;
        }
        if (((int)(NativeSupport.raw(15335, v765))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_434;
            }
            if (lookup == 0) {
                // goto LABEL_434;
            }
            v764 = Object.lookup();
            // goto LABEL_434;
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_583;
            }
            v620 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v620, 0, MethodHandles.Lookup.class);
            v163 = env;
            if (String.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v620, 1, String.class);
            v163 = env;
            if (MethodType.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v620, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_434;
            }
            v626 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (uL.class == 0) {
                // goto LABEL_434;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_434;
            }
            v561 = env;
            NativeSupport.raw(a1, aBxes);
            v764 = v764.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (Boolean.class == 0) {
                // goto LABEL_434;
            }
            v567 = env;
            v768 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v163 = env;
            if (Class.class == 0) {
                // goto LABEL_583;
            }
            v636 = NativeSupport.raw(a1, 3, Class.class, 0);
            v163 = env;
            if (Object.class == 0) {
                // goto LABEL_583;
            }
            NativeSupport.raw(a1, v636, 0, Object.class);
            v567 = env;
            v642 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v636[1] = v642;
            v636[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_434;
            }
            v645 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v163 = env;
            if (Object.class == 0) {
                // goto LABEL_583;
            }
            v647 = NativeSupport.raw(a1, 3, Object.class, 0, v636, v626);
            v647[0] = v764;
            v647[1] = "\u00e4";
            v647[2] = v645;
            if (InternalUtil.class == 0) {
                // goto LABEL_434;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_434;
            }
            v765 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_434;
            }
            v765 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v653 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15335, v653);
            // goto LABEL_531;
            // goto LABEL_671;
            // label LABEL_434:
            v178 = NativeSupport.exceptionOccurred();
            // goto LABEL_584;
            // goto LABEL_671;
            // label LABEL_589:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_584;
        }
        // label LABEL_531:
        v163 = env;
        if (Object.class == 0) {
            // goto LABEL_583;
        }
        v601 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
        v601[0] = v175;
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        if (Long.class == 0) {
            // goto LABEL_434;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_434;
        }
        v607 = Long.valueOf();
        v601[1] = v607;
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        v608 = Long.valueOf();
        v601[2] = v608;
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_434;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_434;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_434;
        }
        v612 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        if (Boolean.class == 0) {
            // goto LABEL_434;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_434;
        }
        v614 = v612.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_434;
        }
        if (v614 != 0) {
            return false;
        }
        // label LABEL_545:
        if (self == 0) {
            v616 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_553;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
        }
        if (uL.class == 0) {
            // goto LABEL_231;
        }
        v616 = env;
        if (self.L == 0) {
            // label LABEL_553:
            v277 = NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        v34 = NativeSupport.raw(a1, self, self.L);
        if (NativeSupport.hasException()) {
            // goto LABEL_231;
        }
        // label LABEL_30:
        if (((int)(NativeSupport.raw(15343, v765))) != 0) {
            // goto LABEL_31;
        }
        if (Object.class == 0) {
            // goto LABEL_155;
        }
        if (lookup == 0) {
            // goto LABEL_155;
        }
        v180 = Object.lookup();
        // goto LABEL_155;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_304;
        }
        v329 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
        v36 = env;
        if (String.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v329, 1, String.class);
        v36 = env;
        if (MethodType.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v329, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_155;
        }
        v335 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        // goto LABEL_155;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_155;
        }
        v337 = env;
        if (self.findStatic == 0) {
            v181 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, aBxes);
        v180.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (Boolean.class == 0) {
            // goto LABEL_155;
        }
        v343 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_430;
        }
        v766 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_304;
        }
        v345 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        NativeSupport.raw(a1, v345, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_155:
            v181 = NativeSupport.exceptionOccurred();
            // goto LABEL_305;
        }
        v343 = env;
        if (Long.TYPE == 0) {
            // label LABEL_430:
            v181 = NativeSupport.raw(a1);
            // label LABEL_305:
            v126 = env;
            if (Pl.class == 0) {
                // goto LABEL_638;
            }
            if ((NativeSupport.raw(a1, v181, Pl.class)) == 0) {
                // goto LABEL_639;
            }
            if (((int)(NativeSupport.raw(15346, v765))) != 0) {
                // goto LABEL_308;
            }
            if (Object.class == 0) {
                // goto LABEL_322;
            }
            if (lookup == 0) {
                // goto LABEL_322;
            }
            v381 = Object.lookup();
            // goto LABEL_322;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v452 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v452, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v452, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v452, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_322;
            }
            v459 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            // goto LABEL_322;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            v461 = env;
            if (self.findStatic == 0) {
                // goto LABEL_669;
            }
            v752 = NativeSupport.raw(a1, aBxes);
            v381.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            v466 = env;
            v467 = NativeSupport.raw(a1, 3, Class.class, 0, v752, v459);
            v466 = env;
            NativeSupport.raw(a1, v467, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_392;
            }
            v472 = env;
            if (Long.TYPE == 0) {
                v479 = NativeSupport.raw(a1);
                // goto LABEL_528;
            }
            v474 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v467[1] = v474;
            v467[2] = Long.TYPE;
            // label LABEL_392:
            // label LABEL_528:
            v598 = v479 instanceof Pl;
            // goto LABEL_622;
            v466 = env;
            v590 = NativeSupport.raw(a1, 3, Object.class, 0, v467);
            v590[0] = v381;
            v590[1] = "\u00e4";
            v590[2] = v478;
            v765 = InternalUtil.invokeMethodHandle();
            v765 = InternalUtil.spreadOf();
            v596 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15346, v596);
            // label LABEL_308:
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_619;
            }
            v366 = NativeSupport.raw(a1, 3, Object.class, 0);
            v366[0] = v479;
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_322;
            }
            v372 = Long.valueOf();
            v366[1] = v372;
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            v373 = Long.valueOf();
            v366[2] = v373;
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_322;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_322;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_322;
            }
            v377 = InternalUtil.invokeSpread();
            v66 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_322;
            }
            if (v377 != 0) {
                Throw(v377);
                // goto LABEL_322;
            }
            v496 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_322;
            // goto LABEL_670;
            // goto LABEL_392;
            v479 = NativeSupport.raw(a1);
            // goto LABEL_528;
            // goto LABEL_411;
        }
        v351 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v345[1] = v351;
        v345[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_155;
        }
        v355 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        v357 = NativeSupport.raw(a1, 3, Object.class, 0, v345, v335);
        v357[0] = v180;
        v357[1] = "\u00c4";
        v357[2] = v355;
        if (InternalUtil.class == 0) {
            // goto LABEL_155;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_155;
        }
        v765 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_155;
        }
        v765 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        v363 = NewGlobalRef(v765);
        v765 = sub_46EF4360ED20(a1, 15343, v363);
        // label LABEL_31:
        v36 = env;
        if (Object.class == 0) {
            // label LABEL_304:
            v181 = NativeSupport.raw(a1);
            // goto LABEL_305;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0);
        v37[0] = v34;
        if (Long.class == 0) {
            // goto LABEL_155;
        }
        if (Long.class == 0) {
            // goto LABEL_155;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_155;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_155;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_155;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_155;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (Boolean.class == 0) {
            // goto LABEL_155;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_155;
        }
        v50 = v48.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (((v23 > 0) && (v30 == 0)) && (v50 != 0)) {
            if (((int)(NativeSupport.raw(15347, v765))) != 0) {
                // goto LABEL_48;
            }
            if (Object.class == 0) {
                // goto LABEL_322;
            }
            if (lookup == 0) {
                // goto LABEL_322;
            }
            v500 = Object.lookup();
            // goto LABEL_322;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v502 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v502, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v502, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v502, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_322;
            }
            v509 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            // goto LABEL_322;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            v461 = env;
            if (self.findStatic == 0) {
                // goto LABEL_669;
            }
            v754 = NativeSupport.raw(a1, aBxes);
            v764 = v500.findStatic();
            // goto LABEL_322;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v514 = NativeSupport.raw(a1, 2, Class.class, 0, v754, v509);
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            v496 = env;
            v519 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v514[0] = v519;
            v514[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_322;
            }
            v522 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_619;
            }
            v524 = NativeSupport.raw(a1, 3, Object.class, 0, v514);
            v524[0] = v500;
            v524[1] = "T";
            v524[2] = v522;
            if (InternalUtil.class == 0) {
                // goto LABEL_322;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_322;
            }
            v765 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_322;
            }
            v765 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            v530 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15347, v530);
            // label LABEL_48:
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_619;
            }
            v53 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_322;
            }
            v59 = Long.valueOf();
            v53[0] = v59;
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            v60 = Long.valueOf();
            v53[1] = v60;
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_322;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_322;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_322;
            }
            v64 = InternalUtil.invokeSpread();
            v66 = env;
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_322;
            }
            if (((int)(NativeSupport.raw(15349, v765))) != 0) {
                // goto LABEL_60;
            }
            // label LABEL_322:
            v379 = NativeSupport.exceptionOccurred();
            // goto LABEL_620;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v659 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            // label LABEL_619:
            v379 = NativeSupport.raw(a1);
            // goto LABEL_620;
            NativeSupport.raw(a1, v659, 2, v662);
            if (methodType == 0) {
                // goto LABEL_322;
            }
            v665 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            // goto LABEL_322;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_322;
            }
            v461 = env;
            NativeSupport.raw(a1, aBxes);
            v764 = v657.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            if (Boolean.class == 0) {
                // goto LABEL_322;
            }
            v496 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v673 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v673, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            v496 = env;
            v679 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v673[1] = v679;
            v673[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_322;
            }
            v682 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_322;
            }
            v52 = env;
            v684 = NativeSupport.raw(a1, 3, Object.class, 0, v673, v665);
            v684[0] = v657;
            v684[1] = "\u00e4";
            v684[2] = v682;
            v765 = InternalUtil.invokeMethodHandle();
            v765 = InternalUtil.spreadOf();
            v690 = NewGlobalRef(v765);
            v765 = sub_46EF4360ED20(a1, 15349, v690);
            // label LABEL_60:
            v52 = env;
            v70 = NativeSupport.raw(a1, 3, Object.class, 0, v53);
            v70[0] = v64;
            v76 = Long.valueOf();
            v70[1] = v76;
            v77 = Long.valueOf();
            v70[2] = v77;
            v81 = InternalUtil.invokeSpread();
            v81.booleanValue();
            return false;
            // goto LABEL_322;
            // goto LABEL_619;
            // goto LABEL_322;
            // goto LABEL_619;
            // goto LABEL_670;
            // label LABEL_669:
            v379 = NativeSupport.raw(a1);
            // goto LABEL_620;
            // label LABEL_318:
            v379 = NativeSupport.raw(a1);
            // goto LABEL_620;
            // label LABEL_670:
            v379 = NativeSupport.raw(a1);
            // label LABEL_620:
            v126 = env;
            v598 = NativeSupport.raw(a1, v379, Pl.class);
            // label LABEL_622:
            if (v598 != 0) {
                if (((int)(NativeSupport.raw(15352, v765))) == 0) {
                    v706 = Object.lookup();
                    return false;
                    v708 = new Class[3];
                    v708[0] = MethodHandles.Lookup.class;
                    v708[1] = String.class;
                    v708[2] = MethodType.class;
                    v715 = MethodType.methodType();
                    return false;
                    v706.findStatic();
                    return false;
                    v720 = new Class[3];
                    v723 = env;
                    NativeSupport.raw(a1, v720, 0, Object.class);
                    v720[1] = Long.TYPE;
                    v720[2] = Long.TYPE;
                    v731 = MethodType.methodType();
                    v733 = new Object[3];
                    v733[0] = v706;
                    v733[1] = "\u00e4";
                    v733[2] = v731;
                    v765 = InternalUtil.invokeMethodHandle();
                    v765 = InternalUtil.spreadOf();
                    v739 = NewGlobalRef(v765);
                    v765 = sub_46EF4360ED20(a1, 15352, v739);
                }
                v693 = new Object[3];
                v693[0] = v379;
                v699 = Long.valueOf();
                v693[1] = v699;
                v700 = Long.valueOf();
                v693[2] = v700;
                v292 = InternalUtil.invokeSpread();
                if (v292 == 0) {
                    // goto LABEL_634;
                }
                // goto LABEL_412;
            }
            // label LABEL_639:
            v488 = env;
            // goto LABEL_640;
            // label LABEL_638:
            NativeSupport.raw(a1);
            // goto LABEL_639;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef412d6260  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef412d6270  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2204;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uL.f == 0) {
            // goto LABEL_206;
        }
        v158 = uL.f.get(v9);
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
        if (uL.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uL.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uL.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uL.c, v40, 2);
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
        if (uL.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uL.g.get(v158);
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
            if (((int)(NativeSupport.raw(15354, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 15354, v119);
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
            if (((int)(NativeSupport.raw(15355, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 15355, v125);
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
                        if (((int)(NativeSupport.raw(15356, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4C0075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 15356, v155);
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
            if (uL.class == 0) {
                // goto LABEL_185;
            }
            if (uL.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uL.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uL.class, uL.g);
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
        if (uL.f == 0) {
            // goto LABEL_206;
        }
        v158 = uL.f.putIfAbsent(v9);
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

    // native EA: 0x46ef412d86e0  ((IJIIJ)I)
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

    // native EA: 0x46ef412d87e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uL.a(v73);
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

    // native EA: 0x46ef412d93e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uL.class == 0) {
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
        if (((int)(NativeSupport.raw(15357, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 15357, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(15358, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 15358, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(15359, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 15359, v86);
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

    // native EA: 0x46ef412da650  ((JJ)I)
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
        if (uL.class == 0) {
            // goto LABEL_138;
        }
        if (uL.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uL.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uL.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uL.k[0] != 0) {
            // goto LABEL_7;
        }
        if (uL.class == 0) {
            // goto LABEL_138;
        }
        if (uL.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uL.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uL.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uL.h[0] != 0) && ((uL.h[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uL.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uL.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uL.h[0].toCharArray();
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
                        if (uL.class == 0) {
                            break;
                        }
                        if (uL.k == 0) {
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
                        if (uL.k == 0) {
                            // goto LABEL_135;
                        }
                        uL.k[(int)v6] = v50;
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

    // native EA: 0x46ef412db510  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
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
            long v88;
            long v90;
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
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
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
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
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
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            Object[] v564 = new Object[3];
            Object[] v567 = new Object[3];
            Object[] v569 = new Object[2];
            Object[] v570 = new Object[3];
            Object[] v572 = new Object[4];
            Object[] v574 = new Object[4];
            Object[] v576 = new Object[5];
            Object[] v579 = new Object[5];
            Object[] v582 = new Object[6];
            Object[] v585 = new Object[6];
            Object[] v587 = new Object[5];
            Object[] v589 = new Object[8];
            Object[] v592 = new Object[8];
            Object[] v595 = new Object[8];
            Object[] v618 = new Object[8];
            Object[] v621 = new Object[8];
            Object[] v644 = new Object[8];
            Object[] v647 = new Object[8];
            Object[] v650 = new Object[8];
            Object[] v663 = new Object[8];
            Object[] v666 = new Object[8];
            Object[] v669 = new Object[4];
            Object[] v670 = new Object[4];
            Object[] v671 = new Object[6];
            Object[] v672 = new Object[6];
            Object[] v673 = new Object[6];
            Object[] v674 = new Object[6];
            Object[] v675 = new Object[6];
            Object[] v676 = new Object[6];
            Object[] v677 = new Object[6];
            Object[] v678 = new Object[6];
            Object[] v679 = new Object[6];
            Object[] v680 = new Object[6];
            Object[] v681 = new Object[6];
            Object[] v682 = new Object[6];
            Object[] v683 = new Object[6];
            Object[] v684 = new Object[6];
            Object[] v685 = new Object[6];
            Object[] v686 = new Object[6];
            Object[] v687 = new Object[6];
            Object[] v688 = new Object[8];
            Object[] v689 = new Object[21];

        if (((int)(NativeSupport.raw(15360, v441))) != 0) {
            if (uL.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x4600620025004D);
            v441 = v45.intern();
            v47 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(env, 15360, v47);
            if (uL.h != 0) {
                // label LABEL_7:
                uL.h[0] = v441;
                if (((int)(NativeSupport.raw(15361, v440))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x7B000000720042);
                    v440 = v49.intern();
                    v51 = NewGlobalRef(v440);
                    v440 = sub_46EF4360ED20(env, 15361, v51);
                }
                uL.h[1] = v440;
                if (((int)(NativeSupport.raw(15362, v439))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x2900720045005E);
                    v439 = v52.intern();
                    v54 = NewGlobalRef(v439);
                    v439 = sub_46EF4360ED20(env, 15362, v54);
                }
                uL.h[2] = v439;
                if (((int)(NativeSupport.raw(15363, v438))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0xD00280049004D);
                    v438 = v55.intern();
                    v57 = NewGlobalRef(v438);
                    v438 = sub_46EF4360ED20(env, 15363, v57);
                }
                uL.h[3] = v438;
                uL.h[4] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(15364, v437))) != 0) {
                    if (uL.k != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v437 = v58.intern();
                    v60 = NewGlobalRef(v437);
                    v437 = sub_46EF4360ED20(env, 15364, v60);
                    if (uL.k != 0) {
                        // label LABEL_26:
                        uL.k[4] = v437;
                        if (((int)(NativeSupport.raw(15365, v436))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x4E005600220015);
                            v436 = v61.intern();
                            v63 = NewGlobalRef(v436);
                            v436 = sub_46EF4360ED20(env, 15365, v63);
                        }
                        uL.h[5] = v436;
                        if (((int)(NativeSupport.raw(15366, v435))) != 0) {
                        } else {
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x630066007C004E);
                            v435 = v64.intern();
                            v66 = NewGlobalRef(v435);
                            v435 = sub_46EF4360ED20(env, 15366, v66);
                        }
                        uL.h[6] = v435;
                        if (((int)(NativeSupport.raw(15367, v434))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x420055000F0067);
                            v434 = v67.intern();
                            v69 = NewGlobalRef(v434);
                            v434 = sub_46EF4360ED20(env, 15367, v69);
                        }
                        uL.h[7] = v434;
                        if (((int)(NativeSupport.raw(15368, v433))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x5A0053003B0000);
                            v433 = v70.intern();
                            v72 = NewGlobalRef(v433);
                            v433 = sub_46EF4360ED20(env, 15368, v72);
                        }
                        uL.h[8] = v433;
                        if (((int)(NativeSupport.raw(15369, v432))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x62001C00730015);
                            v432 = v73.intern();
                            v75 = NewGlobalRef(v432);
                            v432 = sub_46EF4360ED20(env, 15369, v75);
                        }
                        uL.h[9] = v432;
                        uL.h[10] = Float.TYPE;
                        if (((int)(NativeSupport.raw(15370, v431))) != 0) {
                            if (uL.k != 0) {
                                // label LABEL_51:
                                uL.k[10] = v431;
                                if (((int)(NativeSupport.raw(15371, v430))) != 0) {
                                } else {
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x63003300430076);
                                    v430 = v79.intern();
                                    v81 = NewGlobalRef(v430);
                                    v430 = sub_46EF4360ED20(env, 15371, v81);
                                }
                                uL.h[11] = v430;
                                if (((int)(NativeSupport.raw(15372, v429))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x5B000C006D001D);
                                    v429 = v82.intern();
                                    v84 = NewGlobalRef(v429);
                                    v429 = sub_46EF4360ED20(env, 15372, v84);
                                }
                                uL.h[12] = v429;
                                if (((int)(NativeSupport.raw(15373, v428))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x23006B00530063);
                                    v428 = v85.intern();
                                    v87 = NewGlobalRef(v428);
                                    v428 = sub_46EF4360ED20(env, 15373, v87);
                                }
                                uL.h[13] = v428;
                                uL.h[14] = Double.TYPE;
                                if (((int)(NativeSupport.raw(15374, v427))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v427 = v41.intern();
                                    v43 = NewGlobalRef(v427);
                                    v427 = sub_46EF4360ED20(env, 15374, v43);
                                }
                                if (uL.k != 0) {
                                    uL.k[14] = v427;
                                    if (((int)(NativeSupport.raw(15375, v426))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x5E003100180015);
                                        v426 = v88.intern();
                                        v90 = NewGlobalRef(v426);
                                        v426 = sub_46EF4360ED20(env, 15375, v90);
                                    }
                                    uL.h[15] = v426;
                                    uL.h[16] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(15376, v425))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v99 = NativeSupport.newString(stack);
                                        v425 = v99.intern();
                                        v101 = NewGlobalRef(v425);
                                        v425 = sub_46EF4360ED20(env, 15376, v101);
                                    }
                                    if (uL.k != 0) {
                                        uL.k[16] = v425;
                                        if (((int)(NativeSupport.raw(15378, v424))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v103 = NativeSupport.newString(&0x5500390069007D);
                                            v424 = v103.intern();
                                            v105 = NewGlobalRef(v424);
                                            v424 = sub_46EF4360ED20(env, 15378, v105);
                                        }
                                        uL.h[17] = v424;
                                        if (((int)(NativeSupport.raw(15379, v423))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x56007C00280021);
                                            v423 = v107.intern();
                                            v109 = NewGlobalRef(v423);
                                            v423 = sub_46EF4360ED20(env, 15379, v109);
                                        }
                                        uL.h[18] = v423;
                                        if (((int)(NativeSupport.raw(15380, v422))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x6500710013002B);
                                            v422 = v111.intern();
                                            v113 = NewGlobalRef(v422);
                                            v422 = sub_46EF4360ED20(env, 15380, v113);
                                        }
                                        uL.h[19] = v422;
                                        if (((int)(NativeSupport.raw(15381, v421))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x67002D002F005A);
                                            v421 = v115.intern();
                                            v117 = NewGlobalRef(v421);
                                            v421 = sub_46EF4360ED20(env, 15381, v117);
                                        }
                                        uL.h[20] = v421;
                                        if (((int)(NativeSupport.raw(15383, v420))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x380012001C0009);
                                            v420 = v119.intern();
                                            v121 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 15383, v121);
                                        }
                                        uL.h[21] = v420;
                                        if (((int)(NativeSupport.raw(15384, v419))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x1E001A001C002E);
                                            v419 = v123.intern();
                                            v125 = NewGlobalRef(v419);
                                            v419 = sub_46EF4360ED20(env, 15384, v125);
                                        }
                                        uL.h[22] = v419;
                                        if (((int)(NativeSupport.raw(15385, v418))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x45003100740052);
                                            v418 = v127.intern();
                                            v129 = NewGlobalRef(v418);
                                            v418 = sub_46EF4360ED20(env, 15385, v129);
                                        }
                                        uL.h[23] = v418;
                                        if (((int)(NativeSupport.raw(15386, v417))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x78002E0046001B);
                                            v417 = v131.intern();
                                            v133 = NewGlobalRef(v417);
                                            v417 = sub_46EF4360ED20(env, 15386, v133);
                                        }
                                        uL.h[24] = v417;
                                        if (((int)(NativeSupport.raw(15387, v416))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x6A00370068007F);
                                            v416 = v135.intern();
                                            v137 = NewGlobalRef(v416);
                                            v416 = sub_46EF4360ED20(env, 15387, v137);
                                        }
                                        uL.h[25] = v416;
                                        if (((int)(NativeSupport.raw(15388, v415))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x13005700740005);
                                            v415 = v139.intern();
                                            v141 = NewGlobalRef(v415);
                                            v415 = sub_46EF4360ED20(env, 15388, v141);
                                        }
                                        uL.h[26] = v415;
                                        if (((int)(NativeSupport.raw(15389, v414))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x6C00460031007F);
                                            v414 = v143.intern();
                                            v145 = NewGlobalRef(v414);
                                            v414 = sub_46EF4360ED20(env, 15389, v145);
                                        }
                                        uL.h[27] = v414;
                                        if (((int)(NativeSupport.raw(15390, v413))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x530006001E0064);
                                            v413 = v147.intern();
                                            v149 = NewGlobalRef(v413);
                                            v413 = sub_46EF4360ED20(env, 15390, v149);
                                        }
                                        uL.h[28] = v413;
                                        if (((int)(NativeSupport.raw(15391, v412))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x56007000280042);
                                            v412 = v151.intern();
                                            v153 = NewGlobalRef(v412);
                                            v412 = sub_46EF4360ED20(env, 15391, v153);
                                        }
                                        uL.h[29] = v412;
                                        if (((int)(NativeSupport.raw(15392, v411))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x74001500590053);
                                            v411 = v155.intern();
                                            v157 = NewGlobalRef(v411);
                                            v411 = sub_46EF4360ED20(env, 15392, v157);
                                        }
                                        uL.h[30] = v411;
                                        if (((int)(NativeSupport.raw(15393, v410))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x690020005C0010);
                                            v410 = v159.intern();
                                            v161 = NewGlobalRef(v410);
                                            v410 = sub_46EF4360ED20(env, 15393, v161);
                                        }
                                        uL.h[31] = v410;
                                        uL.h[32] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(15395, v409))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v170 = NativeSupport.newString(stack);
                                            v409 = v170.intern();
                                            v172 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 15395, v172);
                                        }
                                        if (uL.k != 0) {
                                            uL.k[32] = v409;
                                            if (((int)(NativeSupport.raw(15396, v408))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v408 = v174.intern();
                                                v176 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 15396, v176);
                                            }
                                            uL.h[33] = v408;
                                            if (((int)(NativeSupport.raw(15397, v407))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&0x3007C00570017);
                                                v407 = v178.intern();
                                                v180 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 15397, v180);
                                            }
                                            uL.h[34] = v407;
                                            if (((int)(NativeSupport.raw(15399, v406))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x130069002F0025);
                                                v406 = v182.intern();
                                                v184 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 15399, v184);
                                            }
                                            uL.h[35] = v406;
                                            if (((int)(NativeSupport.raw(15400, v405))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v405 = v186.intern();
                                                v188 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 15400, v188);
                                            }
                                            uL.h[36] = v405;
                                            if (((int)(NativeSupport.raw(15401, v404))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(&0x200065005C0056);
                                                v404 = v190.intern();
                                                v192 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 15401, v192);
                                            }
                                            uL.h[37] = v404;
                                            if (((int)(NativeSupport.raw(15403, v403))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v194 = NativeSupport.newString(&0xE00420049001A);
                                                v403 = v194.intern();
                                                v196 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 15403, v196);
                                            }
                                            uL.h[38] = v403;
                                            if (((int)(NativeSupport.raw(15404, v402))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v198 = NativeSupport.newString(&5963834);
                                                v402 = v198.intern();
                                                v200 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 15404, v200);
                                            }
                                            uL.h[39] = v402;
                                            if (((int)(NativeSupport.raw(15405, v401))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v401 = v202.intern();
                                                v204 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 15405, v204);
                                            }
                                            uL.h[40] = v401;
                                            if (((int)(NativeSupport.raw(15406, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v400 = v206.intern();
                                                v208 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 15406, v208);
                                            }
                                            uL.h[41] = v400;
                                            if (((int)(NativeSupport.raw(15408, v399))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v210 = NativeSupport.newString(stack);
                                                v399 = v210.intern();
                                                v212 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 15408, v212);
                                            }
                                            uL.h[42] = v399;
                                            if (((int)(NativeSupport.raw(15409, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v398 = v214.intern();
                                                v216 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 15409, v216);
                                            }
                                            uL.h[43] = v398;
                                            if (((int)(NativeSupport.raw(15410, v397))) != 0) {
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
                                                v218 = NativeSupport.newString(stack);
                                                v397 = v218.intern();
                                                v220 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 15410, v220);
                                            }
                                            uL.h[44] = v397;
                                            if (((int)(NativeSupport.raw(15411, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v222 = NativeSupport.newString(stack);
                                                v396 = v222.intern();
                                                v224 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 15411, v224);
                                            }
                                            uL.h[45] = v396;
                                            if (((int)(NativeSupport.raw(15412, v395))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v395 = v226.intern();
                                                v228 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 15412, v228);
                                            }
                                            uL.h[46] = v395;
                                            if (((int)(NativeSupport.raw(15413, v394))) != 0) {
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
                                                v230 = NativeSupport.newString(stack);
                                                v394 = v230.intern();
                                                v232 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 15413, v232);
                                            }
                                            uL.h[47] = v394;
                                            if (((int)(NativeSupport.raw(15417, v393))) != 0) {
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
                                                v234 = NativeSupport.newString(&0x5A002400200000);
                                                v393 = v234.intern();
                                                v236 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 15417, v236);
                                            }
                                            uL.h[48] = v393;
                                            if (((int)(NativeSupport.raw(15418, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v392 = v238.intern();
                                                v240 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 15418, v240);
                                            }
                                            uL.h[49] = v392;
                                            if (((int)(NativeSupport.raw(15419, v391))) != 0) {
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
                                                v242 = NativeSupport.newString(stack);
                                                v391 = v242.intern();
                                                v244 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 15419, v244);
                                            }
                                            uL.h[50] = v391;
                                            if (((int)(NativeSupport.raw(15420, v390))) != 0) {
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
                                                v246 = NativeSupport.newString(stack);
                                                v390 = v246.intern();
                                                v248 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 15420, v248);
                                            }
                                            uL.h[51] = v390;
                                            if (((int)(NativeSupport.raw(15423, v389))) != 0) {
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
                                                v250 = NativeSupport.newString(stack);
                                                v389 = v250.intern();
                                                v252 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 15423, v252);
                                            }
                                            uL.h[52] = v389;
                                            if (((int)(NativeSupport.raw(15425, v388))) != 0) {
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
                                                v254 = NativeSupport.newString(stack);
                                                v388 = v254.intern();
                                                v256 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 15425, v256);
                                            }
                                            uL.h[53] = v388;
                                            if (((int)(NativeSupport.raw(15426, v387))) != 0) {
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
                                                v258 = NativeSupport.newString(&0x60004E00530003);
                                                v387 = v258.intern();
                                                v260 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 15426, v260);
                                            }
                                            uL.h[54] = v387;
                                            if (((int)(NativeSupport.raw(15427, v386))) != 0) {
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
                                                v262 = NativeSupport.newString(&0x1005D00410021);
                                                v386 = v262.intern();
                                                v264 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 15427, v264);
                                            }
                                            uL.h[55] = v386;
                                            if (((int)(NativeSupport.raw(15428, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v385 = v266.intern();
                                                v268 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 15428, v268);
                                            }
                                            uL.h[56] = v385;
                                            if (((int)(NativeSupport.raw(15429, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v384 = v270.intern();
                                                v272 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 15429, v272);
                                            }
                                            uL.h[57] = v384;
                                            if (((int)(NativeSupport.raw(15430, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v383 = v274.intern();
                                                v276 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 15430, v276);
                                            }
                                            uL.h[58] = v383;
                                            if (((int)(NativeSupport.raw(15431, v382))) != 0) {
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
                                                v278 = NativeSupport.newString(stack);
                                                v382 = v278.intern();
                                                v280 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 15431, v280);
                                            }
                                            uL.h[59] = v382;
                                            if (((int)(NativeSupport.raw(15433, v381))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v381 = v282.intern();
                                                v284 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 15433, v284);
                                            }
                                            uL.h[60] = v381;
                                            if (((int)(NativeSupport.raw(15434, v380))) != 0) {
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
                                                v286 = NativeSupport.newString(stack);
                                                v380 = v286.intern();
                                                v288 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 15434, v288);
                                            }
                                            uL.h[61] = v380;
                                            if (((int)(NativeSupport.raw(15436, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v379 = v290.intern();
                                                v292 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 15436, v292);
                                            }
                                            uL.h[62] = v379;
                                            if (((int)(NativeSupport.raw(15438, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v378 = v294.intern();
                                                v296 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 15438, v296);
                                            }
                                            uL.h[63] = v378;
                                            if (((int)(NativeSupport.raw(15439, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v377 = v298.intern();
                                                v300 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 15439, v300);
                                            }
                                            uL.h[64] = v377;
                                            if (((int)(NativeSupport.raw(15440, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v376 = v302.intern();
                                                v304 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 15440, v304);
                                            }
                                            uL.h[65] = v376;
                                            if (((int)(NativeSupport.raw(15441, v375))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v375 = v306.intern();
                                                v308 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 15441, v308);
                                            }
                                            uL.h[66] = v375;
                                            if (((int)(NativeSupport.raw(15442, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v374 = v310.intern();
                                                v312 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 15442, v312);
                                            }
                                            uL.h[67] = v374;
                                            if (((int)(NativeSupport.raw(15443, v373))) != 0) {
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
                                                v314 = NativeSupport.newString(&0x710017003F001D);
                                                v373 = v314.intern();
                                                v316 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 15443, v316);
                                            }
                                            uL.h[68] = v373;
                                            if (((int)(NativeSupport.raw(15444, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v372 = v318.intern();
                                                v320 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 15444, v320);
                                            }
                                            uL.h[69] = v372;
                                            if (((int)(NativeSupport.raw(15445, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v371 = v322.intern();
                                                v324 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 15445, v324);
                                            }
                                            uL.h[70] = v371;
                                            if (((int)(NativeSupport.raw(15447, v370))) != 0) {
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
                                                v326 = NativeSupport.newString(&0x72007B001B007E);
                                                v370 = v326.intern();
                                                v328 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 15447, v328);
                                            }
                                            uL.h[71] = v370;
                                            if (((int)(NativeSupport.raw(15449, v369))) != 0) {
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
                                                v330 = NativeSupport.newString(stack);
                                                v369 = v330.intern();
                                                v332 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 15449, v332);
                                            }
                                            uL.h[72] = v369;
                                            if (((int)(NativeSupport.raw(15450, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v368 = v334.intern();
                                                v336 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 15450, v336);
                                            }
                                            uL.h[73] = v368;
                                            if (((int)(NativeSupport.raw(15452, v367))) != 0) {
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
                                                v338 = NativeSupport.newString(stack);
                                                v367 = v338.intern();
                                                v340 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 15452, v340);
                                            }
                                            uL.h[74] = v367;
                                            if (((int)(NativeSupport.raw(15453, v366))) != 0) {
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
                                                v342 = NativeSupport.newString(stack);
                                                v366 = v342.intern();
                                                v344 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 15453, v344);
                                            }
                                            uL.h[75] = v366;
                                            if (((int)(NativeSupport.raw(15455, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(stack);
                                                v365 = v346.intern();
                                                v348 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 15455, v348);
                                            }
                                            uL.h[76] = v365;
                                            if (((int)(NativeSupport.raw(15456, v364))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v350 = NativeSupport.newString(stack);
                                                v364 = v350.intern();
                                                v352 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 15456, v352);
                                            }
                                            uL.h[77] = v364;
                                            if (((int)(NativeSupport.raw(15458, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v363 = v354.intern();
                                                v356 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 15458, v356);
                                            }
                                            uL.h[78] = v363;
                                            if (((int)(NativeSupport.raw(15459, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v358 = NativeSupport.newString(stack);
                                                v362 = v358.intern();
                                                v360 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 15459, v360);
                                            }
                                            uL.h[79] = v362;
                                            return;
                                        }
        }
        }
                                // label LABEL_284:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v76 = NativeSupport.newString(stack);
                            v431 = v76.intern();
                            v78 = NewGlobalRef(v431);
                            v431 = sub_46EF4360ED20(env, 15370, v78);
                            if (uL.k != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_284;
                    }
                }
                // goto LABEL_284;
            }
        }
        // goto LABEL_284;
    }

    // native EA: 0x46ef412e37b0  ((JJ)Ljava/lang/Class;)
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

        v53 = uL.a(arg0);
        v54 = v53;
        if (uL.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uL.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uL.h[0] == 0) || (v15 = uL.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uL.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uL.class == 0) {
            // goto LABEL_41;
        }
        if (uL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uL.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uL.class, uL.k);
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
        if (uL.class == 0) {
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
        if (uL.class == 0) {
            // goto LABEL_41;
        }
        if (uL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uL.class, uL.h);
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

    // native EA: 0x46ef412e3f90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef412e4410  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.a == 0) {
            // goto LABEL_4;
        }
        v30 = uL.a(arg0);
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
                if (uL.class == 0) {
                    // goto LABEL_4;
                }
                if (uL.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uL.b(v30);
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

    // native EA: 0x46ef412e47f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.a == 0) {
            // goto LABEL_4;
        }
        v150 = uL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uL.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uL.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uL.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uL.h[0] != 0) {
            v16 = uL.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uL.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uL.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uL.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uL.k[0] != 0) {
                        v150 = uL.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uL.k[0] != 0) {
                            v150 = uL.k[0].substring(v151);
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
                            if (uL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uL.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uL.b(v150);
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
                            if (uL.k[0] != 0) {
                                v150 = uL.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uL.k[0] != 0) {
                                    v150 = uL.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uL.k[0] != 0) {
                                        v150 = uL.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uL.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uL.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uL.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uL.h == 0) {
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
                                                if (uL.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uL.h[(int)v151] = v124;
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
                                                        if (uL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uL.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uL.b(v150);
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
                                            if (uL.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uL.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(15377, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 15377, v94);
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
                                                if (((int)(NativeSupport.raw(15382, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 15382, v148);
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
                                            if (uL.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uL.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uL.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uL.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uL.b(&0xA69EFD61416DF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uL.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uL.class == 0) {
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
        v108 = uL.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uL.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uL.h[0].getKey();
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

    // native EA: 0x46ef412e67d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef412e6f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.a == 0) {
            // goto LABEL_4;
        }
        v37 = uL.a(arg0);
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
                if (uL.class == 0) {
                    // goto LABEL_4;
                }
                if (uL.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uL.b(v37);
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

    // native EA: 0x46ef412e73b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.a == 0) {
            // goto LABEL_4;
        }
        v315 = uL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uL.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uL.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uL.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uL.h[0] == 0) || (v16 = uL.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uL.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uL.h[0] != 0) {
                v315 = uL.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.b == 0) {
            // goto LABEL_4;
        }
        v315 = uL.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (uL.class == 0) {
                    // goto LABEL_4;
                }
                if (uL.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uL.b(v315);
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
        if (uL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uL.a == 0) {
                // goto LABEL_4;
            }
            v315 = uL.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(15394, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 15394, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = uL.b(&0xA69EFD61416DF);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (uL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uL.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uL.b(v315);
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
                        if (uL.h == 0) {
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
                        if (uL.h == 0) {
                            // goto LABEL_289;
                        }
                        uL.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(15398, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 15398, v172);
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
                        if (((int)(NativeSupport.raw(15402, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 15402, v197);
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
                        if (uL.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uL.h[0].getName();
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
                        if (uL.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uL.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(15407, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 15407, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (uL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uL.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uL.b(&0xA69EFD61416DF);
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
            if (uL.class == 0) {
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

    // native EA: 0x46ef412ea8d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 225) {
            if ((((int)v138) != 81) && (((int)v138) != 84)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 226)) {
            // label LABEL_11:
            if (uL.class == 0) {
                // goto LABEL_22;
            }
            if (uL.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (uL.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, uL.class, uL.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (uL.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, uL.class, uL.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (uL.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, uL.class, uL.a, arg4);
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
                        case 84:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 81:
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
        if (uL.class == 0) {
            // goto LABEL_22;
        }
        if (uL.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, uL.class, uL.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (uL.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, uL.class, uL.h);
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
        if (uL.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, uL.class, uL.a, arg4);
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
                                if (v138 == 228) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 196) {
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
        if (((int)(NativeSupport.raw(15590, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 15590, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(15591, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 15591, v110);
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
        if (((int)(NativeSupport.raw(15592, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 15592, v113);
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

    // native EA: 0x46ef412ec6f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uL.a(arg0);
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

    // native EA: 0x46ef412ecd70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uL.class == 0) {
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
        if (uL.class == 0) {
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
        if (((int)(NativeSupport.raw(15414, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 15414, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(15415, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 15415, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(15416, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 15416, v79);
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
            super.<init>(v86, uL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef412edf20  (()V)
    // lift confidence: low
    private static void _e9e20a2d9193e08d07194d9695e400f6() {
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
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v117;
            int v122;
            int v124;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            long v137;
            int v138;
            int v140;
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
            long v157;
            int v158;
            long v159;
            int v160;
            long v167;
            long v172;
            long v174;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v211;
            long v218;
            long v219;
            long v220;
            long v221;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v273;
            Object[] v274 = new Object[2];
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[4];
            Object[] v281 = new Object[75];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v218 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v218 == 0) {
            // goto LABEL_235;
        }
        v218 = v218.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.mB == 0) {
            // goto LABEL_4;
        }
        v218 = odd.mB(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.b == 0) {
            // goto LABEL_4;
        }
        uL.b = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 80;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (uL.h == 0) {
            // goto LABEL_4;
        }
        uL.h = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 80;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (uL.k == 0) {
            // goto LABEL_4;
        }
        uL.k = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uL.a == 0) {
            // goto LABEL_4;
        }
        uL.a();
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
        v220.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v220);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uL.class == 0) {
            // goto LABEL_4;
        }
        if (uL.g == 0) {
            // goto LABEL_4;
        }
        uL.g = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uL.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = uL.b ^ 0x38372B1CF92F;
        if (((int)(NativeSupport.raw(15421, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 15421, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(15422, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 15422, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(uL.b);
            v221 = (int)(((int)(v42 >>> 32)) >>> 32);
            v221 = (byte)v42;
            if ((v220.m256i_i32[6] >= v40.length) || (v220.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v220.m256i_u32[6], 1, v221);
            do {
                v220.m256i_i64[2] = v220.m256i_i64[1];
                v220.m256i_i32[6] = 1;
                v221 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v220.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v220.m256i_i64[1].length;
                if ((v220.m256i_i32[6] >= v59) || (v220.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                if (0 >= 0xFF) {
                    v273 = *v220.m256i_i8;
                    *v220.m256i_i8 = v273;
                } else {
                    v56 = 0 + 1;
                }
                v220.m256i_i32[4] = ++v46;
                v220.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = new DESKeySpec();
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v220.m256i_u64[2]) = *(v220.m256i_u64[1]);
            v220.m256i_i64[1] = v220.m256i_i64[3];
            v220.m256i_i64[2] = v220.m256i_i64[3];
            v220.m256i_i64[3] = v220.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v220.m256i_i64[0] = v220.m256i_i64[0].generateSecret(v220.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v220.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v220.m256i_i64[2] = v66;
            v220.m256i_i32[6] = 8;
            v220.m256i_i64[3] = new byte[8];
            if (v220.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v220.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v220.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v218 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v218.init(v219);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v218 = 35;
            v71 = new long[35];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(15424, v242))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v242 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v242);
                v73 = sub_46EF4360ED20(env, 15424, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(15432, v241))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v241 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v241);
                v85 = sub_46EF4360ED20(env, 15432, v88);
            }
            if (v218 != 0) {
                v218 = v218.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v219 = 0;
                v220.m256i_i64[0] = v218;
                v220.m256i_i32[2] = 0;
                if (v218 != 0) {
                    if ((v220.m256i_i32[2] < v218.length) && (v220.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v218, 0);
                        v220.m256i_i32[0] = *(v92 + v220.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v218, v92, 2);
                        v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                        v220.m256i_i64[1] = v218;
                        v220.m256i_i32[4] = 1;
                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v218, 0);
                            v220.m256i_i32[2] = *(v94 + v220.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v218, v94, 2);
                            v220.m256i_i64[2] = 2;
                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                            v220.m256i_i64[1] = v218;
                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v218, 0);
                                v220.m256i_i32[2] = *(v96 + v220.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v218, v96, 2);
                                v220.m256i_i64[2] = 3;
                                v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                v220.m256i_i64[1] = v218;
                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v218, 0);
                                    v220.m256i_i32[2] = *(v98 + v220.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v218, v98, 2);
                                    v220.m256i_i64[2] = 4;
                                    v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                    v220.m256i_i64[1] = v218;
                                    if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v218, 0);
                                        v220.m256i_i32[2] = *(v100 + v220.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v218, v100, 2);
                                        v220.m256i_i64[2] = 5;
                                        v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                        v220.m256i_i64[1] = v218;
                                        if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v218, 0);
                                            v220.m256i_i32[2] = *(v102 + v220.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v218, v102, 2);
                                            v220.m256i_i64[2] = 6;
                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                            v220.m256i_i64[1] = v218;
                                            if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v218, 0);
                                                v220.m256i_i32[2] = *(v104 + v220.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v218, v104, 2);
                                                v220.m256i_i64[2] = 7;
                                                v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                v220.m256i_i64[1] = v218;
                                                if ((v220.m256i_i32[4] < v218.length) && (v220.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v218, 0);
                                                    v220.m256i_i32[2] = *(v106 + v220.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v218, v106, 2);
                                                    v220.m256i_i64[0] = v220.m256i_u8[8];
                                                    v220.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                    v220.m256i_i64[0] = v220.m256i_i64[2];
                                                    v220.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v220.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v237 = v218;
                                                            v220.m256i_i64[2] = v108;
                                                            v220.m256i_i32[6] = 0;
                                                            v221 = (int)(SHIBYTE(v220.m256i_i64[1]));
                                                            v122 = jni_558(env);
                                                            if (v220.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v220.m256i_u32[6], 1, v221, String.class);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v221 = (int)(SBYTE6(v220.m256i_i64[1]));
                                                            v124 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 2;
                                                            v221 = (int)(SBYTE5(v220.m256i_i64[1]));
                                                            v126 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 3;
                                                            v128 = (int)(v220.m256i_i64[1] >>> 32);
                                                            v128 = SBYTE4(v220.m256i_i64[1]);
                                                            v129 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v128);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 4;
                                                            v131 = v220.m256i_i64[1] >> 24;
                                                            v131 = SBYTE3(v220.m256i_i64[1]);
                                                            v132 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v131);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 5;
                                                            v134 = v220.m256i_i64[1] >> 16;
                                                            v134 = SBYTE2(v220.m256i_i64[1]);
                                                            v135 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v134);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 6;
                                                            v137 = v220.m256i_i64[1] >> 8;
                                                            v137 = SBYTE1(v220.m256i_i64[1]);
                                                            v138 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v138) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v137);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 7;
                                                            v221 = (int)(((int)(v220.m256i_i64[1] >>> 32)) >>> 32);
                                                            v221 = (byte)v220.m256i_i64[1];
                                                            v140 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v140) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220.m256i_i64[1], v220.m256i_u32[6], 1, v221);
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v220.m256i_i64[1] = v220.m256i_i64[1].doFinal(v220.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v220.m256i_i32[4] = 0;
                                                            if (v220.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v144 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[4] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[2] = *(v145 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v145, 2);
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u32[2]) << 56;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v220.m256i_i32[6] = 1;
                                                            v146 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v147 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v147, 2);
                                                            v220.m256i_i64[3] = 2;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 48;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v148 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v149 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v149, 2);
                                                            v220.m256i_i64[3] = 3;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 40;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v150 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v151 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v151, 2);
                                                            v220.m256i_i64[3] = 4;
                                                            v220.m256i_i64[1] = ((long)v220.m256i_u8[16]) << 32;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v152 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v153 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v153, 2);
                                                            v220.m256i_i64[3] = 5;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i32[4] << 24);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v154 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v155 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v155, 2);
                                                            v220.m256i_i64[3] = 6;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16] << 16;
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v156 = v220.m256i_i64[1].length;
                                                            if (v220.m256i_i32[6] >= v156) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v157 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v157, 2);
                                                            v220.m256i_i64[3] = 7;
                                                            v220.m256i_i64[1] = (int)(v220.m256i_i16[8] << 8);
                                                            v220.m256i_i64[2] = v220.m256i_i64[1];
                                                            v158 = v220.m256i_i64[1].length;
                                                            if ((v220.m256i_i32[6] >= v158) || (v220.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v159 = GetPrimitiveArrayCritical(v220.m256i_i64[1], 0);
                                                            v220.m256i_i32[4] = *(v159 + v220.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v220.m256i_i64[1], v159, 2);
                                                            v220.m256i_i64[3] = 255;
                                                            v220.m256i_i64[1] = v220.m256i_u8[16];
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v160 = v56 + 1;
                                                            }
                                                            if (v220.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v219) >= v71.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v219, 1, v220.m256i_i64[0], Cipher.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 < ((int)v237)) {
                                                                    if (v160 == 255) {
                                                                    } else {
                                                                        v200 = v160 + 1;
                                                                    }
                                                                    v219 = 8;
                                                                    v202 = 8 + 8;
                                                                    v220.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(15435, v240))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v172 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v240);
                                                                    v167 = sub_46EF4360ED20(env, 15435, v174);
                                                                }
                                                                v218 = sub_46EF4360F510(env, v167);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v218 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v167) >= v218.length) || (((int)v167) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v167, 1, v220.m256i_i64[0], String.class);
                                                                v218 = 8;
                                                                v219 = v237;
                                                                if (8 >= ((int)v237)) {
                                                                    uL.c = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        uL.f = v211;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v160 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v160;
                                                            }
                                                            // label LABEL_187:
                                                            v219 = 8;
                                                            v117 = 8 + 8;
                                                            v220.m256i_i32[0] = v117;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v167 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v167.substring(v219);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(15437, v239))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v239 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v239);
                                                                v177 = sub_46EF4360ED20(env, 15437, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v218 = v218.getBytes(v177);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v219 = v109;
                                                            v220.m256i_i64[0] = v218;
                                                            v220.m256i_i32[2] = 0;
                                                            if (v218 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v220.m256i_i32[2] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[0] = *(v183 + v220.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v218, v183, 2);
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u32[0]) << 56;
                                                            v220.m256i_i64[1] = v218;
                                                            v220.m256i_i32[4] = 1;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v185 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v185, 2);
                                                            v220.m256i_i64[2] = 2;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 48;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v187 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v187, 2);
                                                            v220.m256i_i64[2] = 3;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 40;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v189 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v189, 2);
                                                            v220.m256i_i64[2] = 4;
                                                            v220.m256i_i64[0] = ((long)v220.m256i_u8[8]) << 32;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v191 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v191, 2);
                                                            v220.m256i_i64[2] = 5;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i32[2] << 24);
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v193 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v193, 2);
                                                            v220.m256i_i64[2] = 6;
                                                            v220.m256i_i64[0] = v220.m256i_u8[8] << 16;
                                                            v220.m256i_i64[1] = v218;
                                                            if (v220.m256i_i32[4] >= v218.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v220.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v195 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v195, 2);
                                                            v220.m256i_i64[2] = 7;
                                                            v220.m256i_i64[0] = (int)(v220.m256i_i16[4] << 8);
                                                            v220.m256i_i64[1] = v218;
                                                            if ((v220.m256i_i32[4] >= v218.length) || (v220.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v218, 0);
                                                            v220.m256i_i32[2] = *(v197 + v220.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v218, v197, 2);
                                                            *v220.m256i_i8 = v220.m256i_u8[8] | ((int)v220.m256i_u64[0]);
                                                            *(v220.m256i_u64[1]) = *v220.m256i_i8;
                                                            v220.m256i_i64[0] = v220.m256i_i64[2];
                                                            v220.m256i_i32[2] = 8;
                                                            v220.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v220.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
