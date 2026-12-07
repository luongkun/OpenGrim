package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFi
public class CFi {

    private static Set k; // Ljava/util/Set;
    public static Set Z; // Ljava/util/Set;
    public static Set X; // Ljava/util/Set;
    private static CNH g; // La/CNH;
    private static Map v; // Ljava/util/Map;
    private static Map f; // Ljava/util/Map;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public CFi() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3735b3b0  ((Ljava/util/function/Predicate;)Ljava/util/List;)
    // lift confidence: medium
    public static List H(Predicate arg0) {
            long v10;
            long v15;
            long v22;
            long v26;
            long v31;
            long v39;
            long v41;
            long v43;
            long v48;
            long v51;
            long v58;
            long v64;
            long v69;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v85;
            long v87;

        if (CFi.Z == 0) {
            // goto LABEL_28;
        }
        v10 = CFi.Z.stream();
        if (((int)(NativeSupport.raw(89677, v84))) == 0) {
            v22 = Object.lookup();
            v26 = new Class[1];
            v26[0] = Object.class;
            v31 = MethodType.methodType();
            v82 = new Class[0];
            v76 = (int)(((int)(v82 >>> 32)) >>> 32);
            v39 = MethodType.methodType();
            v76 = 5;
            v41 = MethodHandleNatives.linkMethodHandleConstant();
            v43 = new Class[1];
            v43[0] = jW.class;
            v87 = MethodType.methodType();
            v48 = new Class[6];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v48[3] = MethodType.class;
            v48[4] = MethodHandle.class;
            v48[5] = MethodType.class;
            v58 = MethodType.methodType();
            v22.findStatic();
            return null;
            v78 = new Class[0];
            v64 = MethodType.methodType();
            v69 = new Object[6];
            v69[0] = v22;
            v69[1] = "apply";
            v69[2] = v64;
            v69[3] = v31;
            v69[4] = v41;
            v69[5] = v87;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 89677, v75);
        }
        new Object[0];
        v15 = InternalUtil.invokeSpread();
        if (v10 == 0) {
            // goto LABEL_28;
        }
        v85 = v10.map(v15);
        if (v85 == 0) {
            // goto LABEL_28;
        }
        v85 = v85.distinct();
        if (v85 == 0) {
            // label LABEL_28:
            return null;
        }
        v85 = v85.filter(arg0);
        if (v85 != 0) {
            v85 = v85.toList();
            return null;
        }
        // goto LABEL_28;
    }

    // native EA: 0x46ef3735c230  ((Ljava/util/function/Predicate;)Ljava/util/List;)
    // lift confidence: medium
    public static List B(Predicate arg0) {
            long v10;
            long v15;
            long v22;
            long v26;
            long v31;
            long v39;
            long v41;
            long v43;
            long v48;
            long v51;
            long v58;
            long v64;
            long v69;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v85;
            long v87;

        if (CFi.X == 0) {
            // goto LABEL_28;
        }
        v10 = CFi.X.stream();
        if (((int)(NativeSupport.raw(89676, v84))) == 0) {
            v22 = Object.lookup();
            v26 = new Class[1];
            v26[0] = Object.class;
            v31 = MethodType.methodType();
            v82 = new Class[0];
            v76 = (int)(((int)(v82 >>> 32)) >>> 32);
            v39 = MethodType.methodType();
            v76 = 5;
            v41 = MethodHandleNatives.linkMethodHandleConstant();
            v43 = new Class[1];
            v43[0] = jW.class;
            v87 = MethodType.methodType();
            v48 = new Class[6];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v48[3] = MethodType.class;
            v48[4] = MethodHandle.class;
            v48[5] = MethodType.class;
            v58 = MethodType.methodType();
            v22.findStatic();
            return null;
            v78 = new Class[0];
            v64 = MethodType.methodType();
            v69 = new Object[6];
            v69[0] = v22;
            v69[1] = "apply";
            v69[2] = v64;
            v69[3] = v31;
            v69[4] = v41;
            v69[5] = v87;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 89676, v75);
        }
        new Object[0];
        v15 = InternalUtil.invokeSpread();
        if (v10 == 0) {
            // goto LABEL_28;
        }
        v85 = v10.map(v15);
        if (v85 == 0) {
            // goto LABEL_28;
        }
        v85 = v85.distinct();
        if (v85 == 0) {
            // label LABEL_28:
            return null;
        }
        v85 = v85.filter(arg0);
        if (v85 != 0) {
            v85 = v85.toList();
            return null;
        }
        // goto LABEL_28;
    }

    // native EA: 0x46ef3735d050  ((La/wX;La/i9;)La/jW;)
    // lift confidence: low
    public static jW H(wX arg0, i9 arg1) {
        // assembly fallback; JNI calls observed: ExceptionCheck x250, ExceptionClear x26, ExceptionOccurred x59, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x22, IsSameObject x2, NewGlobalRef x25, NewObjectArray x100, NewStringUTF x50, SetObjectArrayElement x292, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static boolean C(Pg arg0, Zu arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean Z(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static Zu C(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3736afc0  ((La/Pg;)Z)
    // lift confidence: low
    public static boolean x(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v112;
            long v113;
            long v117;
            byte v119;
            long v121;
            long v123;
            long v126;
            long v129;
            long v139;
            long v142;
            long v147;
            long v151;
            long v153;
            long v154;
            long v159;
            long v160;
            long v162;
            long v164;
            long v165;
            long v171;
            long v172;
            long v176;
            long v178;
            long v179;
            long v181;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v198;
            long v199;
            long v201;
            long v202;
            byte v204;
            long v207;
            long v208;
            long v211;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v234;
            long v235;
            long v237;
            long v238;
            long v241;
            long v245;
            long v247;
            long v252;
            long v253;
            long v258;
            long v260;
            long v264;
            long v265;
            long v267;
            long v269;
            long v272;
            long v273;
            long v279;
            long v280;
            long v284;
            long v286;
            long v287;
            long v289;
            long v291;
            long v294;
            long v298;
            long v300;
            long v305;
            long v306;
            long v311;
            long v313;
            long v317;
            long v318;
            long v321;
            long v322;
            long v328;
            long v329;
            long v333;
            long v335;
            long v336;
            long v338;
            long v340;
            long v347;
            long v349;
            long v354;
            long v355;
            long v360;
            long v362;
            long v366;
            long v367;
            long v370;
            long v376;
            long v377;
            long v381;
            long v383;
            long v387;
            long v389;
            long v396;
            long v401;
            long v404;
            long v412;
            long v414;
            long v420;
            long v422;
            long v424;
            long v426;
            long v432;
            long v435;
            long v441;
            long v443;
            long v448;
            long v454;
            long v457;
            long v463;
            long v466;
            long v467;
            long v473;
            long v474;
            long v478;
            long v480;
            long v481;
            long v483;
            long v485;
            long v488;
            long v489;
            long v496;
            long v500;
            long v503;
            long v507;
            long v509;
            long v512;
            long v514;
            long v520;
            long v523;
            long v529;
            long v539;
            long v546;
            long v549;
            long v551;
            long v552;
            long v557;
            long v560;
            long v566;
            long v567;
            long v571;
            byte v573;
            long v575;
            long v577;
            long v578;
            long v584;
            long v586;
            long v590;
            long v594;
            long v596;
            long v599;
            long v601;
            long v607;
            long v609;
            long v615;
            long v616;
            long v621;
            long v622;
            long v623;
            long v627;
            long v629;
            long v632;
            long v635;
            long v643;
            long v650;
            long v653;
            long v655;
            long v656;
            long v661;
            long v664;
            long v670;
            long v671;
            long v675;
            long v682;
            long v684;
            long v686;
            long v688;
            long v690;
            long v695;
            long v698;
            long v704;
            long v705;
            long v706;
            long v707;
            long v708;

        if (((int)(NativeSupport.raw(89693, v705))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v704 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "K";
            v63[2] = v61;
            v705 = InternalUtil.invokeMethodHandle();
            v705 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 89693, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89694, v705))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v71 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (CFi.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v84 = env;
            if (self.findStatic == 0) {
                // goto LABEL_216;
            }
            v682 = NativeSupport.raw(a1, "c");
            v704 = v71.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v682, v80);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v91 = env;
            if (Long.TYPE == 0) {
                // label LABEL_359:
                v36 = NativeSupport.raw(a1);
                // label LABEL_129:
                v162 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_318;
                }
                if ((NativeSupport.raw(a1, v36, NumberFormatException.class)) == 0) {
                    // goto LABEL_319;
                }
                if (((int)(NativeSupport.raw(89704, v705))) != 0) {
                    // label LABEL_132:
                    v164 = env;
                    if (Object.class == 0) {
                        v160 = NativeSupport.raw(a1);
                        v162 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_318;
                        }
                        if ((NativeSupport.raw(a1, v160, NumberFormatException.class)) == 0) {
                            // goto LABEL_319;
                        }
                        // goto LABEL_149;
                    }
                    v165 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v165[0] = v160;
                    v171 = Long.valueOf();
                    v165[1] = v171;
                    v172 = Long.valueOf();
                    v165[2] = v172;
                    v176 = InternalUtil.invokeSpread();
                    v178 = env;
                    if (NativeSupport.hasException()) {
                        v179 = NativeSupport.raw(a1);
                        // label LABEL_147:
                        v162 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_318;
                        }
                        if ((NativeSupport.raw(a1, v179, NumberFormatException.class)) == 0) {
                            // goto LABEL_319;
                        }
                        // goto LABEL_149;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v176 != 0) {
                            Throw(v176);
                        } else {
                            v267 = env;
                            if (NullPointerException.class == 0) {
                                v179 = NativeSupport.raw(a1);
                                // goto LABEL_147;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_146:
                    v179 = NativeSupport.exceptionOccurred();
                    // goto LABEL_147;
                }
                if (Object.class == 0) {
                    // goto LABEL_146;
                }
                if (lookup == 0) {
                    // goto LABEL_146;
                }
                v181 = Object.lookup();
                // goto LABEL_146;
                v207 = env;
                if (Class.class == 0) {
                    // goto LABEL_192;
                }
                v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                v207 = env;
                // label LABEL_192:
                v179 = NativeSupport.raw(a1);
                // goto LABEL_147;
                NativeSupport.raw(a1, v208, 2, v211);
                if (methodType == 0) {
                    // goto LABEL_146;
                }
                v215 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                // goto LABEL_146;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_146;
                }
                v217 = env;
                if (self.findStatic == 0) {
                    v179 = NativeSupport.raw(a1);
                    // goto LABEL_147;
                }
                v684 = NativeSupport.raw(a1, "c");
                v181.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (NumberFormatException.class == 0) {
                    // goto LABEL_352;
                }
                v222 = env;
                v223 = NativeSupport.raw(a1, 3, Class.class, 0, v684, v215);
                v222 = env;
                NativeSupport.raw(a1, v223, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_191:
                    v235 = NativeSupport.exceptionOccurred();
                    // goto LABEL_376;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    v235 = NativeSupport.raw(a1);
                    // goto LABEL_376;
                }
                v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v223[1] = v230;
                v223[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_191;
                }
                v234 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                v222 = env;
                v426 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                v426[0] = v181;
                v426[1] = "K";
                v426[2] = v234;
                v705 = InternalUtil.invokeMethodHandle();
                v705 = InternalUtil.spreadOf();
                v432 = NewGlobalRef(v705);
                v705 = sub_46EF4360ED20(a1, 89704, v432);
                // goto LABEL_132;
                // goto LABEL_191;
                v235 = NativeSupport.raw(a1);
                // label LABEL_376:
                if ((v235 instanceof NumberFormatException) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_149;
            }
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v223;
            v99[1] = "\u00ef";
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v705 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v705 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v105 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 89694, v105);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(89701, v705))) != 0) {
            // goto LABEL_83;
        }
        // label LABEL_56:
        v36 = NativeSupport.exceptionOccurred();
        // goto LABEL_129;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        // label LABEL_128:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_129;
        NativeSupport.raw(a1, NumberFormatException.class, 2, v126);
        if (methodType == 0) {
            // goto LABEL_56;
        }
        v129 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (CFi.class == 0) {
            // goto LABEL_56;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v84 = env;
        NativeSupport.raw(a1, "c");
        v706 = v121.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (Boolean.class == 0) {
            // goto LABEL_56;
        }
        v91 = env;
        v707 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v139 = NativeSupport.raw(a1, 4, Class.class, 0);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v139, 0, Object.class);
        v142 = env;
        NativeSupport.raw(a1, v139, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v91 = env;
        v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v139[2] = v147;
        v139[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v21 = env;
        v153 = NativeSupport.raw(a1, 3, Object.class, 0, v139, v129);
        v153[0] = v121;
        v154 = &aBxes[1];
        v153[1] = v154;
        v153[2] = v151;
        v705 = InternalUtil.invokeMethodHandle();
        v705 = InternalUtil.spreadOf();
        v159 = NewGlobalRef(v705);
        v705 = sub_46EF4360ED20(a1, 89701, v159);
        // label LABEL_83:
        v21 = env;
        v107 = NativeSupport.raw(a1, 4, Object.class, 0, v22);
        v107[0] = arg0;
        v107[1] = v33;
        v112 = Long.valueOf();
        v107[2] = v112;
        v113 = Long.valueOf();
        v107[3] = v113;
        v117 = InternalUtil.invokeSpread();
        v119 = v117.booleanValue();
        if ((v19 != 0) || (v119 != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(89706, v705))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_427;
            }
            if (lookup == 0) {
                // goto LABEL_427;
            }
            v483 = Object.lookup();
            // goto LABEL_427;
            v488 = env;
            if (Class.class == 0) {
                // goto LABEL_545;
            }
            v489 = NativeSupport.raw(a1, 3, Class.class, 0);
            v488 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_545;
            }
            NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
            v488 = env;
            if (String.class == 0) {
                // goto LABEL_545;
            }
            NativeSupport.raw(a1, v489, 1, String.class);
            v488 = env;
            if (MethodType.class == 0) {
                // goto LABEL_545;
            }
            NativeSupport.raw(a1, v489, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_427;
            }
            v496 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (CFi.class == 0) {
                // goto LABEL_427;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_427;
            }
            v500 = env;
            if (self.findStatic == 0) {
                // goto LABEL_546;
            }
            v695 = NativeSupport.raw(a1, "c");
            v704 = v483.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (CNc.class == 0) {
                // goto LABEL_427;
            }
            v488 = env;
            if (Class.class == 0) {
                // goto LABEL_545;
            }
            v503 = NativeSupport.raw(a1, 2, Class.class, 0, v695, v496);
            if (Long.class == 0) {
                // goto LABEL_427;
            }
            v507 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_547;
            }
            v509 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v503[0] = v509;
            v503[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_427;
            }
            v512 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v488 = env;
            if (Object.class == 0) {
                // goto LABEL_545;
            }
            v514 = NativeSupport.raw(a1, 3, Object.class, 0, v503);
            v514[0] = v483;
            v514[1] = "\u00ef";
            v514[2] = v512;
            if (InternalUtil.class == 0) {
                // goto LABEL_427;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_427;
            }
            v705 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_427;
            }
            v705 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v520 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 89706, v520);
        }
        v466 = env;
        if (Object.class == 0) {
            // goto LABEL_541;
        }
        v467 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_540;
        }
        if (Long.class == 0) {
            // goto LABEL_540;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_540;
        }
        v473 = Long.valueOf();
        v467[0] = v473;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v474 = Long.valueOf();
        v467[1] = v474;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_540;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_540;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_540;
        }
        v478 = InternalUtil.invokeSpread();
        v480 = env;
        if (NativeSupport.hasException()) {
            v481 = NativeSupport.raw(a1);
            // goto LABEL_428;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_427;
        }
        if (((int)(NativeSupport.raw(89709, v705))) != 0) {
            // label LABEL_487:
            v466 = env;
            v560 = NativeSupport.raw(a1, 4, Object.class, 0, v467);
            v560[0] = arg0;
            v560[1] = v478;
            v566 = Long.valueOf();
            v560[2] = v566;
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v567 = Long.valueOf();
            v560[3] = v567;
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v571 = InternalUtil.invokeSpread();
            v573 = v571.booleanValue();
            if (v573 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(89748, v705))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_592;
                }
                if (lookup == 0) {
                    // goto LABEL_592;
                }
                v575 = Object.lookup();
                // goto LABEL_592;
                v577 = env;
                if (Class.class == 0) {
                    // goto LABEL_595;
                }
                v578 = NativeSupport.raw(a1, 3, Class.class, 0);
                v577 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v578, 0, MethodHandles.Lookup.class);
                v577 = env;
                if (String.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v578, 1, String.class);
                v577 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v578, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_592;
                }
                v584 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_592;
                }
                // goto LABEL_592;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_592;
                }
                v586 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_593;
                }
                v698 = NativeSupport.raw(a1, "c");
                v704 = v575.findStatic();
                // goto LABEL_592;
                v577 = env;
                if (Class.class == 0) {
                    // goto LABEL_595;
                }
                v590 = NativeSupport.raw(a1, 2, Class.class, 0, v698, v584);
                if (Long.class == 0) {
                    // goto LABEL_592;
                }
                v594 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_594;
                }
                v596 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v590[0] = v596;
                v590[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_592;
                }
                v599 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_592;
                }
                v577 = env;
                if (Object.class == 0) {
                    // goto LABEL_595;
                }
                v601 = NativeSupport.raw(a1, 3, Object.class, 0, v590);
                v601[0] = v575;
                v601[1] = "\u00ef";
                v601[2] = v599;
                if (InternalUtil.class == 0) {
                    // goto LABEL_592;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_592;
                }
                v705 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_592;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_592;
                }
                v705 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_592;
                }
                v607 = NewGlobalRef(v705);
                v705 = sub_46EF4360ED20(a1, 89748, v607);
            }
            v577 = env;
            if (Object.class == 0) {
                // goto LABEL_595;
            }
            v609 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_592;
            }
            if (Long.class == 0) {
                // goto LABEL_592;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_592;
            }
            v615 = Long.valueOf();
            v609[0] = v615;
            if (NativeSupport.hasException()) {
                // goto LABEL_592;
            }
            v616 = Long.valueOf();
            v609[1] = v616;
            if (NativeSupport.hasException()) {
                // goto LABEL_592;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_592;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_592;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_592;
            }
            v704 = InternalUtil.invokeSpread();
            v621 = env;
            if (NativeSupport.hasException()) {
                v622 = NativeSupport.raw(a1);
                // goto LABEL_596;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_592;
            }
            if (((int)(NativeSupport.raw(89753, v705))) != 0) {
                // label LABEL_579:
                v577 = env;
                v664 = NativeSupport.raw(a1, 4, Object.class, 0, v609);
                v664[0] = arg0;
                v664[1] = v704;
                v670 = Long.valueOf();
                v664[2] = v670;
                v671 = Long.valueOf();
                v664[3] = v671;
                v675 = InternalUtil.invokeSpread();
                v675.booleanValue();
                return false;
                // goto LABEL_592;
                // goto LABEL_595;
            }
            // label LABEL_592:
            v622 = NativeSupport.exceptionOccurred();
            // goto LABEL_596;
            v577 = env;
            if (Class.class == 0) {
                // goto LABEL_595;
            }
            v629 = NativeSupport.raw(a1, 3, Class.class, 0);
            v577 = env;
            // label LABEL_595:
            v622 = NativeSupport.raw(a1);
            // label LABEL_596:
            v485 = env;
            if ((NativeSupport.raw(a1, v622, NumberFormatException.class)) == 0) {
                if ((v622 instanceof NumberFormatException) != 0) {
                    // goto LABEL_305;
                }
                // goto LABEL_319;
            }
            // goto LABEL_267;
            // goto LABEL_600;
            NativeSupport.raw(a1, v629, 2, v632);
            if (methodType == 0) {
                // goto LABEL_592;
            }
            v635 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_592;
            }
            // goto LABEL_592;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_592;
            }
            v586 = env;
            NativeSupport.raw(a1, "c");
            v706 = v627.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_592;
            }
            if (Boolean.class == 0) {
                // goto LABEL_592;
            }
            v594 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v577 = env;
            if (Class.class == 0) {
                // goto LABEL_595;
            }
            v643 = NativeSupport.raw(a1, 4, Class.class, 0);
            v577 = env;
            if (Object.class == 0) {
                // goto LABEL_595;
            }
            NativeSupport.raw(a1, v643, 0, Object.class);
            v643[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_592;
            }
            v594 = env;
            v650 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v643[2] = v650;
            v643[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_592;
            }
            v653 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_592;
            }
            v577 = env;
            v655 = NativeSupport.raw(a1, 3, Object.class, 0, v643, v635);
            v655[0] = v627;
            v656 = &aBxes[1];
            v655[1] = v656;
            v655[2] = v653;
            v705 = InternalUtil.invokeMethodHandle();
            v705 = InternalUtil.spreadOf();
            v661 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 89753, v661);
            // goto LABEL_579;
            // goto LABEL_592;
            // goto LABEL_595;
            // label LABEL_594:
            v622 = NativeSupport.raw(a1);
            // goto LABEL_596;
            // label LABEL_593:
            v622 = NativeSupport.raw(a1);
            // goto LABEL_596;
            // goto LABEL_427;
            // goto LABEL_540;
            // label LABEL_427:
            v481 = NativeSupport.exceptionOccurred();
            // goto LABEL_428;
            // label LABEL_540:
            v623 = NativeSupport.exceptionOccurred();
            // goto LABEL_542;
            // label LABEL_541:
            v623 = NativeSupport.raw(a1);
            // label LABEL_542:
            v485 = env;
            if ((NativeSupport.raw(a1, v623, NumberFormatException.class)) == 0) {
                v443 = env;
                // goto LABEL_389;
            }
            // label LABEL_149:
            if (((int)(NativeSupport.raw(89744, v705))) != 0) {
                // label LABEL_150:
                v184 = env;
                if (Object.class == 0) {
                    v199 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                v185 = NativeSupport.raw(a1, 3, Object.class, 0);
                v185[0] = v623;
                v191 = Long.valueOf();
                v185[1] = v191;
                v192 = Long.valueOf();
                v185[2] = v192;
                v196 = InternalUtil.invokeSpread();
                v198 = env;
                if (NativeSupport.hasException()) {
                    v199 = NativeSupport.raw(a1);
                    // label LABEL_227:
                    v162 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_318;
                    }
                    if ((NativeSupport.raw(a1, v199, NumberFormatException.class)) == 0) {
                        // goto LABEL_319;
                    }
                    // label LABEL_229:
                    if (((int)(NativeSupport.raw(89747, v705))) != 0) {
                        // goto LABEL_230;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_244;
                    }
                    if (lookup == 0) {
                        // goto LABEL_244;
                    }
                    v289 = Object.lookup();
                    // goto LABEL_244;
                    v272 = env;
                    if (Class.class == 0) {
                        // goto LABEL_264;
                    }
                    v291 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v272 = env;
                    // label LABEL_264:
                    v287 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                    NativeSupport.raw(a1, v291, 2, v294);
                    if (methodType == 0) {
                        // goto LABEL_244;
                    }
                    v298 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    // goto LABEL_244;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_244;
                    }
                    v300 = env;
                    if (self.findStatic == 0) {
                        v287 = NativeSupport.raw(a1);
                        // goto LABEL_265;
                    }
                    v688 = NativeSupport.raw(a1, "c");
                    v289.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_352;
                    }
                    v305 = env;
                    v306 = NativeSupport.raw(a1, 3, Class.class, 0, v688, v298);
                    v305 = env;
                    NativeSupport.raw(a1, v306, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_263:
                        v318 = NativeSupport.exceptionOccurred();
                        // goto LABEL_399;
                    }
                    v311 = env;
                    if (Long.TYPE == 0) {
                        v318 = NativeSupport.raw(a1);
                        // goto LABEL_399;
                    }
                    v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v306[1] = v313;
                    v306[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_263;
                    }
                    v317 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_263;
                    }
                    v305 = env;
                    v448 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
                    v448[0] = v289;
                    v448[1] = "K";
                    v448[2] = v317;
                    v705 = InternalUtil.invokeMethodHandle();
                    v705 = InternalUtil.spreadOf();
                    v454 = NewGlobalRef(v705);
                    v705 = sub_46EF4360ED20(a1, 89747, v454);
                    // label LABEL_230:
                    v272 = env;
                    v273 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v273[0] = v199;
                    v279 = Long.valueOf();
                    v273[1] = v279;
                    v280 = Long.valueOf();
                    v273[2] = v280;
                    v284 = InternalUtil.invokeSpread();
                    v286 = env;
                    if (NativeSupport.hasException()) {
                        v287 = NativeSupport.raw(a1);
                        // label LABEL_265:
                        v162 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_318;
                        }
                        if ((NativeSupport.raw(a1, v287, NumberFormatException.class)) == 0) {
                            // goto LABEL_319;
                        }
                        // label LABEL_267:
                        if (((int)(NativeSupport.raw(89754, v705))) != 0) {
                            // goto LABEL_268;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_282;
                        }
                        if (lookup == 0) {
                            // goto LABEL_282;
                        }
                        v338 = Object.lookup();
                        // goto LABEL_282;
                        v321 = env;
                        if (Class.class == 0) {
                            // goto LABEL_302;
                        }
                        v340 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v321 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_302;
                        }
                        NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
                        v321 = env;
                        if (String.class == 0) {
                            // goto LABEL_302;
                        }
                        NativeSupport.raw(a1, v340, 1, String.class);
                        v321 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_302;
                        }
                        NativeSupport.raw(a1, v340, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_282;
                        }
                        v347 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        // goto LABEL_282;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_282;
                        }
                        v349 = env;
                        if (self.findStatic == 0) {
                            v336 = NativeSupport.raw(a1);
                            // goto LABEL_303;
                        }
                        v690 = NativeSupport.raw(a1, "c");
                        v338.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_282:
                            v336 = NativeSupport.exceptionOccurred();
                            // goto LABEL_303;
                        }
                        v354 = env;
                        v355 = NativeSupport.raw(a1, 3, Class.class, 0, v690, v347);
                        v354 = env;
                        NativeSupport.raw(a1, v355, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_301:
                            v367 = NativeSupport.exceptionOccurred();
                            // goto LABEL_410;
                        }
                        v360 = env;
                        if (Long.TYPE == 0) {
                            v367 = NativeSupport.raw(a1);
                            // goto LABEL_410;
                        }
                        v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v355[1] = v362;
                        v355[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_301;
                        }
                        v366 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_301;
                        }
                        v354 = env;
                        v457 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
                        v457[0] = v338;
                        v457[1] = "K";
                        v457[2] = v366;
                        v705 = InternalUtil.invokeMethodHandle();
                        v705 = InternalUtil.spreadOf();
                        v463 = NewGlobalRef(v705);
                        v705 = sub_46EF4360ED20(a1, 89754, v463);
                        // label LABEL_268:
                        v321 = env;
                        v322 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v322[0] = v287;
                        if (Long.class == 0) {
                            // goto LABEL_282;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_282;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_282;
                        }
                        v328 = Long.valueOf();
                        v322[1] = v328;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        v329 = Long.valueOf();
                        v322[2] = v329;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_282;
                        }
                        v333 = InternalUtil.invokeSpread();
                        v335 = env;
                        if (NativeSupport.hasException()) {
                            v336 = NativeSupport.raw(a1);
                            // goto LABEL_303;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_282;
                        }
                        if (v333 != 0) {
                            Throw(v333);
                            // goto LABEL_282;
                        }
                        v424 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_282;
                        v336 = NativeSupport.raw(a1);
                        // label LABEL_303:
                        v162 = env;
                        if ((NativeSupport.raw(a1, v336, NumberFormatException.class)) != 0) {
                            // label LABEL_305:
                            if (((int)(NativeSupport.raw(89755, v705))) == 0) {
                                v387 = Object.lookup();
                                return false;
                                v389 = new Class[3];
                                v389[0] = MethodHandles.Lookup.class;
                                v389[1] = String.class;
                                v389[2] = MethodType.class;
                                v396 = MethodType.methodType();
                                return false;
                                v387.findStatic();
                                return false;
                                v401 = new Class[3];
                                v404 = env;
                                NativeSupport.raw(a1, v401, 0, Object.class);
                                v401[1] = Long.TYPE;
                                v401[2] = Long.TYPE;
                                v412 = MethodType.methodType();
                                v414 = new Object[3];
                                v414[0] = v387;
                                v414[1] = "K";
                                v414[2] = v412;
                                v705 = InternalUtil.invokeMethodHandle();
                                v705 = InternalUtil.spreadOf();
                                v420 = NewGlobalRef(v705);
                                v705 = sub_46EF4360ED20(a1, 89755, v420);
                            }
                            v370 = new Object[3];
                            v370[0] = v336;
                            v376 = Long.valueOf();
                            v370[1] = v376;
                            v377 = Long.valueOf();
                            v370[2] = v377;
                            v381 = InternalUtil.invokeSpread();
                            if (v381 == 0) {
                                return false;
                            }
                            // goto LABEL_353;
                        }
                        // label LABEL_319:
                        v383 = env;
                        // label LABEL_320:
                        NativeSupport.raw(a1, v336);
                        return false;
                        // label LABEL_318:
                        NativeSupport.raw(a1);
                        // goto LABEL_319;
                        // label LABEL_302:
                        v336 = NativeSupport.raw(a1);
                        // goto LABEL_303;
                        // goto LABEL_301;
                        v367 = NativeSupport.raw(a1);
                        // label LABEL_410:
                        if ((v367 instanceof v401) != 0) {
                            // goto LABEL_305;
                        }
                        // goto LABEL_319;
                        // label LABEL_352:
                        v381 = NativeSupport.exceptionOccurred();
                        // label LABEL_353:
                        v383 = env;
                        // goto LABEL_320;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v284 != 0) {
                            Throw(v284);
                        } else {
                            v422 = env;
                            if (NullPointerException.class == 0) {
                                v287 = NativeSupport.raw(a1);
                                // goto LABEL_265;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_244:
                    v287 = NativeSupport.exceptionOccurred();
                    // goto LABEL_265;
                    // goto LABEL_264;
                    // goto LABEL_263;
                    v318 = NativeSupport.raw(a1);
                    // label LABEL_399:
                    if ((v318 instanceof v401) == 0) {
                        // goto LABEL_319;
                    }
                    // goto LABEL_267;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v196 != 0) {
                        Throw(v196);
                    } else {
                        v269 = env;
                        if (NullPointerException.class == 0) {
                            v199 = NativeSupport.raw(a1);
                            // goto LABEL_227;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_226:
                v199 = NativeSupport.exceptionOccurred();
                // goto LABEL_227;
            }
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            if (lookup == 0) {
                // goto LABEL_226;
            }
            v201 = Object.lookup();
            v237 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v238 = NativeSupport.raw(a1, 3, Class.class, 0);
            v237 = env;
            // label LABEL_212:
            v202 = NativeSupport.raw(a1);
            // goto LABEL_165;
            NativeSupport.raw(a1, v238, 2, v241);
            v245 = Object.methodType();
            v247 = env;
            if (self.findStatic == 0) {
                v202 = NativeSupport.raw(a1);
                // goto LABEL_165;
            }
            v686 = NativeSupport.raw(a1, "c");
            v201.findStatic();
            if (NumberFormatException.class == 0) {
                // goto LABEL_352;
            }
            v252 = env;
            v253 = NativeSupport.raw(a1, 3, Class.class, 0, v686, v245);
            v252 = env;
            NativeSupport.raw(a1, v253, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_211;
            }
            v258 = env;
            if (Long.TYPE == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_388;
            }
            v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v253[1] = v260;
            v253[2] = Long.TYPE;
            // label LABEL_211:
            // label LABEL_388:
            v443 = env;
            // label LABEL_389:
            v204 = NativeSupport.raw(a1, v265, NumberFormatException.class);
            // label LABEL_167:
            if (v204 == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_229;
            v252 = env;
            v435 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
            v435[0] = v201;
            v435[1] = "K";
            v435[2] = v264;
            v705 = InternalUtil.invokeMethodHandle();
            v705 = InternalUtil.spreadOf();
            v441 = NewGlobalRef(v705);
            v705 = sub_46EF4360ED20(a1, 89744, v441);
            // goto LABEL_150;
            // goto LABEL_211;
            v265 = NativeSupport.raw(a1);
            // goto LABEL_388;
            v202 = NativeSupport.exceptionOccurred();
            // label LABEL_165:
            v162 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_318;
            }
            v204 = NativeSupport.raw(a1, v202, NumberFormatException.class);
            // goto LABEL_167;
            // label LABEL_600:
            NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        if (Object.class == 0) {
            // goto LABEL_427;
        }
        if (lookup == 0) {
            // goto LABEL_427;
        }
        v704 = Object.lookup();
        // goto LABEL_427;
        v488 = env;
        if (Class.class == 0) {
            // goto LABEL_545;
        }
        v523 = NativeSupport.raw(a1, 3, Class.class, 0);
        v488 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_545;
        }
        NativeSupport.raw(a1, v523, 0, MethodHandles.Lookup.class);
        v488 = env;
        if (String.class == 0) {
            // goto LABEL_545;
        }
        NativeSupport.raw(a1, v523, 1, String.class);
        v488 = env;
        if (MethodType.class == 0) {
            // goto LABEL_545;
        }
        NativeSupport.raw(a1, v523, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_427;
        }
        v529 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (CFi.class == 0) {
            // goto LABEL_427;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_427;
        }
        v500 = env;
        NativeSupport.raw(a1, "c");
        v704 = v704.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (Boolean.class == 0) {
            // goto LABEL_427;
        }
        v507 = env;
        v708 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v488 = env;
        v539 = NativeSupport.raw(a1, 4, Class.class, 0);
        v488 = env;
        NativeSupport.raw(a1, v539, 0, Object.class);
        v539[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        v507 = env;
        v546 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v539[2] = v546;
        v539[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_427;
        }
        v549 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v488 = env;
        v551 = NativeSupport.raw(a1, 3, Object.class, 0, v539, v529);
        v551[0] = v704;
        v552 = &aBxes[1];
        v551[1] = v552;
        v551[2] = v549;
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_427;
        }
        v705 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_427;
        }
        v705 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v557 = NewGlobalRef(v705);
        v705 = sub_46EF4360ED20(a1, 89709, v557);
        // goto LABEL_487;
        // goto LABEL_545;
        // goto LABEL_547;
        // label LABEL_545:
        v481 = NativeSupport.raw(a1);
        // goto LABEL_428;
        // label LABEL_547:
        v481 = NativeSupport.raw(a1);
        // label LABEL_428:
        v485 = env;
        if ((NativeSupport.raw(a1, v481, NumberFormatException.class)) == 0) {
            if ((v481 instanceof NumberFormatException) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_229;
        }
        // goto LABEL_149;
        // goto LABEL_600;
        // label LABEL_546:
        v481 = NativeSupport.raw(a1);
        // goto LABEL_428;
        // goto LABEL_56;
        // goto LABEL_128;
        // goto LABEL_56;
        // goto LABEL_128;
        // goto LABEL_359;
        // label LABEL_216:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_129;
    }

    // native EA: 0x46ef37372250  ((La/Pg;)I)
    // lift confidence: low
    public static int A(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v71;
            long v72;
            long v74;
            long v75;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v96;
            long v98;
            long v99;
            long v105;
            long v109;
            long v114;
            long v116;
            long v121;
            long v125;
            long v127;
            long v128;
            long v133;
            long v135;
            long v138;
            long v142;
            long v144;
            long v149;
            long v150;
            long v155;
            long v157;
            long v161;
            long v162;
            long v165;
            long v166;
            long v172;
            long v173;
            long v177;
            long v179;
            long v180;
            long v182;
            long v184;
            long v187;
            long v191;
            long v193;
            long v198;
            long v199;
            long v204;
            long v206;
            long v210;
            long v211;
            long v318;
            long v319;
            long v323;
            long v327;
            long v331;
            long v334;
            long v336;
            long v338;
            long v339;
            long v345;
            long v346;
            long v350;
            byte v352;
            long v354;
            byte v356;
            long v358;
            long v359;
            long v361;
            long v362;
            long v366;
            long v373;
            long v375;
            long v381;
            long v384;
            long v389;
            long v391;
            long v393;
            long v399;
            long v402;
            long v408;
            long v410;
            long v416;
            long v418;
            long v424;
            long v428;
            long v430;
            long v431;
            long v436;
            long v440;
            long v446;
            long v449;
            long v455;
            long v467;
            long v472;
            long v473;
            long v477;
            long v481;
            long v487;
            long v497;
            long v506;
            long v508;
            long v509;
            long v512;
            long v514;
            long v519;
            long v520;
            long v523;
            long v526;
            long v528;
            long v534;
            long v541;
            long v550;
            long v552;
            long v553;
            long v556;
            long v558;
            long v564;
            long v565;
            long v569;
            long v572;
            long v574;
            long v581;
            long v590;
            long v599;
            long v601;
            long v602;
            long v607;
            long v611;
            long v613;
            long v628;
            long v629;
            long v630;
            long v631;
            long v632;

        if (((int)(NativeSupport.raw(89679, v628))) == 0) {
            v37 = Object.lookup();
            return 0;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v629 = v37.findStatic();
            return 0;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "K";
            v62[2] = v60;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 89679, v68);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89681, v628))) != 0) {
            // goto LABEL_16;
        }
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        if (lookup == 0) {
            // goto LABEL_60;
        }
        v70 = Object.lookup();
        // goto LABEL_60;
        v98 = env;
        if (Class.class == 0) {
            // goto LABEL_110;
        }
        v99 = NativeSupport.raw(a1, 3, Class.class, 0);
        v98 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
        v98 = env;
        if (String.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v99, 1, String.class);
        v98 = env;
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v99, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_60;
        }
        v105 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (CFi.class == 0) {
            // goto LABEL_60;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v109 = env;
        if (self.findStatic == 0) {
            v71 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, "c");
        v70.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Boolean.class == 0) {
            // goto LABEL_60;
        }
        v114 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_291;
        }
        v630 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v98 = env;
        if (Class.class == 0) {
            // goto LABEL_110;
        }
        v116 = NativeSupport.raw(a1, 3, Class.class, 0);
        v98 = env;
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v116, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_60:
            v71 = NativeSupport.exceptionOccurred();
            // label LABEL_61:
            v74 = env;
            if ((NativeSupport.raw(a1, v71, NumberFormatException.class)) == 0) {
                // goto LABEL_360;
            }
            // goto LABEL_68;
        }
        v114 = env;
        if (Long.TYPE == 0) {
            // label LABEL_291:
            v71 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v116[1] = v121;
        v116[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_60;
        }
        v125 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v98 = env;
        if (Object.class == 0) {
            // label LABEL_110:
            v71 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        v127 = NativeSupport.raw(a1, 3, Object.class, 0, v116, v105);
        v127[0] = v70;
        v128 = &aBxes[1];
        v127[1] = v128;
        v127[2] = v125;
        if (InternalUtil.class == 0) {
            // goto LABEL_60;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_60;
        }
        v628 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_60;
        }
        v628 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v133 = NewGlobalRef(v628);
        v628 = sub_46EF4360ED20(a1, 89681, v133);
        // label LABEL_16:
        v21 = env;
        if (Object.class == 0) {
            v75 = NativeSupport.raw(a1);
            // goto LABEL_66;
        }
        v22 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
        v22[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_64;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v29 = Long.valueOf();
        v22[2] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // label LABEL_64:
        v75 = NativeSupport.exceptionOccurred();
        // label LABEL_66:
        v77 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_221;
        }
        if ((NativeSupport.raw(a1, v75, NumberFormatException.class)) == 0) {
            // goto LABEL_222;
        }
        // label LABEL_68:
        if (((int)(NativeSupport.raw(89683, v628))) != 0) {
            // goto LABEL_69;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v96 = Object.lookup();
        // goto LABEL_83;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_130:
        v94 = NativeSupport.raw(a1);
        // goto LABEL_131;
        NativeSupport.raw(a1, v135, 2, v138);
        if (methodType == 0) {
            // goto LABEL_83;
        }
        v142 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v144 = env;
        if (self.findStatic == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v611 = NativeSupport.raw(a1, "c");
        v96.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (NumberFormatException.class == 0) {
            // goto LABEL_293;
        }
        v149 = env;
        v150 = NativeSupport.raw(a1, 3, Class.class, 0, v611, v142);
        v149 = env;
        NativeSupport.raw(a1, v150, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_129:
            v162 = NativeSupport.exceptionOccurred();
            // goto LABEL_401;
        }
        v155 = env;
        if (Long.TYPE == 0) {
            v162 = NativeSupport.raw(a1);
            // goto LABEL_401;
        }
        v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v150[1] = v157;
        v150[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_129;
        }
        v161 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        v149 = env;
        v440 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
        v440[0] = v96;
        v440[1] = "K";
        v440[2] = v161;
        v628 = InternalUtil.invokeMethodHandle();
        v628 = InternalUtil.spreadOf();
        v446 = NewGlobalRef(v628);
        v628 = sub_46EF4360ED20(a1, 89683, v446);
        // label LABEL_69:
        v79 = env;
        v80 = NativeSupport.raw(a1, 3, Object.class, 0);
        v80[0] = v75;
        v86 = Long.valueOf();
        v80[1] = v86;
        v87 = Long.valueOf();
        v80[2] = v87;
        v91 = InternalUtil.invokeSpread();
        v93 = env;
        if (NativeSupport.hasException()) {
            v94 = NativeSupport.raw(a1);
            // label LABEL_131:
            v77 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_221;
            }
            if ((NativeSupport.raw(a1, v94, NumberFormatException.class)) == 0) {
                // goto LABEL_222;
            }
            // label LABEL_133:
            if (((int)(NativeSupport.raw(89686, v628))) != 0) {
                // goto LABEL_134;
            }
            if (Object.class == 0) {
                // goto LABEL_148;
            }
            if (lookup == 0) {
                // goto LABEL_148;
            }
            v182 = Object.lookup();
            // goto LABEL_148;
            v165 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v184 = NativeSupport.raw(a1, 3, Class.class, 0);
            v165 = env;
            // label LABEL_168:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_169;
            NativeSupport.raw(a1, v184, 2, v187);
            if (methodType == 0) {
                // goto LABEL_148;
            }
            v191 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            // goto LABEL_148;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            v193 = env;
            if (self.findStatic == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            v613 = NativeSupport.raw(a1, "c");
            v182.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (NumberFormatException.class == 0) {
                // goto LABEL_293;
            }
            v198 = env;
            v199 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v191);
            v198 = env;
            NativeSupport.raw(a1, v199, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_167:
                v211 = NativeSupport.exceptionOccurred();
                // goto LABEL_413;
            }
            v204 = env;
            if (Long.TYPE == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v199[1] = v206;
            v199[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v210 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v198 = env;
            v449 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
            v449[0] = v182;
            v449[1] = "K";
            v449[2] = v210;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v455 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 89686, v455);
            // label LABEL_134:
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Object.class, 0);
            v166[0] = v94;
            v172 = Long.valueOf();
            v166[1] = v172;
            v173 = Long.valueOf();
            v166[2] = v173;
            v177 = InternalUtil.invokeSpread();
            v179 = env;
            if (NativeSupport.hasException()) {
                v180 = NativeSupport.raw(a1);
                // label LABEL_169:
                v77 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_221;
                }
                if ((NativeSupport.raw(a1, v180, NumberFormatException.class)) == 0) {
                    // goto LABEL_222;
                }
                // goto LABEL_171;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v177 != 0) {
                    Throw(v177);
                } else {
                    v336 = env;
                    if (NullPointerException.class == 0) {
                        v180 = NativeSupport.raw(a1);
                        // goto LABEL_169;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_148:
            v180 = NativeSupport.exceptionOccurred();
            // goto LABEL_169;
            // goto LABEL_168;
            // goto LABEL_167;
            v211 = NativeSupport.raw(a1);
            // label LABEL_413:
            if ((v211 instanceof NumberFormatException) == 0) {
                // goto LABEL_222;
            }
            // goto LABEL_171;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v91 != 0) {
                Throw(v91);
            } else {
                v334 = env;
                if (NullPointerException.class == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_131;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_83:
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_131;
        // goto LABEL_130;
        // goto LABEL_129;
        v162 = NativeSupport.raw(a1);
        // label LABEL_401:
        if ((v162 instanceof NumberFormatException) == 0) {
            // goto LABEL_222;
        }
        // goto LABEL_133;
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_60;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Boolean.class == 0) {
            // goto LABEL_60;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_60;
        }
        v35 = v33.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (v19 != 0) {
            return 0;
        }
        if (v35 != 0) {
            // label LABEL_271:
            if (((int)(NativeSupport.raw(89696, v628))) != 0) {
                // goto LABEL_272;
            }
            // label LABEL_318:
            v359 = NativeSupport.exceptionOccurred();
            // goto LABEL_355;
            v318 = env;
            v366 = NativeSupport.raw(a1, 3, Class.class, 0);
            v318 = env;
            NativeSupport.raw(a1, v366, 0, MethodHandles.Lookup.class);
            v318 = env;
            NativeSupport.raw(a1, v366, 1, String.class);
            v318 = env;
            NativeSupport.raw(a1, v366, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_318;
            }
            v373 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            v375 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v358.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (Integer.class == 0) {
                    // goto LABEL_318;
                }
                v381 = env;
                v629 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v318 = env;
                if (Class.class == 0) {
                    // goto LABEL_354;
                }
                v384 = NativeSupport.raw(a1, 2, Class.class, 0);
                v384[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                v381 = env;
                v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v384[1] = v389;
                if (MethodType.class == 0) {
                    // goto LABEL_318;
                }
                v391 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v318 = env;
                v393 = NativeSupport.raw(a1, 3, Object.class, 0, v384, v373);
                v393[0] = v358;
                v393[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v393[2] = v391;
                v628 = InternalUtil.invokeMethodHandle();
                v628 = InternalUtil.spreadOf();
                v399 = NewGlobalRef(v628);
                v628 = sub_46EF4360ED20(a1, 89696, v399);
                // label LABEL_272:
                v318 = env;
                v319 = NativeSupport.raw(a1, 2, Object.class, 0);
                v323 = Integer.valueOf();
                v319[0] = v323;
                v327 = Long.valueOf();
                v319[1] = v327;
                v331 = InternalUtil.invokeSpread();
                v331.intValue();
                return 0;
                // goto LABEL_318;
                // goto LABEL_354;
                // goto LABEL_318;
                // goto LABEL_354;
                v359 = NativeSupport.raw(a1);
            } else {
                v359 = NativeSupport.raw(a1);
            }
            // label LABEL_355:
            v74 = env;
            v356 = NativeSupport.raw(a1, v359, NumberFormatException.class);
            // label LABEL_357:
            if (v356 == 0) {
                // goto LABEL_360;
            }
            // goto LABEL_208;
            // goto LABEL_359;
            // label LABEL_354:
            v359 = NativeSupport.raw(a1);
            // goto LABEL_355;
        }
        if (((int)(NativeSupport.raw(89690, v628))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_323;
            }
            if (lookup == 0) {
                // goto LABEL_323;
            }
            v361 = Object.lookup();
            // goto LABEL_323;
            v338 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v402 = NativeSupport.raw(a1, 3, Class.class, 0);
            v338 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v338 = env;
            if (String.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v402, 1, String.class);
            v338 = env;
            if (MethodType.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v402, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_323;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            // goto LABEL_323;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            v410 = env;
            if (self.findStatic == 0) {
                v362 = NativeSupport.raw(a1);
                // goto LABEL_388;
            }
            NativeSupport.raw(a1, "c");
            v361.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            if (Boolean.class == 0) {
                // goto LABEL_323;
            }
            v416 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_550;
            }
            v630 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v338 = env;
            if (Class.class == 0) {
                // goto LABEL_387;
            }
            v418 = NativeSupport.raw(a1, 3, Class.class, 0);
            v338 = env;
            if (Object.class == 0) {
                // goto LABEL_387;
            }
            NativeSupport.raw(a1, v418, 0, Object.class);
            v416 = env;
            if (Long.TYPE == 0) {
                // label LABEL_550:
                v362 = NativeSupport.raw(a1);
                // goto LABEL_388;
            }
            v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v418[1] = v424;
            v418[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_323;
            }
            v428 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            v338 = env;
            if (Object.class == 0) {
                // label LABEL_387:
                v362 = NativeSupport.raw(a1);
                // goto LABEL_388;
            }
            v430 = NativeSupport.raw(a1, 3, Object.class, 0, v418, v408);
            v430[0] = v361;
            v431 = &aBxes[1];
            v430[1] = v431;
            v430[2] = v428;
            if (InternalUtil.class == 0) {
                // goto LABEL_323;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_323;
            }
            v628 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_323;
            }
            v628 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_323;
            }
            v436 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 89690, v436);
        }
        v338 = env;
        if (Object.class == 0) {
            // goto LABEL_387;
        }
        v339 = NativeSupport.raw(a1, 3, Object.class, 0);
        v339[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_323;
        }
        if (Long.class == 0) {
            // goto LABEL_323;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_323;
        }
        v345 = Long.valueOf();
        v339[1] = v345;
        if (NativeSupport.hasException()) {
            // goto LABEL_323;
        }
        v346 = Long.valueOf();
        v339[2] = v346;
        if (NativeSupport.hasException()) {
            // goto LABEL_323;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_323;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_323;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_323;
        }
        v350 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_323;
        }
        if (Boolean.class == 0) {
            // goto LABEL_323;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_323;
        }
        v352 = v350.booleanValue();
        if (NativeSupport.hasException()) {
            v72 = NativeSupport.exceptionOccurred();
            v354 = env;
            if ((NativeSupport.raw(a1, v72, NumberFormatException.class)) == 0) {
                v356 = v72 instanceof NumberFormatException;
                // goto LABEL_357;
            }
            // goto LABEL_171;
            // label LABEL_392:
            NativeSupport.raw(a1);
            // goto LABEL_360;
        }
        if (v352 == 0) {
            // goto LABEL_271;
        }
        if (((int)(NativeSupport.raw(89698, v628))) == 0) {
            v572 = Object.lookup();
            return 0;
            v574 = new Class[3];
            v574[0] = MethodHandles.Lookup.class;
            v574[1] = String.class;
            v574[2] = MethodType.class;
            v581 = MethodType.methodType();
            return 0;
            v629 = v572.findStatic();
            v590 = new Class[3];
            v590[0] = Object.class;
            v590[1] = Long.TYPE;
            v590[2] = Long.TYPE;
            v599 = MethodType.methodType();
            v601 = new Object[3];
            v601[0] = v572;
            v602 = &aBxes[1];
            v601[1] = v602;
            v601[2] = v599;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v607 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 89698, v607);
        }
        v467 = new Object[3];
        v467[0] = arg0;
        v472 = Long.valueOf();
        v467[1] = v472;
        v473 = Long.valueOf();
        v467[2] = v473;
        v477 = InternalUtil.invokeSpread();
        v629 = v477.intValue();
        if (((int)(NativeSupport.raw(89699, v628))) == 0) {
            v630 = Object.lookup();
            return 0;
            v481 = new Class[3];
            v481[0] = MethodHandles.Lookup.class;
            v481[1] = String.class;
            v481[2] = MethodType.class;
            v487 = MethodType.methodType();
            v630 = v630.findStatic();
            v497 = new Class[3];
            v497[0] = Object.class;
            v497[1] = Long.TYPE;
            v497[2] = Long.TYPE;
            v506 = MethodType.methodType();
            v508 = new Object[3];
            v508[0] = v630;
            v509 = &aBxes[1];
            v508[1] = v509;
            v508[2] = v506;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v512 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 89699, v512);
        }
        v514 = new Object[3];
        v514[0] = arg0;
        v519 = Long.valueOf();
        v514[1] = v519;
        v520 = Long.valueOf();
        v514[2] = v520;
        v523 = InternalUtil.invokeSpread();
        v631 = v523.intValue();
        if (((int)(NativeSupport.raw(89700, v628))) == 0) {
            v526 = Object.lookup();
            return 0;
            v528 = new Class[3];
            v528[0] = MethodHandles.Lookup.class;
            v528[1] = String.class;
            v528[2] = MethodType.class;
            v534 = MethodType.methodType();
            return 0;
            v632 = v526.findStatic();
            v541 = new Class[3];
            v541[0] = Object.class;
            v541[1] = Long.TYPE;
            v541[2] = Long.TYPE;
            v550 = MethodType.methodType();
            v552 = new Object[3];
            v552[0] = v526;
            v553 = &aBxes[1];
            v552[1] = v553;
            v552[2] = v550;
            v628 = InternalUtil.invokeMethodHandle();
            v628 = InternalUtil.spreadOf();
            v556 = NewGlobalRef(v628);
            v628 = sub_46EF4360ED20(a1, 89700, v556);
        }
        v558 = new Object[3];
        v558[0] = arg0;
        v564 = Long.valueOf();
        v558[1] = v564;
        v565 = Long.valueOf();
        v558[2] = v565;
        v569 = InternalUtil.invokeSpread();
        v569.intValue();
    }

    // native EA: 0x46ef37378d90  ((La/Pg;)Ljava/lang/String;)
    // lift confidence: low
    public static String b(Pg arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            boolean v22;
            long v24;
            long v29;
            long v30;
            long v32;
            long v34;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v75;
            long v77;
            long v80;
            long v81;
            long v85;
            long v89;
            long v93;
            long v95;
            long v97;
            long v104;
            long v112;
            long v115;
            long v124;
            long v126;
            long v127;
            long v132;
            long v134;
            long v135;
            long v138;
            long v140;
            long v144;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v159;
            byte v160;
            long v162;
            long v163;
            long v170;
            long v172;
            long v178;
            long v180;
            long v181;
            long v186;
            long v190;
            long v192;
            long v193;
            long v198;
            long v202;
            long v206;
            long v211;
            long v212;
            long v216;
            double v218;
            long v220;
            long v224;
            long v228;
            long v232;
            long v234;
            long v242;
            long v245;
            long v249;
            long v251;
            long v257;
            long v258;
            long v263;
            long v265;
            long v268;
            long v269;
            long v271;
            long v273;
            long v278;
            long v279;
            long v283;
            long v284;
            long v287;
            long v289;
            long v296;
            long v301;
            long v310;
            long v312;
            long v318;
            long v320;
            long v322;
            long v328;
            long v336;
            long v339;
            long v348;
            long v350;
            long v351;
            long v354;
            long v357;
            long v358;
            long v364;
            long v365;
            long v369;
            long v372;
            long v374;
            long v376;
            long v383;
            long v385;
            long v389;
            long v393;
            long v394;
            long v398;
            long v400;
            long v402;
            long v408;
            long v410;
            long v411;
            long v413;
            long v420;
            long v422;
            long v428;
            long v430;
            long v436;
            long v440;
            long v442;
            long v443;
            long v448;
            long v453;
            long v459;
            long v460;
            long v464;
            long v466;
            long v467;
            long v469;
            long v476;
            long v483;
            long v484;
            long v489;
            long v491;
            long v494;
            long v495;
            long v499;
            long v501;
            long v508;
            long v513;
            long v522;
            long v524;
            long v530;
            long v532;
            long v538;
            long v542;
            long v543;
            long v547;
            long v551;
            long v555;
            long v557;
            long v559;
            long v566;
            long v571;
            long v581;
            long v583;
            long v589;
            long v591;
            long v592;
            long v594;
            long v601;
            long v603;
            long v607;
            long v611;
            long v612;
            long v616;
            long v618;
            long v620;
            long v626;
            long v630;
            long v635;
            long v636;
            long v640;
            long v642;
            long v644;
            long v651;
            long v656;
            long v665;
            long v667;
            long v673;
            long v676;
            long v682;
            long v690;
            long v694;
            long v696;
            long v700;
            long v707;
            long v708;
            long v709;
            long v712;
            long v715;

        v9 = CFi.a ^ 0x4D573A6A9177;
        if (((int)(NativeSupport.raw(89715, v707))) == 0) {
            v32 = Object.lookup();
            return null;
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v41 = MethodType.methodType();
            v715 = v32.findStatic();
            return null;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v32;
            v57[1] = "K";
            v57[2] = v55;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 89715, v63);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v22 = v21 == 0;
        if (v22) {
            if (((int)(NativeSupport.raw(89717, v707))) != 0) {
                // goto LABEL_50;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v134 = Object.lookup();
            // goto LABEL_112;
            v162 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v162 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v162 = env;
            if (String.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v163, 1, String.class);
            v162 = env;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v172 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v134.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_112;
                }
                v178 = env;
                v715 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v162 = env;
                // label LABEL_166:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_113;
                NativeSupport.raw(a1, v180, 0, v181);
                if (Long.class == 0) {
                    // goto LABEL_112;
                }
                v178 = env;
                v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v180[1] = v186;
                v180[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_112;
                }
                v190 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v162 = env;
                v192 = NativeSupport.raw(a1, 3, Object.class, 0, v180, v170);
                v192[0] = v134;
                v193 = &aBxes[1];
                v192[1] = v193;
                v192[2] = v190;
                if (InternalUtil.class == 0) {
                    // goto LABEL_112;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_112;
                }
                v707 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_112;
                }
                v707 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v198 = NewGlobalRef(v707);
                v707 = sub_46EF4360ED20(a1, 89717, v198);
                // label LABEL_50:
                v65 = env;
                if (Object.class == 0) {
                    v140 = NativeSupport.raw(a1);
                    // label LABEL_119:
                    v138 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_399;
                    }
                    if ((NativeSupport.raw(a1, v140, NumberFormatException.class)) == 0) {
                        v160 = v140 instanceof NumberFormatException;
                        // label LABEL_229:
                        if (v160 == 0) {
                            // goto LABEL_568;
                        }
                        // goto LABEL_230;
                    }
                    // label LABEL_121:
                    if (((int)(NativeSupport.raw(89719, v707))) != 0) {
                        // goto LABEL_122;
                    }
                    // label LABEL_138:
                    v159 = NativeSupport.exceptionOccurred();
                    // label LABEL_227:
                    v271 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_567;
                    }
                    v160 = NativeSupport.raw(a1, v159, NumberFormatException.class);
                    // goto LABEL_229;
                    v144 = env;
                    if (Class.class == 0) {
                        // goto LABEL_226;
                    }
                    v242 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v144 = env;
                    // label LABEL_226:
                    v159 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                    NativeSupport.raw(a1, v242, 2, v245);
                    if (methodType == 0) {
                        // goto LABEL_138;
                    }
                    v249 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_138;
                    }
                    // goto LABEL_138;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_138;
                    }
                    v251 = env;
                    if (self.findStatic == 0) {
                        v159 = NativeSupport.raw(a1);
                        // goto LABEL_227;
                    }
                    v690 = NativeSupport.raw(a1, "c");
                    v158.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_138;
                    }
                    if (NumberFormatException.class == 0) {
                        // label LABEL_463:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_400;
                    }
                    v257 = env;
                    v258 = NativeSupport.raw(a1, 3, Class.class, 0, v690, v249, MethodHandles.Lookup.class);
                    v257 = env;
                    NativeSupport.raw(a1, v258, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_225;
                    }
                    v263 = env;
                    if (Long.TYPE == 0) {
                        v269 = NativeSupport.raw(a1);
                        // goto LABEL_472;
                    }
                    v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v258[1] = v265;
                    v258[2] = Long.TYPE;
                    // label LABEL_225:
                    // label LABEL_472:
                    if ((v269 instanceof NumberFormatException) == 0) {
                        // goto LABEL_613;
                    }
                    // label LABEL_231:
                    if (((int)(NativeSupport.raw(89723, v707))) == 0) {
                        v287 = Object.lookup();
                        return null;
                        v289 = new Class[3];
                        v289[0] = MethodHandles.Lookup.class;
                        v289[1] = String.class;
                        v289[2] = MethodType.class;
                        v296 = MethodType.methodType();
                        return null;
                        v287.findStatic();
                        return null;
                        v301 = new Class[3];
                        v301[0] = Object.class;
                        v301[1] = Long.TYPE;
                        v301[2] = Long.TYPE;
                        v310 = MethodType.methodType();
                        v312 = new Object[3];
                        v312[0] = v287;
                        v312[1] = "K";
                        v312[2] = v310;
                        v707 = InternalUtil.invokeMethodHandle();
                        v707 = InternalUtil.spreadOf();
                        v318 = NewGlobalRef(v707);
                        v707 = sub_46EF4360ED20(a1, 89723, v318);
                    }
                    v273 = new Object[3];
                    v273[0] = v269;
                    // label LABEL_234:
                    v278 = Long.valueOf();
                    v273[1] = v278;
                    v279 = Long.valueOf();
                    v273[2] = v279;
                    v283 = InternalUtil.invokeSpread();
                    if (v283 == 0) {
                        // goto LABEL_301;
                    }
                    // goto LABEL_242;
                    v257 = env;
                    v532 = NativeSupport.raw(a1, 3, Object.class, 0, v258);
                    v532[0] = v158;
                    v532[1] = "K";
                    v532[2] = v268;
                    v707 = InternalUtil.invokeMethodHandle();
                    v707 = InternalUtil.spreadOf();
                    v538 = NewGlobalRef(v707);
                    v707 = sub_46EF4360ED20(a1, 89719, v538);
                    // label LABEL_122:
                    v144 = env;
                    v145 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v145[0] = v283;
                    v151 = Long.valueOf();
                    v145[1] = v151;
                    v152 = Long.valueOf();
                    v145[2] = v152;
                    v156 = InternalUtil.invokeSpread();
                    if (v156 != 0) {
                        Throw();
                    } else {
                        v372 = env;
                        if (NullPointerException.class == 0) {
                            v159 = NativeSupport.raw(a1);
                            // goto LABEL_227;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_138;
                    // goto LABEL_226;
                    // goto LABEL_225;
                    v269 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                v66 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v66[0] = v156;
                if (Long.class == 0) {
                    // goto LABEL_117;
                }
                if (Long.class == 0) {
                    // goto LABEL_117;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_117;
                }
                v72 = Long.valueOf();
                v66[1] = v72;
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v73 = Long.valueOf();
                v66[2] = v73;
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                // label LABEL_117:
                v140 = NativeSupport.exceptionOccurred();
                // goto LABEL_119;
                v77 = v75.method();
                v708 = (int)(v77.booleanValue());
                if (((int)v708) != 0) {
                    // goto LABEL_64;
                }
                if (((int)(NativeSupport.raw(89724, v707))) != 0) {
                    // label LABEL_304:
                    v357 = env;
                    v358 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v358[0] = arg0;
                    v364 = Long.valueOf();
                    v358[1] = v364;
                    v365 = Long.valueOf();
                    v358[2] = v365;
                    v369 = InternalUtil.invokeSpread();
                    v708 = (int)(v369.booleanValue());
                    if (((int)v708) != 0) {
                        // goto LABEL_16;
                    }
                    // label LABEL_64:
                    v708 = 4553;
                    v709 = CFi.a ^ 0x4E58C3E76515EF65;
                    if (((int)(NativeSupport.raw(89730, v707))) != 0) {
                        // goto LABEL_65;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_406;
                    }
                    if (lookup == 0) {
                        // goto LABEL_406;
                    }
                    v374 = Object.lookup();
                    // goto LABEL_406;
                    v80 = env;
                    if (Class.class == 0) {
                        // goto LABEL_427;
                    }
                    v376 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v80 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_427;
                    }
                    NativeSupport.raw(a1, v376, 0, MethodHandles.Lookup.class);
                    v80 = env;
                    if (String.class == 0) {
                        // goto LABEL_427;
                    }
                    NativeSupport.raw(a1, v376, 1, String.class);
                    v80 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_427;
                    }
                    NativeSupport.raw(a1, v376, 2, MethodType.class);
                    // label LABEL_406:
                    v467 = NativeSupport.exceptionOccurred();
                    // label LABEL_428:
                    v271 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_567;
                    }
                    if ((NativeSupport.raw(a1, v467, NumberFormatException.class)) == 0) {
                        // goto LABEL_568;
                    }
                    // goto LABEL_430;
                    v385 = env;
                    v694 = NativeSupport.raw(a1, "a");
                    v374.findStatic();
                    // goto LABEL_406;
                    v80 = env;
                    if (Class.class == 0) {
                        // goto LABEL_427;
                    }
                    v389 = NativeSupport.raw(a1, 2, Class.class, 0, v694, v383, MethodType.class, v707);
                    if (Integer.class == 0) {
                        // goto LABEL_406;
                    }
                    v393 = env;
                    v394 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v389[0] = v394;
                    if (Long.class == 0) {
                        // goto LABEL_406;
                    }
                    v393 = env;
                    v398 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v389[1] = v398;
                    v400 = MethodType.class.method();
                    v80 = env;
                    if (Object.class == 0) {
                        // goto LABEL_427;
                    }
                    v402 = NativeSupport.raw(a1, 3, Object.class, 0, v389);
                    v402[0] = v374;
                    v402[1] = "y";
                    v402[2] = v400;
                    v707 = InternalUtil.invokeMethodHandle();
                    v707 = InternalUtil.spreadOf();
                    v408 = NewGlobalRef(v707);
                    v707 = sub_46EF4360ED20(a1, 89730, v408);
                    // label LABEL_65:
                    v80 = env;
                    v81 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v85 = Integer.valueOf();
                    v81[0] = v85;
                    v89 = Long.valueOf();
                    v81[1] = v89;
                    v93 = InternalUtil.invokeSpread();
                    return null;
                    // goto LABEL_406;
                    // label LABEL_427:
                    v467 = NativeSupport.raw(a1);
                    // goto LABEL_428;
                    // goto LABEL_406;
                    // label LABEL_600:
                    v467 = NativeSupport.raw(a1);
                    // goto LABEL_428;
                    // label LABEL_523:
                    v467 = NativeSupport.raw(a1);
                    // goto LABEL_428;
                    // goto LABEL_354;
                    // goto LABEL_382;
                }
                // label LABEL_354:
                v411 = NativeSupport.exceptionOccurred();
                // goto LABEL_383;
                v357 = env;
                v413 = NativeSupport.raw(a1, 3, Class.class, 0);
                v357 = env;
                NativeSupport.raw(a1, v413, 0, MethodHandles.Lookup.class);
                v357 = env;
                NativeSupport.raw(a1, v413, 1, String.class);
                v357 = env;
                NativeSupport.raw(a1, v413, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_354;
                }
                v420 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_354;
                }
                // goto LABEL_354;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_354;
                }
                v422 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v410.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_354;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_354;
                    }
                    v428 = env;
                    v715 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v357 = env;
                    if (Class.class == 0) {
                        // goto LABEL_382;
                    }
                    v430 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v357 = env;
                    if (Object.class == 0) {
                        // goto LABEL_382;
                    }
                    NativeSupport.raw(a1, v430, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_354;
                    }
                    v428 = env;
                    v436 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v430[1] = v436;
                    v430[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_354;
                    }
                    v440 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_354;
                    }
                    v357 = env;
                    v442 = NativeSupport.raw(a1, 3, Object.class, 0, v430, v420);
                    v442[0] = v410;
                    v443 = &aBxes[1];
                    v442[1] = v443;
                    v442[2] = v440;
                    v707 = InternalUtil.invokeMethodHandle();
                    v707 = InternalUtil.spreadOf();
                    v448 = NewGlobalRef(v707);
                    v707 = sub_46EF4360ED20(a1, 89724, v448);
                    // goto LABEL_304;
                    // goto LABEL_354;
                    // goto LABEL_382;
                    v411 = NativeSupport.raw(a1);
                } else {
                    v411 = NativeSupport.raw(a1);
                }
                // label LABEL_383:
                v138 = env;
                if ((NativeSupport.raw(a1, v411, NumberFormatException.class)) == 0) {
                    if ((v411 instanceof NumberFormatException) == 0) {
                        // goto LABEL_568;
                    }
                    // label LABEL_430:
                    // label LABEL_431:
                    if (((int)(NativeSupport.raw(89732, v707))) == 0) {
                        v499 = Object.lookup();
                        return null;
                        v501 = new Class[3];
                        v501[0] = MethodHandles.Lookup.class;
                        v501[1] = String.class;
                        v501[2] = MethodType.class;
                        v508 = MethodType.methodType();
                        return null;
                        v499.findStatic();
                        return null;
                        v513 = new Class[3];
                        v513[0] = Object.class;
                        v513[1] = Long.TYPE;
                        v513[2] = Long.TYPE;
                        v522 = MethodType.methodType();
                        v524 = new Object[3];
                        v524[0] = v499;
                        v524[1] = "K";
                        v524[2] = v522;
                        v707 = InternalUtil.invokeMethodHandle();
                        v707 = InternalUtil.spreadOf();
                        v530 = NewGlobalRef(v707);
                        v707 = sub_46EF4360ED20(a1, 89732, v530);
                    }
                    v273 = new Object[3];
                    v273[0] = v411;
                    // goto LABEL_234;
                }
                if (((int)(NativeSupport.raw(89728, v707))) != 0) {
                    // goto LABEL_386;
                }
                if (Object.class == 0) {
                    // goto LABEL_406;
                }
                if (lookup == 0) {
                    // goto LABEL_406;
                }
                v466 = Object.lookup();
                // goto LABEL_406;
                v80 = env;
                if (Class.class == 0) {
                    // goto LABEL_427;
                }
                v469 = NativeSupport.raw(a1, 3, Class.class, 0);
                v80 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_427;
                }
                NativeSupport.raw(a1, v469, 0, MethodHandles.Lookup.class);
                v80 = env;
                if (String.class == 0) {
                    // goto LABEL_427;
                }
                NativeSupport.raw(a1, v469, 1, String.class);
                v80 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_427;
                }
                NativeSupport.raw(a1, v469, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_406;
                }
                v476 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                // goto LABEL_406;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_406;
                }
                v385 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_523;
                }
                v696 = NativeSupport.raw(a1, "c");
                v466.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v483 = env;
                v484 = NativeSupport.raw(a1, 3, Class.class, 0, v696, v476, MethodHandles.Lookup.class);
                v483 = env;
                NativeSupport.raw(a1, v484, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_426:
                    v495 = NativeSupport.exceptionOccurred();
                    // goto LABEL_611;
                }
                v489 = env;
                if (Long.TYPE == 0) {
                    v495 = NativeSupport.raw(a1);
                    // goto LABEL_611;
                }
                v491 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v484[1] = v491;
                v484[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_426;
                }
                v494 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_426;
                }
                v483 = env;
                v676 = NativeSupport.raw(a1, 3, Object.class, 0, v484);
                v676[0] = v466;
                v676[1] = "K";
                v676[2] = v494;
                v707 = InternalUtil.invokeMethodHandle();
                v707 = InternalUtil.spreadOf();
                v682 = NewGlobalRef(v707);
                v707 = sub_46EF4360ED20(a1, 89728, v682);
                // label LABEL_386:
                v80 = env;
                if (Object.class == 0) {
                    // goto LABEL_427;
                }
                v453 = NativeSupport.raw(a1, 3, Object.class, 0);
                v453[0] = v411;
                if (Long.class == 0) {
                    // goto LABEL_406;
                }
                if (Long.class == 0) {
                    // goto LABEL_406;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_406;
                }
                v459 = Long.valueOf();
                v453[1] = v459;
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                v460 = Long.valueOf();
                v453[2] = v460;
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_406;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_406;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_406;
                }
                v464 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_406;
                }
                if (v464 != 0) {
                    Throw();
                    // goto LABEL_406;
                }
                v393 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_406;
                // goto LABEL_600;
                // goto LABEL_426;
                v495 = NativeSupport.raw(a1);
                // label LABEL_611:
                if ((v495 instanceof NumberFormatException) != 0) {
                    // goto LABEL_431;
                }
                // label LABEL_613:
                v284 = env;
                // goto LABEL_569;
                // goto LABEL_463;
                // label LABEL_399:
                NativeSupport.raw(a1);
                // label LABEL_400:
                // goto LABEL_568;
                // label LABEL_382:
                v411 = NativeSupport.raw(a1);
                // goto LABEL_383;
                // goto LABEL_112;
                // goto LABEL_117;
                // label LABEL_112:
                v135 = NativeSupport.exceptionOccurred();
                // goto LABEL_113;
                // goto LABEL_166;
                v135 = NativeSupport.raw(a1);
            } else {
                v135 = NativeSupport.raw(a1);
            }
            // label LABEL_113:
            v138 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_399;
            }
            if ((NativeSupport.raw(a1, v135, NumberFormatException.class)) == 0) {
                if ((v135 instanceof NumberFormatException) == 0) {
                    // goto LABEL_568;
                }
                // label LABEL_230:
                // goto LABEL_231;
            }
            // goto LABEL_121;
        }
        // label LABEL_16:
        if (((int)(NativeSupport.raw(89733, v707))) == 0) {
            v95 = Object.lookup();
            return null;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return null;
            v95.findStatic();
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v95;
            v127 = &aBxes[1];
            v126[1] = v127;
            v126[2] = v124;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 89733, v132);
        }
        v24 = new Object[3];
        v24[0] = v135;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v202 = InternalUtil.invokeSpread();
        v708 = v202.intValue();
        if (((int)(NativeSupport.raw(89734, v707))) == 0) {
            v320 = Object.lookup();
            return null;
            v322 = new Class[3];
            v322[0] = MethodHandles.Lookup.class;
            v322[1] = String.class;
            v322[2] = MethodType.class;
            v328 = MethodType.methodType();
            return null;
            v320.findStatic();
            v336 = new Class[3];
            v339 = env;
            NativeSupport.raw(a1, v336, 0, Object.class);
            v336[1] = Long.TYPE;
            v336[2] = Long.TYPE;
            v348 = MethodType.methodType();
            v350 = new Object[3];
            v350[0] = v320;
            v351 = &aBxes[1];
            v350[1] = v351;
            v350[2] = v348;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 89734, v354);
        }
        v206 = new Object[3];
        v206[0] = arg0;
        v211 = Long.valueOf();
        v206[1] = v211;
        v212 = Long.valueOf();
        v206[2] = v212;
        v216 = InternalUtil.invokeSpread();
        v708 = v216.intValue();
        if (((int)v708) >= v708) {
            v708 = 17391;
            v709 = CFi.a ^ 0x2FA9FC478E8BD48;
            if (((int)(NativeSupport.raw(89735, v707))) != 0) {
                // goto LABEL_475;
            }
            // label LABEL_522:
            v592 = NativeSupport.exceptionOccurred();
            // goto LABEL_552;
            v542 = env;
            v594 = NativeSupport.raw(a1, 3, Class.class, 0);
            v542 = env;
            NativeSupport.raw(a1, v594, 0, MethodHandles.Lookup.class);
            v542 = env;
            NativeSupport.raw(a1, v594, 1, String.class);
            v542 = env;
            NativeSupport.raw(a1, v594, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_522;
            }
            v601 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            // goto LABEL_522;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_522;
            }
            v603 = env;
            if (self.findStatic != 0) {
                v700 = NativeSupport.raw(a1, "a");
                v591.findStatic();
                // goto LABEL_522;
                v542 = env;
                if (Class.class == 0) {
                    // goto LABEL_551;
                }
                v607 = NativeSupport.raw(a1, 2, Class.class, 0, v700, v601, MethodHandles.Lookup.class, v707);
                if (Integer.class == 0) {
                    // goto LABEL_522;
                }
                v611 = env;
                v612 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v607[0] = v612;
                if (Long.class == 0) {
                    // goto LABEL_522;
                }
                v611 = env;
                v616 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v607[1] = v616;
                if (MethodType.class == 0) {
                    // goto LABEL_522;
                }
                v618 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                v542 = env;
                v620 = NativeSupport.raw(a1, 3, Object.class, 0, v607);
                v620[0] = v591;
                v620[1] = "y";
                v620[2] = v618;
                v707 = InternalUtil.invokeMethodHandle();
                v707 = InternalUtil.spreadOf();
                v626 = NewGlobalRef(v707);
                v707 = sub_46EF4360ED20(a1, 89735, v626);
                // label LABEL_475:
                v542 = env;
                v543 = NativeSupport.raw(a1, 2, Object.class, 0);
                v547 = Integer.valueOf();
                v543[0] = v547;
                v551 = Long.valueOf();
                v543[1] = v551;
                v555 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_522;
                // goto LABEL_551;
                // goto LABEL_522;
                // goto LABEL_551;
                v592 = NativeSupport.raw(a1);
            } else {
                v592 = NativeSupport.raw(a1);
            }
            // label LABEL_552:
            v271 = env;
            if ((NativeSupport.raw(a1, v592, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(89736, v707))) == 0) {
                    v642 = Object.lookup();
                    return null;
                    v644 = new Class[3];
                    v644[0] = MethodHandles.Lookup.class;
                    v644[1] = String.class;
                    v644[2] = MethodType.class;
                    v651 = MethodType.methodType();
                    return null;
                    v642.findStatic();
                    return null;
                    v656 = new Class[3];
                    v656[0] = Object.class;
                    v656[1] = Long.TYPE;
                    v656[2] = Long.TYPE;
                    v665 = MethodType.methodType();
                    v667 = new Object[3];
                    v667[0] = v642;
                    v667[1] = "K";
                    v667[2] = v665;
                    v707 = InternalUtil.invokeMethodHandle();
                    v707 = InternalUtil.spreadOf();
                    v673 = NewGlobalRef(v707);
                    v707 = sub_46EF4360ED20(a1, 89736, v673);
                }
                v630 = new Object[3];
                v630[0] = v592;
                v635 = Long.valueOf();
                v630[1] = v635;
                v636 = Long.valueOf();
                v630[2] = v636;
                v640 = InternalUtil.invokeSpread();
                if (v640 == 0) {
                    // label LABEL_301:
                    return null;
                }
                // label LABEL_242:
                v284 = env;
                // label LABEL_569:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_568:
            v284 = env;
            // goto LABEL_569;
            // label LABEL_567:
            NativeSupport.raw(a1);
            // goto LABEL_568;
            // label LABEL_551:
            v592 = NativeSupport.raw(a1);
            // goto LABEL_552;
        }
        v218 = 100.0 - ((((double)((int)v640)) / ((double)v708)) * 100.0);
        v708 = (int)(((int)(v218 >>> 32)) >>> 32);
        v708 = 1438;
        v709 = CFi.a ^ 0x2109A8A272997B38;
        if (((int)(NativeSupport.raw(89737, v707))) == 0) {
            v557 = Object.lookup();
            return null;
            v559 = new Class[3];
            v559[0] = MethodHandles.Lookup.class;
            v559[1] = String.class;
            v559[2] = MethodType.class;
            v566 = MethodType.methodType();
            return null;
            v557.findStatic();
            return null;
            v571 = new Class[2];
            v571[0] = Integer.TYPE;
            v571[1] = Long.TYPE;
            v581 = MethodType.methodType();
            v583 = new Object[3];
            v583[0] = v557;
            v583[1] = "y";
            v583[2] = v581;
            v707 = InternalUtil.invokeMethodHandle();
            v707 = InternalUtil.spreadOf();
            v589 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 89737, v589);
        }
        v220 = new Object[2];
        v224 = Integer.valueOf();
        v220[0] = v224;
        v228 = Long.valueOf();
        v220[1] = v228;
        v232 = InternalUtil.invokeSpread();
        v709 = 1;
        v234 = new Object[(int)v709];
        if (v234 != 0) {
            v712 = Double.valueOf(v218);
            v234[0] = v712;
            v708 = String.format(v232);
        }
    }

    public static double C(CNH arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef37380a90  ((La/CNH;)I)
    // lift confidence: low
    public static int v(CNH arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v93;
            long v98;
            long v104;
            long v107;
            long v115;
            long v117;
            long v118;
            long v121;
            long v123;
            long v125;
            long v128;
            long v133;
            long v139;
            long v142;
            long v150;
            long v152;
            long v153;
            long v156;
            long v158;
            long v160;
            long v163;
            long v168;
            long v174;
            long v180;
            long v183;
            long v185;
            long v189;
            long v193;
            long v196;
            long v201;
            long v202;
            long v208;
            long v214;
            long v224;
            long v237;
            long v239;
            long v240;
            long v243;
            long v246;
            long v250;
            long v255;
            long v256;
            long v259;
            long v262;
            long v264;
            long v270;
            long v279;
            long v290;
            long v292;
            long v293;
            long v296;
            long v299;
            long v304;
            long v309;
            long v310;
            long v314;
            long v318;
            long v321;
            long v326;
            long v330;
            long v333;
            long v342;
            long v344;
            long v345;
            long v348;
            long v365;
            long v366;
            long v367;
            long v368;

        if (((int)(NativeSupport.raw(89729, v365))) == 0) {
            v55 = Object.lookup();
            return 0;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v367 = v55.findStatic();
            return 0;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00ef";
            v80[2] = v78;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89729, v86);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89731, v365))) == 0) {
            v88 = Object.lookup();
            return 0;
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v98 = MethodType.methodType();
            v88.findStatic();
            return 0;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            v104[1] = Long.TYPE;
            v104[2] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v88;
            v118 = &aBxes[1];
            v117[1] = v118;
            v117[2] = v115;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89731, v121);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89738, v365))) == 0) {
            v123 = Object.lookup();
            return 0;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v133 = MethodType.methodType();
            v123.findStatic();
            return 0;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            v139[1] = Long.TYPE;
            v139[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v123;
            v153 = &aBxes[1];
            v152[1] = v153;
            v152[2] = v150;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89738, v156);
        }
        v35 = new Object[3];
        v35[0] = v32;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89739, v365))) == 0) {
            v158 = Object.lookup();
            return 0;
            v160 = new Class[3];
            v163 = env;
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v168 = MethodType.methodType();
            v366 = v158.findStatic();
            return 0;
            v174 = new Class[2];
            v180 = GetStaticObjectField(Long.class);
            v174[0] = v180;
            v174[1] = Long.TYPE;
            v183 = MethodType.methodType();
            v185 = new Object[3];
            v185[0] = v158;
            v185[1] = "K";
            v185[2] = v183;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89739, v189);
        }
        v47 = new Object[2];
        v52 = Long.valueOf();
        v47[0] = v52;
        v53 = Long.valueOf();
        v47[1] = v53;
        v193 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89740, v365))) == 0) {
            v367 = Object.lookup();
            return 0;
            v318 = new Class[3];
            v321 = env;
            NativeSupport.raw(a1, v318, 0, MethodHandles.Lookup.class);
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v326 = MethodType.methodType();
            v368 = v367.findStatic();
            v330 = new Class[3];
            v333 = env;
            NativeSupport.raw(a1, v330, 0, Object.class);
            v330[1] = Long.TYPE;
            v330[2] = Long.TYPE;
            v342 = MethodType.methodType();
            v344 = new Object[3];
            v344[0] = v367;
            v345 = &aBxes[1];
            v344[1] = v345;
            v344[2] = v342;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v348 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89740, v348);
        }
        v196 = new Object[3];
        v196[0] = v193;
        v201 = Long.valueOf();
        v196[1] = v201;
        v202 = Long.valueOf();
        v196[2] = v202;
        v367 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89741, v365))) == 0) {
            v366 = Object.lookup();
            return 0;
            v208 = new Class[3];
            v208[0] = MethodHandles.Lookup.class;
            v208[1] = String.class;
            v208[2] = MethodType.class;
            v214 = MethodType.methodType();
            v366 = v366.findStatic();
            v224 = new Class[4];
            v224[0] = Object.class;
            v224[1] = Boolean.TYPE;
            v224[2] = Long.TYPE;
            v224[3] = Long.TYPE;
            v237 = MethodType.methodType();
            v239 = new Object[3];
            v239[0] = v366;
            v240 = &aBxes[1];
            v239[1] = v240;
            v239[2] = v237;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v243 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89741, v243);
        }
        v246 = new Object[4];
        v246[0] = v367;
        v250 = Boolean.valueOf();
        v246[1] = v250;
        v255 = Long.valueOf();
        v246[2] = v255;
        v256 = Long.valueOf();
        v246[3] = v256;
        v259 = InternalUtil.invokeSpread();
        v259.floatValue();
        if (((int)(NativeSupport.raw(89750, v365))) == 0) {
            v262 = Object.lookup();
            return 0;
            v264 = new Class[3];
            v264[0] = MethodHandles.Lookup.class;
            v264[1] = String.class;
            v264[2] = MethodType.class;
            v270 = MethodType.methodType();
            return 0;
            v366 = v262.findStatic();
            v279 = new Class[5];
            v279[0] = Object.class;
            v279[1] = Object.class;
            v279[2] = Float.TYPE;
            v279[3] = Long.TYPE;
            v279[4] = Long.TYPE;
            v290 = MethodType.methodType();
            v292 = new Object[3];
            v292[0] = v262;
            v293 = &aBxes[1];
            v292[1] = v293;
            v292[2] = v290;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 89750, v296);
        }
        v299 = new Object[5];
        v299[0] = v45;
        v299[1] = arg0;
        v304 = Float.valueOf();
        v299[2] = v304;
        v309 = Long.valueOf();
        v299[3] = v309;
        v310 = Long.valueOf();
        v299[4] = v310;
        v314 = InternalUtil.invokeSpread();
        v314.floatValue();
        NativeSupport.raw(a1);
    }

    // native EA: 0x46ef37384a20  ((La/Pg;)Z)
    // lift confidence: medium
    public static boolean H(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v71;
            long v74;
            long v79;
            long v89;
            long v92;
            long v101;
            long v103;
            long v104;
            long v107;
            long v113;
            long v114;
            long v115;

        if (((int)(NativeSupport.raw(89742, v113))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v114 = v36.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "\u00ef";
            v61[2] = v59;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 89742, v67);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89743, v113))) == 0) {
            v69 = Object.lookup();
            return false;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v79 = MethodType.methodType();
            v115 = v69.findStatic();
            v89 = new Class[4];
            v89[0] = Object.class;
            v92 = env;
            NativeSupport.raw(a1, v89, 1, Object.class);
            v89[2] = Long.TYPE;
            v89[3] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v69;
            v104 = &aBxes[1];
            v103[1] = v104;
            v103[2] = v101;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 89743, v107);
        }
        v22 = new Object[4];
        v22[0] = arg0;
        v22[1] = v19;
        v28 = Long.valueOf();
        v22[2] = v28;
        v29 = Long.valueOf();
        v22[3] = v29;
        v33 = InternalUtil.invokeSpread();
        v33.booleanValue();
    }

    public static boolean V(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean w(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean l() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean N(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37385c10  ((La/Pg;)Z)
    // lift confidence: low
    public static boolean z(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v72;
            long v78;
            long v80;
            long v86;
            long v88;
            long v94;
            long v98;
            long v100;
            long v101;
            long v106;
            long v107;
            long v109;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v126;
            long v128;
            long v130;
            long v137;
            long v139;
            long v144;
            long v145;
            long v150;
            long v152;
            long v156;
            long v157;
            byte v159;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v191;
            long v199;
            long v201;
            long v207;
            long v209;
            long v210;
            long v216;
            long v217;
            long v221;
            long v223;
            long v227;
            long v229;
            long v230;
            long v232;
            long v238;
            long v240;
            long v246;
            long v248;
            long v254;
            long v258;
            long v260;
            long v261;
            long v266;
            long v270;
            long v276;
            long v282;
            long v290;
            long v291;
            long v292;

        if (((int)(NativeSupport.raw(89745, v290))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v291 = v36.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "K";
            v61[2] = v59;
            v290 = InternalUtil.invokeMethodHandle();
            v290 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 89745, v67);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89746, v290))) != 0) {
            // label LABEL_16:
            v21 = env;
            v22 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
            v22[0] = arg0;
            v28 = Long.valueOf();
            v22[1] = v28;
            v29 = Long.valueOf();
            v22[2] = v29;
            v33 = InternalUtil.invokeSpread();
            v33.intValue();
            if (v19 != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(89749, v290))) != 0) {
                // label LABEL_177:
                v209 = env;
                v210 = NativeSupport.raw(a1, 3, Object.class, 0);
                v210[0] = arg0;
                v216 = Long.valueOf();
                v210[1] = v216;
                v217 = Long.valueOf();
                v210[2] = v217;
                v221 = InternalUtil.invokeSpread();
                v221.intValue();
                return false;
                v107 = NativeSupport.exceptionOccurred();
                v223 = env;
                if ((NativeSupport.raw(a1, v107, NumberFormatException.class)) == 0) {
                    v159 = v107 instanceof NumberFormatException;
                    // goto LABEL_128;
                }
                // goto LABEL_90;
                // label LABEL_232:
                NativeSupport.raw(a1);
                // goto LABEL_142;
                // goto LABEL_198;
                // goto LABEL_227;
            }
            // label LABEL_198:
            v230 = NativeSupport.exceptionOccurred();
            // goto LABEL_228;
            v209 = env;
            v232 = NativeSupport.raw(a1, 3, Class.class, 0);
            v209 = env;
            NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
            v209 = env;
            NativeSupport.raw(a1, v232, 1, String.class);
            v209 = env;
            NativeSupport.raw(a1, v232, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_198;
            }
            v238 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
            // goto LABEL_198;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_198;
            }
            v240 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v229.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                if (Integer.class == 0) {
                    // goto LABEL_198;
                }
                v246 = env;
                v292 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v209 = env;
                if (Class.class == 0) {
                    // goto LABEL_227;
                }
                v248 = NativeSupport.raw(a1, 3, Class.class, 0);
                v209 = env;
                if (Object.class == 0) {
                    // goto LABEL_227;
                }
                NativeSupport.raw(a1, v248, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_198;
                }
                v246 = env;
                v254 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v248[1] = v254;
                v248[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_198;
                }
                v258 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_198;
                }
                v209 = env;
                v260 = NativeSupport.raw(a1, 3, Object.class, 0, v248, v238);
                v260[0] = v229;
                v261 = &aBxes[1];
                v260[1] = v261;
                v260[2] = v258;
                v290 = InternalUtil.invokeMethodHandle();
                v290 = InternalUtil.spreadOf();
                v266 = NewGlobalRef(v290);
                v290 = sub_46EF4360ED20(a1, 89749, v266);
                // goto LABEL_177;
                // goto LABEL_198;
                // goto LABEL_227;
                v230 = NativeSupport.raw(a1);
            } else {
                v230 = NativeSupport.raw(a1);
            }
            // label LABEL_228:
            v223 = env;
            if ((NativeSupport.raw(a1, v230, NumberFormatException.class)) == 0) {
                if ((v230 instanceof NumberFormatException) != 0) {
                    // goto LABEL_129;
                }
                // goto LABEL_142;
            }
            // goto LABEL_90;
            // goto LABEL_232;
            // label LABEL_227:
            v230 = NativeSupport.raw(a1);
            // goto LABEL_228;
            // goto LABEL_60;
            // label LABEL_87:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v69 = Object.lookup();
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_87;
        }
        v72 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
        v21 = env;
        if (String.class == 0) {
            // goto LABEL_87;
        }
        NativeSupport.raw(a1, v72, 1, String.class);
        v21 = env;
        if (MethodType.class == 0) {
            // goto LABEL_87;
        }
        NativeSupport.raw(a1, v72, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_60;
        }
        v78 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        // goto LABEL_60;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v80 = env;
        if (self.findStatic == 0) {
            v70 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        NativeSupport.raw(a1, "c");
        v69.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        v86 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_194;
        }
        v292 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_87;
        }
        v88 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        NativeSupport.raw(a1, v88, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        v86 = env;
        if (Long.TYPE == 0) {
            // label LABEL_194:
            v70 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v88[1] = v94;
        v88[2] = Long.TYPE;
        v98 = MethodType.methodType();
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        v100 = NativeSupport.raw(a1, 3, Object.class, 0, v88, v78);
        v100[0] = v69;
        v101 = &aBxes[1];
        v100[1] = v101;
        v100[2] = v98;
        v290 = InternalUtil.invokeMethodHandle();
        v290 = InternalUtil.spreadOf();
        v106 = NewGlobalRef(v290);
        v290 = sub_46EF4360ED20(a1, 89746, v106);
        // goto LABEL_16;
        // label LABEL_60:
        v70 = NativeSupport.exceptionOccurred();
        // label LABEL_88:
        v109 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_141;
        }
        if ((NativeSupport.raw(a1, v70, NumberFormatException.class)) == 0) {
            // goto LABEL_142;
        }
        // label LABEL_90:
        if (((int)(NativeSupport.raw(89751, v290))) != 0) {
            // goto LABEL_91;
        }
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        if (lookup == 0) {
            // goto LABEL_105;
        }
        v128 = Object.lookup();
        // goto LABEL_105;
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_125;
        }
        v130 = NativeSupport.raw(a1, 3, Class.class, 0);
        v111 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
        v111 = env;
        if (String.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v130, 1, String.class);
        v111 = env;
        if (MethodType.class == 0) {
            // goto LABEL_125;
        }
        NativeSupport.raw(a1, v130, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_105;
        }
        v137 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v139 = env;
        if (self.findStatic == 0) {
            v126 = NativeSupport.raw(a1);
            // goto LABEL_126;
        }
        v282 = NativeSupport.raw(a1, "c");
        v128.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_105:
            v126 = NativeSupport.exceptionOccurred();
            // goto LABEL_126;
        }
        if (NumberFormatException.class == 0) {
            v172 = NativeSupport.exceptionOccurred();
            // goto LABEL_140;
        }
        v144 = env;
        v145 = NativeSupport.raw(a1, 3, Class.class, 0, v282, v137, MethodHandles.Lookup.class);
        v144 = env;
        NativeSupport.raw(a1, v145, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        v150 = env;
        if (Long.TYPE == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_242;
        }
        v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v145[1] = v152;
        v145[2] = Long.TYPE;
        // label LABEL_124:
        // label LABEL_242:
        v159 = v157 instanceof NumberFormatException;
        // label LABEL_128:
        if (v159 != 0) {
            // label LABEL_129:
            if (((int)(NativeSupport.raw(89752, v290))) == 0) {
                v174 = Object.lookup();
                return false;
                v176 = new Class[3];
                v176[0] = MethodHandles.Lookup.class;
                v176[1] = String.class;
                v176[2] = MethodType.class;
                v183 = MethodType.methodType();
                return false;
                v174.findStatic();
                return false;
                v188 = new Class[3];
                v191 = env;
                NativeSupport.raw(a1, v188, 0, Object.class);
                v188[1] = Long.TYPE;
                v188[2] = Long.TYPE;
                v199 = MethodType.methodType();
                v201 = new Object[3];
                v201[0] = v174;
                v201[1] = "K";
                v201[2] = v199;
                v290 = InternalUtil.invokeMethodHandle();
                v290 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v290);
                v290 = sub_46EF4360ED20(a1, 89752, v207);
            }
            v161 = new Object[3];
            v161[0] = v157;
            v167 = Long.valueOf();
            v161[1] = v167;
            v168 = Long.valueOf();
            v161[2] = v168;
            v172 = InternalUtil.invokeSpread();
            if (v172 == 0) {
                return false;
            }
            // label LABEL_140:
            Throw(v172);
            return false;
        }
        // label LABEL_142:
        Throw(v157);
        return false;
        v144 = env;
        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
        v270[0] = v128;
        v270[1] = "K";
        v270[2] = v156;
        v290 = InternalUtil.invokeMethodHandle();
        v290 = InternalUtil.spreadOf();
        v276 = NewGlobalRef(v290);
        v290 = sub_46EF4360ED20(a1, 89751, v276);
        // label LABEL_91:
        v111 = env;
        v112 = NativeSupport.raw(a1, 3, Object.class, 0);
        v112[0] = v157;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v118 = Long.valueOf();
        v112[1] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v119 = Long.valueOf();
        v112[2] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v123 = InternalUtil.invokeSpread();
        v125 = env;
        if (NativeSupport.hasException()) {
            v126 = NativeSupport.raw(a1);
            // goto LABEL_126;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_105;
        }
        if (v123 != 0) {
            Throw(v123);
            // goto LABEL_105;
        }
        v227 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_105;
        v126 = NativeSupport.raw(a1);
        // label LABEL_126:
        v109 = env;
        v159 = NativeSupport.raw(a1, v126, NumberFormatException.class);
        // goto LABEL_128;
        // label LABEL_141:
        NativeSupport.raw(a1);
        // goto LABEL_142;
        // label LABEL_125:
        v126 = NativeSupport.raw(a1);
        // goto LABEL_126;
        // goto LABEL_124;
        v157 = NativeSupport.raw(a1);
        // goto LABEL_242;
    }

    public static boolean M(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean q(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean l(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean Q(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean p(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37388c20  ((La/Pg;)Z)
    // lift confidence: low
    public static boolean t(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v79;
            long v83;
            long v86;
            long v90;
            long v93;
            long v96;
            long v98;
            long v104;
            long v107;
            long v113;
            long v114;
            long v118;
            long v121;
            long v123;
            long v126;
            long v129;
            long v139;
            long v142;
            long v147;
            long v151;
            long v153;
            long v154;
            long v159;
            long v218;
            long v224;
            long v225;
            long v226;
            long v228;

        if (((int)(NativeSupport.raw(89756, v224))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v225 = v37.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "K";
            v62[2] = v60;
            v224 = InternalUtil.invokeMethodHandle();
            v224 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(a1, 89756, v68);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89758, v224))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v70 = Object.lookup();
            // goto LABEL_56;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v72 = NativeSupport.raw(a1, 3, Class.class, 0);
            v20 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v20 = env;
            if (String.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v72, 1, String.class);
            v20 = env;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v72, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (CFi.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v83 = env;
            if (self.findStatic == 0) {
                // goto LABEL_172;
            }
            v218 = NativeSupport.raw(a1, "c");
            v225 = v70.findStatic();
            // goto LABEL_56;
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v86 = NativeSupport.raw(a1, 2, Class.class, 0, v218, v79);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v90 = env;
            v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v86[0] = v93;
            v86[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            v98 = NativeSupport.raw(a1, 3, Object.class, 0, v86);
            v98[0] = v70;
            v98[1] = "\u00ef";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v224 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v224 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v104 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(a1, 89758, v104);
        }
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v21 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v27 = Long.valueOf();
        v21[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v21[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v32 = InternalUtil.invokeSpread();
        v34 = env;
        if (NativeSupport.hasException()) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(89760, v224))) != 0) {
            // label LABEL_83:
            v20 = env;
            v107 = NativeSupport.raw(a1, 4, Object.class, 0, v21);
            v107[0] = arg0;
            v107[1] = v32;
            v113 = Long.valueOf();
            v107[2] = v113;
            v114 = Long.valueOf();
            v107[3] = v114;
            v118 = InternalUtil.invokeSpread();
            v118.intValue();
            return false;
            // goto LABEL_56;
            // goto LABEL_126;
        }
        // label LABEL_56:
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_127;
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        // label LABEL_126:
        v35 = NativeSupport.raw(a1);
        // goto LABEL_127;
        NativeSupport.raw(a1, v225, 2, v126);
        if (methodType == 0) {
            // goto LABEL_56;
        }
        v129 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (CFi.class == 0) {
            // goto LABEL_56;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v83 = env;
        NativeSupport.raw(a1, "c");
        v226 = v121.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (Integer.class == 0) {
            // goto LABEL_56;
        }
        v90 = env;
        v228 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v139 = NativeSupport.raw(a1, 4, Class.class, 0);
        v20 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        NativeSupport.raw(a1, v139, 0, Object.class);
        v142 = env;
        NativeSupport.raw(a1, v139, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v90 = env;
        v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v139[2] = v147;
        v139[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v20 = env;
        v153 = NativeSupport.raw(a1, 3, Object.class, 0, v139, v129);
        v153[0] = v121;
        v154 = &aBxes[1];
        v153[1] = v154;
        v153[2] = v151;
        v224 = InternalUtil.invokeMethodHandle();
        v224 = InternalUtil.spreadOf();
        v159 = NewGlobalRef(v224);
        v224 = sub_46EF4360ED20(a1, 89760, v159);
        // goto LABEL_83;
        // goto LABEL_56;
        // goto LABEL_126;
        // goto LABEL_175;
        // label LABEL_172:
        v35 = NativeSupport.raw(a1);
        // goto LABEL_127;
    }

    // native EA: 0x46ef3738b040  ((La/zr;)Z)
    // lift confidence: low
    public static boolean b(zr arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            double v83;
            long v85;
            long v86;
            long v88;
            long v89;
            long v91;
            long v97;
            long v99;
            long v105;
            long v107;
            long v113;
            long v117;
            long v119;
            long v120;
            long v125;
            long v128;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v145;
            long v152;
            long v157;
            long v160;
            long v168;
            long v170;
            long v176;
            long v178;
            long v184;
            long v186;
            long v192;
            long v194;
            long v200;
            long v204;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v218;
            long v224;
            long v225;
            long v229;
            long v231;
            long v232;
            long v233;
            byte v237;
            long v239;
            long v241;
            long v244;
            long v248;
            long v250;
            long v255;
            long v256;
            long v261;
            long v263;
            long v267;
            long v268;
            long v319;
            long v321;
            long v327;
            long v335;
            long v342;
            long v343;
            long v344;

        if (((int)(NativeSupport.raw(89757, v342))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v343 = v36.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "K";
            v61[2] = v59;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(a1, 89757, v67);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 != 0) {
            // label LABEL_16:
            if (((int)(NativeSupport.raw(89773, v342))) != 0) {
                // goto LABEL_17;
            }
            // label LABEL_76:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
            v21 = env;
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v21 = env;
            NativeSupport.raw(a1, v91, 1, String.class);
            v21 = env;
            NativeSupport.raw(a1, v91, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_76;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            // goto LABEL_76;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_76;
            }
            v99 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v85.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_76;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_76;
                }
                v105 = env;
                v344 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v21 = env;
                if (Class.class == 0) {
                    // goto LABEL_107;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v21 = env;
                if (Object.class == 0) {
                    // goto LABEL_107;
                }
                NativeSupport.raw(a1, v107, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_76;
                }
                v105 = env;
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v107[1] = v113;
                v107[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_76;
                }
                v117 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_76;
                }
                v21 = env;
                v119 = NativeSupport.raw(a1, 3, Object.class, 0, v107, v97);
                v119[0] = v85;
                v120 = &aBxes[1];
                v119[1] = v120;
                v119[2] = v117;
                v342 = InternalUtil.invokeMethodHandle();
                v342 = InternalUtil.spreadOf();
                v125 = NewGlobalRef(v342);
                v342 = sub_46EF4360ED20(a1, 89773, v125);
                // label LABEL_17:
                v21 = env;
                v22 = NativeSupport.raw(a1, 3, Object.class, 0);
                v22[0] = arg0;
                v28 = Long.valueOf();
                v22[1] = v28;
                v29 = Long.valueOf();
                v22[2] = v29;
                v33 = InternalUtil.invokeSpread();
                v33.booleanValue();
                return false;
                // goto LABEL_76;
                // goto LABEL_107;
                // goto LABEL_76;
                // goto LABEL_107;
                v86 = NativeSupport.raw(a1);
            } else {
                v86 = NativeSupport.raw(a1);
            }
            // label LABEL_108:
            v128 = env;
            if ((NativeSupport.raw(a1, v86, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(89777, v342))) == 0) {
                    v143 = Object.lookup();
                    return false;
                    v145 = new Class[3];
                    v145[0] = MethodHandles.Lookup.class;
                    v145[1] = String.class;
                    v145[2] = MethodType.class;
                    v152 = MethodType.methodType();
                    return false;
                    v143.findStatic();
                    return false;
                    v157 = new Class[3];
                    v160 = env;
                    NativeSupport.raw(a1, v157, 0, Object.class);
                    v157[1] = Long.TYPE;
                    v157[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v143;
                    v170[1] = "K";
                    v170[2] = v168;
                    v342 = InternalUtil.invokeMethodHandle();
                    v342 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v342);
                    v342 = sub_46EF4360ED20(a1, 89777, v176);
                }
                v130 = new Object[3];
                v130[0] = v86;
                v136 = Long.valueOf();
                v130[1] = v136;
                v137 = Long.valueOf();
                v130[2] = v137;
                v141 = InternalUtil.invokeSpread();
                if (v141 == 0) {
                    // goto LABEL_267;
                }
                // goto LABEL_232;
            }
            // goto LABEL_234;
            // label LABEL_233:
            NativeSupport.raw(a1);
            // goto LABEL_234;
            // label LABEL_107:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        if (((int)(NativeSupport.raw(89759, v342))) != 0) {
            // label LABEL_58:
            v69 = env;
            v70 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
            v70[0] = arg0;
            v76 = Long.valueOf();
            v70[1] = v76;
            v77 = Long.valueOf();
            v70[2] = v77;
            v81 = InternalUtil.invokeSpread();
            v83 = v81.doubleValue();
            if (v83 <= 1.5) {
                return false;
            }
            // goto LABEL_16;
            // goto LABEL_80;
            // goto LABEL_176;
        }
        // label LABEL_80:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_177;
        v69 = env;
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v69 = env;
        NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
        v69 = env;
        NativeSupport.raw(a1, v178, 1, String.class);
        v69 = env;
        NativeSupport.raw(a1, v178, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_80;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        // goto LABEL_80;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v186 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "c");
            v88.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Double.class == 0) {
                // goto LABEL_80;
            }
            v192 = env;
            v344 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_176;
            }
            v194 = NativeSupport.raw(a1, 3, Class.class, 0);
            v69 = env;
            if (Object.class == 0) {
                // goto LABEL_176;
            }
            NativeSupport.raw(a1, v194, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            v192 = env;
            v200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v194[1] = v200;
            v194[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_80;
            }
            v204 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v69 = env;
            v206 = NativeSupport.raw(a1, 3, Object.class, 0, v194, v184);
            v206[0] = v88;
            v207 = &aBxes[1];
            v206[1] = v207;
            v206[2] = v204;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v212 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(a1, 89759, v212);
            // goto LABEL_58;
            // goto LABEL_80;
            // goto LABEL_176;
            v89 = NativeSupport.raw(a1);
        } else {
            v89 = NativeSupport.raw(a1);
        }
        // label LABEL_177:
        v214 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_234;
        }
        if ((NativeSupport.raw(a1, v89, NumberFormatException.class)) == 0) {
            v233 = env;
            // label LABEL_193:
            v237 = NativeSupport.raw(a1, v89, NumberFormatException.class);
            // goto LABEL_220;
        }
        if (((int)(NativeSupport.raw(89766, v342))) != 0) {
            // goto LABEL_180;
        }
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        if (lookup == 0) {
            // goto LABEL_197;
        }
        v239 = Object.lookup();
        // goto LABEL_197;
        v217 = env;
        if (Class.class == 0) {
            // goto LABEL_217;
        }
        v241 = NativeSupport.raw(a1, 3, Class.class, 0);
        v217 = env;
        // label LABEL_217:
        v232 = NativeSupport.raw(a1);
        // goto LABEL_218;
        NativeSupport.raw(a1, v241, 2, v244);
        if (methodType == 0) {
            // goto LABEL_197;
        }
        v248 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        // goto LABEL_197;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        v250 = env;
        if (self.findStatic == 0) {
            v232 = NativeSupport.raw(a1);
            // goto LABEL_218;
        }
        v335 = NativeSupport.raw(a1, "c");
        v239.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (NumberFormatException.class == 0) {
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_232;
        }
        v255 = env;
        v256 = NativeSupport.raw(a1, 3, Class.class, 0, v335, v248);
        v255 = env;
        NativeSupport.raw(a1, v256, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        v261 = env;
        if (Long.TYPE == 0) {
            v268 = NativeSupport.raw(a1);
            // goto LABEL_286;
        }
        v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v256[1] = v263;
        v256[2] = Long.TYPE;
        // label LABEL_216:
        // label LABEL_286:
        v233 = env;
        // goto LABEL_193;
        v255 = env;
        v321 = NativeSupport.raw(a1, 3, Object.class, 0, v256);
        v321[0] = v239;
        v321[1] = "K";
        v321[2] = v267;
        v342 = InternalUtil.invokeMethodHandle();
        v342 = InternalUtil.spreadOf();
        v327 = NewGlobalRef(v342);
        v342 = sub_46EF4360ED20(a1, 89766, v327);
        // label LABEL_180:
        v217 = env;
        v218 = NativeSupport.raw(a1, 3, Object.class, 0);
        v218[0] = v268;
        v224 = Long.valueOf();
        v218[1] = v224;
        v225 = Long.valueOf();
        v218[2] = v225;
        v229 = InternalUtil.invokeSpread();
        v231 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v229 != 0) {
                Throw(v229);
            } else {
                v319 = env;
                if (NullPointerException.class == 0) {
                    v232 = NativeSupport.raw(a1);
                    // goto LABEL_218;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_197:
        v232 = NativeSupport.exceptionOccurred();
        // goto LABEL_218;
        // goto LABEL_217;
        // goto LABEL_216;
        v268 = NativeSupport.raw(a1);
        // goto LABEL_286;
        // label LABEL_176:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_177;
    }

    // native EA: 0x46ef3738e8a0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public static boolean D(Object arg0) {
        // assembly fallback; JNI calls observed: CallStaticLongMethodA x2, CallStaticObjectMethodA x2, CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x419, ExceptionClear x34, ExceptionOccurred x86, GetStaticLongField x1, GetStaticObjectField x92, IsInstanceOf x37, IsSameObject x1, NewGlobalRef x41, NewIntArray x2, NewObjectArray x163, NewStringUTF x82, SetObjectArrayElement x465, Throw x8, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef373a60a0  ((Ljava/lang/String;)La/CNH;)
    // lift confidence: low
    public static CNH E(String arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, ExceptionCheck x194, ExceptionClear x19, ExceptionOccurred x28, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x16, IsSameObject x1, NewGlobalRef x19, NewObjectArray x74, NewStringUTF x38, PopLocalFrame x2, SetObjectArrayElement x218, Throw x8, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef373b1370  ((Ljava/lang/String;)La/CNH;)
    // lift confidence: low
    public static CNH i(String arg0) {
            long v8;
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v24;
            long v30;
            long v31;
            long v35;
            long v40;
            long v44;
            long v50;
            long v51;
            long v55;
            long v57;
            long v58;
            long v60;
            long v67;
            long v69;
            long v73;
            long v77;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v102;
            long v107;
            long v112;
            long v116;
            long v118;
            long v119;
            long v124;
            long v126;
            long v128;
            long v135;
            long v140;
            long v145;
            long v150;
            long v153;
            long v155;
            long v156;
            long v161;
            long v164;
            long v166;
            long v167;
            long v169;
            long v171;
            long v172;
            long v174;

        v8 = CFi.a ^ 0x7515DA71CE69;
        if (((int)(NativeSupport.raw(89783, v171))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_52;
            }
            if (lookup == 0) {
                // goto LABEL_52;
            }
            v57 = Object.lookup();
            // goto LABEL_52;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v60 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v60, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v60, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_52;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            // goto LABEL_52;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_52;
            }
            v69 = env;
            if (self.findStatic == 0) {
                // goto LABEL_142;
            }
            v166 = NativeSupport.raw(a1, "c");
            v172 = v57.findStatic();
            // goto LABEL_52;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v73 = NativeSupport.raw(a1, 2, Class.class, 0, v166, v67);
            if (Long.class == 0) {
                // goto LABEL_52;
            }
            v77 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_143;
            }
            v80 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v73[0] = v80;
            v73[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_52;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v85 = NativeSupport.raw(a1, 3, Object.class, 0, v73);
            v85[0] = v57;
            v85[1] = "K";
            v85[2] = v83;
            if (InternalUtil.class == 0) {
                // goto LABEL_52;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_52;
            }
            v171 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_52;
            }
            v171 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v91 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 89783, v91);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v11 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_52;
        }
        if (Long.class == 0) {
            // goto LABEL_52;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_52;
        }
        v17 = Long.valueOf();
        v11[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        v18 = Long.valueOf();
        v11[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_52;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_52;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_52;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (((int)(NativeSupport.raw(89790, v171))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_52;
            }
            if (lookup == 0) {
                // goto LABEL_52;
            }
            v93 = Object.lookup();
            // goto LABEL_52;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v95 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v95, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v95, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_52;
            }
            v102 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            // goto LABEL_52;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_52;
            }
            v69 = env;
            if (self.findStatic == 0) {
                // goto LABEL_142;
            }
            v167 = NativeSupport.raw(a1, "c");
            v93.findStatic();
            // goto LABEL_52;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v107 = NativeSupport.raw(a1, 3, Class.class, 0, v167, v102);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v107, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_52;
            }
            v77 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_143;
            }
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v107[1] = v112;
            v107[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_52;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
            v118[0] = v93;
            v119 = &aBxes[1];
            v118[1] = v119;
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_52;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_52;
            }
            v171 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_52;
            }
            v171 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_52;
            }
            v124 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 89790, v124);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v24 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v24[0] = v22;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        v35 = InternalUtil.invokeSpread();
        v10 = env;
        if (Integer.parseInt == 0) {
            // goto LABEL_135;
        }
        v174 = NativeSupport.raw(a1, Integer.class, Integer.parseInt, arg0);
        if (((int)(NativeSupport.raw(89794, v171))) != 0) {
            // goto LABEL_33;
        }
        v126 = Object.lookup();
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
        v10 = env;
        if (String.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v128, 1, String.class);
        v10 = env;
        if (MethodType.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v128, 2, MethodType.class);
        v135 = MethodType.methodType();
        v69 = env;
        v169 = NativeSupport.raw(a1, "c");
        v126.findStatic();
        // goto LABEL_52;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v140 = NativeSupport.raw(a1, 4, Class.class, 0, v169, v135);
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v140, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_52;
        }
        v77 = env;
        v145 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v140[1] = v145;
        if (Long.class == 0) {
            // goto LABEL_52;
        }
        v77 = env;
        v150 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v140[2] = v150;
        v140[3] = Long.TYPE;
        v153 = MethodType.methodType();
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v155 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
        v155[0] = v126;
        v156 = &aBxes[1];
        v155[1] = v156;
        v155[2] = v153;
        v171 = InternalUtil.invokeMethodHandle();
        v171 = InternalUtil.spreadOf();
        v161 = NewGlobalRef(v171);
        v171 = sub_46EF4360ED20(a1, 89794, v161);
        // label LABEL_33:
        v10 = env;
        v40 = NativeSupport.raw(a1, 4, Object.class, 0);
        v40[0] = v35;
        v44 = Integer.valueOf();
        v40[1] = v44;
        v50 = Long.valueOf();
        v40[2] = v50;
        v51 = Long.valueOf();
        v40[3] = v51;
        v55 = InternalUtil.invokeSpread();
        return null;
        // goto LABEL_52;
        // label LABEL_135:
        v58 = NativeSupport.raw(a1);
        // goto LABEL_136;
        // goto LABEL_52;
        // label LABEL_143:
        v58 = NativeSupport.raw(a1);
        // goto LABEL_136;
        // label LABEL_142:
        v58 = NativeSupport.raw(a1);
        // goto LABEL_136;
        // label LABEL_52:
        v58 = NativeSupport.exceptionOccurred();
        // label LABEL_136:
        v164 = env;
        if (NumberFormatException.class != 0) {
            if ((NativeSupport.raw(a1, v58, NumberFormatException.class)) != 0) {
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v58);
    }

    public static od q(CNH arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef373b30e0  (([Ljava/lang/Object;)La/od;)
    // lift confidence: low
    private static od a(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticFloatMethodA x1, ExceptionCheck x329, ExceptionClear x26, ExceptionOccurred x37, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x92, IsInstanceOf x21, NewGlobalRef x31, NewObjectArray x124, NewStringUTF x62, PopLocalFrame x2, SetObjectArrayElement x372, Throw x10, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static String p(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef373c66c0  ((La/CNH;)Ljava/lang/String;)
    // lift confidence: medium
    public static String Y(CNH arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v41;
            long v42;
            long v44;
            long v46;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v134;
            long v136;
            long v139;
            long v144;
            long v150;
            long v153;
            long v161;
            long v163;
            long v164;
            long v167;
            long v170;
            long v172;
            long v175;
            long v180;
            long v186;
            long v189;
            long v198;
            long v200;
            long v201;
            long v204;
            long v208;
            long v211;
            long v216;
            long v217;
            long v221;
            long v224;
            long v229;
            long v230;
            long v235;
            long v237;
            long v243;
            long v248;
            long v251;
            long v259;
            long v261;
            long v262;
            long v265;
            long v267;
            long v269;
            long v275;
            long v280;
            long v289;
            long v291;
            long v292;
            long v295;
            long v311;
            long v312;
            long v313;

        if (((int)(NativeSupport.raw(89815, v311))) == 0) {
            v44 = Object.lookup();
            return null;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            return null;
            v312 = v44.findStatic();
            return null;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "K";
            v69[2] = v67;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 89815, v75);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89816, v311))) == 0) {
            v134 = Object.lookup();
            return null;
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v144 = MethodType.methodType();
            v134.findStatic();
            return null;
            v150 = new Class[3];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v134;
            v164 = &aBxes[1];
            v163[1] = v164;
            v163[2] = v161;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 89816, v167);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89818, v311))) == 0) {
            v170 = Object.lookup();
            return null;
            v172 = new Class[3];
            v175 = env;
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v180 = MethodType.methodType();
            v313 = v170.findStatic();
            return null;
            v186 = new Class[4];
            v186[0] = Object.class;
            v189 = env;
            NativeSupport.raw(a1, v186, 1, Object.class);
            v186[2] = Long.TYPE;
            v186[3] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v170;
            v201 = &aBxes[1];
            v200[1] = v201;
            v200[2] = v198;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 89818, v204);
        }
        v35 = new Object[4];
        v35[0] = v32;
        v35[1] = arg0;
        v41 = Long.valueOf();
        v35[2] = v41;
        v42 = Long.valueOf();
        v35[3] = v42;
        v208 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89819, v311))) == 0) {
            v235 = Object.lookup();
            return null;
            v237 = new Class[3];
            v237[0] = MethodHandles.Lookup.class;
            v237[1] = String.class;
            v237[2] = MethodType.class;
            v243 = MethodType.methodType();
            return null;
            v235.findStatic();
            return null;
            v248 = new Class[3];
            v251 = env;
            NativeSupport.raw(a1, v248, 0, Object.class);
            v248[1] = Long.TYPE;
            v248[2] = Long.TYPE;
            v259 = MethodType.methodType();
            v261 = new Object[3];
            v261[0] = v235;
            v262 = &aBxes[1];
            v261[1] = v262;
            v261[2] = v259;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 89819, v265);
        }
        v211 = new Object[3];
        v211[0] = v208;
        v216 = Long.valueOf();
        v211[1] = v216;
        v217 = Long.valueOf();
        v211[2] = v217;
        v221 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89820, v311))) == 0) {
            v267 = Object.lookup();
            return null;
            v269 = new Class[3];
            v269[0] = MethodHandles.Lookup.class;
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v275 = MethodType.methodType();
            return null;
            v313 = v267.findStatic();
            return null;
            v280 = new Class[3];
            v280[0] = Object.class;
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v267;
            v292 = &aBxes[1];
            v291[1] = v292;
            v291[2] = v289;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v295 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 89820, v295);
        }
        v224 = new Object[3];
        v224[0] = v221;
        v229 = Long.valueOf();
        v224[1] = v229;
        v230 = Long.valueOf();
        v224[2] = v230;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef373c9b80  ((La/sa;)Ljava/lang/String;)
    // lift confidence: low
    public static String s(sa arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v28;
            long v33;
            long v34;
            long v38;
            long v40;
            long v51;
            long v53;
            long v54;
            long v57;
            long v61;
            long v63;
            long v67;
            long v72;
            long v74;
            long v77;
            long v79;
            long v80;
            long v85;
            long v87;
            long v93;
            long v94;
            int v99;
            long v108;
            long v110;
            long v111;
            long v114;
            long v118;
            long v120;
            long v124;
            long v128;
            long v129;
            long v133;
            long v135;
            long v137;
            long v143;
            long v145;
            long v149;
            long v153;
            long v157;
            long v160;
            long v162;
            long v169;
            long v176;
            long v184;
            long v185;
            long v186;
            long v191;
            long v193;
            long v198;
            long v199;
            long v203;
            long v213;
            long v218;
            long v220;
            long v227;
            long v232;
            long v241;
            long v243;
            long v244;
            long v249;
            long v251;
            long v256;
            long v257;
            long v261;
            int v263;
            long v270;
            long v272;
            long v279;
            long v284;
            long v290;
            long v293;
            long v295;
            long v301;
            long v303;
            long v305;
            long v311;
            long v316;
            long v319;
            long v327;
            long v329;
            long v330;
            long v335;
            long v336;
            long v337;
            long v339;
            long v341;
            long v342;
            long v348;
            long v349;
            long v353;
            long v355;
            long v356;
            long v359;
            long v360;
            long v366;
            long v367;
            long v371;
            long v377;
            long v380;
            long v387;
            long v389;
            long v395;
            long v396;
            long v401;
            long v403;
            long v406;
            long v407;
            long v410;
            long v411;
            long v417;
            long v418;
            long v424;
            long v425;
            long v427;
            long v428;
            long v431;
            long v434;
            long v438;
            long v440;
            long v445;
            long v446;
            long v451;
            long v453;
            long v456;
            long v458;
            long v464;
            long v467;
            long v472;
            long v473;
            long v477;
            long v480;
            long v482;
            long v489;
            long v494;
            long v503;
            long v505;
            long v511;
            long v515;
            long v522;
            long v524;
            long v530;
            long v532;
            long v533;
            long v538;
            long v541;
            long v543;
            long v549;
            long v550;
            long v557;
            long v562;
            long v563;
            long v567;
            long v569;
            long v571;
            long v578;
            long v583;
            long v592;
            long v594;
            long v600;
            long v602;
            long v604;
            long v609;
            long v611;
            long v618;
            long v620;
            long v626;
            long v628;
            long v634;
            long v637;
            long v639;
            long v645;
            long v647;
            long v653;
            long v654;
            long v659;
            long v660;
            long v662;
            long v668;
            long v670;
            long v672;
            long v674;
            long v676;
            long v683;
            long v688;
            long v697;
            long v699;
            long v705;
            long v707;
            long v708;
            long v718;
            long v720;
            long v729;
            long v731;
            long v732;
            long v737;
            long v738;
            long v741;
            long v742;

        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = CFi.a ^ 0x641892E5A7DB;
        if (((int)(NativeSupport.raw(89825, v729))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v270 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v272 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v272[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v272[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v272[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v279 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v732 = v270.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v284 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v290 = GetStaticObjectField(Long.class);
            v284[0] = v290;
            v284[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v295 = new Object[3];
            v295[0] = v270;
            v295[1] = "K";
            v295[2] = v293;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v729 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v729 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v301 = NewGlobalRef(v729);
            v729 = sub_46EF4360ED20(a1, 89825, v301);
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
        if (StringBuilder.class == 0) {
            // goto LABEL_4;
        }
        v24 = new StringBuilder();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_435;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89827, v729))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v303 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v305 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v305[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v305[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v305[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v311 = MethodType.methodType();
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
            v303.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v316 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v319 = env;
            NativeSupport.raw(a1, v316, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v316[1] = Long.TYPE;
            v316[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v327 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v329 = new Object[3];
            v329[0] = v303;
            v330 = &aBxes[1];
            v329[1] = v330;
            v329[2] = v327;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v729 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v729 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v335 = NewGlobalRef(v729);
            v729 = sub_46EF4360ED20(a1, 89827, v335);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v28 = new Object[3];
        v28[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v28[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v34 = Long.valueOf();
        v28[2] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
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
        if (v38 == 0) {
            // label LABEL_435:
            // label LABEL_436:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_437;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v40 = v38.iterator();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v742 = CFi.a ^ 0xD975286A466;
        v741 = CFi.a ^ 0x3F257A67387589FE;
        // label LABEL_38:
        while (1) {
            v737 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if ((v38.iterator()) == 0) {
                // goto LABEL_435;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)((int)(v38.iterator().hasNext()))) == 0) {
                if (StringBuilder.class == 0) {
                    // goto LABEL_4;
                }
                if (self.toString == 0) {
                    // goto LABEL_4;
                }
                if (v24 == 0) {
                    // goto LABEL_435;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_322:
                if (((int)(NativeSupport.raw(89860, v729))) != 0) {
                    // label LABEL_323:
                    v359 = env;
                    if (Object.class == 0) {
                        // goto LABEL_604;
                    }
                    v360 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_624;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_624;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_624;
                    }
                    v366 = Long.valueOf();
                    v360[0] = v366;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_624;
                    }
                    v367 = Long.valueOf();
                    v360[1] = v367;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_624;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_624;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_624;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_624;
                    }
                    v371 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_624;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_624;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_624;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_624;
                    }
                    if (((int)((int)(v371.booleanValue()))) != 0) {
                        // goto LABEL_337;
                    }
                    if (AY.class == 0) {
                        // goto LABEL_624;
                    }
                    // goto LABEL_624;
                    if (((int)(NativeSupport.raw(89865, v729))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_624;
                        }
                        if (lookup == 0) {
                            // goto LABEL_624;
                        }
                        v609 = Object.lookup();
                        // goto LABEL_624;
                        v359 = env;
                        if (Class.class == 0) {
                            // goto LABEL_604;
                        }
                        v611 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v359 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v611, 0, MethodHandles.Lookup.class);
                        v359 = env;
                        if (String.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v611, 1, String.class);
                        v359 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v611, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_624;
                        }
                        v618 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_624;
                        }
                        // goto LABEL_624;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_624;
                        }
                        v620 = env;
                        if (self.findStatic == 0) {
                            v660 = NativeSupport.raw(a1);
                            // goto LABEL_625;
                        }
                        NativeSupport.raw(a1, "c");
                        v609.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_624;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_624;
                        }
                        v626 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_622;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v359 = env;
                        if (Class.class == 0) {
                            // goto LABEL_604;
                        }
                        v628 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v359 = env;
                        if (Object.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, v628, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_624;
                        }
                        v626 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_622:
                            v660 = NativeSupport.raw(a1);
                            // goto LABEL_625;
                        }
                        v634 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v628[1] = v634;
                        v628[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_624;
                        }
                        v637 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_624;
                        }
                        v359 = env;
                        if (Object.class == 0) {
                            // label LABEL_604:
                            v660 = NativeSupport.raw(a1);
                            // goto LABEL_625;
                        }
                        v639 = NativeSupport.raw(a1, 3, Object.class, 0, v628, v618);
                        v639[0] = v609;
                        v639[1] = "K";
                        v639[2] = v637;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_624;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_624;
                        }
                        v729 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_624;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_624;
                        }
                        v729 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_624;
                        }
                        v645 = NewGlobalRef(v729);
                        v729 = sub_46EF4360ED20(a1, 89865, v645);
                    }
                    v359 = env;
                    v647 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v647[0] = new AY[(int)3];
                    v653 = Long.valueOf();
                    v647[1] = v653;
                    v654 = Long.valueOf();
                    v647[2] = v654;
                    InternalUtil.invokeSpread();
                    v659 = env;
                    if (NativeSupport.hasException()) {
                        v660 = NativeSupport.raw(a1);
                        // label LABEL_625:
                        v672 = env;
                        if (NumberFormatException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_658;
                        }
                        if ((NativeSupport.raw(a1, v660, NumberFormatException.class)) == 0) {
                            // goto LABEL_658;
                        }
                        // label LABEL_627:
                        if (((int)(NativeSupport.raw(89868, v729))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v674 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v676 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v676[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v676[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v676[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v683 = MethodType.methodType();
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
                            v674.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v688 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v688[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v688[1] = Long.TYPE;
                            v688[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v697 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v699 = new Object[3];
                            v699[0] = v674;
                            v699[1] = "K";
                            v699[2] = v697;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v729 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v729 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v511 = NewGlobalRef(v729);
                            // label LABEL_656:
                            v729 = sub_46EF4360ED20(a1, 89868, v511);
                        }
                        // label LABEL_424:
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v467 = new Object[3];
                        v467[0] = v660;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v472 = Long.valueOf();
                        v467[1] = v472;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v473 = Long.valueOf();
                        v467[2] = v473;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v477 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v477 == 0) {
                            // goto LABEL_435;
                        }
                        // label LABEL_434:
                        Throw();
                        // goto LABEL_4;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        // label LABEL_337:
                        if (0 != 0) {
                            PopLocalFrame(v477);
                        }
                        return null;
                    }
                    // label LABEL_624:
                    v660 = NativeSupport.exceptionOccurred();
                    // goto LABEL_625;
                    // goto LABEL_604;
                }
                if (Object.class == 0) {
                    // goto LABEL_624;
                }
                if (lookup == 0) {
                    // goto LABEL_624;
                }
                v427 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_389;
                }
                // goto LABEL_624;
                v359 = env;
                if (Class.class == 0) {
                    // goto LABEL_604;
                }
                v515 = NativeSupport.raw(a1, 3, Class.class, 0);
                v359 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v515, 0, MethodHandles.Lookup.class);
                v359 = env;
                if (String.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v515, 1, String.class);
                v359 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_604;
                }
                NativeSupport.raw(a1, v515, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_624;
                }
                v522 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_389;
                }
                // goto LABEL_389;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_389;
                }
                v524 = env;
                if (self.findStatic == 0) {
                    v428 = NativeSupport.raw(a1);
                    // goto LABEL_390;
                }
                NativeSupport.raw(a1, "c");
                v427.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_389;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_389;
                }
                v530 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v532 = env;
                if (Class.class == 0) {
                    // goto LABEL_619;
                }
                v533 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // label LABEL_389:
                    v428 = NativeSupport.exceptionOccurred();
                    // label LABEL_390:
                    v339 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v428, NumberFormatException.class)) == 0) {
                        // goto LABEL_658;
                    }
                    // goto LABEL_627;
                }
                v530 = env;
                v538 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v533[0] = v538;
                v533[1] = Long.TYPE;
                v541 = MethodType.methodType();
                v532 = env;
                v543 = NativeSupport.raw(a1, 3, Object.class, 0, v533, v522);
                v543[0] = v427;
                v543[1] = "K";
                v543[2] = v541;
                v729 = InternalUtil.invokeMethodHandle();
                v729 = InternalUtil.spreadOf();
                v549 = NewGlobalRef(v729);
                v729 = sub_46EF4360ED20(a1, 89860, v549);
                // goto LABEL_323;
                // goto LABEL_389;
                // label LABEL_619:
                v428 = NativeSupport.raw(a1);
                // goto LABEL_390;
                // goto LABEL_389;
                v428 = NativeSupport.raw(a1);
                // goto LABEL_390;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v40 == 0) {
                // goto LABEL_435;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Bh.class == 0) {
                // goto LABEL_4;
            }
            if ((v40.next() instanceof Bh) == 0) {
                // goto LABEL_436;
            }
            v738 = v40.next();
            if (((int)(NativeSupport.raw(89830, v729))) != 0) {
                // goto LABEL_77;
            }
            if (Object.class == 0) {
                // goto LABEL_296;
            }
            if (lookup == 0) {
                // goto LABEL_296;
            }
            v51 = Object.lookup();
            // goto LABEL_296;
            v53 = env;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v54 = NativeSupport.raw(a1, 3, Class.class, 0);
            v53 = env;
            // label LABEL_297:
            v336 = NativeSupport.raw(a1);
            // label LABEL_298:
            v339 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_512;
            }
            if ((NativeSupport.raw(a1, v336, NumberFormatException.class)) == 0) {
                // goto LABEL_658;
            }
            // goto LABEL_300;
            NativeSupport.raw(a1, v54, 2, v57);
            if (methodType == 0) {
                // goto LABEL_296;
            }
            v61 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            // goto LABEL_296;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_296;
            }
            v63 = env;
            if (self.findStatic == 0) {
                v336 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            v705 = NativeSupport.raw(a1, "c");
            v51.findStatic();
            // goto LABEL_296;
            v53 = env;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v67 = NativeSupport.raw(a1, 3, Class.class, 0, v705, v61, MethodHandles.Lookup.class);
            v53 = env;
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v67, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_296;
            }
            v72 = env;
            if (Long.TYPE == 0) {
                v336 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v67[1] = v74;
            v67[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_296;
            }
            v77 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            v53 = env;
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v79 = NativeSupport.raw(a1, 3, Object.class, 0, v67);
            v79[0] = v51;
            v80 = &aBxes[1];
            v79[1] = v80;
            v79[2] = v77;
            if (InternalUtil.class == 0) {
                // goto LABEL_296;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_296;
            }
            v729 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_296;
            }
            v729 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            v85 = NewGlobalRef(v729);
            v729 = sub_46EF4360ED20(a1, 89830, v85);
            // label LABEL_77:
            v53 = env;
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v87 = NativeSupport.raw(a1, 3, Object.class, 0);
            v87[0] = v40.next();
            if (Long.class == 0) {
                // goto LABEL_296;
            }
            if (Long.class == 0) {
                // goto LABEL_296;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_296;
            }
            v93 = Long.valueOf();
            v87[1] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            v94 = Long.valueOf();
            v87[2] = v94;
            // label LABEL_296:
            v336 = NativeSupport.exceptionOccurred();
            // goto LABEL_298;
            if (v21 != 0) {
                // goto LABEL_322;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)((int)(sub_46EF4360F560(a1, v40.next())))) == 0) {
                if ((0 & 1) != 0) {
                    if (((int)(NativeSupport.raw(89841, v729))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_497;
                        }
                        if (lookup == 0) {
                            // goto LABEL_497;
                        }
                        v108 = Object.lookup();
                        // goto LABEL_497;
                        v110 = env;
                        if (Class.class == 0) {
                            // goto LABEL_493;
                        }
                        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v110 = env;
                        // label LABEL_493:
                        v550 = NativeSupport.raw(a1);
                        // goto LABEL_498;
                        NativeSupport.raw(a1, v111, 2, v114);
                        if (methodType == 0) {
                            // goto LABEL_497;
                        }
                        v118 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        // goto LABEL_497;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_497;
                        }
                        v120 = env;
                        if (self.findStatic == 0) {
                            v550 = NativeSupport.raw(a1);
                            // goto LABEL_498;
                        }
                        v708 = NativeSupport.raw(a1, "a");
                        v108.findStatic();
                        // goto LABEL_497;
                        v110 = env;
                        if (Class.class == 0) {
                            // goto LABEL_493;
                        }
                        v124 = NativeSupport.raw(a1, 2, Class.class, 0, v708, v118, MethodHandles.Lookup.class);
                        if (Integer.class == 0) {
                            // goto LABEL_497;
                        }
                        v128 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_545;
                        }
                        v129 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v124[0] = v129;
                        if (Long.class == 0) {
                            // goto LABEL_497;
                        }
                        v128 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_545;
                        }
                        v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v124[1] = v133;
                        if (MethodType.class == 0) {
                            // goto LABEL_497;
                        }
                        v135 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        v110 = env;
                        if (Object.class == 0) {
                            // goto LABEL_493;
                        }
                        v137 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
                        v137[0] = v108;
                        v137[1] = "y";
                        v137[2] = v135;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_497;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_497;
                        }
                        v729 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_497;
                        }
                        v729 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_497;
                        }
                        v143 = NewGlobalRef(v729);
                        v729 = sub_46EF4360ED20(a1, 89841, v143);
                    }
                    v110 = env;
                    if (Object.class == 0) {
                        // goto LABEL_493;
                    }
                    v145 = NativeSupport.raw(a1, 2, Object.class, 0, v707);
                    if (Integer.class == 0) {
                        // goto LABEL_497;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_497;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_497;
                    }
                    v149 = Integer.valueOf();
                    v145[0] = v149;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_497;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_497;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_497;
                    }
                    v153 = Long.valueOf();
                    v145[1] = v153;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_497;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_497;
                    }
                    v157 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                    if (StringBuilder.class == 0) {
                        // goto LABEL_497;
                    }
                    if (self.append == 0) {
                        // goto LABEL_497;
                    }
                    if (v24 == 0) {
                        v128 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_497:
                            v550 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_545:
                            v550 = NativeSupport.raw(a1);
                        }
                        // label LABEL_498:
                        v339 = env;
                        if ((NativeSupport.raw(a1, v550, NumberFormatException.class)) == 0) {
                            // goto LABEL_658;
                        }
                        if (((int)(NativeSupport.raw(89847, v729))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v569 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v571 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v571[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v571[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v571[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v578 = MethodType.methodType();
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
                            v569.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v583 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v583[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v583[1] = Long.TYPE;
                            v583[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v592 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v594 = new Object[3];
                            v594[0] = v569;
                            v594[1] = "K";
                            v594[2] = v592;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v729 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v729 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v600 = NewGlobalRef(v729);
                            v729 = sub_46EF4360ED20(a1, 89847, v600);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v557 = new Object[3];
                        v557[0] = v550;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v562 = Long.valueOf();
                        v557[1] = v562;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v563 = Long.valueOf();
                        v557[2] = v563;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v567 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v567 != 0) {
                            // goto LABEL_434;
                        }
                        // label LABEL_542:
                        // label LABEL_543:
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        // label LABEL_437:
                        // goto LABEL_4;
                        // label LABEL_512:
                        NativeSupport.raw(a1);
                        // goto LABEL_658;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_497;
                    }
                }
                if (((int)(NativeSupport.raw(89848, v729))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v160 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v162 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v162[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v162[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v162[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v169 = MethodType.methodType();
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
                    v160.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v176 = new Class[3];
                    v176[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v176[1] = Long.TYPE;
                    v176[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v184 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v185 = new Object[3];
                    v185[0] = v160;
                    v186 = &aBxes[1];
                    v185[1] = v186;
                    v185[2] = v184;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v729 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v729 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v191 = NewGlobalRef(v729);
                    v729 = sub_46EF4360ED20(a1, 89848, v191);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v193 = new Object[3];
                v193[0] = v738;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v198 = Long.valueOf();
                v193[1] = v198;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v199 = Long.valueOf();
                v193[2] = v199;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v203 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (OX.class == 0) {
                    // goto LABEL_4;
                }
                if ((v203 instanceof OX) == 0) {
                    // goto LABEL_543;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                v731 = 2;
                if (v203 == 0) {
                    // goto LABEL_542;
                }
                v203[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v24 == 0) {
                    // goto LABEL_542;
                }
                v24[0] = /*value unresolved*/ null;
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
                v213 = Long.valueOf(v742);
                v742[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CFi.class == 0) {
                    // goto LABEL_4;
                }
                if (CFi.t == 0) {
                    // goto LABEL_4;
                }
                CFi.t(v742);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(89856, v729))) == 0) {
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
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v220 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v220[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v220[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v220[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v227 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_4;
                    }
                    v218.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v232 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v232[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v232[1] = Long.TYPE;
                    v232[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v241 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v243 = new Object[3];
                    v243[0] = v218;
                    v244 = &aBxes[1];
                    v243[1] = v244;
                    v243[2] = v241;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v729 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v729 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v249 = NewGlobalRef(v729);
                    v729 = sub_46EF4360ED20(a1, 89856, v249);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v251 = new Object[3];
                v251[0] = v738;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v256 = Long.valueOf();
                v251[1] = v256;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v257 = Long.valueOf();
                v251[2] = v257;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v261 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (StringBuilder.class == 0) {
                    // goto LABEL_4;
                }
                if (self.append == 0) {
                    // goto LABEL_4;
                }
                if (v24 == 0) {
                    // goto LABEL_542;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v263 = v737 + 1;
                if (((int)(v737 + 1)) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_38;
            }
            if (((int)v737) >= 0xFF) {
            } else {
                v99 = v737 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v337 = NativeSupport.exceptionOccurred();
        v377 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_467:
            // goto LABEL_658;
        }
        if ((NativeSupport.raw(a1, v337, NumberFormatException.class)) != 0) {
            // label LABEL_300:
            if (((int)(NativeSupport.raw(89833, v729))) != 0) {
                // goto LABEL_301;
            }
            if (Object.class == 0) {
                // goto LABEL_317;
            }
            if (lookup == 0) {
                // goto LABEL_317;
            }
            v355 = Object.lookup();
            // goto LABEL_317;
            v341 = env;
            if (Class.class == 0) {
                // goto LABEL_363;
            }
            v380 = NativeSupport.raw(a1, 3, Class.class, 0);
            v341 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v380, 0, MethodHandles.Lookup.class);
            v341 = env;
            if (String.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v380, 1, String.class);
            v341 = env;
            if (MethodType.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v380, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_317;
            }
            v387 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_317;
            }
            // goto LABEL_317;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_317;
            }
            v389 = env;
            if (self.findStatic == 0) {
                v356 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            v718 = NativeSupport.raw(a1, "c");
            v355.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_317;
            }
            if (NumberFormatException.class == 0) {
                // label LABEL_551:
                v337 = NativeSupport.exceptionOccurred();
                // goto LABEL_467;
            }
            v395 = env;
            v396 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v387, MethodHandles.Lookup.class);
            v395 = env;
            NativeSupport.raw(a1, v396, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_362:
                v407 = NativeSupport.exceptionOccurred();
                // goto LABEL_615;
            }
            v401 = env;
            if (Long.TYPE == 0) {
                v407 = NativeSupport.raw(a1);
                // goto LABEL_615;
            }
            v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v396[1] = v403;
            v396[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v406 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v395 = env;
            v662 = NativeSupport.raw(a1, 3, Object.class, 0, v396);
            v662[0] = v355;
            v662[1] = "K";
            v662[2] = v406;
            v729 = InternalUtil.invokeMethodHandle();
            v729 = InternalUtil.spreadOf();
            v668 = NewGlobalRef(v729);
            v729 = sub_46EF4360ED20(a1, 89833, v668);
            // label LABEL_301:
            v341 = env;
            v342 = NativeSupport.raw(a1, 3, Object.class, 0);
            v342[0] = v337;
            if (Long.class == 0) {
                // goto LABEL_317;
            }
            if (Long.class == 0) {
                // goto LABEL_317;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_317;
            }
            v348 = Long.valueOf();
            v342[1] = v348;
            if (NativeSupport.hasException()) {
                // goto LABEL_317;
            }
            v349 = Long.valueOf();
            v342[2] = v349;
            if (NativeSupport.hasException()) {
                // goto LABEL_317;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_317;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_317;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_317;
            }
            v353 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_317;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_317;
            }
            if (v353 != 0) {
                Throw();
                // label LABEL_317:
                v356 = NativeSupport.exceptionOccurred();
                // goto LABEL_364;
            }
            v602 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_317;
            v356 = NativeSupport.raw(a1);
            // label LABEL_364:
            v339 = env;
            if ((NativeSupport.raw(a1, v356, NumberFormatException.class)) != 0) {
                // goto LABEL_366;
            }
            // goto LABEL_658;
            // goto LABEL_512;
            // label LABEL_363:
            v356 = NativeSupport.raw(a1);
            // goto LABEL_364;
            // goto LABEL_362;
            v407 = NativeSupport.raw(a1);
            // label LABEL_615:
            if ((v407 instanceof NumberFormatException) != 0) {
                // goto LABEL_367;
            }
            // goto LABEL_617;
        }
        if ((v356 instanceof NumberFormatException) == 0) {
            // goto LABEL_658;
        }
        // label LABEL_366:
        // label LABEL_367:
        if (((int)(NativeSupport.raw(89835, v729))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_384;
            }
            if (lookup == 0) {
                // goto LABEL_384;
            }
            v424 = Object.lookup();
            // goto LABEL_384;
            v410 = env;
            if (Class.class == 0) {
                // goto LABEL_419;
            }
            v431 = NativeSupport.raw(a1, 3, Class.class, 0);
            v410 = env;
            // label LABEL_419:
            v425 = NativeSupport.raw(a1);
            // goto LABEL_420;
            NativeSupport.raw(a1, v431, 2, v434);
            if (methodType == 0) {
                // goto LABEL_384;
            }
            v438 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            // goto LABEL_384;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_384;
            }
            v440 = env;
            if (self.findStatic == 0) {
                v425 = NativeSupport.raw(a1);
                // goto LABEL_420;
            }
            v720 = NativeSupport.raw(a1, "c");
            v424.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            v445 = env;
            v446 = NativeSupport.raw(a1, 3, Class.class, 0, v720, v438, MethodHandles.Lookup.class);
            v445 = env;
            NativeSupport.raw(a1, v446, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_418;
            }
            v451 = env;
            if (Long.TYPE == 0) {
                v464 = NativeSupport.raw(a1);
                // label LABEL_556:
                if ((v464 instanceof NumberFormatException) != 0) {
                    // label LABEL_423:
                    if (((int)(NativeSupport.raw(89837, v729))) != 0) {
                        // goto LABEL_424;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v480 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v482 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v482[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v482[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v482[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v489 = MethodType.methodType();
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
                    v480.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v494 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v494[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v494[1] = Long.TYPE;
                    v494[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v503 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v505 = new Object[3];
                    v505[0] = v480;
                    v505[1] = "K";
                    v505[2] = v503;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v729 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v729 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v511 = NewGlobalRef(v729);
                    // goto LABEL_656;
                }
                // label LABEL_617:
                Throw(v464);
                // goto LABEL_4;
            }
            v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v446[1] = v453;
            v446[2] = Long.TYPE;
            // label LABEL_418:
            // goto LABEL_556;
            v445 = env;
            v458 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
            v458[0] = v424;
            v458[1] = "K";
            v458[2] = v456;
            v729 = InternalUtil.invokeMethodHandle();
            v729 = InternalUtil.spreadOf();
            v670 = NewGlobalRef(v729);
            v729 = sub_46EF4360ED20(a1, 89835, v670);
            // goto LABEL_368;
            // goto LABEL_418;
            v464 = NativeSupport.raw(a1);
            // goto LABEL_556;
            // goto LABEL_551;
        }
        // label LABEL_368:
        v410 = env;
        if (Object.class == 0) {
            // goto LABEL_419;
        }
        v411 = NativeSupport.raw(a1, 3, Object.class, 0);
        v411[0] = v464;
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_384;
        }
        v417 = Long.valueOf();
        v411[1] = v417;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v418 = Long.valueOf();
        v411[2] = v418;
        // label LABEL_384:
        v425 = NativeSupport.exceptionOccurred();
        // goto LABEL_420;
        if (v464 != 0) {
            Throw();
            // goto LABEL_384;
        }
        v604 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_384;
        v425 = NativeSupport.raw(a1);
        // label LABEL_420:
        v339 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_512;
        }
        if ((NativeSupport.raw(a1, v425, NumberFormatException.class)) != 0) {
            // goto LABEL_423;
        }
        // label LABEL_658:
        Throw(v425);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef373d1d90  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void t(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x7, ExceptionCheck x276, ExceptionClear x37, ExceptionOccurred x86, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x63, IsInstanceOf x39, NewGlobalRef x27, NewObjectArray x107, NewStringUTF x54, SetObjectArrayElement x307, Throw x13, ThrowNew x12
        return;
    }

    // native EA: 0x46ef373e2aa0  (([Ljava/lang/Object;)Ljava/util/Set;)
    // lift confidence: low
    private static Set R(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x4, ExceptionCheck x162, ExceptionClear x6, ExceptionOccurred x13, GetArrayLength x1, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x31, IsInstanceOf x7, IsSameObject x1, NewGlobalRef x15, NewObjectArray x59, NewStringUTF x30, PopLocalFrame x2, SetObjectArrayElement x173, Throw x3, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef373ebc50  (([Ljava/lang/Object;)Ljava/util/Set;)
    // lift confidence: low
    private static Set h(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x3, CallObjectMethodA x2, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x193, ExceptionClear x6, ExceptionOccurred x11, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x8, IsSameObject x1, NewGlobalRef x17, NewObjectArray x77, NewStringUTF x37, PopLocalFrame x2, SetObjectArrayElement x210
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef373f6880  ((JLa/CND;)Z)
    // lift confidence: low
    private static boolean lambda$getAllBlocks$0(long arg0, CND arg1) {
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v27;
            long v29;
            long v36;
            long v38;
            long v42;
            long v46;
            long v49;
            long v52;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v72;
            long v76;
            long v77;
            long v81;
            long v83;
            long v90;
            long v95;
            long v98;
            long v106;
            long v108;
            long v114;
            byte v115;
            long v117;
            long v121;
            long v122;

        if (((int)(NativeSupport.raw(89927, v121))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v27 = Object.lookup();
        // goto LABEL_19;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v29 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
        v10 = env;
        if (String.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v29, 1, String.class);
        v10 = env;
        if (MethodType.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v29, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v36 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v38 = env;
        v117 = NativeSupport.raw(a1, "c");
        v122 = v27.findStatic();
        // goto LABEL_19;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v42 = NativeSupport.raw(a1, 2, Class.class, 0, v117, v36);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v46 = env;
        if (Long.TYPE == 0) {
            // label LABEL_92:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v42[0] = v49;
        v42[1] = Long.TYPE;
        // label LABEL_19:
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_45;
        v10 = env;
        if (Object.class == 0) {
            // label LABEL_44:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v54 = NativeSupport.raw(a1, 3, Object.class, 0, v42);
        v54[0] = v27;
        v54[1] = "\u00ef";
        v54[2] = v52;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v121 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v121 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v60 = NewGlobalRef(v121);
        v121 = sub_46EF4360ED20(a1, 89927, v60);
        // label LABEL_5:
        v10 = env;
        v11 = NativeSupport.raw(a1, 2, Object.class, 0);
        v17 = Long.valueOf();
        v11[0] = v17;
        v18 = Long.valueOf();
        v11[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            v25 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v115 = NativeSupport.raw(a1);
        v46 = env;
        if (v115 == 0) {
            NativeSupport.raw(a1, arg1, v22);
            return false;
        }
        // goto LABEL_92;
        // goto LABEL_19;
        // goto LABEL_44;
        v25 = NativeSupport.raw(a1);
        // label LABEL_45:
        v63 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1, v25, NumberFormatException.class)) == 0) {
            // label LABEL_60:
            v77 = env;
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(89930, v121))) == 0) {
            v81 = Object.lookup();
            return false;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            return false;
            v81.findStatic();
            return false;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v81;
            v108[1] = "K";
            v108[2] = v106;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 89930, v114);
        }
        v65 = new Object[3];
        v65[0] = v25;
        v71 = Long.valueOf();
        v65[1] = v71;
        v72 = Long.valueOf();
        v65[2] = v72;
        v76 = InternalUtil.invokeSpread();
        if (v76 != 0) {
            v77 = env;
            // label LABEL_61:
            NativeSupport.raw(a1, v76);
            return false;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef373f7ae0  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef373f7af0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef373f8280  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4B01;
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
        if (CFi.class == 0) {
            // goto LABEL_186;
        }
        if (CFi.c == 0) {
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
        if (CFi.c == 0) {
            // goto LABEL_183;
        }
        v129 = CFi.c.get(v9);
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
        if (CFi.class == 0) {
            // goto LABEL_23;
        }
        if (CFi.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CFi.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CFi.class, CFi.d);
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
        if (((int)(NativeSupport.raw(89943, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 89943, v84);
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
        if (((int)(NativeSupport.raw(89948, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 89948, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CFi.class, CFi.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CFi.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CFi.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(89955, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 89955, v112);
                                    }
                                    if (CFi.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CFi.b[0].getBytes(v106);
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
                                    v129 = CFi.a(v129);
                                    if (CFi.c == 0) {
                                        break;
                                    }
                                    v129 = CFi.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(89951, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x460043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 89951, v58);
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

    // native EA: 0x46ef373f9f90  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef373fa060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CFi.a(v67);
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

    // native EA: 0x46ef373faba0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CFi.class == 0) {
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
        if (CFi.class == 0) {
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
        if (((int)(NativeSupport.raw(89956, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x460043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 89956, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(89957, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 89957, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(89958, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 89958, v82);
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
            super.<init>(v89, CFi.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef373fbd60  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7151;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFi.h == 0) {
            // goto LABEL_206;
        }
        v158 = CFi.h.get(v9);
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
        if (CFi.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFi.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFi.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFi.e, v40, 2);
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
        if (CFi.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFi.i.get(v158);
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
            if (((int)(NativeSupport.raw(89959, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 89959, v119);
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
            if (((int)(NativeSupport.raw(89961, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 89961, v125);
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
                        if (((int)(NativeSupport.raw(89964, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 89964, v155);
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
            if (CFi.class == 0) {
                // goto LABEL_185;
            }
            if (CFi.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFi.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFi.class, CFi.i);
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
        if (CFi.h == 0) {
            // goto LABEL_206;
        }
        v158 = CFi.h.putIfAbsent(v9);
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

    // native EA: 0x46ef373fe050  ((IJIIJ)I)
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

    // native EA: 0x46ef373fe120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CFi.b(v73);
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

    // native EA: 0x46ef373fed20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFi.class == 0) {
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
        if (((int)(NativeSupport.raw(89960, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 89960, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(89962, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 89962, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(89963, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 89963, v86);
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

    // native EA: 0x46ef373fff90  ((JJ)I)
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
        if (CFi.class == 0) {
            // goto LABEL_138;
        }
        if (CFi.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFi.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFi.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFi.l[0] != 0) {
            // goto LABEL_7;
        }
        if (CFi.class == 0) {
            // goto LABEL_138;
        }
        if (CFi.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFi.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFi.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFi.j[0] != 0) && ((CFi.j[0] instanceof String) != 0)) {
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
                    v62 = ((-61) + ((v5 >> 35) & 0x7F)) + ((((-61) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CFi.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFi.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFi.j[0].toCharArray();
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
                        if (CFi.class == 0) {
                            break;
                        }
                        if (CFi.l == 0) {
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
                        if (CFi.l == 0) {
                            // goto LABEL_135;
                        }
                        CFi.l[(int)v6] = v50;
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

    // native EA: 0x46ef37400e50  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x382, GetStaticObjectField x11, NewGlobalRef x183, NewString x183, SetObjectArrayElement x188, ThrowNew x6
        return;
    }

    // native EA: 0x46ef37413960  ((JJ)Ljava/lang/Class;)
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

        v53 = CFi.a(arg0);
        v54 = v53;
        if (CFi.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFi.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFi.j[0] == 0) || (v15 = CFi.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFi.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFi.class == 0) {
            // goto LABEL_41;
        }
        if (CFi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFi.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFi.class, CFi.l);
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
        if (CFi.class == 0) {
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
        if (CFi.class == 0) {
            // goto LABEL_41;
        }
        if (CFi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFi.class, CFi.j);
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

    // native EA: 0x46ef37414140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef374145c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFi.a(arg0);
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
                if (CFi.class == 0) {
                    // goto LABEL_4;
                }
                if (CFi.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFi.b(v30);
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

    // native EA: 0x46ef374149a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFi.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFi.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFi.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFi.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.j[0] != 0) {
            v16 = CFi.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFi.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFi.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFi.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFi.l[0] != 0) {
                        v150 = CFi.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFi.l[0] != 0) {
                            v150 = CFi.l[0].substring(v151);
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
                            if (CFi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFi.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFi.b(v150);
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
                            if (CFi.l[0] != 0) {
                                v150 = CFi.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFi.l[0] != 0) {
                                    v150 = CFi.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFi.l[0] != 0) {
                                        v150 = CFi.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFi.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFi.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFi.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFi.j == 0) {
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
                                                if (CFi.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFi.j[(int)v151] = v124;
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
                                                        if (CFi.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFi.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFi.b(v150);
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
                                            if (CFi.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFi.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(89973, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 89973, v94);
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
                                                if (((int)(NativeSupport.raw(89976, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 89976, v148);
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
                                            if (CFi.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFi.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFi.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFi.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFi.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFi.b(&0xB2262928A1D60);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFi.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFi.class == 0) {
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
        v108 = CFi.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFi.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFi.j[0].getKey();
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

    // native EA: 0x46ef37416980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37417100  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFi.a(arg0);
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
                if (CFi.class == 0) {
                    // goto LABEL_4;
                }
                if (CFi.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFi.b(v37);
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

    // native EA: 0x46ef37417560  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFi.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFi.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFi.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFi.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFi.j[0] == 0) || (v16 = CFi.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFi.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFi.j[0] != 0) {
                v315 = CFi.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.l.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFi.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
                if (CFi.class == 0) {
                    // goto LABEL_4;
                }
                if (CFi.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFi.b(v315);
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
        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFi.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFi.a(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(89996, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 89996, v105);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CFi.b(&0xB2262928A1D60);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.l[0].getInterfaces();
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
                            if (CFi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFi.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFi.b(v315);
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
                        if (CFi.j == 0) {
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
                        if (CFi.j == 0) {
                            // goto LABEL_289;
                        }
                        CFi.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(90001, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 90001, v172);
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
                        if (((int)(NativeSupport.raw(90006, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 90006, v197);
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
                        if (CFi.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFi.j[0].getName();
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
                        if (CFi.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFi.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.l[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.l[0][0];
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
                                if (((int)(NativeSupport.raw(90012, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 90012, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.l[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.l[0].toString();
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
                        if (CFi.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFi.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFi.b(&0xB2262928A1D60);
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
            if (CFi.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3741aa80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 194)) > 0x2E) || (, !(_bittest64(&0x601000000001, (int)(v139 + 62))))) {
            if (CFi.class == 0) {
                // goto LABEL_18;
            }
            if (CFi.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (CFi.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, CFi.class, CFi.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (CFi.j == 0) {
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
            v139 = NativeSupport.raw(a1, CFi.class, CFi.j);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (CFi.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, CFi.class, CFi.a, arg4);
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
                                if (v139 == 75) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 120) {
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
        if (CFi.class == 0) {
            // goto LABEL_18;
        }
        if (CFi.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CFi.class, CFi.c, arg4);
        v20 = env;
        if (CFi.j == 0) {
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
        v139 = NativeSupport.raw(a1, CFi.class, CFi.j);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (CFi.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, CFi.class, CFi.a, arg4);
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
                            case 230:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 239:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 240:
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
        if (((int)(NativeSupport.raw(90016, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 90016, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(90018, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 90018, v111);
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
        if (((int)(NativeSupport.raw(90021, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 90021, v114);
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

    // native EA: 0x46ef3741c890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFi.a(arg0);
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

    // native EA: 0x46ef3741cf10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFi.class == 0) {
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
        if (CFi.class == 0) {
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
        if (((int)(NativeSupport.raw(90025, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 90025, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(90027, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 90027, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(90029, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 90029, v79);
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
            super.<init>(v86, CFi.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3741e0d0  (()V)
    // lift confidence: low
    private static void _86e4f6bc995f6d61531191a309dd60bf() {
            long v14;
            long v15;
            long v26;
            long v31;
            long v35;
            long v36;
            long v40;
            long v43;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            long v64;
            long v71;
            long v72;
            long v74;
            int v76;
            int v79;
            int v81;
            int v82;
            int v86;
            long v87;
            int v91;
            long v96;
            long v97;
            long v98;
            long v100;
            long v102;
            long v104;
            long v109;
            long v110;
            int v111;
            int v114;
            long v115;
            int v116;
            int v119;
            int v122;
            int v123;
            long v124;
            long v126;
            int v127;
            long v128;
            int v132;
            int v133;
            long v139;
            long v146;
            long v151;
            long v152;
            long v154;
            long v158;
            long v159;
            long v160;
            long v162;
            long v166;
            long v170;
            int v171;
            int v172;
            long v179;
            long v193;
            long v198;
            long v200;
            long v201;
            long v203;
            int v204;
            int v212;
            long v215;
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
            long v237;
            long v238;
            long v256;
            long v259;
            long v262;
            long v265;
            long v271;
            int v272;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            int v288;
            long v299;
            int v300;
            int v307;
            int v308;
            long v309;
            long v311;
            long v313;
            long v314;
            long v316;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v334;
            int v340;
            long v350;
            long v356;
            long v358;
            long v364;
            long v370;
            long v378;
            long v380;
            long v386;
            long v388;
            long v393;
            long v394;
            long v397;
            long v399;
            long v401;
            long v407;
            long v413;
            long v421;
            long v423;
            long v427;
            long v429;
            long v434;
            long v435;
            long v438;
            long v440;
            long v442;
            long v448;
            long v454;
            long v462;
            long v464;
            long v468;
            long v470;
            long v475;
            long v476;
            long v480;
            long v491;
            long v498;
            long v503;
            int v507;
            long v514;
            long v516;
            long v523;
            long v528;
            long v536;
            long v538;
            long v544;
            long v546;
            long v551;
            long v552;
            long v556;
            long v562;
            long v570;
            long v585;
            long v588;
            long v590;
            long v591;
            long v592;
            long v593;
            long v594;
            long v596;
            long v597;
            int v598;
            long v599;
            long v613;
            long v614;
            long v615;
            long v616;
            long v617;
            long v618;
            long v619;
            long v620;
            long v621;
            long v622;
            long v623;
            int v624;
            int v625;
            long v631;
            long v656;
            long v657;
            long v658;
            long v693;
            int v694;
            long v696;
            int v697;
            Object[] v698 = new Object[2];
            Object[] v700 = new Object[2];
            Object[] v702 = new Object[2];
            Object[] v704 = new Object[4];
            Object[] v706 = new Object[4];
            Object[] v707 = new Object[8];
            Object[] v709 = new Object[6];
            Object[] v710 = new Object[12];
            Object[] v711 = new Object[29];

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
            // goto LABEL_568;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ki == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        CFi.a = odd.Ki(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CFi.a ^ 0x69C5D364E260;
        v15 = CFi.a ^ 0x62A3602814B3;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CFi.j == 0) {
            // goto LABEL_4;
        }
        CFi.j = new Object[(int)183];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (CFi.l == 0) {
            // goto LABEL_4;
        }
        CFi.l = new String[(int)183];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFi.a == 0) {
            // goto LABEL_4;
        }
        CFi.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_568;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFi.class == 0) {
            // goto LABEL_4;
        }
        if (CFi.d == 0) {
            // goto LABEL_4;
        }
        CFi.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(90067, v623))) != 0) {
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
            v623 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v623);
            v31 = sub_46EF4360ED20(env, 90067, v49);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(90069, v622))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v622 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v622);
            v36 = sub_46EF4360ED20(env, 90069, v52);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v594 = HIBYTE(CFi.a);
            v591 = SHIBYTE(CFi.a);
            v585 = (int)(SHIBYTE(CFi.a));
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_360:
                // goto LABEL_569;
            }
            v656 = CFi.a ^ 0x738CB35A06E;
            v625 = HIWORD(CFi.a);
            v624 = v15 >> 16;
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v585);
            while (1) {
                v56 = ((long)(v14 << 8)) >> 56;
                v585 = (int)(((int)(v56 >>> 32)) >>> 32);
                v585 = (byte)v56;
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_360;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v585);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v696 = Cipher.getInstance(v31);
                    v697 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v697;
                }
                v43 = 8 + 8;
                if (8 == 56) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v64 = new IvParameterSpec();
                    if (v64 != 0) {
                        if (v64 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v696 == 0) {
                            break;
                        }
                        v696.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v64);
                        v588 = new String[(int)9];
                        if (((int)(NativeSupport.raw(90071, v621))) != 0) {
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
                            v72 = NativeSupport.newString(stack);
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v621 = v72.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v74 = NewGlobalRef(v621);
                            v71 = sub_46EF4360ED20(env, 90071, v74);
                        }
                        v76 = sub_46EF4360F510(env, v71);
                        // label LABEL_94:
                        v588 = 0;
                        v593 = 0;
                        v86 = (-1) + 1;
                        v87 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                        v87 = (16 + (-1)) + 1;
                        if (v71 == 0) {
                            break;
                        }
                        while (1) {
                            v590 = v588;
                            v593 = v76;
                            v599 = 16;
                            v96 = v71.substring((-1) + 1, v87);
                            if (((int)(NativeSupport.raw(90078, v619))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v98 = NativeSupport.newString(stack);
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v619 = v98.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v100 = NewGlobalRef(v619);
                                v97 = sub_46EF4360ED20(env, 90078, v100);
                            }
                            if (String.class == 0) {
                                break;
                            }
                            if (self.getBytes == 0) {
                                break;
                            }
                            if (v96 == 0) {
                                // goto LABEL_568;
                            }
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v102 = v96.getBytes(v97);
                            if (Cipher.class == 0) {
                                break;
                            }
                            if (self.doFinal == 0) {
                                break;
                            }
                            if (v35 == 0) {
                                // goto LABEL_568;
                            }
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v104 = v35.doFinal(v102);
                            if (CFi.class == 0) {
                                break;
                            }
                            if (CFi.a == 0) {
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
                            if ((CFi.a(v35.doFinal(v102))) == 0) {
                                // goto LABEL_568;
                            }
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v110 = CFi.a(v35.doFinal(v102)).intern();
                            if (((int)v590) >= 0xFF) {
                                v109 = -1;
                            } else {
                                v111 = v590 + 1;
                            }
                            v596 = v111;
                            if (((int)v109) != 0) {
                                if (v588 == 0) {
                                    // goto LABEL_568;
                                }
                                v588[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v114 = v86 + v599;
                                if ((v86 + ((int)v599)) < ((int)v593)) {
                                    v599 = v86 + v599;
                                    if (v71 == 0) {
                                        // goto LABEL_568;
                                    }
                                    v132 = v593 + 1;
                                    v133 = v71.charAt(v114);
                                    v79 = v596 + 1;
                                    v81 = v71.charAt(v114);
                                    v82 = v593 + 1;
                                    if (((int)v596) == 255) {
                                    }
                                    // goto LABEL_94;
                                    // goto LABEL_4;
                                }
                                if (((int)(NativeSupport.raw(90075, v620))) != 0) {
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
                                    v124 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v620 = v124.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v126 = NewGlobalRef(v620);
                                    v115 = sub_46EF4360ED20(env, 90075, v126);
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v122 = sub_46EF4360F510(env, v115);
                            } else {
                                if (v588 == 0) {
                                    // goto LABEL_568;
                                }
                                v588[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v116 = v86 + v599;
                                if ((v86 + ((int)v599)) >= ((int)v593)) {
                                    if (CFi.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CFi.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    CFi.b = v588;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v139 = new ConcurrentHashMap();
                                    if (v139 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v139 == 0) {
                                        // goto LABEL_568;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (CFi.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CFi.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    CFi.c = v139;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (HashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v146 = new HashMap();
                                    if (v146 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v146 == 0) {
                                        // goto LABEL_568;
                                    }
                                    super.<init>(13);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (CFi.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (CFi.i == 0) {
                                        // goto LABEL_4;
                                    }
                                    CFi.i = v146;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(90080, v618))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v618 = v152.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v154 = NewGlobalRef(v618);
                                        v151 = sub_46EF4360ED20(env, 90080, v154);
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
                                    v158 = Cipher.getInstance(v151);
                                    if (((int)(NativeSupport.raw(90082, v617))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v160 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v617 = v160.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v162 = NewGlobalRef(v617);
                                        v159 = sub_46EF4360ED20(env, 90082, v162);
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
                                    v166 = new byte[8];
                                    if (v166 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v585 = __PAIR64__((int)(v594 >>> 32), v591);
                                    if ((((int)0) >= v166.length) || (((int)0) < 0)) {
                                        // goto LABEL_360;
                                    }
                                    NativeSupport.setByteArrayRegion(v166, (int)0, 1, v585);
                                    while (1) {
                                        v590 = 1;
                                        v179 = ((long)(v14 << 8)) >> 56;
                                        v585 = (int)(((int)(v179 >>> 32)) >>> 32);
                                        v585 = (byte)v179;
                                        if (v166 == 0) {
                                            // goto LABEL_568;
                                        }
                                        if ((((int)1) >= v166.length) || (((int)1) < 0)) {
                                            // goto LABEL_360;
                                        }
                                        NativeSupport.setByteArrayRegion(v166, (int)1, 1, v585);
                                        if (v596 >= 0xFF) {
                                            v693 = Cipher.getInstance(v151);
                                            v694 = SecretKeyFactory.getInstance(v159);
                                            SecretKeyFactory.getInstance(v159) = v694;
                                        } else {
                                            ++v172;
                                        }
                                        v171 = v590 + 1;
                                        v170 = 8 + 8;
                                        v594 = 0;
                                        if (v170 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v166 == 0) {
                                                // goto LABEL_568;
                                            }
                                            super.<init>(v166);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v159)) == 0) {
                                                // goto LABEL_568;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v193 = new IvParameterSpec();
                                            if (v193 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v193 == 0) {
                                                // goto LABEL_568;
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
                                            if (v693 == 0) {
                                                // goto LABEL_568;
                                            }
                                            v693.init(2, SecretKeyFactory.getInstance(v159).generateSecret(v166), v193);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v198 = new long[8];
                                            if (v198 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90084, v616))) != 0) {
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
                                                v201 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v616 = v201.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v203 = NewGlobalRef(v616);
                                                v200 = sub_46EF4360ED20(env, 90084, v203);
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v204 = sub_46EF4360F510(env, v200);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // label LABEL_234:
                                            v588 = v204;
                                            v599 = v594;
                                            v594 = 8;
                                            if (self.substring == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v200 == 0) {
                                                // goto LABEL_568;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90086, v615))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v216 = NativeSupport.newString(stack);
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v615 = v216.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v218 = NewGlobalRef(v615);
                                                v215 = sub_46EF4360ED20(env, 90086, v218);
                                            }
                                            if (self.getBytes == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((v200.substring(0, 8)) != 0) {
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v220 = v200.substring(0, 8).getBytes(v215);
                                                if (v220 != 0) {
                                                    if ((((int)0) < v220.length) && (((int)0) >= 0)) {
                                                        v222 = GetPrimitiveArrayCritical(v220, 0);
                                                        ReleasePrimitiveArrayCritical(v220, v222, 2);
                                                        if ((((int)1) < v220.length) && (((int)1) >= 0)) {
                                                            v224 = GetPrimitiveArrayCritical(v220, 0);
                                                            ReleasePrimitiveArrayCritical(v220, v224, 2);
                                                            if ((((int)2) < v220.length) && (((int)2) >= 0)) {
                                                                v226 = GetPrimitiveArrayCritical(v220, 0);
                                                                ReleasePrimitiveArrayCritical(v220, v226, 2);
                                                                if ((((int)3) < v220.length) && (((int)3) >= 0)) {
                                                                    v228 = GetPrimitiveArrayCritical(v220, 0);
                                                                    ReleasePrimitiveArrayCritical(v220, v228, 2);
                                                                    if ((((int)4) < v220.length) && (((int)4) >= 0)) {
                                                                        v230 = GetPrimitiveArrayCritical(v220, 0);
                                                                        ReleasePrimitiveArrayCritical(v220, v230, 2);
                                                                        if ((((int)5) < v220.length) && (((int)5) >= 0)) {
                                                                            v232 = GetPrimitiveArrayCritical(v220, 0);
                                                                            ReleasePrimitiveArrayCritical(v220, v232, 2);
                                                                            if ((((int)6) < v220.length) && (((int)6) >= 0)) {
                                                                                v234 = GetPrimitiveArrayCritical(v220, 0);
                                                                                ReleasePrimitiveArrayCritical(v220, v234, 2);
                                                                                if ((((int)7) < v220.length) && (((int)7) >= 0)) {
                                                                                    v236 = GetPrimitiveArrayCritical(v220, 0);
                                                                                    ReleasePrimitiveArrayCritical(v220, v236, 2);
                                                                                    v237 = LOBYTE(*(v236 + ((int)7)));
                                                                                    v238 = new byte[8];
                                                                                    if (v238 == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v598 = 0 + 1;
                                                                                    while (1) {
                                                                                        v594 = v594;
                                                                                        v588 = v588;
                                                                                        v585 = (int)(SHIBYTE(v237));
                                                                                        if (((int)0) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)0, 1, v585);
                                                                                        v585 = (int)(SBYTE6(v237));
                                                                                        if (((int)1) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)1, 1, v585);
                                                                                        v585 = (int)(SBYTE5(v237));
                                                                                        if (((int)2) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)2, 1, v585);
                                                                                        v256 = (int)(v237 >>> 32);
                                                                                        v256 = SBYTE4(v237);
                                                                                        if (((int)3) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)3, 1, v256);
                                                                                        v259 = v237 >> 24;
                                                                                        v259 = SBYTE3(v237);
                                                                                        if (((int)4) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)4, 1, v259);
                                                                                        v262 = v237 >> 16;
                                                                                        v262 = SBYTE2(v237);
                                                                                        if (((int)5) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)5, 1, v262);
                                                                                        v265 = v237 >> 8;
                                                                                        v265 = SBYTE1(v237);
                                                                                        if (((int)6) >= v238.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)6, 1, v265);
                                                                                        v585 = (int)(((int)(v237 >>> 32)) >>> 32);
                                                                                        v585 = (byte)v237;
                                                                                        if ((((int)7) >= v238.length) || (((int)7) < 0)) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v238, (int)7, 1, v585);
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v158 == 0) {
                                                                                            // goto LABEL_568;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v271 = v158.doFinal(v238);
                                                                                        if ((v158.doFinal(v238)) == 0) {
                                                                                            // goto LABEL_568;
                                                                                        }
                                                                                        v272 = v158.doFinal(v238).length;
                                                                                        if (((int)0) >= v272) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v273 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v273, 2);
                                                                                        if (((int)1) >= v271.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v275 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v275, 2);
                                                                                        if (((int)2) >= v271.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v277 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v277, 2);
                                                                                        if (((int)3) >= v271.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v279 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v279, 2);
                                                                                        if (((int)4) >= v271.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v281 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v281, 2);
                                                                                        if (((int)5) >= v271.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v283, 2);
                                                                                        if (((int)6) >= v271.length) {
                                                                                            break;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v285, 2);
                                                                                        if ((((int)7) >= v271.length) || (((int)7) < 0)) {
                                                                                            break;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v271, 0);
                                                                                        ReleasePrimitiveArrayCritical(v271, v287, 2);
                                                                                        if (v599 >= 0xFF) {
                                                                                        } else {
                                                                                            v288 = v599 + 1;
                                                                                        }
                                                                                        v597 = v288;
                                                                                        if (((int)(LOBYTE(*(v236 + ((int)7))))) != 0) {
                                                                                            if (v198 == 0) {
                                                                                                // goto LABEL_568;
                                                                                            }
                                                                                            if ((((int)0) >= v198.length) || (((int)0) < 0)) {
                                                                                                // goto LABEL_360;
                                                                                            }
                                                                                            v658 = LOBYTE(*(v236 + ((int)7)));
                                                                                            SetLongArrayRegion(v198, (int)0, 1, v658);
                                                                                            if (((int)v594) < ((int)v588)) {
                                                                                                if (((int)v597) == 255) {
                                                                                                } else {
                                                                                                    v340 = v597 + 1;
                                                                                                }
                                                                                                v212 = v594 + 8;
                                                                                                v594 = v340;
                                                                                                // goto LABEL_234;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(90088, v614))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v309 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v614 = v309.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v311 = NewGlobalRef(v614);
                                                                                                v299 = sub_46EF4360ED20(env, 90088, v311);
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v307 = sub_46EF4360F510(env, v299);
                                                                                        } else {
                                                                                            if ((sub_46EF4360F510(env, v299)) == 0) {
                                                                                                // goto LABEL_568;
                                                                                            }
                                                                                            v300 = sub_46EF4360F510(env, v299).length;
                                                                                            if ((((int)v299) >= v300) || (((int)v299) < 0)) {
                                                                                                // goto LABEL_360;
                                                                                            }
                                                                                            v657 = v594 + 8;
                                                                                            SetLongArrayRegion(v198, (int)v299, 1, v657);
                                                                                            if (((int)v594) >= ((int)v588)) {
                                                                                                CFi.e = v198;
                                                                                                v350 = new ConcurrentHashMap();
                                                                                                if (v350 != 0) {
                                                                                                    if (v350 == 0) {
                                                                                                        // goto LABEL_568;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    CFi.h = v350;
                                                                                                    if (((int)(NativeSupport.raw(90094, v592))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v356 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v358 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v358[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v358[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v358[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v364 = MethodType.methodType();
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
                                                                                                        v594 = v356.findStatic();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v370 = new Class[2];
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v370[0] = Long.TYPE;
                                                                                                        v370[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v378 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v380 = new Object[3];
                                                                                                        v380[0] = v356;
                                                                                                        v380[1] = "\u00ef";
                                                                                                        v380[2] = v378;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v386 = NewGlobalRef(v592);
                                                                                                        v592 = sub_46EF4360ED20(env, 90094, v386);
                                                                                                    }
                                                                                                    v388 = new Object[2];
                                                                                                    v393 = Long.valueOf();
                                                                                                    v388[0] = v393;
                                                                                                    v394 = Long.valueOf();
                                                                                                    v388[1] = v394;
                                                                                                    v397 = InternalUtil.invokeSpread();
                                                                                                    if (((int)(NativeSupport.raw(90095, v592))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v399 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v401 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v401[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v401[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v401[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v407 = MethodType.methodType();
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
                                                                                                        v591 = v399.findStatic();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v413 = new Class[2];
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v413[0] = Long.TYPE;
                                                                                                        v413[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v421 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v423 = new Object[3];
                                                                                                        v423[0] = v399;
                                                                                                        v423[1] = "\u00ef";
                                                                                                        v423[2] = v421;
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v427 = NewGlobalRef(v592);
                                                                                                        v592 = sub_46EF4360ED20(env, 90095, v427);
                                                                                                    }
                                                                                                    v429 = new Object[2];
                                                                                                    v434 = Long.valueOf();
                                                                                                    v429[0] = v434;
                                                                                                    v435 = Long.valueOf();
                                                                                                    v429[1] = v435;
                                                                                                    v438 = InternalUtil.invokeSpread();
                                                                                                    if (((int)(NativeSupport.raw(90097, v592))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v440 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v442 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v442[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v442[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v442[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v448 = MethodType.methodType();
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
                                                                                                        v591 = v440.findStatic();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v454 = new Class[2];
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v454[0] = Long.TYPE;
                                                                                                        v454[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v462 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v464 = new Object[3];
                                                                                                        v464[0] = v440;
                                                                                                        v464[1] = "\u00ef";
                                                                                                        v464[2] = v462;
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v468 = NewGlobalRef(v592);
                                                                                                        v592 = sub_46EF4360ED20(env, 90097, v468);
                                                                                                    }
                                                                                                    v470 = new Object[2];
                                                                                                    v475 = Long.valueOf();
                                                                                                    v470[0] = v475;
                                                                                                    v476 = Long.valueOf();
                                                                                                    v470[1] = v476;
                                                                                                    v480 = InternalUtil.invokeSpread();
                                                                                                    CFi.k = Set.of(v397, v438, v480);
                                                                                                    v491 = Long.valueOf(v656);
                                                                                                    v656[0] = /*value unresolved*/ null;
                                                                                                    CFi.Z = CFi.R(v656);
                                                                                                    v498 = (int)v15;
                                                                                                    v503 = Integer.valueOf(v498);
                                                                                                    if (((int)v15) == 0) {
                                                                                                        // goto LABEL_568;
                                                                                                    }
        // [invalid target] (int)v15[0] = /*value unresolved*/ null;
                                                                                                    if (v624 == 0) {
                                                                                                        // goto LABEL_568;
                                                                                                    }
                                                                                                    v624[0] = /*value unresolved*/ null;
                                                                                                    v507 = Integer.valueOf(v625);
                                                                                                    if (v625 == 0) {
                                                                                                        // goto LABEL_568;
                                                                                                    }
                                                                                                    v625[0] = /*value unresolved*/ null;
                                                                                                    CFi.X = CFi.h(v625);
                                                                                                    if (((int)(NativeSupport.raw(90100, v592))) == 0) {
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
                                                                                                        v528 = new Class[2];
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v528[0] = Long.TYPE;
                                                                                                        v528[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v536 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v538 = new Object[3];
                                                                                                        v538[0] = v514;
                                                                                                        v538[1] = "\u00ef";
                                                                                                        v538[2] = v536;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v592 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v544 = NewGlobalRef(v592);
                                                                                                        v592 = sub_46EF4360ED20(env, 90100, v544);
                                                                                                    }
                                                                                                    v546 = new Object[2];
                                                                                                    v551 = Long.valueOf();
                                                                                                    v546[0] = v551;
                                                                                                    v552 = Long.valueOf();
                                                                                                    v546[1] = v552;
                                                                                                    v556 = InternalUtil.invokeSpread();
                                                                                                    CFi.g = v556;
                                                                                                    v562 = new ConcurrentHashMap();
                                                                                                    if (v562 != 0) {
                                                                                                        if (v562 == 0) {
                                                                                                            // goto LABEL_568;
                                                                                                        }
                                                                                                        super.<init>();
                                                                                                        CFi.v = v562;
                                                                                                        v570 = new ConcurrentHashMap();
                                                                                                        if (v570 != 0) {
                                                                                                            super.<init>();
                                                                                                            CFi.f = v570;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)v35) == 255) {
                                                                                            } else {
                                                                                                v308 = v35 + 1;
                                                                                            }
                                                                                        }
                                                                                        v597 = v308;
                                                                                        v588 = InternalUtil.class;
                                                                                        v599 = MethodType.methodType + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v200 == 0) {
                                                                                            // goto LABEL_568;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(90090, v613))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v314 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v613 = v314.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v316 = NewGlobalRef(v613);
                                                                                            v313 = sub_46EF4360ED20(env, 90090, v316);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if ((v200.substring(MethodType.methodType, MethodType.methodType + 8)) == 0) {
                                                                                            // goto LABEL_568;
                                                                                        }
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v220 = v200.substring(MethodType.methodType, MethodType.methodType + 8).getBytes(v313);
                                                                                        if (v220 == 0) {
                                                                                            // goto LABEL_568;
                                                                                        }
                                                                                        if (((int)0) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)0) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v319 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v319, 2);
                                                                                        if (((int)1) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)1) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v321 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v321, 2);
                                                                                        if (((int)2) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)2) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v323 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v323, 2);
                                                                                        if (((int)3) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)3) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v325 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v325, 2);
                                                                                        if (((int)4) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)4) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v327, 2);
                                                                                        if (((int)5) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)5) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v329, 2);
                                                                                        if (((int)6) >= v220.length) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        if (((int)6) < 0) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v331, 2);
                                                                                        if ((((int)7) >= v220.length) || (((int)7) < 0)) {
                                                                                            // goto LABEL_360;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v220, 0);
                                                                                        ReleasePrimitiveArrayCritical(v220, v333, 2);
        // [invalid target] (int)((LOWORD(*(v331 + ((int)6)))) << 8) = (LOBYTE(*(v333 + ((int)7)))) | ((int)((int)((LOWORD(*(v331 + ((int)6)))) << 8)));
                                                                                        v334 = (int)((LOWORD(*(v331 + ((int)6)))) << 8);
                                                                                        ++v598;
                                                                                        v631 = new byte[8];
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
                                                    // goto LABEL_360;
                                                }
                                            }
                                            // goto LABEL_568;
                                        }
                                    }
                                }
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.charAt == 0) {
                                    // goto LABEL_4;
                                }
                                if (v71 == 0) {
                                    // goto LABEL_568;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v119 = v71.charAt(v116);
                                if (((int)v591) == 255) {
                                } else {
                                    v123 = v591 + 1;
                                }
                            }
                            v588 = v123;
                            v127 = v198 + 1;
                            v128 = (int)(((int)(v127 >>> 32)) >>> 32);
                            v128 = v119 + v127;
                            if (v71 == 0) {
                                // goto LABEL_568;
                            }
                            v91 = v598 + 1;
                            continue;
                            // goto LABEL_4;
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_568:
            // label LABEL_569:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
