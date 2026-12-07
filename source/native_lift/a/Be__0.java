package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Be
public class Be {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Be() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3623f920  (()V)
    // lift confidence: medium
    public static void d() {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v37;
            long v43;
            long v44;
            long v48;
            long v53;
            long v55;
            long v62;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v94;
            long v99;
            long v105;
            long v111;
            long v114;
            long v116;
            long v120;
            long v123;
            long v125;
            long v131;
            long v136;
            long v139;
            long v147;
            long v149;
            long v155;
            long v161;
            long v163;
            long v165;

        v6 = Be.a ^ 0x3533D19EF305;
        if (((int)(NativeSupport.raw(95662, v161))) == 0) {
            v53 = Object.lookup();
            return;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00e4";
            v81[2] = v79;
            v161 = InternalUtil.invokeMethodHandle();
            v161 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(a1, 95662, v87);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        v165 = v20;
        if (((int)(NativeSupport.raw(95663, v161))) == 0) {
            v89 = Object.lookup();
            return;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v99 = MethodType.methodType();
            v163 = v89.findStatic();
            return;
            v105 = new Class[2];
            v111 = GetStaticObjectField(Long.class);
            v105[0] = v111;
            v105[1] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v89;
            v116[1] = "\u00e4";
            v116[2] = v114;
            v161 = InternalUtil.invokeMethodHandle();
            v161 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(a1, 95663, v120);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            v34 = v32.u();
            if ((v20 == 0) || (v34 != 0)) {
                if (((int)(NativeSupport.raw(95665, v161))) == 0) {
                    v123 = Object.lookup();
                    return;
                    v125 = new Class[3];
                    v125[0] = MethodHandles.Lookup.class;
                    v125[1] = String.class;
                    v125[2] = MethodType.class;
                    v131 = MethodType.methodType();
                    return;
                    v123.findStatic();
                    return;
                    v136 = new Class[3];
                    v139 = env;
                    NativeSupport.raw(a1, v136, 0, Object.class);
                    v136[1] = Long.TYPE;
                    v136[2] = Long.TYPE;
                    v147 = MethodType.methodType();
                    v149 = new Object[3];
                    v149[0] = v123;
                    v149[1] = "\u00fb";
                    v149[2] = v147;
                    v161 = InternalUtil.invokeMethodHandle();
                    v161 = InternalUtil.spreadOf();
                    v155 = NewGlobalRef(v161);
                    v161 = sub_46EF4360ED20(a1, 95665, v155);
                }
                v37 = new Object[3];
                v37[0] = v34;
                v43 = Long.valueOf();
                v37[1] = v43;
                v44 = Long.valueOf();
                v37[2] = v44;
                v48 = InternalUtil.invokeSpread();
                Be.S(v48);
            }
        }
    }

    // native EA: 0x46ef36241500  ((Ljava/lang/String;)V)
    // lift confidence: low
    public static void S(String arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v26;
            long v29;
            long v31;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v67;
            long v70;
            long v75;
            long v76;
            long v80;
            long v83;
            long v88;
            long v89;
            long v90;
            long v95;
            long v97;
            long v100;
            long v109;
            long v113;
            int v115;
            long v121;
            long v123;
            long v129;
            long v133;
            long v137;
            long v139;
            long v142;
            long v144;
            long v150;
            long v154;
            long v156;
            long v159;
            long v163;
            long v169;
            long v176;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v199;
            long v200;
            long v204;
            long v217;
            int v222;
            long v232;
            long v234;
            long v241;
            long v246;
            long v252;
            long v255;
            long v257;
            long v263;
            long v265;
            long v270;
            long v271;
            long v275;
            long v284;
            int v291;
            long v302;
            byte v305;
            byte v310;
            long v315;
            long v324;
            long v325;
            long v331;
            long v336;
            long v338;
            long v344;
            long v350;
            long v355;
            long v358;
            long v360;
            long v366;
            long v368;
            long v373;
            long v374;
            long v377;
            long v379;
            long v381;
            long v387;
            long v393;
            long v399;
            long v402;
            long v404;
            long v408;
            long v410;
            long v415;
            long v416;
            long v420;
            long v430;
            long v438;
            long v444;
            long v447;
            long v449;
            long v456;
            long v461;
            long v467;
            long v470;
            long v472;
            long v478;
            long v480;
            long v485;
            long v486;
            long v490;
            long v495;
            long v496;
            long v500;
            long v507;
            long v511;
            long v514;
            long v515;
            long v522;
            long v523;
            long v526;
            long v528;
            long v535;
            long v540;
            long v546;
            long v549;
            long v551;
            long v557;
            long v562;
            long v564;
            long v571;
            long v576;
            long v582;
            long v585;
            long v587;
            long v594;
            long v599;
            long v600;
            long v604;
            long v606;
            long v607;
            long v609;
            long v610;
            long v613;
            long v614;
            long v615;
            long v616;
            Object[] v620 = new Object[7];
            long v621;
            long v622;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v630;
            long v631;
            long v632;
            long v634;
            int v635;
            int v636;
            long v637;
            long v653;
            long v654;
            long v655;

        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = Be.a ^ 0x2F29713D0BBB;
        if (((int)(NativeSupport.raw(95666, v622))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v29 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v31 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v31[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v31[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v31[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v38 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v29.findStatic();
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
            v46 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Object[3];
            v57[0] = v29;
            v57[1] = "\u00e4";
            v57[2] = v55;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v622 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v622 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v63 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 95666, v63);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = (int)(v20.booleanValue());
        if (tv.class == 0) {
            // goto LABEL_22;
        }
        if (tv.s == 0) {
            // goto LABEL_22;
        }
        tv.s();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (e0.class == 0) {
            // goto LABEL_22;
        }
        v67 = env;
        if (e0.i == 0) {
            // goto LABEL_617;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (CJQ.class == 0) {
            // goto LABEL_22;
        }
        if (self.e == 0) {
            // goto LABEL_22;
        }
        if ((NativeSupport.raw(a1, e0.class, e0.i, stack)) == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v624 = NativeSupport.raw(a1, e0.class, e0.i, stack).e();
        if (((int)(NativeSupport.raw(95667, v622))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_22;
            }
            if (lookup == 0) {
                // goto LABEL_22;
            }
            v121 = Object.lookup();
            // goto LABEL_22;
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_617;
            }
            v123 = NativeSupport.raw(a1, 3, Class.class, 0);
            v67 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
            v67 = env;
            if (String.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v123, 1, String.class);
            v67 = env;
            if (MethodType.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v123, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_22;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            // goto LABEL_22;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_22;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_618;
            }
            v606 = NativeSupport.raw(a1, aBxes);
            v626 = v121.findStatic();
            // goto LABEL_22;
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_617;
            }
            v133 = NativeSupport.raw(a1, 2, Class.class, 0, v606, v129);
            if (Long.class == 0) {
                // goto LABEL_22;
            }
            v137 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_284;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[0] = v139;
            v133[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_22;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v67 = env;
            if (Object.class == 0) {
                // goto LABEL_617;
            }
            v144 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v144[0] = v121;
            v144[1] = "\u00e4";
            v144[2] = v142;
            if (InternalUtil.class == 0) {
                // goto LABEL_22;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_22;
            }
            v622 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_22;
            }
            v622 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v150 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 95667, v150);
        }
        v67 = env;
        if (Object.class == 0) {
            // goto LABEL_617;
        }
        v70 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_22;
        }
        v75 = Long.valueOf();
        v70[0] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v76 = Long.valueOf();
        v70[1] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_22;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_22;
        }
        v80 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (gt.class == 0) {
            // goto LABEL_22;
        }
        if (self.L == 0) {
            // goto LABEL_22;
        }
        if (v80 == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (Map.class == 0) {
            // goto LABEL_22;
        }
        if (self.values == 0) {
            // goto LABEL_22;
        }
        if ((v80.L()) == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v83 = v80.L().values();
        if (Object.class == 0) {
            // goto LABEL_22;
        }
        // goto LABEL_22;
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        v67 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_617;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v88 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] Be.a ^ 0x424EB51983C3[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v89 = v80.L().values();
        v90 = v80.L().values();
        if ((v80.L().values()) == 0) {
            // goto LABEL_270;
        }
        v90[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (Be.class == 0) {
            // goto LABEL_22;
        }
        v67 = env;
        if (Be.I == 0) {
            // goto LABEL_617;
        }
        NativeSupport.raw(a1, Be.class, Be.I, stack);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v95 = env;
        if (HashMap.class == 0) {
            // goto LABEL_618;
        }
        v97 = NativeSupport.raw(a1, HashMap.class);
        if (v97 == 0) {
            // goto LABEL_22;
        }
        if (self. >= init>) {
            // goto LABEL_22;
        }
        if (v97 == 0) {
            // goto LABEL_270;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (Collection.class == 0) {
            // goto LABEL_22;
        }
        if (self.iterator == 0) {
            // goto LABEL_22;
        }
        if (v83 == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v100 = v83.iterator();
        if (Iterator.class == 0) {
            // goto LABEL_22;
        }
        v653 = Be.a ^ 0x300E4FABFC47;
        v636 = Be.a ^ 0x8A658B1F;
        v635 = (int)((Be.a ^ 0x1DC28A658B1F) >> 32);
        v654 = Be.a ^ 0x75362DBCE818;
        v655 = Be.a ^ 0x7E9E94BC8479;
        while (1) {
            v630 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_22;
            }
            if ((v83.iterator()) == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (((int)((int)(v83.iterator().hasNext()))) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_22;
            }
            if (v100 == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (xC.class == 0) {
                // goto LABEL_22;
            }
            if ((v100.next() instanceof xC) == 0) {
                // label LABEL_273:
                // label LABEL_271:
                v137 = env;
                if (ClassCastException.class == 0) {
                    // goto LABEL_284;
                }
                // goto LABEL_272;
            }
            v109 = v100.next();
            if (Rf.class == 0) {
                // goto LABEL_152;
            }
            v113 = env;
            if (Rf.y == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_230;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (Map.class == 0) {
                // goto LABEL_152;
            }
            if (self.put == 0) {
                // goto LABEL_152;
            }
            if (v97 == 0) {
                v156 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_152:
                    v154 = NativeSupport.exceptionOccurred();
                } else {
                    v154 = NativeSupport.raw(a1);
                }
                // label LABEL_230:
                if (((int)(NativeSupport.raw(95668, v622))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_22;
                    }
                    if (lookup == 0) {
                        // goto LABEL_22;
                    }
                    v232 = Object.lookup();
                    // goto LABEL_22;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_617;
                    }
                    v234 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v67 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
                    v67 = env;
                    if (String.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v234, 1, String.class);
                    v67 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v234, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_22;
                    }
                    v241 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    // goto LABEL_22;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_22;
                    }
                    v95 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_618;
                    }
                    v609 = NativeSupport.raw(a1, aBxes);
                    v232.findStatic();
                    // goto LABEL_22;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_617;
                    }
                    v246 = NativeSupport.raw(a1, 3, Class.class, 0, v609, v241);
                    v67 = env;
                    if (Object.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v246, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_22;
                    }
                    v137 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_284;
                    }
                    v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v246[1] = v252;
                    v246[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_22;
                    }
                    v255 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v67 = env;
                    if (Object.class == 0) {
                        // goto LABEL_617;
                    }
                    v257 = NativeSupport.raw(a1, 3, Object.class, 0, v246);
                    v257[0] = v232;
                    v257[1] = "\u00e4";
                    v257[2] = v255;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_22;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_22;
                    }
                    v622 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_22;
                    }
                    v622 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v263 = NewGlobalRef(v622);
                    v622 = sub_46EF4360ED20(a1, 95668, v263);
                }
                v67 = env;
                if (Object.class == 0) {
                    // goto LABEL_617;
                }
                v265 = NativeSupport.raw(a1, 3, Object.class, 0);
                v265[0] = v154;
                if (Long.class == 0) {
                    // goto LABEL_22;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_22;
                }
                v270 = Long.valueOf();
                v265[1] = v270;
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                v271 = Long.valueOf();
                v265[2] = v271;
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_22;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_22;
                }
                v275 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                if (v275 != 0) {
                    // goto LABEL_269;
                }
                // label LABEL_270:
                // goto LABEL_271;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (((int)v275) != 0) {
                // goto LABEL_4;
            }
            if (v22 != 0) {
                // goto LABEL_154;
            }
            if (((int)v630) >= 0xFF) {
            } else {
                v115 = v630 + 1;
            }
            v628 = v115;
            if (Iterator.class == 0) {
                // goto LABEL_22;
            }
        }
        // label LABEL_154:
        v631 = v630;
        v95 = env;
        if (HashMap.class == 0) {
            // goto LABEL_618;
        }
        v159 = NativeSupport.raw(a1, HashMap.class);
        if (v159 == 0) {
            // goto LABEL_22;
        }
        if (self. >= init>) {
            // goto LABEL_22;
        }
        if (v159 == 0) {
            // goto LABEL_270;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (((int)(NativeSupport.raw(95669, v622))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_22;
            }
            if (lookup == 0) {
                // goto LABEL_22;
            }
            v624 = Object.lookup();
            // goto LABEL_22;
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_617;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v67 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v67 = env;
            if (String.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v163, 1, String.class);
            v67 = env;
            if (MethodType.class == 0) {
                // goto LABEL_617;
            }
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_22;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (Be.class == 0) {
                // goto LABEL_22;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_22;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_618;
            }
            v607 = NativeSupport.raw(a1, aBxes);
            v624 = v624.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (M7.class == 0) {
                // goto LABEL_22;
            }
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_617;
            }
            v176 = NativeSupport.raw(a1, 2, Class.class, 0, v607, v169);
            if (Long.class == 0) {
                // goto LABEL_22;
            }
            v137 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_284;
            }
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[0] = v181;
            v176[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_22;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v67 = env;
            if (Object.class == 0) {
                // goto LABEL_617;
            }
            v186 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
            v186[0] = v624;
            v186[1] = "\u00e4";
            v186[2] = v184;
            if (InternalUtil.class == 0) {
                // goto LABEL_22;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_22;
            }
            v622 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_22;
            }
            v622 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v192 = NewGlobalRef(v622);
            v622 = sub_46EF4360ED20(a1, 95669, v192);
        }
        v67 = env;
        if (Object.class == 0) {
            // goto LABEL_617;
        }
        v194 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_22;
        }
        v199 = Long.valueOf();
        v194[0] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v200 = Long.valueOf();
        v194[1] = v200;
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_22;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_22;
        }
        v204 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (M7.class == 0) {
            // goto LABEL_22;
        }
        if (self.T == 0) {
            // goto LABEL_22;
        }
        if (v204 == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (List.class == 0) {
            // goto LABEL_22;
        }
        if (self.iterator == 0) {
            // goto LABEL_22;
        }
        if ((v204.T()) == 0) {
            // goto LABEL_270;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v637 = v204.T().iterator();
        if (Iterator.class == 0) {
            // goto LABEL_22;
        }
        while (1) {
            v627 = v631;
            if (self.hasNext == 0) {
                // goto LABEL_22;
            }
            if ((v204.T().iterator()) == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (((int)((int)(v204.T().iterator().hasNext()))) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_22;
            }
            if (v637 == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (UI.class == 0) {
                // goto LABEL_22;
            }
            if ((v637.next() instanceof UI) == 0) {
                // goto LABEL_273;
            }
            if (v22 != 0) {
                // goto LABEL_293;
            }
            v217 = v637.next();
            if (Rf.class == 0) {
                // goto LABEL_22;
            }
            v67 = env;
            if (Rf.y == 0) {
                // goto LABEL_617;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (Map.class == 0) {
                // goto LABEL_22;
            }
            if (self.put == 0) {
                // goto LABEL_22;
            }
            if (v159 == 0) {
                // goto LABEL_270;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (((int)0) != 0) {
                break;
            }
            if (((int)v627) >= 0xFF) {
            } else {
                v222 = v627 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_22;
            }
        }
        if (C0E.class == 0) {
            // goto LABEL_22;
        }
        if (self.O == 0) {
            // goto LABEL_22;
        }
        if (v83 == 0) {
            // goto LABEL_619;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        if (Set.class == 0) {
            // goto LABEL_22;
        }
        if (self.iterator == 0) {
            // goto LABEL_22;
        }
        if ((v83.O()) == 0) {
            // goto LABEL_619;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v284 = v83.O().iterator();
        while (1) {
            while (1) {
                while (1) {
                    v625 = v627;
                    if (Iterator.class == 0) {
                        // goto LABEL_22;
                    }
                    if (self.hasNext == 0) {
                        // goto LABEL_22;
                    }
                    if (v284 == 0) {
                        // goto LABEL_619;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (((int)((int)(v284.hasNext()))) == 0) {
                        v95 = env;
                        if (HashSet.class == 0) {
                            // goto LABEL_618;
                        }
                        v331 = NativeSupport.raw(a1, HashSet.class);
                        if (v331 == 0) {
                            // goto LABEL_22;
                        }
                        if (Map.class == 0) {
                            // goto LABEL_22;
                        }
                        if (self.keySet == 0) {
                            // goto LABEL_22;
                        }
                        if (v159 == 0) {
                            // goto LABEL_619;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (self. >= init>) {
                            // goto LABEL_22;
                        }
                        if (v331 == 0) {
                            // goto LABEL_619;
                        }
                        super.<init>(v159.keySet());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (((int)(NativeSupport.raw(95676, v622))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_22;
                            }
                            if (lookup == 0) {
                                // goto LABEL_22;
                            }
                            v336 = Object.lookup();
                            // goto LABEL_22;
                            v67 = env;
                            if (Class.class == 0) {
                                // goto LABEL_617;
                            }
                            v338 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v67 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v338, 0, MethodHandles.Lookup.class);
                            v67 = env;
                            if (String.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v338, 1, String.class);
                            v67 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v338, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_22;
                            }
                            v344 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            // goto LABEL_22;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_22;
                            }
                            v95 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_618;
                            }
                            v610 = NativeSupport.raw(a1, aBxes);
                            v623 = v336.findStatic();
                            // goto LABEL_22;
                            v67 = env;
                            if (Class.class == 0) {
                                // goto LABEL_617;
                            }
                            v350 = NativeSupport.raw(a1, 2, Class.class, 0, v610, v344);
                            if (Long.class == 0) {
                                // goto LABEL_22;
                            }
                            v137 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_284;
                            }
                            v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v350[0] = v355;
                            v350[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_22;
                            }
                            v358 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            v67 = env;
                            if (Object.class == 0) {
                                // goto LABEL_617;
                            }
                            v360 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
                            v360[0] = v336;
                            v360[1] = "\u00e4";
                            v360[2] = v358;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_22;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_22;
                            }
                            v622 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_22;
                            }
                            v622 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            v366 = NewGlobalRef(v622);
                            v622 = sub_46EF4360ED20(a1, 95676, v366);
                        }
                        v67 = env;
                        if (Object.class == 0) {
                            // goto LABEL_617;
                        }
                        v368 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_22;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_22;
                        }
                        v373 = Long.valueOf();
                        v368[0] = v373;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        v374 = Long.valueOf();
                        v368[1] = v374;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_22;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_22;
                        }
                        v377 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (((int)(NativeSupport.raw(95677, v622))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_22;
                            }
                            if (lookup == 0) {
                                // goto LABEL_22;
                            }
                            v379 = Object.lookup();
                            // goto LABEL_22;
                            v67 = env;
                            if (Class.class == 0) {
                                // goto LABEL_617;
                            }
                            v381 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v67 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v381, 0, MethodHandles.Lookup.class);
                            v67 = env;
                            if (String.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v381, 1, String.class);
                            v67 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v381, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_22;
                            }
                            v387 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            // goto LABEL_22;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_22;
                            }
                            v95 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_618;
                            }
                            v613 = NativeSupport.raw(a1, aBxes);
                            v625 = v379.findStatic();
                            // goto LABEL_22;
                            v67 = env;
                            if (Class.class == 0) {
                                // goto LABEL_617;
                            }
                            v393 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v387);
                            v67 = env;
                            if (Object.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v393, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_22;
                            }
                            v137 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_284;
                            }
                            v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v393[1] = v399;
                            v393[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_22;
                            }
                            v402 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            v67 = env;
                            if (Object.class == 0) {
                                // goto LABEL_617;
                            }
                            v404 = NativeSupport.raw(a1, 3, Object.class, 0, v393);
                            v404[0] = v379;
                            v404[1] = "\u00fb";
                            v404[2] = v402;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_22;
                            }
                            v622 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_22;
                            }
                            v622 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            v408 = NewGlobalRef(v622);
                            v622 = sub_46EF4360ED20(a1, 95677, v408);
                        }
                        v67 = env;
                        if (Object.class == 0) {
                            // goto LABEL_617;
                        }
                        v410 = NativeSupport.raw(a1, 3, Object.class, 0, v368);
                        v410[0] = v377;
                        if (Long.class == 0) {
                            // goto LABEL_22;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_22;
                        }
                        v415 = Long.valueOf();
                        v410[1] = v415;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        v416 = Long.valueOf();
                        v410[2] = v416;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_22;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_22;
                        }
                        v420 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (fj.class == 0) {
                            // goto LABEL_22;
                        }
                        v67 = env;
                        if (fj.c == 0) {
                            // goto LABEL_617;
                        }
                        NativeSupport.raw(a1, fj.class, fj.c, stack);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_22;
                        }
                        // goto LABEL_22;
                        if (v83 == 0) {
                            // goto LABEL_619;
                        }
                        v83[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_22;
                        }
                        v67 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_617;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        v430 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                        v654[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (Be.class == 0) {
                            // goto LABEL_22;
                        }
                        v67 = env;
                        if (Be.h == 0) {
                            // goto LABEL_617;
                        }
                        NativeSupport.raw(a1, Be.class, Be.h, stack);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_22;
                        }
                        // goto LABEL_22;
                        if (Long.class == 0) {
                            // goto LABEL_22;
                        }
                        v67 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_617;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        v438 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                        v655[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (v83 == 0) {
                            // goto LABEL_619;
                        }
                        v83[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (Be.class == 0) {
                            // goto LABEL_22;
                        }
                        v67 = env;
                        if (Be.G == 0) {
                            // goto LABEL_617;
                        }
                        NativeSupport.raw(a1, Be.class, Be.G, stack);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        // goto LABEL_4;
                    }
                    if (self.next == 0) {
                        // goto LABEL_22;
                    }
                    if (v284 == 0) {
                        // goto LABEL_619;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    // label LABEL_293:
                    v632 = v625;
                    if (Map.Entry.class == 0) {
                        // goto LABEL_22;
                    }
                    if ((v284.next() instanceof Map.Entry) == 0) {
                        // goto LABEL_538;
                    }
                    v630 = v284.next();
                    if (v22 != 0) {
                        // goto LABEL_4;
                    }
                    if (Map.Entry.class == 0) {
                        // goto LABEL_22;
                    }
                    if (self.getKey == 0) {
                        // goto LABEL_22;
                    }
                    if (v630 == 0) {
                        // goto LABEL_619;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (String.class == 0) {
                        // goto LABEL_22;
                    }
                    if ((v630.getKey() instanceof String) == 0) {
                        // label LABEL_538:
                        // goto LABEL_539;
                    }
                    v631 = v630.getKey();
                    if (Rf.class == 0) {
                        // goto LABEL_459;
                    }
                    v302 = env;
                    if (Rf.Z == 0) {
                        v444 = NativeSupport.raw(a1);
                        // goto LABEL_460;
                    }
                    if (NativeSupport.hasException()) {
                        // label LABEL_459:
                        v444 = NativeSupport.exceptionOccurred();
                        // label LABEL_460:
                        if (((int)(NativeSupport.raw(95670, v622))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_22;
                            }
                            if (lookup == 0) {
                                // goto LABEL_22;
                            }
                            v447 = Object.lookup();
                            // goto LABEL_22;
                            v67 = env;
                            if (Class.class == 0) {
                                // goto LABEL_617;
                            }
                            v449 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v67 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v449, 0, MethodHandles.Lookup.class);
                            v67 = env;
                            if (String.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v449, 1, String.class);
                            v67 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v449, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_22;
                            }
                            v456 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            // goto LABEL_22;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_22;
                            }
                            v95 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_618;
                            }
                            v614 = NativeSupport.raw(a1, aBxes);
                            v447.findStatic();
                            // goto LABEL_22;
                            v67 = env;
                            if (Class.class == 0) {
                                // goto LABEL_617;
                            }
                            v461 = NativeSupport.raw(a1, 3, Class.class, 0, v614, v456);
                            v67 = env;
                            if (Object.class == 0) {
                                // goto LABEL_617;
                            }
                            NativeSupport.raw(a1, v461, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_22;
                            }
                            v137 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_284;
                            }
                            v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v461[1] = v467;
                            v461[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_22;
                            }
                            v470 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            v67 = env;
                            if (Object.class == 0) {
                                // goto LABEL_617;
                            }
                            v472 = NativeSupport.raw(a1, 3, Object.class, 0, v461);
                            v472[0] = v447;
                            v472[1] = "\u00e4";
                            v472[2] = v470;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_22;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_22;
                            }
                            v622 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_22;
                            }
                            v622 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_22;
                            }
                            v478 = NewGlobalRef(v622);
                            v622 = sub_46EF4360ED20(a1, 95670, v478);
                        }
                        v67 = env;
                        if (Object.class == 0) {
                            // goto LABEL_617;
                        }
                        v480 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v480[0] = v444;
                        if (Long.class == 0) {
                            // goto LABEL_22;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_22;
                        }
                        v485 = Long.valueOf();
                        v480[1] = v485;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        v486 = Long.valueOf();
                        v480[2] = v486;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_22;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_22;
                        }
                        v490 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_22;
                        }
                        // label LABEL_615:
                        if (v490 != 0) {
                            // label LABEL_269:
                            Throw();
                            // goto LABEL_22;
                        }
                        // label LABEL_619:
                        // label LABEL_620:
                        v137 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_284;
                        }
                        // label LABEL_272:
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_22;
                    }
                    if (((int)v490) != 0) {
                        break;
                    }
                    v291 = v632 + 1;
                    if (((int)(v632 + 1)) < 0x100) {
                        // goto LABEL_574;
                    }
                }
                if (Map.Entry.class == 0) {
                    // goto LABEL_22;
                }
                if (self.getValue == 0) {
                    // goto LABEL_22;
                }
                if (v630 == 0) {
                    // goto LABEL_619;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                if (CJQ.class == 0) {
                    // goto LABEL_505;
                }
                v305 = v630.getValue() instanceof CJQ;
                if (v305 == 0) {
                    // goto LABEL_503;
                }
                if (CJQ.class == 0) {
                    // goto LABEL_505;
                }
                if (self.p == 0) {
                    // goto LABEL_505;
                }
                if ((v630.getValue()) == 0) {
                    // label LABEL_503:
                    v495 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_505:
                        v496 = NativeSupport.exceptionOccurred();
                    } else {
                        v496 = NativeSupport.raw(a1);
                    }
                    if (((int)(NativeSupport.raw(95672, v622))) != 0) {
                        // goto LABEL_606;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_22;
                    }
                    if (lookup == 0) {
                        // goto LABEL_22;
                    }
                    v526 = Object.lookup();
                    // goto LABEL_22;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_617;
                    }
                    v528 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v67 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v528, 0, MethodHandles.Lookup.class);
                    v67 = env;
                    if (String.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v528, 1, String.class);
                    v67 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v528, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_22;
                    }
                    v535 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    // goto LABEL_22;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_22;
                    }
                    v95 = env;
                    v615 = NativeSupport.raw(a1, aBxes);
                    v526.findStatic();
                    // goto LABEL_22;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_617;
                    }
                    v540 = NativeSupport.raw(a1, 3, Class.class, 0, v615, v535);
                    v67 = env;
                    if (Object.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v540, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_22;
                    }
                    v137 = env;
                    v546 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v540[1] = v546;
                    v540[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_22;
                    }
                    v549 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v67 = env;
                    v551 = NativeSupport.raw(a1, 3, Object.class, 0, v540);
                    v551[0] = v526;
                    v551[1] = "\u00e4";
                    v551[2] = v549;
                    v622 = InternalUtil.invokeMethodHandle();
                    v622 = InternalUtil.spreadOf();
                    v557 = NewGlobalRef(v622);
                    // goto LABEL_605;
                    // goto LABEL_22;
                    // goto LABEL_617;
                    // goto LABEL_284;
                    // label LABEL_618:
                    v26 = NativeSupport.raw(a1);
                    // goto LABEL_23;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_505;
                }
                if (((int)((int)(v496.p()))) != 0) {
                    break;
                }
                v291 = v632 + 1;
                if (((int)(v632 + 1)) < 0x100) {
                    // goto LABEL_574;
                }
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_22;
            }
            if (self.getValue == 0) {
                // goto LABEL_22;
            }
            if (v630 == 0) {
                // goto LABEL_619;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (CJQ.class == 0) {
                // goto LABEL_22;
            }
            v310 = v630.getValue() instanceof CJQ;
            if (v310 == 0) {
                // label LABEL_539:
                // goto LABEL_620;
            }
            if (CJQ.class == 0) {
                // goto LABEL_22;
            }
            if (self.e == 0) {
                // goto LABEL_22;
            }
            if ((v630.getValue()) == 0) {
                // goto LABEL_619;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v634 = v630.getValue().e();
            if (Map.class == 0) {
                // goto LABEL_22;
            }
            if (self.get == 0) {
                // goto LABEL_22;
            }
            if (v159 == 0) {
                // goto LABEL_619;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (xC.class == 0) {
                // goto LABEL_22;
            }
            if ((v159.get(v631) instanceof xC) == 0) {
                // goto LABEL_538;
            }
            v315 = v159.get(v631);
            if ((v159.get(v631)) != 0) {
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (v634 == 0) {
                    // goto LABEL_540;
                }
                v634[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (v315 == 0) {
                    // label LABEL_540:
                    v522 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_542:
                        v523 = NativeSupport.exceptionOccurred();
                    } else {
                        v523 = NativeSupport.raw(a1);
                    }
                    // label LABEL_576:
                    if (((int)(NativeSupport.raw(95674, v622))) != 0) {
                        // goto LABEL_606;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_22;
                    }
                    if (lookup == 0) {
                        // goto LABEL_22;
                    }
                    v562 = Object.lookup();
                    // goto LABEL_22;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_617;
                    }
                    v564 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v67 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v564, 0, MethodHandles.Lookup.class);
                    v67 = env;
                    if (String.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v564, 1, String.class);
                    v67 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v564, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_22;
                    }
                    v571 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    // goto LABEL_22;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_22;
                    }
                    v95 = env;
                    v616 = NativeSupport.raw(a1, aBxes);
                    v562.findStatic();
                    // goto LABEL_22;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_617;
                    }
                    v576 = NativeSupport.raw(a1, 3, Class.class, 0, v616, v571);
                    v67 = env;
                    if (Object.class == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, v576, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_22;
                    }
                    v137 = env;
                    v582 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v576[1] = v582;
                    v576[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_22;
                    }
                    v585 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v67 = env;
                    v587 = NativeSupport.raw(a1, 3, Object.class, 0, v576);
                    v587[0] = v562;
                    v587[1] = "\u00e4";
                    v587[2] = v585;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_22;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_22;
                    }
                    v622 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_22;
                    }
                    v622 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v557 = NewGlobalRef(v622);
                    // label LABEL_605:
                    v622 = sub_46EF4360ED20(a1, 95674, v557);
                    // label LABEL_606:
                    v67 = env;
                    v594 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v594[0] = v523;
                    v599 = Long.valueOf();
                    v594[1] = v599;
                    v600 = Long.valueOf();
                    v594[2] = v600;
                    v604 = InternalUtil.invokeSpread();
                    // goto LABEL_615;
                    // label LABEL_22:
                    v26 = NativeSupport.exceptionOccurred();
                    // label LABEL_23:
                    break;
                    // label LABEL_617:
                    v26 = NativeSupport.raw(a1);
                    // goto LABEL_23;
                    // label LABEL_284:
                    v26 = NativeSupport.raw(a1);
                    // goto LABEL_23;
                    // goto LABEL_618;
                }
                v315[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (Long.class == 0) {
                    // goto LABEL_542;
                }
                v324 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_543;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v325 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                v26[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (Be.class == 0) {
                    // goto LABEL_542;
                }
                v324 = env;
                if (Be.X == 0) {
                    // label LABEL_543:
                    v523 = NativeSupport.raw(a1);
                    // goto LABEL_576;
                }
                NativeSupport.raw(a1, Be.class, Be.X, stack);
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v291 = v632 + 1;
                if (((int)(v632 + 1)) < 0x100) {
                    // label LABEL_574:
        }
            } else {
                if (Map.class == 0) {
                    // goto LABEL_22;
                }
                if (self.get == 0) {
                    // goto LABEL_22;
                }
                if (v97 == 0) {
                    // goto LABEL_619;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                if (UI.class == 0) {
                    // goto LABEL_22;
                }
                if ((v97.get(v631) instanceof UI) == 0) {
                    // goto LABEL_538;
                }
                v500 = v97.get(v631);
                if ((v97.get(v631)) != 0) {
                    if (Object.class == 0) {
                        // goto LABEL_22;
                    }
                    // goto LABEL_22;
                    if (Integer.class == 0) {
                        // goto LABEL_22;
                    }
                    v67 = env;
                    if (Integer.valueOf == 0) {
                        // goto LABEL_617;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v621 = 4;
                    v507 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+6);
                    if (v636 == 0) {
                        // goto LABEL_619;
                    }
                    v636[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (v634 == 0) {
                        // goto LABEL_619;
                    }
                    v634[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v511 = Integer.valueOf(v635);
                    if (v635 == 0) {
                        // goto LABEL_619;
                    }
                    v635[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (v500 == 0) {
                        // goto LABEL_619;
                    }
                    v500[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v514 = InternalUtil.class >> 48;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    v515 = Integer.valueOf(v514);
                    if (InternalUtil.class <= > 48) {
                        // goto LABEL_619;
                    }
                    InternalUtil.class >> 48[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                    if (Be.class == 0) {
                        // goto LABEL_22;
                    }
                    v67 = env;
                    if (Be.c == 0) {
                        // goto LABEL_617;
                    }
                    NativeSupport.raw(a1, Be.class, Be.c, stack);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_22;
                    }
                }
                v291 = v632 + 1;
                if (((int)(v632 + 1)) < 0x100) {
                    // goto LABEL_574;
                }
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36249390  ((Ljava/lang/String;)Ljava/util/Map;)
    // lift confidence: low
    public static Map h(String arg0) {
            long v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v33;
            long v38;
            long v39;
            long v43;
            long v65;
            long v67;
            long v68;
            long v71;
            long v74;
            long v76;
            long v81;
            long v85;
            long v87;
            long v90;
            long v92;
            long v98;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            int v114;
            long v117;
            long v119;
            long v125;
            long v133;
            long v139;
            long v142;
            long v144;
            long v150;
            long v152;
            long v154;
            long v157;
            long v162;
            long v176;
            long v178;
            long v184;
            long v185;
            long v186;
            long v188;
            long v191;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v206;
            long v212;
            long v213;
            long v217;
            long v220;
            long v222;
            long v229;
            long v237;
            long v249;
            long v251;
            long v257;
            long v259;
            long v263;
            long v268;
            long v269;
            long v274;
            long v276;
            long v283;
            long v285;
            long v289;
            long v294;
            long v296;
            long v299;
            long v301;
            long v307;
            long v312;
            long v314;
            long v321;
            long v323;
            long v329;
            long v331;
            long v336;
            long v339;
            long v341;
            long v347;
            long v348;
            long v350;
            long v351;
            long v355;
            long v357;
            long v358;
            long v365;
            long v367;
            long v371;
            long v376;
            long v378;
            long v381;
            long v383;
            long v389;
            long v391;
            long v397;
            long v398;
            long v402;
            byte v405;
            long v406;
            long v409;
            long v411;
            long v416;
            long v417;
            long v421;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v455;
            long v459;
            long v461;
            long v462;
            long v468;
            long v469;
            long v473;
            long v475;
            long v477;
            long v484;
            long v486;
            long v490;
            long v495;
            long v497;
            long v500;
            long v502;
            long v508;
            long v509;
            long v510;
            long v514;
            long v516;
            long v523;
            long v528;
            long v537;
            long v539;
            long v545;
            long v547;
            long v552;
            long v553;
            long v557;
            long v561;
            long v563;
            long v570;
            long v575;
            long v584;
            long v586;
            long v592;
            long v597;
            long v598;
            long v600;
            long v608;
            long v609;
            long v610;
            long v613;
            long v614;
            long v615;
            long v617;
            long v621;

        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = Be.a ^ 0x29453D621883;
        if (e0.class == 0) {
            // goto LABEL_4;
        }
        if (e0.i == 0) {
            // goto LABEL_4;
        }
        v609 = e0.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJQ.class == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // goto LABEL_4;
        }
        if (v609 == 0) {
            // goto LABEL_409;
        }
        v609 = v609.e();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(95678, v608))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v119 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v119[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v119[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v125 = MethodType.methodType();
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
            v117.findStatic();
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
            v133 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v139 = GetStaticObjectField(Long.class);
            v133[0] = v139;
            v133[1] = Long.TYPE;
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
            v144[0] = v117;
            v144[1] = "\u00e4";
            v144[2] = v142;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v608 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v608 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v150 = NewGlobalRef(v608);
            v608 = sub_46EF4360ED20(a1, 95678, v150);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v15 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v15[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v25 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v609 = (int)(v25.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v29 = new HashMap();
        if (v29 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v29 == 0) {
            // goto LABEL_409;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v615 = v609;
        if (((int)(NativeSupport.raw(95679, v608))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v152 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v154 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v157 = env;
            NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v154[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v154[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Be.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v614 = v152.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v617 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v617[0] = Long.TYPE;
            v617[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v178 = new Object[3];
            v178[0] = v152;
            v178[1] = "\u00e4";
            v178[2] = v176;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v608 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v608 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v184 = NewGlobalRef(v608);
            v608 = sub_46EF4360ED20(a1, 95679, v184);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v33 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v38 = Long.valueOf();
        v33[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (self.L == 0) {
            // goto LABEL_4;
        }
        if (v43 == 0) {
            // goto LABEL_409;
        }
        v609 = v43.L();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.values == 0) {
            // goto LABEL_4;
        }
        if (v609 == 0) {
            // goto LABEL_409;
        }
        v609 = v609.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v609 == 0) {
            // label LABEL_409:
            // label LABEL_410:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_411:
            // goto LABEL_4;
        }
        v609 = v609.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v613 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v609 == 0) {
                // goto LABEL_409;
            }
            v609 = (int)(v609.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v609) == 0) {
                // goto LABEL_214;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v609 == 0) {
                // goto LABEL_409;
            }
            v609 = v609.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xC.class == 0) {
                // goto LABEL_4;
            }
            if ((v609 instanceof xC) == 0) {
                // goto LABEL_410;
            }
            if (Rf.class == 0) {
                // goto LABEL_4;
            }
            if (Rf.y == 0) {
                // goto LABEL_4;
            }
            v610 = Rf.y(v609);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0E.class == 0) {
                // goto LABEL_4;
            }
            if (self.k == 0) {
                // goto LABEL_4;
            }
            if (v609 == 0) {
                // goto LABEL_409;
            }
            v609 = v609.k(v610);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v610 = v615;
            if (((int)v615) == 0) {
                v610 = 0;
                // goto LABEL_80;
            }
            if (v609 != 0) {
                break;
            }
            if (((int)v613) >= 0xFF) {
                // goto LABEL_139;
            }
            // label LABEL_137:
            v114 = v613 + 1;
            // label LABEL_140:
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (CJQ.class == 0) {
            // goto LABEL_338;
        }
        if (self.p == 0) {
            // goto LABEL_338;
        }
        if (v609 == 0) {
            v350 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_338:
                v351 = NativeSupport.exceptionOccurred();
            } else {
                v351 = NativeSupport.raw(a1);
            }
            v188 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            if ((NativeSupport.raw(a1, v351, Pl.class)) == 0) {
                v405 = v351 instanceof Pl;
                // label LABEL_498:
                if (v405 == 0) {
                    // goto LABEL_540;
                }
                if (((int)(NativeSupport.raw(95682, v608))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v514 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v516 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v516[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v516[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v516[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v523 = MethodType.methodType();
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
                    v514.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v528 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v528[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v528[1] = Long.TYPE;
                    v528[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v537 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v539 = new Object[3];
                    v539[0] = v514;
                    v539[1] = "\u00e4";
                    v539[2] = v537;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v608 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v608 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v545 = NewGlobalRef(v608);
                    v608 = sub_46EF4360ED20(a1, 95682, v545);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v547 = new Object[3];
                v547[0] = v351;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v552 = Long.valueOf();
                v547[1] = v552;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v553 = Long.valueOf();
                v547[2] = v553;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v557 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v557 != 0) {
                    // label LABEL_408:
                    Throw();
                    // goto LABEL_4;
                }
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_411;
            }
            if (((int)(NativeSupport.raw(95681, v608))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                if (lookup == 0) {
                    // goto LABEL_495;
                }
                v355 = Object.lookup();
                // goto LABEL_495;
                v357 = env;
                if (Class.class == 0) {
                    // goto LABEL_389;
                }
                v358 = NativeSupport.raw(a1, 3, Class.class, 0);
                v357 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_389;
                }
                NativeSupport.raw(a1, v358, 0, MethodHandles.Lookup.class);
                v357 = env;
                if (String.class == 0) {
                    // goto LABEL_389;
                }
                NativeSupport.raw(a1, v358, 1, String.class);
                v357 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_389;
                }
                NativeSupport.raw(a1, v358, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_495;
                }
                v365 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_495;
                }
                // goto LABEL_495;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_495;
                }
                v367 = env;
                if (self.findStatic == 0) {
                    v406 = NativeSupport.raw(a1);
                    // goto LABEL_496;
                }
                v598 = NativeSupport.raw(a1, aBxes);
                v615 = v355.findStatic();
                // goto LABEL_495;
                v357 = env;
                if (Class.class == 0) {
                    // goto LABEL_389;
                }
                v371 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v365, MethodHandles.Lookup.class);
                v357 = env;
                if (Object.class == 0) {
                    // goto LABEL_389;
                }
                NativeSupport.raw(a1, v371, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_495:
                    v406 = NativeSupport.exceptionOccurred();
                    // goto LABEL_496;
                }
                v376 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_581:
                    v406 = NativeSupport.raw(a1);
                    // goto LABEL_496;
                }
                v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v371[1] = v378;
                v371[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_495;
                }
                v381 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_495;
                }
                v357 = env;
                if (Object.class == 0) {
                    // label LABEL_389:
                    v406 = NativeSupport.raw(a1);
                    // label LABEL_496:
                    v409 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_539;
                    }
                    v405 = NativeSupport.raw(a1, v406, Pl.class);
                    // goto LABEL_498;
                }
                v383 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
                v383[0] = v355;
                v383[1] = "\u00e4";
                v383[2] = v381;
                if (InternalUtil.class == 0) {
                    // goto LABEL_495;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_495;
                }
                v608 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_495;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_495;
                }
                v608 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_495;
                }
                v389 = NewGlobalRef(v608);
                v608 = sub_46EF4360ED20(a1, 95681, v389);
            }
            v357 = env;
            v391 = NativeSupport.raw(a1, 3, Object.class, 0);
            v391[0] = v351;
            if (Long.class == 0) {
                // goto LABEL_495;
            }
            if (Long.class == 0) {
                // goto LABEL_495;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_495;
            }
            v397 = Long.valueOf();
            v391[1] = v397;
            if (NativeSupport.hasException()) {
                // goto LABEL_495;
            }
            v398 = Long.valueOf();
            v391[2] = v398;
            if (NativeSupport.hasException()) {
                // goto LABEL_495;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_495;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_495;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_495;
            }
            v402 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_495;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_495;
            }
            if (v402 != 0) {
                Throw();
                // goto LABEL_495;
            }
            v376 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_495;
            // goto LABEL_581;
            // goto LABEL_389;
        }
        v609 = (int)(v402.p());
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        if (((int)v609) == 0) {
            v609 = v615;
            if (((int)v613) >= 0xFF) {
                // goto LABEL_139;
            }
            // goto LABEL_137;
        }
        // label LABEL_80:
        if (CJQ.class == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // goto LABEL_4;
        }
        if (v609 == 0) {
            // goto LABEL_409;
        }
        v609 = v609.e();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.S == 0) {
            // goto LABEL_4;
        }
        v609 = Xf.S(v609);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v615) == 0) {
            // label LABEL_214:
            if (((int)(NativeSupport.raw(95686, v608))) != 0) {
                // goto LABEL_215;
            }
            // label LABEL_333:
            v347 = NativeSupport.exceptionOccurred();
            // goto LABEL_445;
            v205 = env;
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v205 = env;
            NativeSupport.raw(a1, v314, 0, MethodHandles.Lookup.class);
            v205 = env;
            NativeSupport.raw(a1, v314, 1, String.class);
            v205 = env;
            NativeSupport.raw(a1, v314, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_333;
            }
            v321 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            // goto LABEL_333;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_333;
            }
            v323 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v613 = v312.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_333;
                }
                v329 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v205 = env;
                if (Class.class == 0) {
                    // goto LABEL_335;
                }
                v331 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                v329 = env;
                v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v331[0] = v336;
                v331[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                v339 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v205 = env;
                v341 = NativeSupport.raw(a1, 3, Object.class, 0, v331, v321);
                v341[0] = v312;
                v341[1] = "\u00e4";
                v341[2] = v339;
                v608 = InternalUtil.invokeMethodHandle();
                v608 = InternalUtil.spreadOf();
                v510 = NewGlobalRef(v608);
                v608 = sub_46EF4360ED20(a1, 95686, v510);
                // label LABEL_215:
                v205 = env;
                v206 = NativeSupport.raw(a1, 2, Object.class, 0);
                v212 = Long.valueOf();
                v206[0] = v212;
                v213 = Long.valueOf();
                v206[1] = v213;
                v217 = InternalUtil.invokeSpread();
                v610 = (int)(v217.booleanValue());
                if (((int)v610) == 0) {
                    v610 = v615 == 0;
                    if (((int)(NativeSupport.raw(95689, v608))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v220 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v222 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v222[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v222[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v222[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v229 = MethodType.methodType();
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
                        v220.findStatic();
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
                        v237 = new Class[3];
                        if (Boolean.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v237[0] = Boolean.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v237[1] = Long.TYPE;
                        v237[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v249 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v251 = new Object[3];
                        v251[0] = v220;
                        v251[1] = "\u00e4";
                        v251[2] = v249;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v608 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v608 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v257 = NewGlobalRef(v608);
                        v608 = sub_46EF4360ED20(a1, 95689, v257);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v259 = new Object[3];
                    if (Boolean.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Boolean.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v263 = Boolean.valueOf();
                    v259[0] = v263;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v268 = Long.valueOf();
                    v259[1] = v268;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v269 = Long.valueOf();
                    v259[2] = v269;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_4;
                    }
                }
                if (0 != 0) {
                    PopLocalFrame(v29);
                }
                return null;
                // goto LABEL_333;
                // goto LABEL_335;
                // goto LABEL_333;
                // goto LABEL_335;
                v347 = NativeSupport.raw(a1);
            } else {
                v347 = NativeSupport.raw(a1);
            }
            // label LABEL_445:
            v459 = env;
            if (Pl.class == 0) {
                // goto LABEL_577;
            }
            if ((NativeSupport.raw(a1, v347, Pl.class)) == 0) {
                // goto LABEL_540;
            }
            if (((int)(NativeSupport.raw(95687, v608))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_544;
                }
                if (lookup == 0) {
                    // goto LABEL_544;
                }
                v475 = Object.lookup();
                // goto LABEL_544;
                v461 = env;
                if (Class.class == 0) {
                    // goto LABEL_489;
                }
                v477 = NativeSupport.raw(a1, 3, Class.class, 0);
                v461 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v477, 0, MethodHandles.Lookup.class);
                v461 = env;
                if (String.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v477, 1, String.class);
                v461 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v477, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_544;
                }
                v484 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                // goto LABEL_544;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_544;
                }
                v486 = env;
                if (self.findStatic == 0) {
                    v509 = NativeSupport.raw(a1);
                    // label LABEL_545:
                    v459 = env;
                    if ((NativeSupport.raw(a1, v509, Pl.class)) == 0) {
                        // goto LABEL_540;
                    }
                    if (((int)(NativeSupport.raw(95688, v608))) != 0) {
                        // goto LABEL_398;
                    }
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
                    v586[1] = "\u00e4";
                    v586[2] = v584;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v608 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v608 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v455 = NewGlobalRef(v608);
                    // label LABEL_576:
                    v608 = sub_46EF4360ED20(a1, 95688, v455);
                    // goto LABEL_398;
                    // label LABEL_577:
                    NativeSupport.raw(a1);
                    // goto LABEL_540;
                }
                v600 = NativeSupport.raw(a1, aBxes);
                v615 = v475.findStatic();
                // goto LABEL_544;
                v461 = env;
                if (Class.class == 0) {
                    // goto LABEL_489;
                }
                v490 = NativeSupport.raw(a1, 3, Class.class, 0, v600, v484, InternalUtil.class);
                v461 = env;
                if (Object.class == 0) {
                    // goto LABEL_489;
                }
                NativeSupport.raw(a1, v490, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_544;
                }
                v495 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_579:
                    v509 = NativeSupport.raw(a1);
                    // goto LABEL_545;
                }
                v497 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v490[1] = v497;
                v490[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_544;
                }
                v500 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                v461 = env;
                if (Object.class == 0) {
                    // label LABEL_489:
                    v509 = NativeSupport.raw(a1);
                    // goto LABEL_545;
                }
                v502 = NativeSupport.raw(a1, 3, Object.class, 0, v490);
                v502[0] = v475;
                v502[1] = "\u00e4";
                v502[2] = v500;
                if (InternalUtil.class == 0) {
                    // goto LABEL_544;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_544;
                }
                v608 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_544;
                }
                v608 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                v508 = NewGlobalRef(v608);
                v608 = sub_46EF4360ED20(a1, 95687, v508);
            }
            v461 = env;
            v462 = NativeSupport.raw(a1, 3, Object.class, 0);
            v462[0] = v509;
            if (Long.class == 0) {
                // goto LABEL_544;
            }
            if (Long.class == 0) {
                // goto LABEL_544;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_544;
            }
            v468 = Long.valueOf();
            v462[1] = v468;
            if (NativeSupport.hasException()) {
                // goto LABEL_544;
            }
            v469 = Long.valueOf();
            v462[2] = v469;
            if (NativeSupport.hasException()) {
                // goto LABEL_544;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_544;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_544;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_544;
            }
            v473 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_544;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_544;
            }
            if (v473 != 0) {
                Throw();
                // label LABEL_544:
                v509 = NativeSupport.exceptionOccurred();
                // goto LABEL_545;
            }
            v495 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_544;
            // goto LABEL_579;
            // goto LABEL_489;
            // label LABEL_335:
            v347 = NativeSupport.raw(a1);
            // goto LABEL_445;
        }
        if (((int)(NativeSupport.raw(95683, v608))) != 0) {
            // goto LABEL_116;
        }
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        if (lookup == 0) {
            // goto LABEL_197;
        }
        v65 = Object.lookup();
        // goto LABEL_197;
        v67 = env;
        if (Class.class == 0) {
            // goto LABEL_305;
        }
        v68 = NativeSupport.raw(a1, 3, Class.class, 0);
        v67 = env;
        // label LABEL_305:
        v185 = NativeSupport.raw(a1);
        // goto LABEL_198;
        NativeSupport.raw(a1, v68, 2, v71);
        if (methodType == 0) {
            // goto LABEL_197;
        }
        v74 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        // goto LABEL_197;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        v76 = env;
        if (self.findStatic == 0) {
            v185 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v592 = NativeSupport.raw(a1, aBxes);
        v621 = v65.findStatic();
        // goto LABEL_197;
        v67 = env;
        if (Class.class == 0) {
            // goto LABEL_305;
        }
        v81 = NativeSupport.raw(a1, 2, Class.class, 0, v592, v74, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        v85 = env;
        v87 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v81[0] = v87;
        v81[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        v90 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v67 = env;
        if (Object.class == 0) {
            // goto LABEL_305;
        }
        v92 = NativeSupport.raw(a1, 3, Object.class, 0, v81);
        v92[0] = v65;
        v92[1] = "\u00f4";
        v92[2] = v90;
        // label LABEL_197:
        v185 = NativeSupport.exceptionOccurred();
        // goto LABEL_198;
        v98 = NewGlobalRef(v608);
        v608 = sub_46EF4360ED20(a1, 95683, v98);
        // label LABEL_116:
        v100 = env;
        v101 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_197;
        }
        v107 = Long.valueOf();
        v101[0] = v107;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v108 = Long.valueOf();
        v101[1] = v108;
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
        v112 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (v473 != v112) {
            if (Map.class == 0) {
                // goto LABEL_394;
            }
            if (self.put == 0) {
                // goto LABEL_394;
            }
            if (v29 == 0) {
                // goto LABEL_392;
            }
            v609 = v29.put(v609);
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
        }
        v609 = v615;
        if (((int)v613) >= 0xFF) {
            // label LABEL_139:
            // goto LABEL_140;
        }
        // goto LABEL_137;
        v186 = NativeSupport.raw(a1);
        v188 = env;
        if ((NativeSupport.raw(a1, v186, Pl.class)) == 0) {
            if ((v186 instanceof Pl) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_397;
        }
        // label LABEL_200:
        if (((int)(NativeSupport.raw(95684, v608))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            if (lookup == 0) {
                // goto LABEL_394;
            }
            v274 = Object.lookup();
            // goto LABEL_394;
            v191 = env;
            if (Class.class == 0) {
                // goto LABEL_334;
            }
            v276 = NativeSupport.raw(a1, 3, Class.class, 0);
            v191 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
            v191 = env;
            if (String.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v276, 1, String.class);
            v191 = env;
            if (MethodType.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v276, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_394;
            }
            v283 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            // goto LABEL_394;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            v285 = env;
            if (self.findStatic == 0) {
                v348 = NativeSupport.raw(a1);
                // label LABEL_395:
                v409 = env;
                if ((NativeSupport.raw(a1, v348, Pl.class)) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_397;
                // label LABEL_539:
                NativeSupport.raw(a1);
                // goto LABEL_540;
            }
            v597 = NativeSupport.raw(a1, aBxes);
            v615 = v274.findStatic();
            // goto LABEL_394;
            v191 = env;
            if (Class.class == 0) {
                // goto LABEL_334;
            }
            v289 = NativeSupport.raw(a1, 3, Class.class, 0, v597, v283, MethodHandles.Lookup.class);
            v191 = env;
            if (Object.class == 0) {
                // goto LABEL_334;
            }
            NativeSupport.raw(a1, v289, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_394;
            }
            v294 = env;
            if (Long.TYPE == 0) {
                // label LABEL_440:
                v348 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v289[1] = v296;
            v289[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v191 = env;
            if (Object.class == 0) {
                // label LABEL_334:
                v348 = NativeSupport.raw(a1);
                // goto LABEL_395;
            }
            v301 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
            v301[0] = v274;
            v301[1] = "\u00e4";
            v301[2] = v299;
            if (InternalUtil.class == 0) {
                // goto LABEL_394;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_394;
            }
            v608 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_394;
            }
            v608 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_394;
            }
            v307 = NewGlobalRef(v608);
            v608 = sub_46EF4360ED20(a1, 95684, v307);
        }
        v191 = env;
        v192 = NativeSupport.raw(a1, 3, Object.class, 0);
        v192[0] = v186;
        if (Long.class == 0) {
            // goto LABEL_394;
        }
        if (Long.class == 0) {
            // goto LABEL_394;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_394;
        }
        v198 = Long.valueOf();
        v192[1] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        v199 = Long.valueOf();
        v192[2] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_394;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_394;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_394;
        }
        v203 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_394;
        }
        if (v203 != 0) {
            Throw();
            // label LABEL_394:
            v348 = NativeSupport.exceptionOccurred();
            // goto LABEL_395;
        }
        // label LABEL_392:
        v294 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_394;
        // goto LABEL_440;
        // goto LABEL_334;
        // label LABEL_541:
        NativeSupport.raw(a1);
        // goto LABEL_540;
        v185 = NativeSupport.raw(a1);
        // label LABEL_198:
        v188 = env;
        if (Pl.class == 0) {
            // goto LABEL_541;
        }
        if ((NativeSupport.raw(a1, v185, Pl.class)) != 0) {
            // goto LABEL_200;
        }
        if ((v185 instanceof Pl) == 0) {
            // label LABEL_540:
            Throw(v185);
            // goto LABEL_4;
        }
        // label LABEL_397:
        if (((int)(NativeSupport.raw(95685, v608))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v424 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v426 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v426[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v426[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v426[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v433 = MethodType.methodType();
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
            v424.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v438 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v438[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v438[1] = Long.TYPE;
            v438[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v447 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v449 = new Object[3];
            v449[0] = v424;
            v449[1] = "\u00e4";
            v449[2] = v447;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v608 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v608 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v455 = NewGlobalRef(v608);
            // goto LABEL_576;
        }
        // label LABEL_398:
        v411 = new Object[3];
        v411[0] = v185;
        v416 = Long.valueOf();
        v411[1] = v416;
        v417 = Long.valueOf();
        v411[2] = v417;
        v421 = InternalUtil.invokeSpread();
        if (v421 == 0) {
            // goto LABEL_409;
        }
        // goto LABEL_408;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36250500  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void I(Object[] arg0) {
            byte v10;
            long v13;
            long v19;
            long v24;
            long v25;
            long v26;
            long v30;
            byte v32;
            byte v35;
            long v37;
            byte v43;
            long v45;
            byte v48;
            int v52;
            long v57;
            long v59;
            long v62;
            long v67;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v94;
            long v97;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            byte v116;
            long v118;
            long v120;
            long v127;
            long v129;
            long v133;
            long v138;
            long v139;
            long v143;
            long v145;
            long v151;
            long v153;
            long v155;
            long v161;
            long v162;
            long v166;
            long v169;
            long v171;
            long v178;
            long v183;
            long v186;
            long v194;
            long v196;
            long v202;
            long v204;
            long v210;

        if (arg0 == 0) {
            // goto LABEL_154;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_155;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_59:
            // label LABEL_60:
            // goto LABEL_155;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (self.longValue == 0) {
            // goto LABEL_157;
        }
        if (arg0[1] == 0) {
            // goto LABEL_154;
        }
        v13 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Be.class == 0) {
            // goto LABEL_157;
        }
        if (Be.a == 0) {
            // goto LABEL_157;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (((int)(NativeSupport.raw(95690, v210))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            if (lookup == 0) {
                // goto LABEL_157;
            }
            v57 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            // goto LABEL_157;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v59 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_157;
            }
            v59[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            v59[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_157;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            if (self.findStatic == 0) {
                // goto LABEL_157;
            }
            v57.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (Boolean.class == 0) {
                // goto LABEL_157;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_157;
            }
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v74 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_157;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_157;
            }
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            v85 = new Object[3];
            v85[0] = v57;
            v85[1] = "\u00e4";
            v85[2] = v83;
            if (InternalUtil.class == 0) {
                // goto LABEL_157;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_157;
            }
            v210 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_157;
            }
            v210 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            v91 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 95690, v91);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = v13 ^ Be.a;
        v26 = Long.valueOf();
        v19[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v32 = v30.booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Collection.class == 0) {
            // goto LABEL_157;
        }
        v35 = arg0[0] instanceof Collection;
        if (v35 != 0) {
            if (Collection.class == 0) {
                // goto LABEL_157;
            }
            if (self.iterator == 0) {
                // goto LABEL_157;
            }
            if (arg0[0] != 0) {
                v37 = arg0[0].iterator();
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_157;
                }
                LOBYTE(v57) = v32;
                while (1) {
                    if (self.hasNext == 0) {
                        // goto LABEL_157;
                    }
                    if (v37 == 0) {
                        // goto LABEL_154;
                    }
                    v43 = v37.hasNext();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    if (v43 == 0) {
                        // goto LABEL_157;
                    }
                    if (self.next == 0) {
                        // goto LABEL_157;
                    }
                    v45 = v37.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    if (xC.class == 0) {
                        // goto LABEL_157;
                    }
                    if ((v45 instanceof xC) == 0) {
                        // goto LABEL_60;
                    }
                    if (v32 == 0) {
                        break;
                    }
                    if (xC.class == 0) {
                        // goto LABEL_91;
                    }
                    if (self.h == 0) {
                        // goto LABEL_91;
                    }
                    if (v45 == 0) {
                        v93 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_91:
                            v94 = NativeSupport.exceptionOccurred();
                        } else {
                            v94 = NativeSupport.raw(a1);
                        }
                        v97 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_189;
                        }
                        if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                            v116 = v94 instanceof Pl;
                            // goto LABEL_141;
                        }
                        if (((int)(NativeSupport.raw(95691, v210))) != 0) {
                            // goto LABEL_95;
                        }
                        v118 = Object.lookup();
                        v100 = env;
                        if (Class.class == 0) {
                            // goto LABEL_138;
                        }
                        v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v100 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_138;
                        }
                        NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                        v100 = env;
                        if (String.class == 0) {
                            // goto LABEL_138;
                        }
                        NativeSupport.raw(a1, v120, 1, String.class);
                        v100 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_138;
                        }
                        NativeSupport.raw(a1, v120, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_111;
                        }
                        v127 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_111;
                        }
                        // goto LABEL_111;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_111;
                        }
                        v129 = env;
                        if (self.findStatic == 0) {
                            v115 = NativeSupport.raw(a1);
                            // goto LABEL_139;
                        }
                        v204 = NativeSupport.raw(a1, aBxes);
                        v118.findStatic();
                        // goto LABEL_111;
                        v100 = env;
                        if (Class.class == 0) {
                            // goto LABEL_138;
                        }
                        v133 = NativeSupport.raw(a1, 3, Class.class, 0, v204, v127);
                        v100 = env;
                        if (Object.class == 0) {
                            // goto LABEL_138;
                        }
                        NativeSupport.raw(a1, v133, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_111;
                        }
                        v138 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_196;
                        }
                        v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v133[1] = v139;
                        v133[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_111;
                        }
                        v143 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_111;
                        }
                        v100 = env;
                        if (Object.class == 0) {
                            // goto LABEL_138;
                        }
                        v145 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
                        v145[0] = v118;
                        v145[1] = "\u00e4";
                        v145[2] = v143;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_111;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_111;
                        }
                        v210 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_111;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_111;
                        }
                        v210 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_111;
                        }
                        v151 = NewGlobalRef(v210);
                        v210 = sub_46EF4360ED20(a1, 95691, v151);
                        // label LABEL_95:
                        v100 = env;
                        if (Object.class == 0) {
                            // label LABEL_138:
                            v115 = NativeSupport.raw(a1);
                            // goto LABEL_139;
                        }
                        v101 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v101[0] = v94;
                        v107 = Long.valueOf();
                        v101[1] = v107;
                        v108 = Long.valueOf();
                        v101[2] = v108;
                        v112 = InternalUtil.invokeSpread();
                        v114 = env;
                        if (NativeSupport.hasException()) {
                            v115 = NativeSupport.raw(a1);
                            // goto LABEL_139;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v112 != 0) {
                                Throw(v112);
                                // goto LABEL_111;
                            }
                            v138 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_111;
                            // label LABEL_196:
                            v115 = NativeSupport.raw(a1);
                            // label LABEL_139:
                            v153 = env;
                            if (Pl.class != 0) {
                                v116 = NativeSupport.raw(a1, v115, Pl.class);
                                // label LABEL_141:
                                if (v116 != 0) {
                                    if (((int)(NativeSupport.raw(95692, v210))) != 0) {
                                        // goto LABEL_143;
                                    }
                                    v169 = Object.lookup();
                                    v171 = new Class[3];
                                    v171[0] = MethodHandles.Lookup.class;
                                    v171[1] = String.class;
                                    v171[2] = MethodType.class;
                                    v178 = MethodType.methodType();
                                    v169.findStatic();
                                    v183 = new Class[3];
                                    v186 = env;
                                    NativeSupport.raw(a1, v183, 0, Object.class);
                                    v183[1] = Long.TYPE;
                                    v183[2] = Long.TYPE;
                                    v194 = MethodType.methodType();
                                    v196 = new Object[3];
                                    v196[0] = v169;
                                    v196[1] = "\u00e4";
                                    v196[2] = v194;
                                    v210 = InternalUtil.invokeMethodHandle();
                                    v210 = InternalUtil.spreadOf();
                                    v202 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(a1, 95692, v202);
                                    // label LABEL_143:
                                    v155 = new Object[3];
                                    v155[0] = v115;
                                    v161 = Long.valueOf();
                                    v155[1] = v161;
                                    v162 = Long.valueOf();
                                    v155[2] = v162;
                                    v166 = InternalUtil.invokeSpread();
                                    if (v166 == 0) {
                                        // goto LABEL_154;
                                    }
                                    Throw(v166);
                                    // goto LABEL_157;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            // label LABEL_189:
                            Throw(v115);
                            // goto LABEL_157;
                        }
                        // label LABEL_111:
                        v115 = NativeSupport.exceptionOccurred();
                        // goto LABEL_139;
                    }
                    v48 = v45.h();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_91;
                    }
                    if (v25 < 2) {
                        // goto LABEL_53;
                    }
                    if (v48 == 0) {
                        break;
                    }
                    // label LABEL_54:
                    if (0 >= 0xFF) {
                    } else {
                        v52 = 0 + 1;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_157;
                    }
                }
                if (xC.class == 0) {
                    // goto LABEL_157;
                }
                if (self.b == 0) {
                    // goto LABEL_157;
                }
                if (v45 == 0) {
                    // goto LABEL_154;
                }
                v45.b();
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                // label LABEL_53:
                if (Long.TYPE == 0) {
                    // goto LABEL_157;
                }
                // goto LABEL_54;
            }
            // label LABEL_154:
            // label LABEL_155:
            // goto LABEL_157;
        }
        // goto LABEL_59;
        // label LABEL_157:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36252770  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void X(Object[] arg0) {
            byte v14;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v35;
            long v44;
            long v49;
            long v51;
            long v58;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v90;
            long v91;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            byte v111;
            long v112;
            long v114;
            long v115;
            long v119;
            long v123;
            long v127;
            long v130;
            long v131;
            long v135;
            long v139;
            long v143;
            long v151;
            long v155;
            long v162;
            long v164;
            long v168;
            long v173;
            long v175;
            long v178;
            long v180;
            long v186;
            long v188;
            long v190;
            long v191;
            long v197;
            long v198;
            long v202;
            long v204;
            long v205;
            long v207;
            long v214;
            long v216;
            long v220;
            long v225;
            long v227;
            long v230;
            long v232;
            long v238;
            long v241;
            long v246;
            long v247;
            long v251;
            long v254;
            long v256;
            long v263;
            long v268;
            long v277;
            long v279;
            long v285;
            long v289;
            long v290;
            long v296;
            long v300;
            long v303;
            long v307;
            long v308;
            long v309;
            long v313;
            long v315;
            long v317;
            long v323;
            long v328;
            long v329;
            long v331;
            long v337;
            long v341;
            long v344;
            long v348;
            long v349;
            long v353;
            long v355;
            long v357;
            long v363;
            long v366;
            long v367;
            long v369;
            long v371;
            long v376;
            long v377;
            long v378;
            long v379;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[2] instanceof C0E) == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof xC) == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v14 = arg0[0] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] == 0) {
            // goto LABEL_258;
        }
        v17 = arg0[0].longValue();
        v21 = Be.a ^ v17;
        if (((int)(NativeSupport.raw(95693, v377))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "\u00e4";
            v77[2] = v75;
            v377 = InternalUtil.invokeMethodHandle();
            v377 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v377);
            v377 = sub_46EF4360ED20(a1, 95693, v83);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = (int)(v33.booleanValue());
        if (v35 != 0) {
            // goto LABEL_35;
        }
        if (xC.class == 0) {
            // goto LABEL_88;
        }
        if (self.h == 0) {
            // goto LABEL_88;
        }
        if (arg0[1] == 0) {
            v90 = env;
            if (NullPointerException.class == 0) {
                v91 = NativeSupport.raw(a1);
                // label LABEL_89:
                v87 = env;
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    v111 = v91 instanceof Pl;
                    // label LABEL_199:
                    if (v111 == 0) {
                        // goto LABEL_368;
                    }
                    // label LABEL_200:
                    if (((int)(NativeSupport.raw(95698, v377))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_217;
                        }
                        if (lookup == 0) {
                            // goto LABEL_217;
                        }
                        v204 = Object.lookup();
                        // goto LABEL_217;
                        v190 = env;
                        if (Class.class == 0) {
                            // goto LABEL_243;
                        }
                        v207 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v190 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_243;
                        }
                        NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
                        v190 = env;
                        if (String.class == 0) {
                            // goto LABEL_243;
                        }
                        NativeSupport.raw(a1, v207, 1, String.class);
                        v190 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_243;
                        }
                        NativeSupport.raw(a1, v207, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_217;
                        }
                        v214 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_217;
                        }
                        // goto LABEL_217;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_217;
                        }
                        v216 = env;
                        if (self.findStatic == 0) {
                            v205 = NativeSupport.raw(a1);
                            // goto LABEL_244;
                        }
                        v367 = NativeSupport.raw(a1, aBxes);
                        v204.findStatic();
                        // goto LABEL_217;
                        v190 = env;
                        if (Class.class == 0) {
                            // goto LABEL_243;
                        }
                        v220 = NativeSupport.raw(a1, 3, Class.class, 0, v367, v214);
                        v190 = env;
                        if (Object.class == 0) {
                            // goto LABEL_243;
                        }
                        NativeSupport.raw(a1, v220, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_217;
                        }
                        v225 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_328:
                            v205 = NativeSupport.raw(a1);
                            // label LABEL_244:
                            v188 = env;
                            if ((NativeSupport.raw(a1, v205, Pl.class)) != 0) {
                                // goto LABEL_246;
                            }
                            // label LABEL_368:
                            Throw(v205);
                            return;
                            // label LABEL_367:
                            NativeSupport.raw(a1);
                            // goto LABEL_368;
                        }
                        v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v220[1] = v227;
                        v220[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_217;
                        }
                        v230 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_217;
                        }
                        v190 = env;
                        if (Object.class == 0) {
                            // label LABEL_243:
                            v205 = NativeSupport.raw(a1);
                            // goto LABEL_244;
                        }
                        v232 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
                        v232[0] = v204;
                        v232[1] = "\u00e4";
                        v232[2] = v230;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_217;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_217;
                        }
                        v377 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_217;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_217;
                        }
                        v377 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_217;
                        }
                        v238 = NewGlobalRef(v377);
                        v377 = sub_46EF4360ED20(a1, 95698, v238);
                    }
                    v190 = env;
                    v191 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v191[0] = v91;
                    if (Long.class == 0) {
                        // goto LABEL_217;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_217;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_217;
                    }
                    v197 = Long.valueOf();
                    v191[1] = v197;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    v198 = Long.valueOf();
                    v191[2] = v198;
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
                    v202 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_217;
                    }
                    if (v202 != 0) {
                        Throw();
                        // label LABEL_217:
                        v205 = NativeSupport.exceptionOccurred();
                        // goto LABEL_244;
                    }
                    v225 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_217;
                    // goto LABEL_328;
                    // goto LABEL_243;
                }
                // label LABEL_91:
                if (((int)(NativeSupport.raw(95694, v377))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_108;
                    }
                    if (lookup == 0) {
                        // goto LABEL_108;
                    }
                    v109 = Object.lookup();
                    // goto LABEL_108;
                    v95 = env;
                    if (Class.class == 0) {
                        // goto LABEL_196;
                    }
                    v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v95 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_196;
                    }
                    NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
                    v95 = env;
                    if (String.class == 0) {
                        // goto LABEL_196;
                    }
                    NativeSupport.raw(a1, v155, 1, String.class);
                    v95 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_196;
                    }
                    NativeSupport.raw(a1, v155, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_108;
                    }
                    v162 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_108;
                    }
                    // goto LABEL_108;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_108;
                    }
                    v164 = env;
                    if (self.findStatic == 0) {
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_197;
                    }
                    v366 = NativeSupport.raw(a1, aBxes);
                    v109.findStatic();
                    // goto LABEL_108;
                    v95 = env;
                    if (Class.class == 0) {
                        // goto LABEL_196;
                    }
                    v168 = NativeSupport.raw(a1, 3, Class.class, 0, v366, v162);
                    v95 = env;
                    if (Object.class == 0) {
                        // goto LABEL_196;
                    }
                    NativeSupport.raw(a1, v168, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_108;
                    }
                    v173 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_327;
                    }
                    v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v168[1] = v175;
                    v168[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_108;
                    }
                    v178 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_108;
                    }
                    v95 = env;
                    if (Object.class == 0) {
                        // label LABEL_196:
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_197;
                    }
                    v180 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
                    v180[0] = v109;
                    v180[1] = "\u00e4";
                    v180[2] = v178;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_108;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_108;
                    }
                    v377 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_108;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_108;
                    }
                    v377 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_108;
                    }
                    v186 = NewGlobalRef(v377);
                    v377 = sub_46EF4360ED20(a1, 95694, v186);
                }
                v95 = env;
                v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                v96[0] = v205;
                if (Long.class == 0) {
                    // goto LABEL_108;
                }
                if (Long.class == 0) {
                    // goto LABEL_108;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_108;
                }
                v102 = Long.valueOf();
                v96[1] = v102;
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                v103 = Long.valueOf();
                v96[2] = v103;
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_108;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_108;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_108;
                }
                v107 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                if (v107 != 0) {
                    Throw();
                    // label LABEL_108:
                    v110 = NativeSupport.exceptionOccurred();
                    // label LABEL_197:
                    v188 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_367;
                    }
                    v111 = NativeSupport.raw(a1, v110, Pl.class);
                    // goto LABEL_199;
                }
                v173 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_108;
                // label LABEL_327:
                v110 = NativeSupport.raw(a1);
                // goto LABEL_197;
                // goto LABEL_196;
                // label LABEL_293:
                NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_88:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            v85 = NativeSupport.exceptionOccurred();
            v87 = env;
            if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                if ((v85 instanceof Pl) == 0) {
                    // goto LABEL_368;
                }
                // goto LABEL_200;
            }
            // goto LABEL_91;
            // goto LABEL_293;
        }
        if (((int)((int)(v107.h()))) != 0) {
            v112 = v21 ^ 0x1BD0401344259B20;
            if (((int)(NativeSupport.raw(95696, v377))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_166;
                }
                if (lookup == 0) {
                    // goto LABEL_166;
                }
                v378 = Object.lookup();
                // goto LABEL_166;
                v289 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                v289 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
                v289 = env;
                if (String.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v290, 1, String.class);
                v289 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_320;
                }
                NativeSupport.raw(a1, v290, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_166;
                }
                v296 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (Be.class == 0) {
                    // goto LABEL_166;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_166;
                }
                v300 = env;
                if (self.findStatic == 0) {
                    v151 = NativeSupport.raw(a1);
                    // goto LABEL_167;
                }
                v369 = NativeSupport.raw(a1, "a");
                v379 = v378.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (String.class == 0) {
                    // goto LABEL_166;
                }
                v289 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v303 = NativeSupport.raw(a1, 2, Class.class, 0, v369, v296);
                if (Integer.class == 0) {
                    // goto LABEL_166;
                }
                v307 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_332;
                }
                v308 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v309 = env;
                NativeSupport.raw(a1, v303, 0, v308);
                if (Long.class == 0) {
                    // label LABEL_166:
                    v151 = NativeSupport.exceptionOccurred();
                    // label LABEL_167:
                    v87 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_293;
                    }
                    if ((NativeSupport.raw(a1, v151, Pl.class)) != 0) {
                        // goto LABEL_200;
                    }
                    if ((v151 instanceof Pl) == 0) {
                        // goto LABEL_368;
                    }
                    // label LABEL_246:
                    if (((int)(NativeSupport.raw(95703, v377))) == 0) {
                        v254 = Object.lookup();
                        return;
                        v256 = new Class[3];
                        v256[0] = MethodHandles.Lookup.class;
                        v256[1] = String.class;
                        v256[2] = MethodType.class;
                        v263 = MethodType.methodType();
                        return;
                        v254.findStatic();
                        return;
                        v268 = new Class[3];
                        v268[0] = Object.class;
                        v268[1] = Long.TYPE;
                        v268[2] = Long.TYPE;
                        v277 = MethodType.methodType();
                        v279 = new Object[3];
                        v279[0] = v254;
                        v279[1] = "\u00e4";
                        v279[2] = v277;
                        v377 = InternalUtil.invokeMethodHandle();
                        v377 = InternalUtil.spreadOf();
                        v285 = NewGlobalRef(v377);
                        v377 = sub_46EF4360ED20(a1, 95703, v285);
                    }
                    v241 = new Object[3];
                    v241[0] = v151;
                    v246 = Long.valueOf();
                    v241[1] = v246;
                    v247 = Long.valueOf();
                    v241[2] = v247;
                    v251 = InternalUtil.invokeSpread();
                    if (v251 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_258;
                }
                v307 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_332;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v303[1] = v313;
                if (MethodType.class == 0) {
                    // goto LABEL_166;
                }
                v315 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                v289 = env;
                if (Object.class == 0) {
                    // label LABEL_320:
                    v151 = NativeSupport.raw(a1);
                    // goto LABEL_167;
                }
                v317 = NativeSupport.raw(a1, 3, Object.class, 0, v303);
                v317[0] = v378;
                v317[1] = "v";
                v317[2] = v315;
                if (InternalUtil.class == 0) {
                    // goto LABEL_166;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_166;
                }
                v377 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_166;
                }
                v377 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                v323 = NewGlobalRef(v377);
                v377 = sub_46EF4360ED20(a1, 95696, v323);
            }
            v114 = env;
            if (Object.class == 0) {
                v85 = NativeSupport.raw(a1);
                v87 = env;
                if (Pl.class == 0) {
                    // goto LABEL_293;
                }
                if ((NativeSupport.raw(a1, v85, Pl.class)) != 0) {
                    // goto LABEL_200;
                }
                if ((v85 instanceof Pl) == 0) {
                    // goto LABEL_368;
                }
                // goto LABEL_246;
            }
            v115 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_166;
            }
            if (Integer.class == 0) {
                // goto LABEL_166;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_166;
            }
            v119 = Integer.valueOf();
            v115[0] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_166;
            }
            v123 = Long.valueOf();
            v115[1] = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_166;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_166;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_166;
            }
            v127 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (C0E.class == 0) {
                // goto LABEL_166;
            }
            if (self.M == 0) {
                // goto LABEL_166;
            }
            if (v251 != 0) {
                if (((int)(v251.M(v127))) == 0) {
                    // goto LABEL_158;
                }
                if (((int)(NativeSupport.raw(95700, v377))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_336;
                    }
                    if (lookup == 0) {
                        // goto LABEL_336;
                    }
                    v328 = Object.lookup();
                    // goto LABEL_336;
                    v130 = env;
                    if (Class.class == 0) {
                        // goto LABEL_363;
                    }
                    v331 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v130 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v331, 0, MethodHandles.Lookup.class);
                    v130 = env;
                    if (String.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v331, 1, String.class);
                    v130 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v331, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_336;
                    }
                    v337 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_336;
                    }
                    if (Be.class == 0) {
                        // goto LABEL_336;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_336;
                    }
                    v341 = env;
                    if (self.findStatic == 0) {
                        v329 = NativeSupport.raw(a1);
                        // goto LABEL_364;
                    }
                    v371 = NativeSupport.raw(a1, "a");
                    v378 = v328.findStatic();
                    // goto LABEL_336;
                    v130 = env;
                    if (Class.class == 0) {
                        // goto LABEL_363;
                    }
                    v344 = NativeSupport.raw(a1, 2, Class.class, 0, v371, v337);
                    if (Integer.class == 0) {
                        // goto LABEL_336;
                    }
                    v348 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_371;
                    }
                    v349 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v344[0] = v349;
                    if (Long.class == 0) {
                        // label LABEL_336:
                        v329 = NativeSupport.exceptionOccurred();
                        // label LABEL_364:
                        v188 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_367;
                        }
                        if ((NativeSupport.raw(a1, v329, Pl.class)) == 0) {
                            // goto LABEL_368;
                        }
                        // goto LABEL_246;
                    }
                    v348 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_371;
                    }
                    v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v344[1] = v353;
                    if (MethodType.class == 0) {
                        // goto LABEL_336;
                    }
                    v355 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_336;
                    }
                    v130 = env;
                    if (Object.class == 0) {
                        // label LABEL_363:
                        v329 = NativeSupport.raw(a1);
                        // goto LABEL_364;
                    }
                    v357 = NativeSupport.raw(a1, 3, Object.class, 0, v344);
                    v357[0] = v328;
                    v357[1] = "v";
                    v357[2] = v355;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_336;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_336;
                    }
                    v377 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_336;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_336;
                    }
                    v377 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_336;
                    }
                    v363 = NewGlobalRef(v377);
                    v377 = sub_46EF4360ED20(a1, 95700, v363);
                }
                v130 = env;
                v131 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_336;
                }
                if (Integer.class == 0) {
                    // goto LABEL_336;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_336;
                }
                v135 = Integer.valueOf();
                v131[0] = v135;
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (Long.class == 0) {
                    // goto LABEL_336;
                }
                if (Long.class == 0) {
                    // goto LABEL_336;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_336;
                }
                v139 = Long.valueOf();
                v131[1] = v139;
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_336;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_336;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_336;
                }
                v143 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                if (C0E.class == 0) {
                    // goto LABEL_336;
                }
                if (self.k == 0) {
                    // goto LABEL_336;
                }
                if (arg0[2] != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_336;
                    }
                    if (CJQ.class == 0) {
                        // goto LABEL_336;
                    }
                    if (self.i == 0) {
                        // goto LABEL_336;
                    }
                    if ((arg0[2].k(v143)) != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_336;
                        }
                        if (xC.class == 0) {
                            // goto LABEL_336;
                        }
                        if (self.m == 0) {
                            // goto LABEL_336;
                        }
                        if (arg0[1] != 0) {
                            arg0[1].m((int)(arg0[2].k(v143).i()));
                            // goto LABEL_158;
                            // goto LABEL_336;
                        }
                    }
                }
                v348 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_336;
                // label LABEL_371:
                v329 = NativeSupport.raw(a1);
                // goto LABEL_364;
                // goto LABEL_363;
                // goto LABEL_166;
            }
            v307 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_166;
            // label LABEL_332:
            v151 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        // label LABEL_158:
        Xf.j(arg0[1], arg0[2]);
        // label LABEL_35:
        return;
        v376 = 2;
        if (arg0[1] != 0) {
            arg0[1][0] = /*value unresolved*/ null;
            if (arg0[1] != 0) {
                arg0[1][0] = /*value unresolved*/ null;
                v44 = Long.valueOf(v21 ^ 0x26CF245B3848);
        // [invalid target] v21 ^ 0x26CF245B3848[0] = /*value unresolved*/ null;
                Be.g(v21 ^ 0x26CF245B3848);
                return;
            }
        }
        // label LABEL_258:
    }

    // native EA: 0x46ef36256d70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void c(Object[] arg0) {
            byte v7;
            int v11;
            int v14;
            int v17;
            long v27;
            long v28;
            long v30;
            long v31;
            long v35;
            long v39;
            long v43;
            long v46;
            long v47;
            long v51;
            long v55;
            long v59;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v81;
            long v86;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v108;
            long v114;
            long v115;
            long v120;
            long v121;
            long v129;
            long v132;
            long v133;
            long v135;
            long v142;
            long v147;
            long v151;
            long v155;
            long v157;
            long v159;
            long v165;
            long v167;
            long v169;
            long v171;
            long v176;
            long v177;
            long v181;
            long v182;
            long v185;
            long v187;
            long v194;
            long v199;
            long v208;
            long v210;
            long v216;
            long v218;
            long v220;
            long v226;
            long v231;
            long v235;
            long v239;
            long v241;
            long v243;
            long v249;
            long v252;
            long v253;
            long v259;
            long v265;
            long v267;
            long v272;
            long v273;
            long v274;
            long v275;
            long v279;

        if (arg0 == 0) {
            // goto LABEL_127;
        }
        if (arg0.length <= 0) {
            // goto LABEL_127;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // label LABEL_127:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_264;
        }
        v11 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_264;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_129;
        }
        if ((arg0[4] instanceof Integer) == 0) {
            // goto LABEL_130;
        }
        if (arg0[4] == 0) {
            // goto LABEL_264;
        }
        v14 = arg0[4].intValue();
        if (arg0 == 0) {
            // goto LABEL_264;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_129;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_130;
        }
        if (arg0[2] == 0) {
            // goto LABEL_264;
        }
        v17 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_264;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_129;
        }
        if ((arg0[3] instanceof C0E) == 0) {
            // label LABEL_130:
            // goto LABEL_265;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_129:
            // goto LABEL_265;
        }
        if ((arg0[1] instanceof UI) == 0) {
            // goto LABEL_130;
        }
        v27 = ((v14 | (((long)v11) << 48)) | (((long)v17) << 32)) ^ Be.a;
        v279 = (((v14 | (((long)v11) << 48)) | (((long)v17) << 32)) ^ Be.a) ^ 0xB03E1954F10;
        v28 = v27 ^ 0x1BD06DDF81EBEC78;
        if (((int)(NativeSupport.raw(95695, v273))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_134;
            }
            if (lookup == 0) {
                // goto LABEL_134;
            }
            v129 = Object.lookup();
            // goto LABEL_134;
            v46 = env;
            if (Class.class == 0) {
                // goto LABEL_245;
            }
            v135 = NativeSupport.raw(a1, 3, Class.class, 0);
            v46 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
            v46 = env;
            if (String.class == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, v135, 1, String.class);
            v46 = env;
            if (MethodType.class == 0) {
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, v135, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_134;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v73 = env;
            if (self.findStatic == 0) {
                // goto LABEL_246;
            }
            v265 = NativeSupport.raw(a1, "a");
            v274 = v129.findStatic();
            // goto LABEL_134;
            v46 = env;
            if (Class.class == 0) {
                // goto LABEL_245;
            }
            v147 = NativeSupport.raw(a1, 2, Class.class, 0, v265, v142);
            if (Integer.class == 0) {
                // goto LABEL_134;
            }
            v79 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_249;
            }
            v151 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v147[0] = v151;
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            v79 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_249;
            }
            v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v147[1] = v155;
            if (MethodType.class == 0) {
                // goto LABEL_134;
            }
            v157 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_245;
            }
            v159 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
            v159[0] = v129;
            v159[1] = "v";
            v159[2] = v157;
            if (InternalUtil.class == 0) {
                // goto LABEL_134;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_134;
            }
            v273 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_134;
            }
            v273 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            v165 = NewGlobalRef(v273);
            v273 = sub_46EF4360ED20(a1, 95695, v165);
        }
        v30 = env;
        if (Object.class == 0) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        v31 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_169;
        }
        if (Integer.class == 0) {
            // goto LABEL_169;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_169;
        }
        v35 = Integer.valueOf();
        v31[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_169;
        }
        v39 = Long.valueOf();
        v31[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_169;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (C0E.class == 0) {
            // goto LABEL_169;
        }
        if (self.M == 0) {
            // goto LABEL_169;
        }
        if ((*(arg0 + 1)) != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (((int)(*(arg0 + 1).M(v43))) == 0) {
                // goto LABEL_251;
            }
            if (((int)(NativeSupport.raw(95697, v273))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_134;
                }
                if (lookup == 0) {
                    // goto LABEL_134;
                }
                v218 = Object.lookup();
                // goto LABEL_134;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_245;
                }
                v220 = NativeSupport.raw(a1, 3, Class.class, 0);
                v46 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
                v46 = env;
                if (String.class == 0) {
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, v220, 1, String.class);
                v46 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_245;
                }
                NativeSupport.raw(a1, v220, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_134;
                }
                v226 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                // goto LABEL_134;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_134;
                }
                v73 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_246;
                }
                v267 = NativeSupport.raw(a1, "a");
                v275 = v218.findStatic();
                // goto LABEL_134;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_245;
                }
                v231 = NativeSupport.raw(a1, 2, Class.class, 0, v267, v226);
                if (Integer.class == 0) {
                    // goto LABEL_134;
                }
                v79 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_249;
                }
                v235 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v231[0] = v235;
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                v79 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_249;
                }
                v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v231[1] = v239;
                if (MethodType.class == 0) {
                    // goto LABEL_134;
                }
                v241 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v46 = env;
                if (Object.class == 0) {
                    // goto LABEL_245;
                }
                v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
                v243[0] = v218;
                v243[1] = "v";
                v243[2] = v241;
                if (InternalUtil.class == 0) {
                    // goto LABEL_134;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_134;
                }
                v273 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_134;
                }
                v273 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v249 = NewGlobalRef(v273);
                v273 = sub_46EF4360ED20(a1, 95697, v249);
            }
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_245;
            }
            v47 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_134;
            }
            if (Integer.class == 0) {
                // goto LABEL_134;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_134;
            }
            v51 = Integer.valueOf();
            v47[0] = v51;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.class == 0) {
                // goto LABEL_134;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_134;
            }
            v55 = Long.valueOf();
            v47[1] = v55;
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_134;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_134;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_134;
            }
            v59 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (C0E.class == 0) {
                // goto LABEL_134;
            }
            if (self.k == 0) {
                // goto LABEL_134;
            }
            if ((*(arg0 + 1)) != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (CJQ.class == 0) {
                    // goto LABEL_134;
                }
                if (self.i == 0) {
                    // goto LABEL_134;
                }
                if ((*(arg0 + 1).k(v59)) != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    if (((int)(NativeSupport.raw(95699, v273))) != 0) {
                        // goto LABEL_109;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_134;
                    }
                    if (lookup == 0) {
                        // goto LABEL_134;
                    }
                    v63 = Object.lookup();
                    // goto LABEL_134;
                    v46 = env;
                    if (Class.class == 0) {
                        // goto LABEL_245;
                    }
                    v65 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v46 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_245;
                    }
                    NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
                    v46 = env;
                    if (String.class == 0) {
                        // goto LABEL_245;
                    }
                    NativeSupport.raw(a1, v65, 1, String.class);
                    v46 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_245;
                    }
                    NativeSupport.raw(a1, v65, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_134;
                    }
                    v71 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    // goto LABEL_134;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_134;
                    }
                    v73 = env;
                    NativeSupport.raw(a1, aBxes);
                    v274 = v63.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_134;
                    }
                    v79 = env;
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v46 = env;
                    if (Class.class == 0) {
                        // goto LABEL_245;
                    }
                    v81 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v46 = env;
                    if (Object.class == 0) {
                        // goto LABEL_245;
                    }
                    NativeSupport.raw(a1, v81, 0, Object.class);
                    if (Boolean.class == 0) {
                        // goto LABEL_134;
                    }
                    v79 = env;
                    v86 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v81[1] = v86;
                    if (Long.class == 0) {
                        // goto LABEL_134;
                    }
                    v79 = env;
                    v91 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v81[2] = v91;
                    v81[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_134;
                    }
                    v94 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    v46 = env;
                    if (Object.class == 0) {
                        // goto LABEL_245;
                    }
                    v96 = NativeSupport.raw(a1, 3, Object.class, 0, v81, v71);
                    v96[0] = v63;
                    v96[1] = "\u00fb";
                    v96[2] = v94;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_134;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_134;
                    }
                    v273 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_134;
                    }
                    v273 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_134;
                    }
                    v102 = NewGlobalRef(v273);
                    v273 = sub_46EF4360ED20(a1, 95699, v102);
                    // label LABEL_109:
                    v46 = env;
                    v104 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v104[0] = arg0[1];
                    v108 = Boolean.valueOf();
                    v104[1] = v108;
                    v114 = Long.valueOf();
                    v104[2] = v114;
                    v115 = Long.valueOf();
                    v104[3] = v115;
                    InternalUtil.invokeSpread();
                    v120 = env;
                    if (NativeSupport.hasException()) {
                        v121 = NativeSupport.raw(a1);
                        // label LABEL_135:
                        v132 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // label LABEL_139:
                            Throw(v121);
                            return;
                        }
                        if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                            // goto LABEL_139;
                        }
                        // goto LABEL_172;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        // label LABEL_251:
                        v252 = *(arg0 + 1);
                        v253 = *(arg0 + 1);
                        v272 = 2;
                        if ((*(arg0 + 1)) == 0) {
                            // goto LABEL_264;
                        }
                        v253[0] = /*value unresolved*/ null;
                        if (arg0[1] == 0) {
                            // goto LABEL_264;
                        }
                        arg0[1][0] = /*value unresolved*/ null;
                        v259 = Long.valueOf(v279);
                        v279[0] = /*value unresolved*/ null;
                        Be.g(v279);
                        return;
                    }
                    // label LABEL_134:
                    v121 = NativeSupport.exceptionOccurred();
                    // goto LABEL_135;
                    // label LABEL_245:
                    v121 = NativeSupport.raw(a1);
                    // goto LABEL_135;
                    // label LABEL_249:
                    v121 = NativeSupport.raw(a1);
                    // goto LABEL_135;
                    // label LABEL_246:
                    v121 = NativeSupport.raw(a1);
                    // goto LABEL_135;
                }
            }
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_134;
            // goto LABEL_249;
        }
        v167 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_169:
        v133 = NativeSupport.exceptionOccurred();
        // goto LABEL_170;
        v133 = NativeSupport.raw(a1);
        // label LABEL_170:
        v169 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        if ((NativeSupport.raw(a1, v133, Pl.class)) == 0) {
            // label LABEL_213:
            v182 = env;
            // goto LABEL_214;
        }
        // label LABEL_172:
        if (((int)(NativeSupport.raw(95701, v273))) == 0) {
            v185 = Object.lookup();
            return;
            v187 = new Class[3];
            v187[0] = MethodHandles.Lookup.class;
            v187[1] = String.class;
            v187[2] = MethodType.class;
            v194 = MethodType.methodType();
            return;
            v185.findStatic();
            return;
            v199 = new Class[3];
            v199[0] = Object.class;
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v185;
            v210[1] = "\u00e4";
            v210[2] = v208;
            v273 = InternalUtil.invokeMethodHandle();
            v273 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v273);
            v273 = sub_46EF4360ED20(a1, 95701, v216);
        }
        v171 = new Object[3];
        v171[0] = v133;
        v176 = Long.valueOf();
        v171[1] = v176;
        v177 = Long.valueOf();
        v171[2] = v177;
        v181 = InternalUtil.invokeSpread();
        if (v181 != 0) {
            v182 = env;
            // label LABEL_214:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_264;
    }

    // native EA: 0x46ef36259fd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void g(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v31;
            long v35;
            long v39;
            long v43;
            long v54;
            long v59;
            long v61;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v98;
            long v100;
            long v107;
            long v112;
            long v122;
            long v124;
            long v130;
            long v135;
            long v136;
            long v139;
            long v141;
            long v146;
            long v147;
            long v151;
            long v152;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            long v193;
            long v194;
            long v195;
            long v197;

        if (arg0 == 0) {
            // goto LABEL_66;
        }
        if (arg0.length <= 0) {
            // goto LABEL_66;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_66:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_144;
        }
        v195 = arg0[0].longValue();
        v14 = Be.a ^ v195;
        if (((int)(NativeSupport.raw(95702, v193))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00e4";
            v87[2] = v85;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 95702, v93);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v194 = (int)(v26.booleanValue());
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_145;
        }
        if ((arg0[2] instanceof C0E) == 0) {
            // goto LABEL_145;
        }
        if (((int)(NativeSupport.raw(95704, v193))) == 0) {
            v98 = Object.lookup();
            return;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return;
            v197 = v98.findStatic();
            return;
            v112 = new Class[2];
            v112[0] = Integer.TYPE;
            v112[1] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v98;
            v124[1] = "v";
            v124[2] = v122;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 95704, v130);
        }
        v31 = new Object[2];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v39 = Long.valueOf();
        v31[1] = v39;
        v43 = InternalUtil.invokeSpread();
        if (arg0[2] == 0) {
            // label LABEL_144:
            // label LABEL_145:
            return;
        }
        v195 = arg0[2].k(v43);
        v195 = v194;
        if ((v194 != 0) && (v195 == 0)) {
            return;
        }
        if (CJQ.class == 0) {
            // goto LABEL_129;
        }
        if (self.G == 0) {
            // goto LABEL_129;
        }
        if (v195 == 0) {
            // goto LABEL_126;
        }
        v194 = (int)(v195.G());
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (((int)v194) == 0) {
            return;
        }
        v195 = 1;
        if ((((int)v195) >= arg0.length) || (((int)v195) < 0)) {
            // goto LABEL_127;
        }
        v194 = arg0[v195];
        if (xr.class == 0) {
            // goto LABEL_129;
        }
        if ((v194 instanceof xr) == 0) {
            // goto LABEL_127;
        }
        if (self.n == 0) {
            // goto LABEL_129;
        }
        if (v195 == 0) {
            // label LABEL_126:
            // label LABEL_127:
            v135 = env;
            if (NullPointerException.class == 0) {
                v136 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_129:
            v136 = NativeSupport.exceptionOccurred();
            // goto LABEL_130;
        }
        v195 = v195.n();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (gO.class == 0) {
            // goto LABEL_129;
        }
        if (gO.class == 0) {
            // goto LABEL_129;
        }
        v54 = env;
        NativeSupport.raw(a1, gO.class, gO.V, v194);
        return;
        // goto LABEL_129;
        v136 = NativeSupport.raw(a1);
        // label LABEL_130:
        v139 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            // label LABEL_149:
            v152 = env;
            // goto LABEL_150;
        }
        if (((int)(NativeSupport.raw(95707, v193))) == 0) {
            v156 = Object.lookup();
            return;
            v158 = new Class[3];
            v158[0] = MethodHandles.Lookup.class;
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v165 = MethodType.methodType();
            return;
            v156.findStatic();
            return;
            v170 = new Class[3];
            v170[0] = Object.class;
            v170[1] = Long.TYPE;
            v170[2] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v156;
            v181[1] = "\u00e4";
            v181[2] = v179;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 95707, v187);
        }
        v141 = new Object[3];
        v141[0] = v136;
        v146 = Long.valueOf();
        v141[1] = v146;
        v147 = Long.valueOf();
        v141[2] = v147;
        v151 = InternalUtil.invokeSpread();
        if (v151 != 0) {
            v152 = env;
            // label LABEL_150:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_144;
    }

    // native EA: 0x46ef3625c140  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void h(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v34;
            long v35;
            long v39;
            long v45;
            long v49;
            long v53;
            long v57;
            long v61;
            long v63;
            long v69;
            long v71;
            long v78;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v114;
            long v120;
            long v126;
            long v129;
            long v131;
            long v135;
            long v137;
            long v139;
            long v142;
            long v147;
            long v153;
            long v163;
            long v165;
            long v171;
            long v173;
            long v174;
            long v176;
            long v179;
            long v180;
            long v186;
            long v187;
            long v191;
            byte v192;
            long v194;
            long v196;
            long v203;
            long v205;
            long v209;
            long v214;
            long v216;
            long v219;
            long v221;
            long v227;
            long v230;
            long v248;
            int v250;
            long v254;
            long v257;
            long v258;
            long v260;
            long v263;
            long v265;
            long v272;
            long v277;
            long v286;
            long v288;
            long v294;
            long v298;
            long v300;
            long v302;
            long v309;
            long v314;
            long v323;
            long v325;
            long v332;
            long v337;
            long v338;
            long v342;
            long v348;
            long v353;
            long v354;
            long v355;
            long v356;
            long v358;
            long v359;
            long v361;

        v356 = 0;
        if (arg0 == 0) {
            // goto LABEL_347;
        }
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        if (Long.class == 0) {
            // goto LABEL_350;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_66:
            // goto LABEL_348;
        }
        if (Long.class == 0) {
            // goto LABEL_350;
        }
        if (self.longValue == 0) {
            // goto LABEL_350;
        }
        if (arg0[0] == 0) {
            // label LABEL_347:
            // label LABEL_348:
            // goto LABEL_350;
        }
        v355 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (Be.class == 0) {
            // goto LABEL_350;
        }
        if (Be.a == 0) {
            // goto LABEL_350;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        v14 = Be.a ^ v355;
        if (((int)(NativeSupport.raw(95706, v353))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            if (lookup == 0) {
                // goto LABEL_350;
            }
            v69 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            // goto LABEL_350;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_350;
            }
            v71[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_350;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v71[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_350;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_350;
            }
            if (self.findStatic == 0) {
                // goto LABEL_350;
            }
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (Boolean.class == 0) {
                // goto LABEL_350;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_350;
            }
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v86 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_350;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_350;
            }
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = "\u00e4";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_350;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_350;
            }
            v353 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_350;
            }
            v353 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            v103 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 95706, v103);
        }
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_350;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_350;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_350;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_350;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (Boolean.class == 0) {
            // goto LABEL_350;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_350;
        }
        v354 = (int)(v26.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (((int)(NativeSupport.raw(95708, v353))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            if (lookup == 0) {
                // goto LABEL_350;
            }
            v105 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            // goto LABEL_350;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v107 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_350;
            }
            v107[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_350;
            }
            v107[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v107[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_350;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (Be.class == 0) {
                // goto LABEL_350;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_350;
            }
            if (self.findStatic == 0) {
                // goto LABEL_350;
            }
            v358 = v105.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            // goto LABEL_350;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v120 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_350;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_350;
            }
            v126 = GetStaticObjectField(Long.class);
            v120[0] = v126;
            v120[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            v131 = new Object[3];
            v131[0] = v105;
            v131[1] = "\u00e4";
            v131[2] = v129;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_350;
            }
            v353 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_350;
            }
            v353 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            v135 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 95708, v135);
        }
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        v29 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_350;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_350;
        }
        v34 = Long.valueOf();
        v29[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        v35 = Long.valueOf();
        v29[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_350;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_350;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        v355 = 1;
        if ((((int)v355) >= arg0.length) || (((int)v355) < 0)) {
            // label LABEL_64:
            // goto LABEL_348;
        }
        v354 = arg0[v355];
        if (C0E.class == 0) {
            // goto LABEL_350;
        }
        if ((v354 instanceof C0E) == 0) {
            // label LABEL_241:
            // goto LABEL_66;
        }
        v355 = 8376;
        v356 = v14 ^ 0x1020A50AA3CF183A;
        if (((int)(NativeSupport.raw(95709, v353))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            if (lookup == 0) {
                // goto LABEL_350;
            }
            v137 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            // goto LABEL_350;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v139 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_350;
            }
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_350;
            }
            v139[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v139[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_350;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (Be.class == 0) {
                // goto LABEL_350;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_350;
            }
            if (self.findStatic == 0) {
                // goto LABEL_350;
            }
            v359 = v137.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            // goto LABEL_350;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v153 = new Class[2];
            if (Integer.class == 0) {
                // goto LABEL_350;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_350;
            }
            v153[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_350;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_350;
            }
            v153[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_350;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            v165 = new Object[3];
            v165[0] = v137;
            v165[1] = "v";
            v165[2] = v163;
            if (InternalUtil.class == 0) {
                // goto LABEL_350;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_350;
            }
            v353 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_350;
            }
            v353 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            v171 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 95709, v171);
        }
        if (Object.class == 0) {
            // goto LABEL_350;
        }
        v45 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_350;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_350;
        }
        v49 = Integer.valueOf();
        v45[0] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (Long.class == 0) {
            // goto LABEL_350;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_350;
        }
        v53 = Long.valueOf();
        v45[1] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_350;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_350;
        }
        v57 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (C0E.class == 0) {
            // goto LABEL_350;
        }
        if (self.k == 0) {
            // goto LABEL_350;
        }
        if (v354 == 0) {
            // goto LABEL_347;
        }
        v354 = v354.k(v57);
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        v354 = v354;
        if (v354 == 0) {
            // goto LABEL_350;
        }
        if (v354 == 0) {
            // goto LABEL_242;
        }
        if (CJQ.class == 0) {
            // goto LABEL_151;
        }
        if (self.G == 0) {
            // goto LABEL_151;
        }
        if (v354 == 0) {
            v173 = env;
            if (NullPointerException.class == 0) {
                v174 = NativeSupport.raw(a1);
                // label LABEL_152:
                v176 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_300;
                }
                if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
                    v192 = v174 instanceof Pl;
                    // goto LABEL_269;
                }
                // label LABEL_154:
                if (((int)(NativeSupport.raw(95711, v353))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_266;
                    }
                    if (lookup == 0) {
                        // goto LABEL_266;
                    }
                    v194 = Object.lookup();
                    // goto LABEL_266;
                    v179 = env;
                    if (Class.class == 0) {
                        // goto LABEL_249;
                    }
                    v196 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v179 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_249;
                    }
                    NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
                    v179 = env;
                    if (String.class == 0) {
                        // goto LABEL_249;
                    }
                    NativeSupport.raw(a1, v196, 1, String.class);
                    v179 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_249;
                    }
                    NativeSupport.raw(a1, v196, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_266;
                    }
                    v203 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    // goto LABEL_266;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_266;
                    }
                    v205 = env;
                    if (self.findStatic == 0) {
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_267;
                    }
                    v348 = NativeSupport.raw(a1, aBxes);
                    v358 = v194.findStatic();
                    // goto LABEL_266;
                    v179 = env;
                    if (Class.class == 0) {
                        // goto LABEL_249;
                    }
                    v209 = NativeSupport.raw(a1, 3, Class.class, 0, v348, v203, MethodHandles.Lookup.class);
                    v179 = env;
                    if (Object.class == 0) {
                        // goto LABEL_249;
                    }
                    NativeSupport.raw(a1, v209, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    v214 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_248;
                    }
                    v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v209[1] = v216;
                    v209[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_266;
                    }
                    v219 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v179 = env;
                    if (Object.class == 0) {
                        // goto LABEL_249;
                    }
                    v221 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
                    v221[0] = v194;
                    v221[1] = "\u00e4";
                    v221[2] = v219;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_266;
                    }
                    v353 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_266;
                    }
                    v353 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v227 = NewGlobalRef(v353);
                    v353 = sub_46EF4360ED20(a1, 95711, v227);
                }
                v179 = env;
                v180 = NativeSupport.raw(a1, 3, Object.class, 0);
                v180[0] = v174;
                if (Long.class == 0) {
                    // goto LABEL_266;
                }
                if (Long.class == 0) {
                    // goto LABEL_266;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_266;
                }
                v186 = Long.valueOf();
                v180[1] = v186;
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                v187 = Long.valueOf();
                v180[2] = v187;
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_266;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_266;
                }
                v191 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_266;
                }
                if (v191 != 0) {
                    Throw();
                    // label LABEL_266:
                    v254 = NativeSupport.exceptionOccurred();
                    // goto LABEL_267;
                }
                // goto LABEL_247;
                // label LABEL_249:
                v254 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_151:
            v174 = NativeSupport.exceptionOccurred();
            // goto LABEL_152;
        }
        v354 = (int)(v191.G());
        if (NativeSupport.hasException()) {
            v61 = NativeSupport.exceptionOccurred();
            v63 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
                if ((v61 instanceof Pl) == 0) {
                    // label LABEL_354:
                    Throw(v61);
                    if (0 == 0) {
                        return;
                    }
                    // goto LABEL_351;
                }
                // goto LABEL_270;
            }
            // goto LABEL_154;
        }
        if (((int)v354) == 0) {
            // label LABEL_242:
            if (Oz.class == 0) {
                // goto LABEL_266;
            }
            if (self.Y == 0) {
                // goto LABEL_266;
            }
            if (v39 != 0) {
                v39.Y();
                // goto LABEL_350;
                // goto LABEL_266;
            }
            // label LABEL_247:
            v214 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_266;
            // label LABEL_248:
            v254 = NativeSupport.raw(a1);
            // label LABEL_267:
            v257 = env;
            if (Pl.class == 0) {
                // label LABEL_299:
                NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            v192 = NativeSupport.raw(a1, v254, Pl.class);
            // label LABEL_269:
            if (v192 != 0) {
                // label LABEL_270:
                if (((int)(NativeSupport.raw(95712, v353))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_350;
                    }
                    if (lookup == 0) {
                        // goto LABEL_350;
                    }
                    v263 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    // goto LABEL_350;
                    if (Class.class == 0) {
                        // goto LABEL_350;
                    }
                    v265 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_350;
                    }
                    v265[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_350;
                    }
                    v265[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_350;
                    }
                    v265[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_350;
                    }
                    v272 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    // goto LABEL_350;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_350;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_350;
                    }
                    v263.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    // goto LABEL_350;
                    if (Class.class == 0) {
                        // goto LABEL_350;
                    }
                    v277 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_350;
                    }
                    v277[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_350;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_350;
                    }
                    v277[1] = Long.TYPE;
                    v277[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_350;
                    }
                    v286 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_350;
                    }
                    v288 = new Object[3];
                    v288[0] = v263;
                    v288[1] = "\u00e4";
                    v288[2] = v286;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_350;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_350;
                    }
                    v353 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_350;
                    }
                    v353 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    v294 = NewGlobalRef(v353);
                    // label LABEL_334:
                    v353 = sub_46EF4360ED20(a1, 95712, v294);
                }
                // label LABEL_335:
                v332 = new Object[3];
                v332[0] = v254;
                v337 = Long.valueOf();
                v332[1] = v337;
                v338 = Long.valueOf();
                v332[2] = v338;
                v342 = InternalUtil.invokeSpread();
                if (v342 != 0) {
                    Throw();
                    if (0 == 0) {
                        return;
                    }
                    // goto LABEL_351;
                }
                // goto LABEL_347;
                // label LABEL_350:
                if (0 == 0) {
                    return;
                }
                // goto LABEL_351;
            }
            // label LABEL_300:
            Throw(v254);
            if (0 == 0) {
                return;
            }
            // goto LABEL_351;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_350;
        }
        v230 = new ArrayList();
        if (v230 == 0) {
            // goto LABEL_350;
        }
        if (self. >= init>) {
            // goto LABEL_350;
        }
        if (v230 == 0) {
            // goto LABEL_347;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (CJQ.class == 0) {
            // goto LABEL_350;
        }
        if (self.n == 0) {
            // goto LABEL_350;
        }
        if (v354 == 0) {
            // goto LABEL_347;
        }
        v354 = v354.n();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (CJG.class == 0) {
            // goto LABEL_350;
        }
        if (self.iterator == 0) {
            // goto LABEL_350;
        }
        if (v354 == 0) {
            // goto LABEL_347;
        }
        v354 = v354.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_350;
        }
        if (Iterator.class == 0) {
            // goto LABEL_350;
        }
        while (1) {
            v361 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_350;
            }
            if (v354 == 0) {
                // goto LABEL_347;
            }
            v354 = (int)(v354.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (((int)v354) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_350;
            }
            if (v354 == 0) {
                // goto LABEL_347;
            }
            v354 = v354.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_350;
            }
            if (CJQ.class == 0) {
                // goto LABEL_350;
            }
            if ((v354 instanceof CJQ) == 0) {
                // goto LABEL_241;
            }
            if (v14 > 0) {
                v61 = NativeSupport.exceptionOccurred();
                v257 = env;
                if (Pl.class == 0) {
                    // goto LABEL_299;
                }
                if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
                    // goto LABEL_300;
                }
                // goto LABEL_305;
                if (v354 == 0) {
                    // goto LABEL_262;
                }
                v355 = v354.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
                if (Integer.class == 0) {
                    // goto LABEL_264;
                }
                if (Integer.class == 0) {
                    // goto LABEL_264;
                }
                v248 = env;
                if (Integer.valueOf == 0) {
                    v258 = NativeSupport.raw(a1);
                    // goto LABEL_303;
                }
                v355 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v355);
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
                if (List.class == 0) {
                    // goto LABEL_264;
                }
                if (self.add == 0) {
                    // goto LABEL_264;
                }
                if (v230 == 0) {
                    // label LABEL_262:
                    v260 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_264:
                        v258 = NativeSupport.exceptionOccurred();
                    } else {
                        v258 = NativeSupport.raw(a1);
                    }
                    // label LABEL_303:
                    v298 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_354;
                    }
                    if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
                        // goto LABEL_354;
                    }
                    // label LABEL_305:
                    if (((int)(NativeSupport.raw(95713, v353))) != 0) {
                        // goto LABEL_335;
                    }
                    v300 = Object.lookup();
                    v302 = new Class[3];
                    v302[0] = MethodHandles.Lookup.class;
                    v302[1] = String.class;
                    v302[2] = MethodType.class;
                    v309 = MethodType.methodType();
                    v300.findStatic();
                    v314 = new Class[3];
                    v314[0] = Object.class;
                    v314[1] = Long.TYPE;
                    v314[2] = Long.TYPE;
                    v323 = MethodType.methodType();
                    v325 = new Object[3];
                    v325[0] = v300;
                    v325[1] = "\u00e4";
                    v325[2] = v323;
                    v353 = InternalUtil.invokeMethodHandle();
                    v353 = InternalUtil.spreadOf();
                    v294 = NewGlobalRef(v353);
                    // goto LABEL_334;
                    // goto LABEL_350;
                }
                v354 = v258.add(&0xE81E535D2B2E3CE0);
                if (NativeSupport.hasException()) {
                    // goto LABEL_264;
                }
            }
            v354 = v354;
            if (((int)v361) >= 0xFF) {
            } else {
                v250 = v361 + 1;
            }
            v359 = v250;
            if (Iterator.class == 0) {
                // goto LABEL_350;
            }
        }
        if (Oz.class == 0) {
            // goto LABEL_350;
        }
        if (self.Q == 0) {
            // goto LABEL_350;
        }
        if (v39 == 0) {
            // goto LABEL_347;
        }
        v39.Q(v230);
        if (0 != 0) {
            // label LABEL_351:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef362602b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void G(Object[] arg0) {
            byte v10;
            long v13;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v48;
            long v52;
            long v56;
            long v60;
            long v64;
            long v66;
            long v69;
            long v71;
            long v78;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v114;
            long v120;
            long v126;
            long v129;
            long v131;
            long v135;
            long v140;
            long v142;
            long v148;
            long v153;
            long v163;
            long v165;
            long v171;
            long v173;
            long v174;
            long v178;
            long v180;
            long v181;
            long v184;
            long v188;
            long v190;
            long v194;
            long v199;
            long v201;
            long v204;
            long v206;
            long v212;
            long v214;
            long v220;
            long v221;
            long v225;
            byte v226;
            long v230;
            long v232;
            long v239;
            long v244;
            long v254;
            long v256;
            long v262;
            long v264;
            long v268;
            long v272;
            long v276;
            long v285;
            long v290;
            long v292;
            long v299;
            long v304;
            long v314;
            long v316;
            long v322;
            long v324;
            long v328;
            long v332;
            long v336;
            long v345;
            long v350;
            long v352;
            long v359;
            long v367;
            long v377;
            long v379;
            long v385;
            long v387;
            long v392;
            long v393;
            long v398;
            long v404;
            long v405;
            long v410;
            long v411;
            long v414;
            long v416;
            long v423;
            long v431;
            long v437;
            long v440;
            long v442;
            long v448;
            long v451;
            long v453;
            long v455;
            long v462;
            long v467;
            long v476;
            long v478;
            long v484;
            long v486;
            long v491;
            long v492;
            long v496;
            long v502;
            long v511;
            long v512;
            long v514;
            long v515;
            long v517;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_447;
        }
        v13 = arg0[1].longValue();
        v17 = Be.a ^ v13;
        if (((int)(NativeSupport.raw(95714, v511))) == 0) {
            v69 = Object.lookup();
            return;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v69.findStatic();
            v86 = new Class[2];
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = "\u00e4";
            v97[2] = v95;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 95714, v103);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v512 = (int)(v29.booleanValue());
        if (((int)(NativeSupport.raw(95715, v511))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            v515 = v105.findStatic();
            return;
            v120 = new Class[2];
            v126 = GetStaticObjectField(Long.class);
            v120[0] = v126;
            v120[1] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v105;
            v131[1] = "\u00e4";
            v131[2] = v129;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 95715, v135);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_448;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // goto LABEL_448;
        }
        if (((int)(NativeSupport.raw(95716, v511))) == 0) {
            v140 = Object.lookup();
            return;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v148 = MethodType.methodType();
            return;
            v517 = v140.findStatic();
            return;
            v153 = new Class[2];
            v153[0] = Integer.TYPE;
            v153[1] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v140;
            v165[1] = "v";
            v165[2] = v163;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 95716, v171);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        if (arg0[0] == 0) {
            // label LABEL_447:
            // label LABEL_448:
            return;
        }
        v512 = arg0[0].k(v60);
        if (v512 == 0) {
            // goto LABEL_352;
        }
        if (CJQ.class == 0) {
            // goto LABEL_155;
        }
        if (self.p == 0) {
            // goto LABEL_155;
        }
        if (v512 == 0) {
            v173 = env;
            if (NullPointerException.class == 0) {
                v174 = NativeSupport.raw(a1);
                // label LABEL_156:
                v66 = env;
                if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
                    v226 = v174 instanceof Pl;
                    // label LABEL_406:
                    if (v226 != 0) {
                        // label LABEL_407:
                        if (((int)(NativeSupport.raw(95721, v511))) == 0) {
                            v453 = Object.lookup();
                            return;
                            v455 = new Class[3];
                            v455[0] = MethodHandles.Lookup.class;
                            v455[1] = String.class;
                            v455[2] = MethodType.class;
                            v462 = MethodType.methodType();
                            return;
                            v453.findStatic();
                            return;
                            v467 = new Class[3];
                            v467[0] = Object.class;
                            v467[1] = Long.TYPE;
                            v467[2] = Long.TYPE;
                            v476 = MethodType.methodType();
                            v478 = new Object[3];
                            v478[0] = v453;
                            v478[1] = "\u00e4";
                            v478[2] = v476;
                            v511 = InternalUtil.invokeMethodHandle();
                            v511 = InternalUtil.spreadOf();
                            v484 = NewGlobalRef(v511);
                            v511 = sub_46EF4360ED20(a1, 95721, v484);
                        }
                        v486 = new Object[3];
                        v486[0] = v174;
                        v491 = Long.valueOf();
                        v486[1] = v491;
                        v492 = Long.valueOf();
                        v486[2] = v492;
                        v496 = InternalUtil.invokeSpread();
                        if (v496 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_447;
                    }
                    // label LABEL_452:
                    Throw(v174);
                    return;
                }
                // goto LABEL_158;
                // label LABEL_200:
                NativeSupport.raw(a1);
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_155:
            v174 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
        }
        v512 = (int)(v496.p());
        if (NativeSupport.hasException()) {
            v64 = NativeSupport.exceptionOccurred();
            v66 = env;
            if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
                if ((v64 instanceof Pl) == 0) {
                    // goto LABEL_452;
                }
                // goto LABEL_407;
            }
            // label LABEL_158:
            if (((int)(NativeSupport.raw(95719, v511))) != 0) {
                // goto LABEL_187;
            }
            if (Object.class == 0) {
                // goto LABEL_403;
            }
            if (lookup == 0) {
                // goto LABEL_403;
            }
            v178 = Object.lookup();
            // goto LABEL_403;
            v180 = env;
            if (Class.class == 0) {
                // goto LABEL_395;
            }
            v181 = NativeSupport.raw(a1, 3, Class.class, 0);
            v180 = env;
            // label LABEL_395:
            v411 = NativeSupport.raw(a1);
            // goto LABEL_404;
            NativeSupport.raw(a1, v181, 2, v184);
            if (methodType == 0) {
                // goto LABEL_403;
            }
            v188 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            // goto LABEL_403;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_403;
            }
            v190 = env;
            v502 = NativeSupport.raw(a1, aBxes);
            v178.findStatic();
            // goto LABEL_403;
            v180 = env;
            v194 = NativeSupport.raw(a1, 3, Class.class, 0, v502, v188, MethodHandles.Lookup.class);
            v180 = env;
            NativeSupport.raw(a1, v194, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_403:
                v411 = NativeSupport.exceptionOccurred();
                // goto LABEL_404;
            }
            v199 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v194[1] = v201;
            v194[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_403;
            }
            v204 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            v180 = env;
            v206 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
            v206[0] = v178;
            v206[1] = "\u00e4";
            v206[2] = v204;
            if (InternalUtil.class == 0) {
                // goto LABEL_403;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_403;
            }
            v511 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_403;
            }
            v511 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            v212 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 95719, v212);
            // label LABEL_187:
            v180 = env;
            v214 = NativeSupport.raw(a1, 3, Object.class, 0);
            v214[0] = v64;
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_403;
            }
            v220 = Long.valueOf();
            v214[1] = v220;
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            v221 = Long.valueOf();
            v214[2] = v221;
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_403;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_403;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_403;
            }
            v225 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            if (v225 != 0) {
                Throw();
                // goto LABEL_403;
            }
            v199 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_403;
            // goto LABEL_401;
            // goto LABEL_395;
            // goto LABEL_395;
            // label LABEL_396:
            v411 = NativeSupport.raw(a1);
            // goto LABEL_404;
            // goto LABEL_200;
        }
        if (((int)v225) == 0) {
            // label LABEL_352:
            if (((int)(NativeSupport.raw(95720, v511))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_403;
                }
                if (lookup == 0) {
                    // goto LABEL_403;
                }
                v414 = Object.lookup();
                // goto LABEL_403;
                v180 = env;
                if (Class.class == 0) {
                    // goto LABEL_395;
                }
                v416 = NativeSupport.raw(a1, 3, Class.class, 0);
                v180 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_395;
                }
                NativeSupport.raw(a1, v416, 0, MethodHandles.Lookup.class);
                v180 = env;
                if (String.class == 0) {
                    // goto LABEL_395;
                }
                NativeSupport.raw(a1, v416, 1, String.class);
                v180 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_395;
                }
                NativeSupport.raw(a1, v416, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_403;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                // goto LABEL_403;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_403;
                }
                v190 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_396;
                }
                NativeSupport.raw(a1, aBxes);
                v414.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                if (Void.class == 0) {
                    // goto LABEL_403;
                }
                v199 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_401;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v180 = env;
                if (Class.class == 0) {
                    // goto LABEL_395;
                }
                v431 = NativeSupport.raw(a1, 3, Class.class, 0);
                v180 = env;
                if (Object.class == 0) {
                    // goto LABEL_395;
                }
                NativeSupport.raw(a1, v431, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_403;
                }
                v199 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_401:
                    v411 = NativeSupport.raw(a1);
                    // goto LABEL_404;
                }
                v437 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v431[1] = v437;
                v431[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                v440 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                v180 = env;
                if (Object.class == 0) {
                    // goto LABEL_395;
                }
                v442 = NativeSupport.raw(a1, 3, Object.class, 0, v431, v423);
                v442[0] = v414;
                v442[1] = "\u00fb";
                v442[2] = v440;
                if (InternalUtil.class == 0) {
                    // goto LABEL_403;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_403;
                }
                v511 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_403;
                }
                v511 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                v448 = NewGlobalRef(v511);
                v511 = sub_46EF4360ED20(a1, 95720, v448);
            }
            v180 = env;
            v398 = NativeSupport.raw(a1, 3, Object.class, 0);
            v398[0] = v42;
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_403;
            }
            v404 = Long.valueOf();
            v398[1] = v404;
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            v405 = Long.valueOf();
            v398[2] = v405;
            if (NativeSupport.hasException()) {
                // goto LABEL_403;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_403;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_403;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_403;
            }
            InternalUtil.invokeSpread();
            v410 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_403;
            v411 = NativeSupport.raw(a1);
            // label LABEL_404:
            v451 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_452;
            }
            v226 = NativeSupport.raw(a1, v411, Pl.class);
            // goto LABEL_406;
            // goto LABEL_395;
        }
        if (v512 == 0) {
            // goto LABEL_364;
        }
        v512 = v512.e();
        v515 = v17 ^ 0x32DD55E99AF8;
        if (((int)(NativeSupport.raw(95722, v511))) == 0) {
            v230 = Object.lookup();
            return;
            v232 = new Class[3];
            v232[0] = MethodHandles.Lookup.class;
            v232[1] = String.class;
            v232[2] = MethodType.class;
            v239 = MethodType.methodType();
            return;
            v230.findStatic();
            return;
            v244 = new Class[2];
            v244[0] = Integer.TYPE;
            v244[1] = Long.TYPE;
            v254 = MethodType.methodType();
            v256 = new Object[3];
            v256[0] = v230;
            v256[1] = "v";
            v256[2] = v254;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 95722, v262);
        }
        v264 = new Object[2];
        v268 = Integer.valueOf();
        v264[0] = v268;
        v272 = Long.valueOf();
        v264[1] = v272;
        v276 = InternalUtil.invokeSpread();
        return;
        if (v276 == 0) {
            // goto LABEL_364;
        }
        v276[0] = /*value unresolved*/ null;
        if (v512 == 0) {
            // goto LABEL_364;
        }
        v512[0] = /*value unresolved*/ null;
        v285 = Long.valueOf(v17 ^ 0x32DD55E99AF8);
        // [invalid target] v17 ^ 0x32DD55E99AF8[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(95723, v511))) == 0) {
            v290 = Object.lookup();
            return;
            v292 = new Class[3];
            v292[0] = MethodHandles.Lookup.class;
            v292[1] = String.class;
            v292[2] = MethodType.class;
            v299 = MethodType.methodType();
            v290.findStatic();
            return;
            v304 = new Class[2];
            v304[0] = Integer.TYPE;
            v304[1] = Long.TYPE;
            v314 = MethodType.methodType();
            v316 = new Object[3];
            v316[0] = v290;
            v316[1] = "v";
            v316[2] = v314;
            v511 = InternalUtil.invokeMethodHandle();
            v511 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v511);
            v511 = sub_46EF4360ED20(a1, 95723, v322);
        }
        v324 = new Object[2];
        v328 = Integer.valueOf();
        v324[0] = v328;
        v332 = Long.valueOf();
        v324[1] = v332;
        v336 = InternalUtil.invokeSpread();
        return;
        v514 = 2;
        if (v336 == 0) {
            // goto LABEL_364;
        }
        v336[0] = /*value unresolved*/ null;
        if (v512 != 0) {
            v512[0] = /*value unresolved*/ null;
            v345 = Long.valueOf(v515);
            v515[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(95724, v511))) == 0) {
                v350 = Object.lookup();
                return;
                v352 = new Class[3];
                v352[0] = MethodHandles.Lookup.class;
                v352[1] = String.class;
                v352[2] = MethodType.class;
                v359 = MethodType.methodType();
                v350.findStatic();
                v367 = new Class[5];
                v367[0] = Object.class;
                v367[1] = Object.class;
                v367[2] = Object.class;
                v367[3] = Long.TYPE;
                v367[4] = Long.TYPE;
                v377 = MethodType.methodType();
                v379 = new Object[3];
                v379[0] = v350;
                v379[1] = "\u00fb";
                v379[2] = v377;
                v511 = InternalUtil.invokeMethodHandle();
                v511 = InternalUtil.spreadOf();
                v385 = NewGlobalRef(v511);
                v511 = sub_46EF4360ED20(a1, 95724, v385);
            }
            v387 = new Object[5];
            v387[0] = v42;
            v387[1] = Be.G(v17 ^ 0x32DD55E99AF8);
            v387[2] = Be.G(v515);
            v392 = Long.valueOf();
            v387[3] = v392;
            v393 = Long.valueOf();
            v387[4] = v393;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_364:
        }
    }

    // native EA: 0x46ef36265ee0  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List G(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            byte v32;
            long v44;
            long v46;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v82;
            int v98;
            long v101;
            long v102;
            long v105;
            long v107;
            long v112;
            long v113;
            long v117;
            long v120;
            long v122;
            long v129;
            long v134;
            long v143;
            long v145;
            long v151;
            long v155;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v195;
            long v196;
            long v197;
            long v198;

        v198 = 0;
        if (arg0 == 0) {
            // goto LABEL_138;
        }
        if (arg0.length <= 0) {
            // goto LABEL_44;
        }
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_45:
            // label LABEL_46:
            // goto LABEL_139;
        }
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (self.longValue == 0) {
            // goto LABEL_141;
        }
        if (arg0[0] == 0) {
            // goto LABEL_138;
        }
        v197 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (Be.class == 0) {
            // goto LABEL_141;
        }
        if (Be.a == 0) {
            // goto LABEL_141;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v14 = Be.a ^ v197;
        if (((int)(NativeSupport.raw(95725, v195))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            if (lookup == 0) {
                // goto LABEL_141;
            }
            v44 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            // goto LABEL_141;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v46 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            v46[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_141;
            }
            v46[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            v46[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_141;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            if (self.findStatic == 0) {
                // goto LABEL_141;
            }
            v44.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (Boolean.class == 0) {
                // goto LABEL_141;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_141;
            }
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v61 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_141;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_141;
            }
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            v72 = new Object[3];
            v72[0] = v44;
            v72[1] = "\u00e4";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_141;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_141;
            }
            v195 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_141;
            }
            v195 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v78 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 95725, v78);
        }
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_141;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_141;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_141;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_141;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        if (Boolean.class == 0) {
            // goto LABEL_141;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_141;
        }
        v196 = (int)(v26.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v198 = 1;
        if ((((int)v198) >= arg0.length) || (((int)v198) < 0)) {
            // goto LABEL_44;
        }
        v197 = arg0[v198];
        if (C0E.class == 0) {
            // goto LABEL_141;
        }
        if ((v197 instanceof C0E) == 0) {
            // label LABEL_120:
            // goto LABEL_46;
        }
        if ((2 >= arg0.length) || (2 < 0)) {
            // label LABEL_44:
            // goto LABEL_139;
        }
        if (String.class == 0) {
            // goto LABEL_141;
        }
        v32 = arg0[2] instanceof String;
        if (v32 == 0) {
            // goto LABEL_45;
        }
        if (C0E.class == 0) {
            // goto LABEL_141;
        }
        if (self.k == 0) {
            // goto LABEL_141;
        }
        if (v197 == 0) {
            // goto LABEL_138;
        }
        v197 = v197.k(arg0[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_141;
        }
        v197 = v196;
        if ((v196 == 0) || (v197 != 0)) {
            if (CJQ.class == 0) {
                // goto LABEL_123;
            }
            if (self.G == 0) {
                // goto LABEL_123;
            }
            if (v197 != 0) {
                v196 = (int)(v197.G());
                if (((int)v196) == 0) {
                    // goto LABEL_38;
                }
                if (ArrayList.class == 0) {
                    // goto LABEL_141;
                }
                v82 = new ArrayList();
                if (v82 == 0) {
                    // goto LABEL_141;
                }
                if (self. >= init>) {
                    // goto LABEL_141;
                }
                if (v82 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    if (CJQ.class == 0) {
                        // goto LABEL_141;
                    }
                    if (self.n == 0) {
                        // goto LABEL_141;
                    }
                    if (v197 != 0) {
                        v196 = v197.n();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_141;
                        }
                        if (CJG.class == 0) {
                            // goto LABEL_141;
                        }
                        if (self.iterator == 0) {
                            // goto LABEL_141;
                        }
                        if (v196 != 0) {
                            v196 = v196.iterator();
                            while (1) {
                                if (self.hasNext == 0) {
                                    break;
                                }
                                if (v196 == 0) {
                                    // goto LABEL_138;
                                }
                                v196 = (int)(v196.hasNext());
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (((int)v196) == 0) {
                                    // label LABEL_174:
                                    if (0 != 0) {
                                        // goto LABEL_43;
                                    }
                                    return null;
                                }
                                if (self.next == 0) {
                                    // goto LABEL_141;
                                }
                                if (v196 == 0) {
                                    // goto LABEL_138;
                                }
                                v196 = v196.next();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                if (CJQ.class == 0) {
                                    // goto LABEL_141;
                                }
                                if ((v196 instanceof CJQ) == 0) {
                                    // goto LABEL_120;
                                }
                                if (v14 < 0) {
                                    v196 = v196;
                                    if (v196 == 0) {
                                        v197 = 0;
                                        if (0 != 0) {
                                            // goto LABEL_43;
                                        }
                                        return null;
                                    }
                                } else {
                                    v197 = v196;
                                    if (v196 == 0) {
                                        // goto LABEL_174;
                                    }
                                    if (CJQ.class == 0) {
                                        // goto LABEL_178;
                                    }
                                    if (self.s == 0) {
                                        // goto LABEL_178;
                                    }
                                    if (v196 == 0) {
                                        // goto LABEL_176;
                                    }
                                    v197 = v196.s();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_178;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_178;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_178;
                                    }
                                    if (v82 == 0) {
                                        // label LABEL_176:
                                        v155 = env;
                                        if (NullPointerException.class != 0) {
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // label LABEL_178:
                                            v156 = NativeSupport.exceptionOccurred();
                                        } else {
                                            v156 = NativeSupport.raw(a1);
                                        }
                                        v105 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_211;
                                        }
                                        if ((NativeSupport.raw(a1, v156, Pl.class)) == 0) {
                                            // goto LABEL_212;
                                        }
                                        if (((int)(NativeSupport.raw(95728, v195))) != 0) {
                                            // goto LABEL_127;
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
                                        v184[1] = "\u00e4";
                                        v184[2] = v182;
                                        v195 = InternalUtil.invokeMethodHandle();
                                        v195 = InternalUtil.spreadOf();
                                        v151 = NewGlobalRef(v195);
                                        // goto LABEL_210;
                                        // goto LABEL_141;
                                    }
                                    v196 = v156.add(&0x9E63147AC4B64A9D);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_178;
                                    }
                                    v196 = v196;
                                }
                                if (0 >= 0xFF) {
                                } else {
                                    v98 = 0 + 1;
                                }
                                if (Iterator.class == 0) {
                                    // goto LABEL_141;
                                }
                            }
                            // goto LABEL_141;
                        }
                    }
                }
                // label LABEL_138:
                // label LABEL_139:
                // goto LABEL_141;
            } else {
                v101 = env;
                if (NullPointerException.class == 0) {
                    v102 = NativeSupport.raw(a1);
                    // label LABEL_124:
                    v105 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v102, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(95727, v195))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_141;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_141;
                                }
                                v120 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                // goto LABEL_141;
                                if (Class.class == 0) {
                                    // goto LABEL_141;
                                }
                                v122 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_141;
                                }
                                v122[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_141;
                                }
                                v122[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_141;
                                }
                                v122[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_141;
                                }
                                v129 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                // goto LABEL_141;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_141;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_141;
                                }
                                v120.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                // goto LABEL_141;
                                if (Class.class == 0) {
                                    // goto LABEL_141;
                                }
                                v134 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_141;
                                }
                                v134[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_141;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_141;
                                }
                                v134[1] = Long.TYPE;
                                v134[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_141;
                                }
                                v143 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_141;
                                }
                                v145 = new Object[3];
                                v145[0] = v120;
                                v145[1] = "\u00e4";
                                v145[2] = v143;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_141;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_141;
                                }
                                v195 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_141;
                                }
                                v195 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                v151 = NewGlobalRef(v195);
                                // label LABEL_210:
                                v195 = sub_46EF4360ED20(a1, 95727, v151);
                            }
                            // label LABEL_127:
                            v107 = new Object[3];
                            v107[0] = v102;
                            v112 = Long.valueOf();
                            v107[1] = v112;
                            v113 = Long.valueOf();
                            v107[2] = v113;
                            v117 = InternalUtil.invokeSpread();
                            if (v117 != 0) {
                                Throw();
                                // goto LABEL_141;
                            }
                            // goto LABEL_138;
                            // label LABEL_141:
                            if (0 != 0) {
                                PopLocalFrame(0);
                            }
                            return null;
                        }
                    } else {
                        // label LABEL_211:
                        NativeSupport.raw(a1);
                    }
                    // label LABEL_212:
                    Throw(v102);
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_123:
            v102 = NativeSupport.exceptionOccurred();
            // goto LABEL_124;
        }
        // label LABEL_38:
        if (List.class == 0) {
            // goto LABEL_123;
        }
        if (List.class == 0) {
            // goto LABEL_123;
        }
        if (List.of == 0) {
            // goto LABEL_123;
        }
        v196 = List.of();
        if (NativeSupport.hasException()) {
            // goto LABEL_123;
        }
        if (0 != 0) {
            // label LABEL_43:
            PopLocalFrame(v196);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36268380  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef36268390  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef36268b20  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x509F;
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
        if (Be.class == 0) {
            // goto LABEL_186;
        }
        if (Be.c == 0) {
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
        if (Be.c == 0) {
            // goto LABEL_183;
        }
        v129 = Be.c.get(v9);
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
        if (Be.class == 0) {
            // goto LABEL_23;
        }
        if (Be.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Be.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Be.class, Be.d);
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
        if (((int)(NativeSupport.raw(95729, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 95729, v84);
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
        if (((int)(NativeSupport.raw(95730, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 95730, v108);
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
                    v129 = NativeSupport.raw(a1, Be.class, Be.d);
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
                                    if (Be.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Be.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(95732, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 95732, v112);
                                    }
                                    if (Be.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Be.b[0].getBytes(v106);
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
                                    v129 = Be.a(v129);
                                    if (Be.c == 0) {
                                        break;
                                    }
                                    v129 = Be.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(95731, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x650042002F0061);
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
                v30 = sub_46EF4360ED20(a1, 95731, v58);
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

    // native EA: 0x46ef3626a820  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3626a8f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Be.a(v67);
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

    // native EA: 0x46ef3626b430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Be.class == 0) {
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
        if (Be.class == 0) {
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
        if (((int)(NativeSupport.raw(95733, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 95733, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(95734, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 95734, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(95735, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 95735, v82);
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
            super.<init>(v89, Be.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3626c5e0  ((JJ)I)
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
        if (Be.class == 0) {
            // goto LABEL_138;
        }
        if (Be.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Be.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Be.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Be.f[0] != 0) {
            // goto LABEL_7;
        }
        if (Be.class == 0) {
            // goto LABEL_138;
        }
        if (Be.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Be.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Be.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Be.e[0] != 0) && ((Be.e[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Be.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Be.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Be.e[0].toCharArray();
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
                        if (Be.class == 0) {
                            break;
                        }
                        if (Be.f == 0) {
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
                        if (Be.f == 0) {
                            // goto LABEL_135;
                        }
                        Be.f[(int)v6] = v50;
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

    // native EA: 0x46ef3626d4a0  (()V)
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
            long v170;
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
            long v205;
            Object[] v257 = new Object[4];
            Object[] v260 = new Object[3];
            Object[] v262 = new Object[4];
            Object[] v264 = new Object[8];
            Object[] v267 = new Object[8];
            Object[] v270 = new Object[4];
            Object[] v271 = new Object[4];
            Object[] v272 = new Object[6];
            Object[] v274 = new Object[6];
            Object[] v275 = new Object[6];
            Object[] v276 = new Object[6];
            Object[] v277 = new Object[6];
            Object[] v278 = new Object[6];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v283 = new Object[6];
            Object[] v284 = new Object[6];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[11];
            Object[] v289 = new Object[13];

        if (((int)(NativeSupport.raw(95736, v205))) != 0) {
            if (Be.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x6D00350036000D);
            v205 = v35.intern();
            v37 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(env, 95736, v37);
            if (Be.e != 0) {
                // label LABEL_7:
                Be.e[0] = v205;
                if (((int)(NativeSupport.raw(95737, v204))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v204 = v39.intern();
                    v41 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(env, 95737, v41);
                }
                Be.e[1] = v204;
                if (((int)(NativeSupport.raw(95738, v203))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x5F006B0023004E);
                    v203 = v42.intern();
                    v44 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 95738, v44);
                }
                Be.e[2] = v203;
                Be.e[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(95739, v202))) != 0) {
                    if (Be.f != 0) {
                        // label LABEL_23:
                        Be.f[3] = v202;
                        Be.e[4] = Void.TYPE;
                        if (((int)(NativeSupport.raw(95740, v201))) != 0) {
                            if (Be.f != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v201 = v48.intern();
                            v50 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 95740, v50);
                            if (Be.f != 0) {
                                // label LABEL_33:
                                Be.f[4] = v201;
                                if (((int)(NativeSupport.raw(95741, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x69004A00260030);
                                    v200 = v51.intern();
                                    v53 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 95741, v53);
                                }
                                Be.e[5] = v200;
                                if (((int)(NativeSupport.raw(95742, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0xB0055007B0011);
                                    v199 = v54.intern();
                                    v56 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 95742, v56);
                                }
                                Be.e[6] = v199;
                                if (((int)(NativeSupport.raw(95743, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x16007000030015);
                                    v198 = v57.intern();
                                    v59 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 95743, v59);
                                }
                                Be.e[7] = v198;
                                if (((int)(NativeSupport.raw(95744, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x7C0052003B002B);
                                    v197 = v60.intern();
                                    v62 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 95744, v62);
                                }
                                Be.e[8] = v197;
                                if (((int)(NativeSupport.raw(95745, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v196 = v63.intern();
                                    v65 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 95745, v65);
                                }
                                Be.e[9] = v196;
                                if (((int)(NativeSupport.raw(95746, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x5C0055002C000A);
                                    v195 = v66.intern();
                                    v68 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 95746, v68);
                                }
                                Be.e[10] = v195;
                                if (((int)(NativeSupport.raw(95747, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x2C004B00400042);
                                    v194 = v69.intern();
                                    v71 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 95747, v71);
                                }
                                Be.e[11] = v194;
                                if (((int)(NativeSupport.raw(95748, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v193 = v72.intern();
                                    v74 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 95748, v74);
                                }
                                Be.e[12] = v193;
                                if (((int)(NativeSupport.raw(95749, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x7007E00540029);
                                    v192 = v75.intern();
                                    v77 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 95749, v77);
                                }
                                Be.e[13] = v192;
                                if (((int)(NativeSupport.raw(95750, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x34005D0012006A);
                                    v191 = v78.intern();
                                    v80 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 95750, v80);
                                }
                                Be.e[14] = v191;
                                if (((int)(NativeSupport.raw(95751, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x5C001D00580005);
                                    v190 = v81.intern();
                                    v83 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 95751, v83);
                                }
                                Be.e[15] = v190;
                                if (((int)(NativeSupport.raw(95752, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x26007600320001);
                                    v189 = v85.intern();
                                    v87 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 95752, v87);
                                }
                                Be.e[16] = v189;
                                if (((int)(NativeSupport.raw(95753, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x6800620076);
                                    v188 = v89.intern();
                                    v91 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 95753, v91);
                                }
                                Be.e[17] = v188;
                                if (((int)(NativeSupport.raw(95754, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x3400580059006A);
                                    v187 = v93.intern();
                                    v95 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 95754, v95);
                                }
                                Be.e[18] = v187;
                                if (((int)(NativeSupport.raw(95755, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v186 = v97.intern();
                                    v99 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 95755, v99);
                                }
                                Be.e[19] = v186;
                                if (((int)(NativeSupport.raw(95756, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v185 = v101.intern();
                                    v103 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 95756, v103);
                                }
                                Be.e[20] = v185;
                                if (((int)(NativeSupport.raw(95757, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v105 = NativeSupport.newString(stack);
                                    v184 = v105.intern();
                                    v107 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 95757, v107);
                                }
                                Be.e[21] = v184;
                                if (((int)(NativeSupport.raw(95758, v183))) != 0) {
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
                                    v183 = v109.intern();
                                    v111 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 95758, v111);
                                }
                                Be.e[22] = v183;
                                if (((int)(NativeSupport.raw(95759, v182))) != 0) {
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
                                    v113 = NativeSupport.newString(stack);
                                    v182 = v113.intern();
                                    v115 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 95759, v115);
                                }
                                Be.e[23] = v182;
                                if (((int)(NativeSupport.raw(95760, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v181 = v117.intern();
                                    v119 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 95760, v119);
                                }
                                Be.e[24] = v181;
                                if (((int)(NativeSupport.raw(95761, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v180 = v121.intern();
                                    v123 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 95761, v123);
                                }
                                Be.e[25] = v180;
                                if (((int)(NativeSupport.raw(95762, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v179 = v125.intern();
                                    v127 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 95762, v127);
                                }
                                Be.e[26] = v179;
                                if (((int)(NativeSupport.raw(95763, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v178 = v129.intern();
                                    v131 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 95763, v131);
                                }
                                Be.e[27] = v178;
                                if (((int)(NativeSupport.raw(95764, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v177 = v133.intern();
                                    v135 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 95764, v135);
                                }
                                Be.e[28] = v177;
                                if (((int)(NativeSupport.raw(95765, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v176 = v137.intern();
                                    v139 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 95765, v139);
                                }
                                Be.e[29] = v176;
                                if (((int)(NativeSupport.raw(95766, v175))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v175 = v141.intern();
                                    v143 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 95766, v143);
                                }
                                Be.e[30] = v175;
                                if (((int)(NativeSupport.raw(95768, v174))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v174 = v145.intern();
                                    v147 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 95768, v147);
                                }
                                Be.e[31] = v174;
                                if (((int)(NativeSupport.raw(95770, v173))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v173 = v149.intern();
                                    v151 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 95770, v151);
                                }
                                Be.e[32] = v173;
                                if (((int)(NativeSupport.raw(95771, v172))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v172 = v153.intern();
                                    v155 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 95771, v155);
                                }
                                Be.e[33] = v172;
                                if (((int)(NativeSupport.raw(95772, v171))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v171 = v157.intern();
                                    v159 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 95772, v159);
                                }
                                Be.e[34] = v171;
                                if (((int)(NativeSupport.raw(95773, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v170 = v161.intern();
                                    v163 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 95773, v163);
                                }
                                Be.e[35] = v170;
                                if (((int)(NativeSupport.raw(95774, v169))) != 0) {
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
                                    v165 = NativeSupport.newString(stack);
                                    v169 = v165.intern();
                                    v167 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 95774, v167);
                                }
                                Be.e[36] = v169;
                                return;
                            }
                        }
                        // label LABEL_91:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v202 = v45.intern();
                    v47 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 95739, v47);
                    if (Be.f != 0) {
                        // goto LABEL_23;
                    }
                }
                // goto LABEL_91;
            }
        }
        // goto LABEL_91;
    }

    // native EA: 0x46ef36271030  ((JJ)Ljava/lang/Class;)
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

        v53 = Be.a(arg0);
        v54 = v53;
        if (Be.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Be.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Be.e[0] == 0) || (v15 = Be.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Be.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Be.class == 0) {
            // goto LABEL_41;
        }
        if (Be.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Be.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Be.class, Be.f);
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
        if (Be.class == 0) {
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
        if (Be.class == 0) {
            // goto LABEL_41;
        }
        if (Be.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Be.class, Be.e);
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

    // native EA: 0x46ef36271810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36271c90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        v30 = Be.a(arg0);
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
                if (Be.class == 0) {
                    // goto LABEL_4;
                }
                if (Be.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Be.b(v30);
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

    // native EA: 0x46ef36272070  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        v150 = Be.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Be.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Be.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Be.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Be.e[0] != 0) {
            v16 = Be.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Be.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Be.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Be.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Be.f[0] != 0) {
                        v150 = Be.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Be.f[0] != 0) {
                            v150 = Be.f[0].substring(v151);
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
                            if (Be.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Be.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Be.b(v150);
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
                            if (Be.f[0] != 0) {
                                v150 = Be.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Be.f[0] != 0) {
                                    v150 = Be.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Be.f[0] != 0) {
                                        v150 = Be.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Be.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Be.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Be.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Be.e == 0) {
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
                                                if (Be.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Be.e[(int)v151] = v124;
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
                                                        if (Be.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Be.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Be.b(v150);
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
                                            if (Be.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Be.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95767, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 95767, v94);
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
                                                if (((int)(NativeSupport.raw(95769, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 95769, v148);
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
                                            if (Be.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Be.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Be.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Be.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Be.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Be.b(&0x4E4BF9E2B878B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Be.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Be.class == 0) {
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
        v108 = Be.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Be.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Be.e[0].getKey();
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

    // native EA: 0x46ef36274050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef362747d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        v37 = Be.a(arg0);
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
                if (Be.class == 0) {
                    // goto LABEL_4;
                }
                if (Be.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Be.b(v37);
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

    // native EA: 0x46ef36274c30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        v315 = Be.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Be.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Be.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Be.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Be.e[0] == 0) || (v16 = Be.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Be.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Be.e[0] != 0) {
                v315 = Be.e[0].getKey();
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
        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.b == 0) {
            // goto LABEL_4;
        }
        v315 = Be.b(v315);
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
                if (Be.class == 0) {
                    // goto LABEL_4;
                }
                if (Be.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Be.b(v315);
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
        if (Be.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Be.a == 0) {
                // goto LABEL_4;
            }
            v315 = Be.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(95775, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 95775, v105);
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
                v315 = Be.b(&0x4E4BF9E2B878B);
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
                            if (Be.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Be.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Be.b(v315);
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
                        if (Be.e == 0) {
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
                        if (Be.e == 0) {
                            // goto LABEL_289;
                        }
                        Be.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(95776, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 95776, v172);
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
                        if (((int)(NativeSupport.raw(95777, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 95777, v197);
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
                        if (Be.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Be.e[0].getName();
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
                        if (Be.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Be.e[0].getName();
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
                                if (((int)(NativeSupport.raw(95778, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 95778, v223);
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
                        if (Be.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Be.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Be.b(&0x4E4BF9E2B878B);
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
            if (Be.class == 0) {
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

    // native EA: 0x46ef36278150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 217) {
            if ((((int)v138) != 79) && (((int)v138) != 88)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 244) || (((int)v138) == 218)) {
            // label LABEL_11:
            if (Be.class == 0) {
                // goto LABEL_22;
            }
            if (Be.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Be.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Be.class, Be.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Be.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Be.class, Be.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Be.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Be.class, Be.a, arg4);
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
                        case 88:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 79:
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
        if (Be.class == 0) {
            // goto LABEL_22;
        }
        if (Be.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Be.class, Be.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Be.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Be.class, Be.e);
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
        if (Be.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Be.class, Be.a, arg4);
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
                                    if (v138 == 251) {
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
        if (((int)(NativeSupport.raw(95788, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 95788, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(95789, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 95789, v110);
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
        if (((int)(NativeSupport.raw(95790, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 95790, v113);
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

    // native EA: 0x46ef36279f70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Be.a(arg0);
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

    // native EA: 0x46ef3627a5f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Be.class == 0) {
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
        if (Be.class == 0) {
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
        if (((int)(NativeSupport.raw(95779, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 95779, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(95780, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 95780, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(95781, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 95781, v79);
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
            super.<init>(v86, Be.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3627b7a0  (()V)
    // lift confidence: low
    private static void _73ec76ac14d22ce3079f86f1959400db() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v45;
            long v48;
            long v50;
            long v51;
            long v53;
            int v55;
            int v58;
            long v68;
            long v75;
            long v77;
            long v78;
            long v80;
            int v85;
            int v88;
            int v93;
            long v94;
            long v104;
            long v105;
            long v107;
            long v116;
            int v118;
            long v120;
            int v126;
            long v127;
            long v129;
            int v133;
            long v134;
            int v139;
            long v146;
            long v154;
            long v155;
            long v156;
            long v157;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            int v196;
            Object[] v197 = new Object[2];
            Object[] v199 = new Object[8];
            Object[] v201 = new Object[6];
            Object[] v202 = new Object[18];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v154 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v154 == 0) {
            // goto LABEL_169;
        }
        v154 = v154.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xv == 0) {
            // goto LABEL_4;
        }
        v154 = odd.xv(v154);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        Be.a = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v154 = 37;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v154 = new Object[(int)v154];
        if (v154 == 0) {
            // goto LABEL_4;
        }
        if (Be.e == 0) {
            // goto LABEL_4;
        }
        Be.e = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v154 = 37;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v154 = new String[(int)v154];
        if (v154 == 0) {
            // goto LABEL_4;
        }
        if (Be.f == 0) {
            // goto LABEL_4;
        }
        Be.f = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        Be.a();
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
        v156.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_169;
        }
        super.<init>(v156);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Be.class == 0) {
            // goto LABEL_4;
        }
        if (Be.d == 0) {
            // goto LABEL_4;
        }
        Be.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Be.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Be.a ^ 0x2AEBFF3BA169;
        if (((int)(NativeSupport.raw(95782, v172))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v172 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v172);
            v31 = sub_46EF4360ED20(env, 95782, v50);
        }
        v154 = Cipher.getInstance(v31);
        v155 = (int)(((int)(v154 >>> 32)) >>> 32);
        v155 = 2;
        if (((int)(NativeSupport.raw(95783, v171))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v171 = v51.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v53 = NewGlobalRef(v171);
            v36 = sub_46EF4360ED20(env, 95783, v53);
        }
        v156.m256i_i64[0] = v36;
        v156.m256i_i64[0] = SecretKeyFactory.getInstance(v156);
        v156.m256i_i32[2] = 8;
        v40 = new byte[8];
        v156.m256i_i64[1] = v40;
        if (v40 != 0) {
            v156.m256i_i64[2] = v40;
            v156.m256i_i32[6] = 0;
            v42 = HIBYTE(Be.a);
            v157 = (int)(((int)(v42 >>> 32)) >>> 32);
            v157 = (byte)v42;
            if ((v156.m256i_i32[6] >= v40.length) || (v156.m256i_i32[6] < 0)) {
                // label LABEL_66:
                // goto LABEL_170;
            }
            NativeSupport.setByteArrayRegion(v40, v156.m256i_u32[6], 1, v157);
            while (1) {
                v156.m256i_i64[2] = v156.m256i_i64[1];
                v156.m256i_i32[6] = 1;
                v157 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v156.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v156.m256i_i64[1].length;
                if ((v156.m256i_i32[6] >= v58) || (v156.m256i_i32[6] < 0)) {
                    // goto LABEL_66;
                }
                NativeSupport.setByteArrayRegion(v156.m256i_i64[1], v156.m256i_u32[6], 1, v157);
                if (0 >= 0xFF) {
                    v196 = *v156.m256i_i8;
                    *v156.m256i_i8 = v196;
                } else {
                    v55 = 0 + 1;
                }
                v156.m256i_i32[4] = ++v45;
                v156.m256i_i32[6] = 8;
                if (8 == 64) {
                    v156.m256i_i64[2] = new DESKeySpec();
                    if (v156.m256i_i64[2] != 0) {
                        *(v156.m256i_u64[2]) = *(v156.m256i_u64[1]);
                        v156.m256i_i64[1] = v156.m256i_i64[3];
                        v156.m256i_i64[2] = v156.m256i_i64[3];
                        v156.m256i_i64[3] = v156.m256i_i64[2];
                        if (v156.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v156.m256i_u64[3]);
                        if (v156.m256i_i64[0] == 0) {
                            break;
                        }
                        v156.m256i_i64[0] = v156.m256i_i64[0].generateSecret(v156.m256i_u64[1]);
                        v68 = new IvParameterSpec();
                        v156.m256i_i64[1] = v68;
                        if (v68 != 0) {
                            v156.m256i_i64[2] = v68;
                            v156.m256i_i32[6] = 8;
                            v156.m256i_i64[3] = new byte[8];
                            if (v156.m256i_i64[3] != 0) {
                                if (v156.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v156.m256i_u64[3]);
                                if (v154 == 0) {
                                    break;
                                }
                                v154.init(v155);
                                v154 = 6;
                                v75 = new String[(int)v154];
                                if (v75 != 0) {
                                    v154 = 0;
                                    if (((int)(NativeSupport.raw(95784, v170))) != 0) {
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
                                        v78 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v170 = v78.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v80 = NewGlobalRef(v170);
                                        v77 = sub_46EF4360ED20(env, 95784, v80);
                                    }
                                    v154 = sub_46EF4360F510(env, v77);
                                    // label LABEL_96:
                                    v93 = (-1) + 1;
                                    v155 = (-1) + 1;
                                    v94 = (int)(((int)(v155 >>> 32)) >>> 32);
                                    v156.m256i_i32[2] = 16;
                                    v94 = (16 + (-1)) + 1;
                                    v156.m256i_i64[0] = v94;
                                    if (v77 == 0) {
                                        break;
                                    }
                                    v154 = v77.substring(v155);
                                    while (1) {
                                        v155 = -1;
                                        if (((int)(NativeSupport.raw(95786, v168))) != 0) {
                                        } else {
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
                                            v168 = v105.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v107 = NewGlobalRef(v168);
                                            v104 = sub_46EF4360ED20(env, 95786, v107);
                                        }
                                        v156.m256i_i64[0] = v104;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v154 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v155 = v154.getBytes(v156);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v156.m256i_i64[0] = v155;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v154 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v155 = v154.doFinal(v156);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Be.class == 0) {
                                            break;
                                        }
                                        if (Be.a == 0) {
                                            break;
                                        }
                                        v155 = Be.a(v155);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v155 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v155 = v155.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v55 >= 0xFF) {
                                            v116 = v155;
                                        } else {
                                            v118 = v55 + 1;
                                        }
                                        v156.m256i_i32[0] = 0;
                                        v156.m256i_i64[0] = v155;
                                        if (((int)v116) != 0) {
                                            if (v75 == 0) {
                                                // goto LABEL_169;
                                            }
                                            v75[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v154 = v93 + 16;
                                            v155 = __PAIR64__((int)(v154 >>> 32), v154);
                                            if ((v93 + 16) < v154) {
                                                v155 = v93 + 16;
                                                if (v77 == 0) {
                                                    // goto LABEL_169;
                                                }
                                                v154 = v77.charAt(v155);
                                                v139 = 0 + 1;
                                                v85 = v118 + 1;
                                                v88 = 0 + 1;
                                                if (v118 == 255) {
                                                }
                                                // goto LABEL_96;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95785, v169))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v169 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v169);
                                                v120 = sub_46EF4360ED20(env, 95785, v129);
                                            }
                                            v154 = sub_46EF4360F510(env, v120);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v75 == 0) {
                                                // goto LABEL_169;
                                            }
                                            v75[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v154 = v93 + 16;
                                            v155 = __PAIR64__((int)(v154 >>> 32), v154);
                                            if ((v93 + 16) >= v154) {
                                                Be.b = v75;
                                                v146 = new ConcurrentHashMap();
                                                if (v146 != 0) {
                                                    if (v146 == 0) {
                                                        // goto LABEL_169;
                                                    }
                                                    super.<init>();
                                                    Be.c = v146;
                                                }
                                                // goto LABEL_4;
                                            }
                                            v155 = v93 + 16;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v77 == 0) {
                                                // goto LABEL_169;
                                            }
                                            v154 = v77.charAt(v155);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v118 == 255) {
                                            } else {
                                                v126 = v118 + 1;
                                            }
                                        }
                                        v133 = v146 + 1;
                                        v155 = v133;
                                        v134 = (int)(((int)(v155 >>> 32)) >>> 32);
                                        v156.m256i_i32[2] = v154;
                                        v134 = v154 + v133;
                                        v156.m256i_i64[0] = v134;
                                        if (v77 == 0) {
                                            // goto LABEL_169;
                                        }
                                        v154 = v77.substring(v155);
                                        v88 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_169:
            // label LABEL_170:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
