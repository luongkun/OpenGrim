package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJL
public class CJL extends Enum {

    private static CJL[] V; // [La/CJL;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef376189b0  (()[La/CJL;)
    // lift confidence: medium
    public static CJL[] values() {
            long v7;

        if (CJL.V == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CJL.V.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef37618860  ((Ljava/lang/String;)La/CJL;)
    // lift confidence: high
    public static CJL valueOf(String arg0) {
        if ((CJL.class != 0) && ((Enum.valueOf(CJL.class, arg0) instanceof CJL) == 0)) {
        }
            return null;
    }

    public CJL(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37618b70  ((La/pD;)La/C0E;)
    // lift confidence: low
    public static C0E e(pD arg0) {
        // assembly fallback; JNI calls observed: AllocObject x4, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x6, CallStaticVoidMethodA x1, CallVoidMethodA x9, ExceptionCheck x300, ExceptionClear x156, ExceptionOccurred x159, GetStaticLongField x1, GetStaticObjectField x62, IsInstanceOf x157, NewGlobalRef x27, NewObjectArray x110, NewStringUTF x54, PopLocalFrame x2, SetObjectArrayElement x297, Throw x5, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3762d5b0  ((La/CJQ;)La/pD;)
    // lift confidence: low
    public static pD z(CJQ arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x2, CallStaticIntMethodA x1, CallStaticObjectMethodA x13, ExceptionCheck x211, ExceptionClear x330, ExceptionOccurred x362, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x455, NewGlobalRef x17, NewObjectArray x75, NewStringUTF x34, SetObjectArrayElement x208, Throw x9, ThrowNew x22
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef376415e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void S(Object[] arg0) {
            byte v14;
            long v21;
            long v23;
            long v27;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v53;
            long v57;
            long v61;
            long v65;
            long v68;
            long v74;
            long v81;
            long v84;
            long v93;
            long v95;
            long v99;
            long v101;
            long v106;
            long v107;
            long v111;
            long v117;
            long v119;
            long v126;
            long v131;
            long v141;
            long v143;
            long v149;
            long v151;
            long v155;
            long v159;
            long v162;
            long v164;
            long v166;
            long v173;
            long v178;
            long v187;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v205;
            long v210;
            long v212;
            long v219;
            long v224;
            long v234;
            long v236;
            long v242;
            long v244;
            long v246;
            long v252;
            long v260;
            long v263;
            long v272;
            long v274;
            long v278;
            long v280;
            long v282;
            long v285;
            long v290;
            long v296;
            long v306;
            long v308;
            long v314;
            long v327;
            long v328;
            long v329;
            long v331;
            long v332;
            long v335;

        v332 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof C0E) == 0) {
            // goto LABEL_196;
        }
        v332 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof m) == 0) {
            // label LABEL_196:
            // label LABEL_197:
            // label LABEL_5:
            return;
        }
        v332 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v14 = arg0[0] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_197;
        }
        if (arg0[0] != 0) {
            v331 = arg0[0].longValue();
            v331 = (int)(((int)(v331 >>> 32)) >>> 32);
            v21 = CJL.a ^ v331;
            v331 = 21353;
            v332 = v21 ^ 0x3F9FFD1E1BD330C;
            if (((int)(NativeSupport.raw(89069, v327))) == 0) {
                v210 = Object.lookup();
                return;
                v212 = new Class[3];
                v212[0] = MethodHandles.Lookup.class;
                v212[1] = String.class;
                v212[2] = MethodType.class;
                v219 = MethodType.methodType();
                v328 = v210.findStatic();
                return;
                v224 = new Class[2];
                v224[0] = Integer.TYPE;
                v224[1] = Long.TYPE;
                v234 = MethodType.methodType();
                v236 = new Object[3];
                v236[0] = v210;
                v236[1] = "o";
                v236[2] = v234;
                v327 = InternalUtil.invokeMethodHandle();
                v327 = InternalUtil.spreadOf();
                v242 = NewGlobalRef(v327);
                v327 = sub_46EF4360ED20(a1, 89069, v242);
            }
            v23 = new Object[2];
            v27 = Integer.valueOf();
            v23[0] = v27;
            v31 = Long.valueOf();
            v23[1] = v31;
            v35 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(89070, v327))) == 0) {
                v244 = Object.lookup();
                return;
                v246 = new Class[3];
                v246[0] = MethodHandles.Lookup.class;
                v246[1] = String.class;
                v246[2] = MethodType.class;
                v252 = MethodType.methodType();
                return;
                v244.findStatic();
                v260 = new Class[3];
                v263 = env;
                NativeSupport.raw(a1, v260, 0, Object.class);
                v260[1] = Long.TYPE;
                v260[2] = Long.TYPE;
                v272 = MethodType.methodType();
                v274 = new Object[3];
                v274[0] = v244;
                v274[1] = "\u00a2";
                v274[2] = v272;
                v327 = InternalUtil.invokeMethodHandle();
                v327 = InternalUtil.spreadOf();
                v278 = NewGlobalRef(v327);
                v327 = sub_46EF4360ED20(a1, 89070, v278);
            }
            v37 = new Object[3];
            v37[0] = arg0[2];
            v42 = Long.valueOf();
            v37[1] = v42;
            v43 = Long.valueOf();
            v37[2] = v43;
            v47 = InternalUtil.invokeSpread();
            v332 = (int)(v47.booleanValue());
            v332 = Boolean.valueOf(v332);
            if (arg0[1] != 0) {
                arg0[1].z(v35);
                v331 = 9823;
                v332 = v21 ^ 0xE1721C7FB6A4631;
                if (((int)(NativeSupport.raw(89071, v327))) == 0) {
                    v280 = Object.lookup();
                    return;
                    v282 = new Class[3];
                    v285 = env;
                    NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
                    v282[1] = String.class;
                    v282[2] = MethodType.class;
                    v290 = MethodType.methodType();
                    v329 = v280.findStatic();
                    return;
                    v296 = new Class[2];
                    v296[0] = Integer.TYPE;
                    v296[1] = Long.TYPE;
                    v306 = MethodType.methodType();
                    v308 = new Object[3];
                    v308[0] = v280;
                    v308[1] = "o";
                    v308[2] = v306;
                    v327 = InternalUtil.invokeMethodHandle();
                    v327 = InternalUtil.spreadOf();
                    v314 = NewGlobalRef(v327);
                    v327 = sub_46EF4360ED20(a1, 89071, v314);
                }
                v53 = new Object[2];
                v57 = Integer.valueOf();
                v53[0] = v57;
                v61 = Long.valueOf();
                v53[1] = v61;
                v65 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(89081, v327))) == 0) {
                    v328 = Object.lookup();
                    v68 = new Class[3];
                    v68[0] = MethodHandles.Lookup.class;
                    v68[1] = String.class;
                    v68[2] = MethodType.class;
                    v74 = MethodType.methodType();
                    v329 = v328.findStatic();
                    v81 = new Class[3];
                    v84 = env;
                    NativeSupport.raw(a1, v81, 0, Object.class);
                    v81[1] = Long.TYPE;
                    v81[2] = Long.TYPE;
                    v93 = MethodType.methodType();
                    v95 = new Object[3];
                    v95[0] = v328;
                    v95[1] = "\u00a2";
                    v95[2] = v93;
                    v327 = InternalUtil.invokeMethodHandle();
                    v327 = InternalUtil.spreadOf();
                    v99 = NewGlobalRef(v327);
                    v327 = sub_46EF4360ED20(a1, 89081, v99);
                }
                v101 = new Object[3];
                v101[0] = arg0[2];
                v106 = Long.valueOf();
                v101[1] = v106;
                v107 = Long.valueOf();
                v101[2] = v107;
                v111 = InternalUtil.invokeSpread();
                v332 = v111.doubleValue();
                v332 = Double.valueOf(v332);
                if (arg0[1] != 0) {
                    arg0[1].n(v65);
                    v331 = 4713;
                    v332 = v21 ^ 0xABA148C3F4BF200;
                    if (((int)(NativeSupport.raw(89082, v327))) == 0) {
                        v117 = Object.lookup();
                        return;
                        v119 = new Class[3];
                        v119[0] = MethodHandles.Lookup.class;
                        v119[1] = String.class;
                        v119[2] = MethodType.class;
                        v126 = MethodType.methodType();
                        return;
                        v328 = v117.findStatic();
                        return;
                        v131 = new Class[2];
                        v131[0] = Integer.TYPE;
                        v131[1] = Long.TYPE;
                        v141 = MethodType.methodType();
                        v143 = new Object[3];
                        v143[0] = v117;
                        v143[1] = "o";
                        v143[2] = v141;
                        v327 = InternalUtil.invokeMethodHandle();
                        v327 = InternalUtil.spreadOf();
                        v149 = NewGlobalRef(v327);
                        v327 = sub_46EF4360ED20(a1, 89082, v149);
                    }
                    v151 = new Object[2];
                    v155 = Integer.valueOf();
                    v151[0] = v155;
                    v159 = Long.valueOf();
                    v151[1] = v159;
                    v162 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(89084, v327))) == 0) {
                        v164 = Object.lookup();
                        return;
                        v166 = new Class[3];
                        v166[0] = MethodHandles.Lookup.class;
                        v166[1] = String.class;
                        v166[2] = MethodType.class;
                        v173 = MethodType.methodType();
                        return;
                        v335 = v164.findStatic();
                        return;
                        v178 = new Class[3];
                        v178[0] = Object.class;
                        v178[1] = Long.TYPE;
                        v178[2] = Long.TYPE;
                        v187 = MethodType.methodType();
                        v189 = new Object[3];
                        v189[0] = v164;
                        v189[1] = "\u00a2";
                        v189[2] = v187;
                        v327 = InternalUtil.invokeMethodHandle();
                        v327 = InternalUtil.spreadOf();
                        v193 = NewGlobalRef(v327);
                        v327 = sub_46EF4360ED20(a1, 89084, v193);
                    }
                    v195 = new Object[3];
                    v195[0] = arg0[2];
                    v200 = Long.valueOf();
                    v195[1] = v200;
                    v201 = Long.valueOf();
                    v195[2] = v201;
                    v205 = InternalUtil.invokeSpread();
                    if (v205 != 0) {
                        v332 = v205.name();
                        if (arg0[1] != 0) {
                            arg0[1].R(v162);
                            return;
                        }
                    }
                }
            }
        }
    }

    // native EA: 0x46ef37645260  (([Ljava/lang/Object;)La/m;)
    // lift confidence: low
    private static m o(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v25;
            long v29;
            long v33;
            long v37;
            long v46;
            long v51;
            long v55;
            long v59;
            long v63;
            long v72;
            long v76;
            long v78;
            long v84;
            long v91;
            long v101;
            long v103;
            long v109;
            long v111;
            long v115;
            long v119;
            long v123;
            long v128;
            long v137;
            long v139;
            long v146;
            long v151;
            long v160;
            long v162;
            long v168;
            long v170;
            long v175;
            long v176;
            long v180;
            long v186;
            long v188;
            long v194;
            long v199;
            long v210;
            long v212;
            long v218;
            long v221;
            long v224;
            long v229;
            long v241;
            long v243;
            long v249;
            long v260;
            long v262;
            long v264;
            long v265;
            long v266;
            long v267;

        if (arg0 == 0) {
            // label LABEL_164:
            // goto LABEL_165;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_165;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_169:
            // label LABEL_165:
            // goto LABEL_166;
        }
        if (arg0[1] == 0) {
            // goto LABEL_164;
        }
        v262 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_164;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // goto LABEL_169;
        }
        v21 = CJL.a ^ v262;
        v262 = v21 ^ 0x6878C8F5584C;
        v23 = new m();
        if (v23 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(89088, v260))) == 0) {
            v186 = Object.lookup();
            return null;
            v188 = new Class[3];
            v188[0] = MethodHandles.Lookup.class;
            v188[1] = String.class;
            v188[2] = MethodType.class;
            v194 = MethodType.methodType();
            return null;
            v266 = v186.findStatic();
            return null;
            v199 = new Class[2];
            v199[0] = Integer.TYPE;
            v199[1] = Long.TYPE;
            v210 = MethodType.methodType();
            v212 = new Object[3];
            v212[0] = v186;
            v212[1] = "o";
            v212[2] = v210;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 89088, v218);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        return null;
        if (v37 == 0) {
            // goto LABEL_164;
        }
        v37[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_164;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v46 = Long.valueOf(v21 ^ 0x4B7C595EFA64);
        // [invalid target] v21 ^ 0x4B7C595EFA64[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(89089, v260))) == 0) {
            v264 = Object.lookup();
            v221 = new Class[3];
            v224 = env;
            NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
            v221[1] = String.class;
            v221[2] = MethodType.class;
            v229 = MethodType.methodType();
            v265 = v264.findStatic();
            return null;
            v267 = new Class[2];
            v267[0] = Integer.TYPE;
            v267[1] = Long.TYPE;
            v241 = MethodType.methodType();
            v243 = new Object[3];
            v243[0] = v264;
            v243[1] = "o";
            v243[2] = v241;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 89089, v249);
        }
        v51 = new Object[2];
        v55 = Integer.valueOf();
        v51[0] = v55;
        v59 = Long.valueOf();
        v51[1] = v59;
        v63 = InternalUtil.invokeSpread();
        if (v63 == 0) {
            // goto LABEL_164;
        }
        v63[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_164;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v72 = Long.valueOf(v21 ^ 0x6878C8F5584C);
        // [invalid target] v21 ^ 0x6878C8F5584C[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(89090, v260))) == 0) {
            v76 = Object.lookup();
            return null;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v84 = MethodType.methodType();
            v264 = v76.findStatic();
            return null;
            v91 = new Class[2];
            v91[0] = Integer.TYPE;
            v91[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v76;
            v103[1] = "o";
            v103[2] = v101;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 89090, v109);
        }
        v111 = new Object[2];
        v115 = Integer.valueOf();
        v111[0] = v115;
        v119 = Long.valueOf();
        v111[1] = v119;
        v123 = InternalUtil.invokeSpread();
        v128 = Long.valueOf(v21 ^ 0x6E602714841A);
        // [invalid target] v21 ^ 0x6E602714841A[0] = /*value unresolved*/ null;
        if (v123 == 0) {
            // goto LABEL_228;
        }
        v123[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_228;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(89091, v260))) == 0) {
            v137 = Object.lookup();
            return null;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v146 = MethodType.methodType();
            v137.findStatic();
            return null;
            v151 = new Class[3];
            v151[0] = Object.class;
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v137;
            v162[1] = aWd;
            v162[2] = v160;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 89091, v168);
        }
        v170 = new Object[3];
        v170[0] = CJL.L(arg0[0]);
        v175 = Long.valueOf();
        v170[1] = v175;
        v176 = Long.valueOf();
        v170[2] = v176;
        v180 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            super.<init>(CJL.Y(v21 ^ 0x4B7C595EFA64), CJL.X(v21 ^ 0x6878C8F5584C), v180);
            return null;
        }
        // label LABEL_228:
        // label LABEL_166:
    }

    // native EA: 0x46ef37648270  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List S(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v30;
            long v34;
            long v38;
            long v42;
            long v50;
            int v55;
            int v60;
            long v62;
            long i;
            long v72;
            long v74;
            long v76;
            long v83;
            long v88;
            long v98;
            long v100;
            long v106;
            long v108;
            long v112;
            long v116;
            long v120;
            long v129;
            long v134;
            long v136;
            long v143;
            long v148;
            long v158;
            long v160;
            long v166;
            long v168;
            long v172;
            long v176;
            long v180;
            long v187;
            long v194;
            long v196;
            long v203;
            long v208;
            long v220;
            long v222;
            long v228;
            long v230;
            long v234;
            long v239;
            long v240;
            long v243;
            long v245;
            long v247;
            long v254;
            long v259;
            long v268;
            long v270;
            long v274;
            long v276;
            long v281;
            long v282;
            long v286;
            int v291;
            long v306;
            long v308;
            long v315;
            long v320;
            long v326;
            long v329;
            long v331;
            long v337;
            long v339;
            long v341;
            long v348;
            long v353;
            long v363;
            long v365;
            long v371;
            long v373;
            long v375;
            long v378;
            long v380;
            long v384;
            long v385;
            long v389;
            long v390;
            long v396;
            long v397;
            long v401;
            long v403;
            long v404;
            long v406;
            long v407;
            long v411;
            long v412;
            byte v413;
            long v415;
            long v422;
            long v424;
            long v428;
            long v433;
            long v435;
            long v438;
            long v440;
            long v446;
            long v448;
            long v450;
            long v455;
            long v456;
            long v460;
            long v463;
            long v465;
            long v472;
            long v477;
            long v486;
            long v488;
            long v494;
            long v500;
            long v501;
            long v505;
            long v507;
            long v513;
            long v514;
            long v517;
            long v519;
            long v520;
            long v527;
            long v529;
            long v533;
            long v538;
            long v540;
            long v543;
            long v545;
            long v551;
            long v553;
            long v559;
            long v560;
            long v564;
            byte v565;
            long v566;
            long v570;
            long v572;
            long v579;
            long v584;
            long v593;
            long v595;
            long v601;
            long v603;
            long v608;
            long v609;
            long v613;
            long v625;
            long v627;
            long v630;
            long v631;
            long v632;
            long v633;
            long v634;
            long v636;
            long v637;
            long v638;
            int v639;
            long v640;
            long v647;
            int v648;
            long v657;
            long v658;
            long v659;
            long v660;
            long v661;

        v633 = 0;
        if (arg0 == 0) {
            // goto LABEL_449;
        }
        if (arg0.length <= 0) {
            // label LABEL_292:
            // goto LABEL_450;
        }
        if (Long.class == 0) {
            // goto LABEL_452;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_294:
            // goto LABEL_450;
        }
        if (Long.class == 0) {
            // goto LABEL_452;
        }
        if (self.longValue == 0) {
            // goto LABEL_452;
        }
        if (arg0[0] == 0) {
            // label LABEL_449:
            // label LABEL_450:
            if (NullPointerException.class == 0) {
                // goto LABEL_452;
            }
            // goto LABEL_451;
        }
        v632 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (CJL.class == 0) {
            // goto LABEL_452;
        }
        if (CJL.a == 0) {
            // goto LABEL_452;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        v14 = CJL.a ^ v632;
        if (((int)(NativeSupport.raw(89092, v630))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            if (lookup == 0) {
                // goto LABEL_452;
            }
            v306 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            // goto LABEL_452;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v308 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            v308[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_452;
            }
            v308[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            v308[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_452;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            if (self.findStatic == 0) {
                // goto LABEL_452;
            }
            v637 = v306.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            // goto LABEL_452;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v320 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_452;
            }
            v326 = GetStaticObjectField(Long.class);
            v320[0] = v326;
            v320[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            v331 = new Object[3];
            v331[0] = v306;
            v331[1] = aWd;
            v331[2] = v329;
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_452;
            }
            v630 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_452;
            }
            v630 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            v337 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 89092, v337);
        }
        if (Object.class == 0) {
            // goto LABEL_452;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_452;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_452;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_452;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_452;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        v633 = 1;
        if ((((int)v633) >= arg0.length) || (((int)v633) < 0)) {
            // goto LABEL_292;
        }
        v632 = arg0[v633];
        if (C0E.class == 0) {
            // goto LABEL_452;
        }
        if ((v632 instanceof C0E) == 0) {
            // goto LABEL_294;
        }
        v633 = 8453;
        v634 = v14 ^ 0x24836A44437B3800;
        if (((int)(NativeSupport.raw(89093, v630))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            if (lookup == 0) {
                // goto LABEL_452;
            }
            v339 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            // goto LABEL_452;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v341 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            v341[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_452;
            }
            v341[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            v341[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_452;
            }
            v348 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            // goto LABEL_452;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            if (self.findStatic == 0) {
                // goto LABEL_452;
            }
            v637 = v339.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            // goto LABEL_452;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v353 = new Class[2];
            if (Integer.class == 0) {
                // goto LABEL_452;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_452;
            }
            v353[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_452;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_452;
            }
            v353[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            v365 = new Object[3];
            v365[0] = v339;
            v365[1] = "o";
            v365[2] = v363;
            if (InternalUtil.class == 0) {
                // goto LABEL_452;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_452;
            }
            v630 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_452;
            }
            v630 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            v371 = NewGlobalRef(v630);
            v630 = sub_46EF4360ED20(a1, 89093, v371);
        }
        if (Object.class == 0) {
            // goto LABEL_452;
        }
        v30 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_452;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_452;
        }
        v34 = Integer.valueOf();
        v30[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (Long.class == 0) {
            // goto LABEL_452;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_452;
        }
        v38 = Long.valueOf();
        v30[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_452;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_452;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (C0E.class == 0) {
            // goto LABEL_452;
        }
        if (self.k == 0) {
            // goto LABEL_452;
        }
        if (v632 == 0) {
            // goto LABEL_449;
        }
        v632 = v632.k(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (v26 != 0) {
            // goto LABEL_43;
        }
        if (v632 == 0) {
            // label LABEL_389:
            v406 = env;
            v407 = NativeSupport.raw(a1, IllegalArgumentException.class);
            if (v407 != 0) {
                if (v407 != 0) {
                    super.<init>(&0);
                    Throw(v407);
                } else {
                    v411 = env;
                    if (NullPointerException.class == 0) {
                        v412 = NativeSupport.raw(a1);
                        // label LABEL_404:
                        v380 = env;
                        // goto LABEL_406;
                        // label LABEL_397:
                        NativeSupport.raw(a1);
                        // goto LABEL_618;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v412 = NativeSupport.exceptionOccurred();
                // goto LABEL_404;
            }
            v373 = NativeSupport.exceptionOccurred();
            v380 = env;
            // goto LABEL_399;
            v373 = NativeSupport.raw(a1);
            // goto LABEL_396;
        }
        if (CJQ.class == 0) {
            v373 = NativeSupport.exceptionOccurred();
            v378 = env;
            if ((NativeSupport.raw(a1, v373, IllegalArgumentException.class)) != 0) {
                // goto LABEL_368;
            }
            v380 = env;
            // label LABEL_399:
            // goto LABEL_406;
            NativeSupport.raw(a1);
            // label LABEL_396:
            v380 = env;
            // goto LABEL_397;
        }
        if (self.G == 0) {
            // goto LABEL_365;
        }
        if (v407 == 0) {
            v384 = env;
            if (NullPointerException.class == 0) {
                v385 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_365:
            v385 = NativeSupport.exceptionOccurred();
            // label LABEL_366:
            v375 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_511;
            }
            if ((NativeSupport.raw(a1, v385, IllegalArgumentException.class)) != 0) {
                // goto LABEL_368;
            }
            v380 = env;
            // label LABEL_406:
            v413 = NativeSupport.raw(a1, v385, IllegalArgumentException.class);
            // label LABEL_436:
            if (v413 != 0) {
                // label LABEL_437:
                if (((int)(NativeSupport.raw(89100, v630))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    if (lookup == 0) {
                        // goto LABEL_452;
                    }
                    v463 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v465 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    v465[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_452;
                    }
                    v465[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v465[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_452;
                    }
                    v472 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_452;
                    }
                    v463.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v477 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v477[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v477[1] = Long.TYPE;
                    v477[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v486 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v488 = new Object[3];
                    v488[0] = v463;
                    v488[1] = aWd;
                    v488[2] = v486;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    v494 = NewGlobalRef(v630);
                    v630 = sub_46EF4360ED20(a1, 89100, v494);
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                v450 = new Object[3];
                v450[0] = v385;
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                v455 = Long.valueOf();
                v450[1] = v455;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                v456 = Long.valueOf();
                v450[2] = v456;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_452;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_452;
                }
                v460 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (v460 != 0) {
                    // label LABEL_448:
                    Throw();
                    // goto LABEL_452;
                }
                // goto LABEL_449;
            }
            // label LABEL_618:
            Throw(v385);
            // goto LABEL_452;
        }
        v631 = (int)(v460.G());
        if (NativeSupport.hasException()) {
            v373 = NativeSupport.exceptionOccurred();
            v375 = env;
            if ((NativeSupport.raw(a1, v373, IllegalArgumentException.class)) == 0) {
                if ((v373 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_618;
                }
                // goto LABEL_437;
            }
            // label LABEL_368:
            if (((int)(NativeSupport.raw(89097, v630))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_385;
                }
                if (lookup == 0) {
                    // goto LABEL_385;
                }
                v403 = Object.lookup();
                // goto LABEL_385;
                v389 = env;
                if (Class.class == 0) {
                    // goto LABEL_433;
                }
                v415 = NativeSupport.raw(a1, 3, Class.class, 0);
                v389 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_433;
                }
                NativeSupport.raw(a1, v415, 0, MethodHandles.Lookup.class);
                v389 = env;
                if (String.class == 0) {
                    // goto LABEL_433;
                }
                NativeSupport.raw(a1, v415, 1, String.class);
                v389 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_433;
                }
                NativeSupport.raw(a1, v415, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_385;
                }
                v422 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                // goto LABEL_385;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_385;
                }
                v424 = env;
                if (self.findStatic == 0) {
                    v404 = NativeSupport.raw(a1);
                    // goto LABEL_434;
                }
                v625 = NativeSupport.raw(a1, "c");
                v403.findStatic();
                // goto LABEL_385;
                v389 = env;
                if (Class.class == 0) {
                    // goto LABEL_433;
                }
                v428 = NativeSupport.raw(a1, 3, Class.class, 0, v625, v422, MethodHandles.Lookup.class);
                v389 = env;
                if (Object.class == 0) {
                    // goto LABEL_433;
                }
                NativeSupport.raw(a1, v428, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_385;
                }
                v433 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_507;
                }
                v435 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v428[1] = v435;
                v428[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_385;
                }
                v438 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                v389 = env;
                if (Object.class == 0) {
                    // label LABEL_433:
                    v404 = NativeSupport.raw(a1);
                    // goto LABEL_434;
                }
                v440 = NativeSupport.raw(a1, 3, Object.class, 0, v428);
                v440[0] = v403;
                v440[1] = aWd;
                v440[2] = v438;
                if (InternalUtil.class == 0) {
                    // goto LABEL_385;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_385;
                }
                v630 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_385;
                }
                v630 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_385;
                }
                v446 = NewGlobalRef(v630);
                v630 = sub_46EF4360ED20(a1, 89097, v446);
            }
            v389 = env;
            v390 = NativeSupport.raw(a1, 3, Object.class, 0);
            v390[0] = v373;
            if (Long.class == 0) {
                // goto LABEL_385;
            }
            if (Long.class == 0) {
                // goto LABEL_385;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_385;
            }
            v396 = Long.valueOf();
            v390[1] = v396;
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            v397 = Long.valueOf();
            v390[2] = v397;
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_385;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_385;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_385;
            }
            v401 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_385;
            }
            if (v401 != 0) {
                Throw();
                // label LABEL_385:
                v404 = NativeSupport.exceptionOccurred();
                // label LABEL_434:
                v448 = env;
                if (IllegalArgumentException.class == 0) {
                    // label LABEL_617:
                    NativeSupport.raw(a1);
                    // goto LABEL_618;
                }
                v413 = NativeSupport.raw(a1, v404, IllegalArgumentException.class);
                // goto LABEL_436;
            }
            v433 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_385;
            // label LABEL_507:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_434;
            // goto LABEL_433;
            // label LABEL_511:
            NativeSupport.raw(a1);
            // label LABEL_512:
            // goto LABEL_618;
        }
        if (((int)v401) == 0) {
            // goto LABEL_389;
        }
        // label LABEL_43:
        if (CJQ.class == 0) {
            // goto LABEL_452;
        }
        if (self.n == 0) {
            // goto LABEL_452;
        }
        if (v632 == 0) {
            // goto LABEL_614;
        }
        v631 = v632.n();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_452;
        }
        v50 = new ArrayList();
        if (v50 == 0) {
            // goto LABEL_452;
        }
        if (CJG.class == 0) {
            // goto LABEL_452;
        }
        if (self.G == 0) {
            // goto LABEL_452;
        }
        if (v631 == 0) {
            // goto LABEL_614;
        }
        v633 = v631.G();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (self. >= init>) {
            // goto LABEL_452;
        }
        if (v50 == 0) {
            // goto LABEL_614;
        }
        super.<init>(v633);
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (CJG.class == 0) {
            // goto LABEL_452;
        }
        if (self.iterator == 0) {
            // goto LABEL_452;
        }
        if (v631 == 0) {
            // goto LABEL_614;
        }
        v631 = v631.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        if (Iterator.class == 0) {
            // goto LABEL_452;
        }
        v659 = v14 ^ 0x15C73601049C;
        v661 = v14 ^ 0x7B53BEBFDF75;
        v55 = -(v14 != 1);
        if (v14 <= 0) {
        }
        v660 = v14 ^ 0x79199E7CDD97CB5D;
        v658 = v14 ^ 0x161C3E018F8ABFC0;
        while (2) {
            if (self.hasNext == 0) {
                // goto LABEL_452;
            }
            if (v631 == 0) {
                // label LABEL_614:
                // label LABEL_615:
                if (NullPointerException.class == 0) {
                    // goto LABEL_452;
                }
                // goto LABEL_451;
            }
            v631 = (int)(v631.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_452;
            }
            if (((int)v631) == 0) {
                // [for] for ( i = v637; ; i = v647 )       {         v631 = v62;         v633 = v638;         v632 = v648;         if ( v638 > 0 )         {           if ( v639 != 0 )             (*(NativeSupport.raw(__fastcall **)(__in
                if (v14 > 0) {
                    if (0 != 0) {
                        PopLocalFrame(v50);
                    }
                    return null;
                }
                if ((0 + 1) >= 0x100) {
                } else {
                    ++v60;
                }
                // label LABEL_77:
                if (CJQ.class == 0) {
                    // goto LABEL_452;
                }
                if ((v50 instanceof CJQ) == 0) {
                    // goto LABEL_615;
                }
                if (v26 == 0) {
                    if (CJQ.class == 0) {
                        // goto LABEL_496;
                    }
                    if (self.p == 0) {
                        // goto LABEL_496;
                    }
                    if (v50 == 0) {
                        v500 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_496:
                            v501 = NativeSupport.exceptionOccurred();
                        } else {
                            v501 = NativeSupport.raw(a1);
                        }
                        v375 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_511;
                        }
                        if ((NativeSupport.raw(a1, v501, IllegalArgumentException.class)) == 0) {
                            v380 = env;
                            // goto LABEL_565;
                        }
                        // label LABEL_519:
                        if (((int)(NativeSupport.raw(89103, v630))) != 0) {
                            // goto LABEL_548;
                        }
                        v517 = Object.lookup();
                        v519 = env;
                        if (Class.class == 0) {
                            // goto LABEL_567;
                        }
                        v520 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v519 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_567;
                        }
                        NativeSupport.raw(a1, v520, 0, MethodHandles.Lookup.class);
                        v519 = env;
                        if (String.class == 0) {
                            // goto LABEL_567;
                        }
                        NativeSupport.raw(a1, v520, 1, String.class);
                        v519 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_567;
                        }
                        NativeSupport.raw(a1, v520, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_570;
                        }
                        v527 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_570;
                        }
                        // goto LABEL_570;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_570;
                        }
                        v529 = env;
                        if (self.findStatic == 0) {
                            v566 = NativeSupport.raw(a1);
                            // goto LABEL_572;
                        }
                        v627 = NativeSupport.raw(a1, "c");
                        v517.findStatic();
                        // goto LABEL_570;
                        v519 = env;
                        if (Class.class == 0) {
                            // goto LABEL_567;
                        }
                        v533 = NativeSupport.raw(a1, 3, Class.class, 0, v627, v527, MethodHandles.Lookup.class);
                        v519 = env;
                        if (Object.class == 0) {
                            // goto LABEL_567;
                        }
                        NativeSupport.raw(a1, v533, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_570;
                        }
                        v538 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_571;
                        }
                        v540 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v533[1] = v540;
                        v533[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_570;
                        }
                        v543 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_570;
                        }
                        v519 = env;
                        if (Object.class == 0) {
                            // goto LABEL_567;
                        }
                        v545 = NativeSupport.raw(a1, 3, Object.class, 0, v533);
                        v545[0] = v517;
                        v545[1] = aWd;
                        v545[2] = v543;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_570;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_570;
                        }
                        v630 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_570;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_570;
                        }
                        v630 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_570;
                        }
                        v551 = NewGlobalRef(v630);
                        v630 = sub_46EF4360ED20(a1, 89103, v551);
                        // label LABEL_548:
                        v519 = env;
                        if (Object.class == 0) {
                            // label LABEL_567:
                            v566 = NativeSupport.raw(a1);
                            // goto LABEL_572;
                        }
                        v553 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v553[0] = v501;
                        v559 = Long.valueOf();
                        v553[1] = v559;
                        v560 = Long.valueOf();
                        v553[2] = v560;
                        v564 = InternalUtil.invokeSpread();
                        if (v564 != 0) {
                            Throw();
                            // goto LABEL_570;
                        }
                        v538 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_570;
                        // label LABEL_571:
                        v566 = NativeSupport.raw(a1);
                        // label LABEL_572:
                        v448 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_617;
                        }
                        v565 = NativeSupport.raw(a1, v566, IllegalArgumentException.class);
                        // label LABEL_574:
                        if (v565 == 0) {
                            // goto LABEL_618;
                        }
                        // label LABEL_575:
                        if (((int)(NativeSupport.raw(89124, v630))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_452;
                            }
                            if (lookup == 0) {
                                // goto LABEL_452;
                            }
                            v570 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_452;
                            }
                            // goto LABEL_452;
                            if (Class.class == 0) {
                                // goto LABEL_452;
                            }
                            v572 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_452;
                            }
                            v572[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_452;
                            }
                            v572[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_452;
                            }
                            v572[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_452;
                            }
                            v579 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_452;
                            }
                            // goto LABEL_452;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_452;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_452;
                            }
                            v570.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_452;
                            }
                            // goto LABEL_452;
                            if (Class.class == 0) {
                                // goto LABEL_452;
                            }
                            v584 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_452;
                            }
                            v584[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_452;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_452;
                            }
                            v584[1] = Long.TYPE;
                            v584[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_452;
                            }
                            v593 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_452;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_452;
                            }
                            v595 = new Object[3];
                            v595[0] = v570;
                            v595[1] = aWd;
                            v595[2] = v593;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_452;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_452;
                            }
                            v630 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_452;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_452;
                            }
                            v630 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_452;
                            }
                            v601 = NewGlobalRef(v630);
                            v630 = sub_46EF4360ED20(a1, 89124, v601);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_452;
                        }
                        v603 = new Object[3];
                        v603[0] = v566;
                        if (Long.class == 0) {
                            // goto LABEL_452;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_452;
                        }
                        v608 = Long.valueOf();
                        v603[1] = v608;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_452;
                        }
                        v609 = Long.valueOf();
                        v603[2] = v609;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_452;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_452;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_452;
                        }
                        v613 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_452;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_452;
                        }
                        if (v613 != 0) {
                            // goto LABEL_448;
                        }
                        // goto LABEL_614;
                        // label LABEL_570:
                        v566 = NativeSupport.exceptionOccurred();
                        // goto LABEL_572;
                    }
                    v631 = (int)(v613.p());
                    if (NativeSupport.hasException()) {
                        v373 = NativeSupport.exceptionOccurred();
                        v375 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_511;
                        }
                        if ((NativeSupport.raw(a1, v373, IllegalArgumentException.class)) != 0) {
                            // goto LABEL_519;
                        }
                        if ((v373 instanceof IllegalArgumentException) == 0) {
                            // goto LABEL_618;
                        }
                        // goto LABEL_575;
                    }
                    if (((int)v631) == 0) {
                        v505 = env;
                        if (IllegalArgumentException.class == 0) {
                            v373 = NativeSupport.raw(a1);
                            // goto LABEL_512;
                        }
                        v507 = NativeSupport.raw(a1, IllegalArgumentException.class);
                        if (v507 != 0) {
                            if (self. >= init>) {
                                // goto LABEL_517;
                            }
                            if (v507 != 0) {
                                super.<init>(&0);
                                Throw(v507);
                                // label LABEL_517:
                                v514 = NativeSupport.exceptionOccurred();
                            } else {
                                v513 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_517;
                                v514 = NativeSupport.raw(a1);
                            }
                            v380 = env;
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_397;
                            }
                        } else {
                            v373 = NativeSupport.exceptionOccurred();
                            v380 = env;
                        }
                        // label LABEL_565:
                        v565 = NativeSupport.raw(a1, v373, IllegalArgumentException.class);
                        // goto LABEL_574;
                    }
                }
                if (CJQ.class == 0) {
                    // goto LABEL_452;
                }
                if (self.e == 0) {
                    // goto LABEL_452;
                }
                if (v50 == 0) {
                    // goto LABEL_614;
                }
                v631 = v50.e();
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (b5.class == 0) {
                    // goto LABEL_452;
                }
                v72 = new b5();
                if (v72 == 0) {
                    // goto LABEL_452;
                }
                if (((int)(NativeSupport.raw(89126, v630))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    if (lookup == 0) {
                        // goto LABEL_452;
                    }
                    v74 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v76 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    v76[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_452;
                    }
                    v76[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v76[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_452;
                    }
                    v83 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_452;
                    }
                    v74.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v88 = new Class[2];
                    if (Integer.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v88[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v88[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v98 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v100 = new Object[3];
                    v100[0] = v74;
                    v100[1] = "o";
                    v100[2] = v98;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    v106 = NewGlobalRef(v630);
                    v630 = sub_46EF4360ED20(a1, 89126, v106);
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                v108 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_452;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_452;
                }
                v112 = Integer.valueOf();
                v108[0] = v112;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                v116 = Long.valueOf();
                v108[1] = v116;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_452;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_452;
                }
                v120 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                // goto LABEL_452;
                if (v120 == 0) {
                    // goto LABEL_614;
                }
                v120[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (v631 == 0) {
                    // goto LABEL_614;
                }
                v631[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                v129 = Long.valueOf(v661);
                v661[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (CJL.class == 0) {
                    // goto LABEL_452;
                }
                if (CJL.X == 0) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (((int)(NativeSupport.raw(89127, v630))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    if (lookup == 0) {
                        // goto LABEL_452;
                    }
                    v134 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v136 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    v136[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_452;
                    }
                    v136[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v136[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_452;
                    }
                    v143 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_452;
                    }
                    v134.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v148 = new Class[2];
                    if (Integer.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v148[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v148[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v158 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v160 = new Object[3];
                    v160[0] = v134;
                    v160[1] = "o";
                    v160[2] = v158;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    v166 = NewGlobalRef(v630);
                    v630 = sub_46EF4360ED20(a1, 89127, v166);
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                v168 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_452;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_452;
                }
                v172 = Integer.valueOf();
                v168[0] = v172;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                v176 = Long.valueOf();
                v168[1] = v176;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_452;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_452;
                }
                v180 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                // goto LABEL_452;
                v636 = 2;
                if (v180 == 0) {
                    // goto LABEL_484;
                }
                v180[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                v187 = Long.valueOf(v659);
                v659[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (v631 == 0) {
                    // goto LABEL_484;
                }
                v631[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (CJL.class == 0) {
                    // goto LABEL_452;
                }
                if (CJL.j == 0) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (((int)(NativeSupport.raw(89129, v630))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    if (lookup == 0) {
                        // goto LABEL_452;
                    }
                    v194 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v196 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    v196[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_452;
                    }
                    v196[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v196[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_452;
                    }
                    v203 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_452;
                    }
                    v640 = v194.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v208 = new Class[3];
                    if (Integer.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v208[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v208[1] = Long.TYPE;
                    v208[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v220 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v222 = new Object[3];
                    v222[0] = v194;
                    v222[1] = aWd;
                    v222[2] = v220;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    v228 = NewGlobalRef(v630);
                    v630 = sub_46EF4360ED20(a1, 89129, v228);
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                v230 = new Object[3];
                if (Integer.class == 0) {
                    // goto LABEL_452;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_452;
                }
                v234 = Integer.valueOf();
                v230[0] = v234;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                v239 = Long.valueOf();
                v230[1] = v239;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                v240 = Long.valueOf();
                v230[2] = v240;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_452;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_452;
                }
                v243 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (((int)(NativeSupport.raw(89130, v630))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    if (lookup == 0) {
                        // goto LABEL_452;
                    }
                    v245 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v247 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    v247[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_452;
                    }
                    v247[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v247[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_452;
                    }
                    v254 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_452;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_452;
                    }
                    v657 = v245.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_452;
                    if (Class.class == 0) {
                        // goto LABEL_452;
                    }
                    v259 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v259[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_452;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_452;
                    }
                    v259[1] = Long.TYPE;
                    v259[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_452;
                    }
                    v268 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_452;
                    }
                    v270 = new Object[3];
                    v270[0] = v245;
                    v270[1] = "\u00a2";
                    v270[2] = v268;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_452;
                    }
                    v630 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_452;
                    }
                    v274 = NewGlobalRef(v630);
                    v630 = sub_46EF4360ED20(a1, 89130, v274);
                }
                if (Object.class == 0) {
                    // goto LABEL_452;
                }
                v276 = new Object[3];
                v276[0] = v243;
                if (Long.class == 0) {
                    // goto LABEL_452;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_452;
                }
                v281 = Long.valueOf();
                v276[1] = v281;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                v282 = Long.valueOf();
                v276[2] = v282;
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_452;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_452;
                }
                v286 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (b5.class == 0) {
                    // goto LABEL_452;
                }
                if (self. >= init>) {
                    // goto LABEL_452;
                }
                if (v72 == 0) {
                    // goto LABEL_484;
                }
                super.<init>(CJL.X(v661), v286);
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (List.class == 0) {
                    // goto LABEL_452;
                }
                if (self.add == 0) {
                    // goto LABEL_452;
                }
                if (v50 == 0) {
                    // label LABEL_484:
                    // goto LABEL_451;
                    // goto LABEL_452;
                }
                v632 = v50.add(v72);
                if (NativeSupport.hasException()) {
                    // goto LABEL_452;
                }
                if (v26 == 0) {
                    break;
                }
                v291 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
                continue;
                // goto LABEL_452;
            }
            break;
        }
        if (v631 != 0) {
            v631 = v631.next();
            // goto LABEL_77;
            // goto LABEL_452;
        }
        // label LABEL_451:
        // label LABEL_452:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3764f7d0  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private static C0E y(Object[] arg0) {
            byte v10;
            long v21;
            long v24;
            long v27;
            long v31;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v57;
            long v61;
            long v64;
            long v66;
            long v73;
            long v78;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v107;
            long v115;
            long v124;
            long v126;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v156;
            long v158;
            long v164;
            long v168;
            long v172;
            long v174;
            long v176;
            long v182;
            long v191;
            long v200;
            long v202;
            long v206;
            long v208;
            long v213;
            long v214;
            long v218;
            long v224;
            long v226;
            long v233;
            long v238;
            long v248;
            long v250;
            long v256;
            long v258;
            long v262;
            long v266;
            long v269;
            long v271;
            long v273;
            long v279;
            long v287;
            long v296;
            long v298;
            long v302;
            long v304;
            long v309;
            long v310;
            long v314;
            long v320;
            long v322;
            long v329;
            long v334;
            long v344;
            long v346;
            long v352;
            long v354;
            long v358;
            long v362;
            long v365;
            long v367;
            long v369;
            long v375;
            long v383;
            long v392;
            long v394;
            long v398;
            long v400;
            long v405;
            long v406;
            long v410;
            long v416;
            long v418;
            long v425;
            long v430;
            long v440;
            long v442;
            long v448;
            long v450;
            long v454;
            long v458;
            long v461;
            long v463;
            long v465;
            long v471;
            long v479;
            long v488;
            long v490;
            long v494;
            long v496;
            long v501;
            long v502;
            long v506;
            long v512;
            long v514;
            long v521;
            long v526;
            long v536;
            long v538;
            long v544;
            long v546;
            long v550;
            long v554;
            long v557;
            long v559;
            long v561;
            long v567;
            long v575;
            long v584;
            long v586;
            long v590;
            long v592;
            long v597;
            long v598;
            long v602;
            long v626;
            long v627;
            long v629;
            long v630;
            long v633;
            long v636;

        v630 = 1;
        if (arg0 == 0) {
            // label LABEL_59:
            // goto LABEL_60;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_60;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_64:
            // label LABEL_60:
            // goto LABEL_61;
        }
        if (arg0[1] == 0) {
            // goto LABEL_59;
        }
        v629 = arg0[1].longValue();
        v630 = 0;
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if ((((int)v630) >= arg0.length) || (((int)v630) < 0)) {
            // goto LABEL_3;
        }
        v629 = arg0[v630];
        if ((v629 instanceof Gz) == 0) {
            // goto LABEL_64;
        }
        v21 = CJL.a ^ v629;
        v24 = new C0E();
        if (v24 == 0) {
            return null;
        }
        if (v24 == 0) {
            // goto LABEL_59;
        }
        super.<init>();
        v629 = 524;
        v630 = v21 ^ 0x38A3E2CDD16090D4;
        if (((int)(NativeSupport.raw(89095, v626))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            return null;
            v64.findStatic();
            return null;
            v78 = new Class[2];
            v78[0] = Integer.TYPE;
            v78[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v64;
            v90[1] = "o";
            v90[2] = v88;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89095, v96);
        }
        v27 = new Object[2];
        v31 = Integer.valueOf();
        v27[0] = v31;
        v35 = Long.valueOf();
        v27[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89096, v626))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v98.findStatic();
            v115 = new Class[3];
            v115[0] = Object.class;
            v115[1] = Long.TYPE;
            v115[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v98;
            v126[1] = "\u00a2";
            v126[2] = v124;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89096, v130);
        }
        v41 = new Object[3];
        v41[0] = v629;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v630 = v51.doubleValue();
        v630 = Double.valueOf(v630);
        if (v24 == 0) {
            // goto LABEL_59;
        }
        v24.n(v39);
        v629 = 7298;
        v630 = v21 ^ 0x671DC2E640B58E5F;
        if (((int)(NativeSupport.raw(89098, v626))) == 0) {
            v132 = Object.lookup();
            return null;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return null;
            v627 = v132.findStatic();
            return null;
            v146 = new Class[2];
            v146[0] = Integer.TYPE;
            v146[1] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v132;
            v158[1] = "o";
            v158[2] = v156;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89098, v164);
        }
        v57 = new Object[2];
        v61 = Integer.valueOf();
        v57[0] = v61;
        v168 = Long.valueOf();
        v57[1] = v168;
        v172 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89099, v626))) == 0) {
            v174 = Object.lookup();
            return null;
            v176 = new Class[3];
            v176[0] = MethodHandles.Lookup.class;
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v182 = MethodType.methodType();
            return null;
            v627 = v174.findStatic();
            v191 = new Class[3];
            v191[0] = Object.class;
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v174;
            v202[1] = "\u00a2";
            v202[2] = v200;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89099, v206);
        }
        v208 = new Object[3];
        v208[0] = v629;
        v213 = Long.valueOf();
        v208[1] = v213;
        v214 = Long.valueOf();
        v208[2] = v214;
        v218 = InternalUtil.invokeSpread();
        v630 = v218.doubleValue();
        v630 = Double.valueOf(v630);
        if (v24 == 0) {
            // goto LABEL_553;
        }
        v24.n(v172);
        v629 = 4787;
        v630 = v21 ^ 0x4D7B47EBD74C8067;
        if (((int)(NativeSupport.raw(89101, v626))) == 0) {
            v224 = Object.lookup();
            return null;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return null;
            v627 = v224.findStatic();
            return null;
            v238 = new Class[2];
            v238[0] = Integer.TYPE;
            v238[1] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v224;
            v250[1] = "o";
            v250[2] = v248;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89101, v256);
        }
        v258 = new Object[2];
        v262 = Integer.valueOf();
        v258[0] = v262;
        v266 = Long.valueOf();
        v258[1] = v266;
        v269 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89102, v626))) == 0) {
            v271 = Object.lookup();
            return null;
            v273 = new Class[3];
            v273[0] = MethodHandles.Lookup.class;
            v273[1] = String.class;
            v273[2] = MethodType.class;
            v279 = MethodType.methodType();
            return null;
            v636 = v271.findStatic();
            v287 = new Class[3];
            v287[0] = Object.class;
            v287[1] = Long.TYPE;
            v287[2] = Long.TYPE;
            v296 = MethodType.methodType();
            v298 = new Object[3];
            v298[0] = v271;
            v298[1] = "\u00a2";
            v298[2] = v296;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v302 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89102, v302);
        }
        v304 = new Object[3];
        v304[0] = v629;
        v309 = Long.valueOf();
        v304[1] = v309;
        v310 = Long.valueOf();
        v304[2] = v310;
        v314 = InternalUtil.invokeSpread();
        v630 = v314.doubleValue();
        v630 = Double.valueOf(v630);
        if (v24 == 0) {
            // label LABEL_553:
            // goto LABEL_61;
        }
        v24.n(v269);
        v629 = 18245;
        v630 = v21 ^ 0x6094156998A7D595;
        if (((int)(NativeSupport.raw(89104, v626))) == 0) {
            v320 = Object.lookup();
            return null;
            v322 = new Class[3];
            v322[0] = MethodHandles.Lookup.class;
            v322[1] = String.class;
            v322[2] = MethodType.class;
            v329 = MethodType.methodType();
            return null;
            v627 = v320.findStatic();
            return null;
            v334 = new Class[2];
            v334[0] = Integer.TYPE;
            v334[1] = Long.TYPE;
            v344 = MethodType.methodType();
            v346 = new Object[3];
            v346[0] = v320;
            v346[1] = "o";
            v346[2] = v344;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v352 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89104, v352);
        }
        v354 = new Object[2];
        v358 = Integer.valueOf();
        v354[0] = v358;
        v362 = Long.valueOf();
        v354[1] = v362;
        v365 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89105, v626))) == 0) {
            v367 = Object.lookup();
            return null;
            v369 = new Class[3];
            v369[0] = MethodHandles.Lookup.class;
            v369[1] = String.class;
            v369[2] = MethodType.class;
            v375 = MethodType.methodType();
            return null;
            v636 = v367.findStatic();
            v383 = new Class[3];
            v383[0] = Object.class;
            v383[1] = Long.TYPE;
            v383[2] = Long.TYPE;
            v392 = MethodType.methodType();
            v394 = new Object[3];
            v394[0] = v367;
            v394[1] = "\u00a2";
            v394[2] = v392;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89105, v398);
        }
        v400 = new Object[3];
        v400[0] = v629;
        v405 = Long.valueOf();
        v400[1] = v405;
        v406 = Long.valueOf();
        v400[2] = v406;
        v410 = InternalUtil.invokeSpread();
        v630 = v410.doubleValue();
        v630 = Double.valueOf(v630);
        if (v24 == 0) {
            // goto LABEL_555;
        }
        v24.n(v365);
        v629 = 22263;
        v630 = v21 ^ 0x723BCBCEAE7DC42B;
        if (((int)(NativeSupport.raw(89106, v626))) == 0) {
            v416 = Object.lookup();
            return null;
            v418 = new Class[3];
            v418[0] = MethodHandles.Lookup.class;
            v418[1] = String.class;
            v418[2] = MethodType.class;
            v425 = MethodType.methodType();
            return null;
            v627 = v416.findStatic();
            return null;
            v430 = new Class[2];
            v430[0] = Integer.TYPE;
            v430[1] = Long.TYPE;
            v440 = MethodType.methodType();
            v442 = new Object[3];
            v442[0] = v416;
            v442[1] = "o";
            v442[2] = v440;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v448 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89106, v448);
        }
        v450 = new Object[2];
        v454 = Integer.valueOf();
        v450[0] = v454;
        v458 = Long.valueOf();
        v450[1] = v458;
        v461 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89107, v626))) == 0) {
            v463 = Object.lookup();
            return null;
            v465 = new Class[3];
            v465[0] = MethodHandles.Lookup.class;
            v465[1] = String.class;
            v465[2] = MethodType.class;
            v471 = MethodType.methodType();
            return null;
            v636 = v463.findStatic();
            v479 = new Class[3];
            v479[0] = Object.class;
            v479[1] = Long.TYPE;
            v479[2] = Long.TYPE;
            v488 = MethodType.methodType();
            v490 = new Object[3];
            v490[0] = v463;
            v490[1] = "\u00a2";
            v490[2] = v488;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v494 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89107, v494);
        }
        v496 = new Object[3];
        v496[0] = v629;
        v501 = Long.valueOf();
        v496[1] = v501;
        v502 = Long.valueOf();
        v496[2] = v502;
        v506 = InternalUtil.invokeSpread();
        v630 = v506.doubleValue();
        v630 = Double.valueOf(v630);
        if (v24 == 0) {
            // label LABEL_555:
            // goto LABEL_61;
        }
        v24.n(v461);
        v629 = 3181;
        v630 = v21 ^ 0x12FBC755DE8A1EB7;
        if (((int)(NativeSupport.raw(89108, v626))) == 0) {
            v512 = Object.lookup();
            return null;
            v514 = new Class[3];
            v514[0] = MethodHandles.Lookup.class;
            v514[1] = String.class;
            v514[2] = MethodType.class;
            v521 = MethodType.methodType();
            return null;
            v627 = v512.findStatic();
            return null;
            v526 = new Class[2];
            v526[0] = Integer.TYPE;
            v526[1] = Long.TYPE;
            v536 = MethodType.methodType();
            v538 = new Object[3];
            v538[0] = v512;
            v538[1] = "o";
            v538[2] = v536;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v544 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89108, v544);
        }
        v546 = new Object[2];
        v550 = Integer.valueOf();
        v546[0] = v550;
        v554 = Long.valueOf();
        v546[1] = v554;
        v557 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(89109, v626))) == 0) {
            v559 = Object.lookup();
            return null;
            v561 = new Class[3];
            v561[0] = MethodHandles.Lookup.class;
            v561[1] = String.class;
            v561[2] = MethodType.class;
            v567 = MethodType.methodType();
            return null;
            v633 = v559.findStatic();
            v575 = new Class[3];
            v575[0] = Object.class;
            v575[1] = Long.TYPE;
            v575[2] = Long.TYPE;
            v584 = MethodType.methodType();
            v586 = new Object[3];
            v586[0] = v559;
            v586[1] = "\u00a2";
            v586[2] = v584;
            v626 = InternalUtil.invokeMethodHandle();
            v626 = InternalUtil.spreadOf();
            v590 = NewGlobalRef(v626);
            v626 = sub_46EF4360ED20(env, 89109, v590);
        }
        v592 = new Object[3];
        v592[0] = v629;
        v597 = Long.valueOf();
        v592[1] = v597;
        v598 = Long.valueOf();
        v592[2] = v598;
        v602 = InternalUtil.invokeSpread();
        v630 = v602.doubleValue();
        v630 = Double.valueOf(v630);
        if (v24 != 0) {
            v24.n(v557);
            return null;
        }
        // label LABEL_61:
    }

    // native EA: 0x46ef37656f80  (([Ljava/lang/Object;)La/Gz;)
    // lift confidence: low
    private static Gz r(Object[] arg0) {
            byte v12;
            long v19;
            long v20;
            long v22;
            byte v23;
            long v25;
            long v29;
            long v33;
            long v37;
            long v46;
            long v51;
            long v55;
            long v59;
            long v63;
            long v72;
            long v77;
            long v83;
            long v88;
            long v98;
            long v100;
            long v106;
            long v108;
            long v112;
            long v116;
            long v120;
            long v129;
            long v135;
            long v141;
            long v146;
            long v156;
            long v158;
            long v164;
            long v166;
            long v170;
            long v174;
            long v178;
            long v187;
            long v193;
            long v200;
            long v206;
            long v216;
            long v218;
            long v224;
            long v226;
            long v230;
            long v234;
            long v238;
            long v247;
            long v252;
            long v254;
            long v261;
            long v266;
            long v276;
            long v278;
            long v284;
            long v286;
            long v290;
            long v294;
            long v298;
            long v307;
            long v316;
            long v318;
            long v325;
            long v330;
            long v340;
            long v342;
            long v348;
            long v351;
            long v354;
            long v359;
            long v371;
            long v373;
            long v379;
            long v397;
            long v398;
            long v400;
            long v402;
            long v403;
            long v405;

        if (arg0 == 0) {
            // goto LABEL_286;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_287;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // label LABEL_8:
            // goto LABEL_287;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_286:
            // label LABEL_287:
            // goto LABEL_288;
        }
        v400 = arg0[1].longValue();
        v19 = CJL.a ^ v400;
        v20 = v19 ^ 0x461F14B9138C;
        v400 = v19 ^ 0x461F14B9138C;
        v22 = new Gz();
        if (v22 != 0) {
            v23 = NativeSupport.raw(89110, v397);
            if (v23 == 0) {
                v316 = Object.lookup();
                return null;
                v318 = new Class[3];
                v318[0] = MethodHandles.Lookup.class;
                v318[1] = String.class;
                v318[2] = MethodType.class;
                v325 = MethodType.methodType();
                return null;
                v398 = v316.findStatic();
                return null;
                v330 = new Class[2];
                v330[0] = Integer.TYPE;
                v330[1] = Long.TYPE;
                v340 = MethodType.methodType();
                v342 = new Object[3];
                v342[0] = v316;
                v342[1] = "o";
                v342[2] = v340;
                v397 = InternalUtil.invokeMethodHandle();
                v397 = InternalUtil.spreadOf();
                v348 = NewGlobalRef(v397);
                v397 = sub_46EF4360ED20(a1, 89110, v348);
            }
            v25 = new Object[2];
            v29 = Integer.valueOf();
            v25[0] = v29;
            v33 = Long.valueOf();
            v25[1] = v33;
            v37 = InternalUtil.invokeSpread();
            if (v37 == 0) {
                // goto LABEL_286;
            }
            v37[0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // goto LABEL_286;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v46 = Long.valueOf(v19 ^ 0x461F14B9138C);
        // [invalid target] v19 ^ 0x461F14B9138C[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(89111, v397))) == 0) {
                v398 = Object.lookup();
                v351 = new Class[3];
                v354 = env;
                NativeSupport.raw(a1, v351, 0, MethodHandles.Lookup.class);
                v351[1] = String.class;
                v351[2] = MethodType.class;
                v359 = MethodType.methodType();
                v403 = v398.findStatic();
                return null;
                v405 = new Class[2];
                v405[0] = Integer.TYPE;
                v405[1] = Long.TYPE;
                v371 = MethodType.methodType();
                v373 = new Object[3];
                v373[0] = v398;
                v373[1] = "o";
                v373[2] = v371;
                v397 = InternalUtil.invokeMethodHandle();
                v397 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v397);
                v397 = sub_46EF4360ED20(a1, 89111, v379);
            }
            v51 = new Object[2];
            v55 = Integer.valueOf();
            v51[0] = v55;
            v59 = Long.valueOf();
            v51[1] = v59;
            v63 = InternalUtil.invokeSpread();
            if (v63 == 0) {
                // goto LABEL_286;
            }
            v63[0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // goto LABEL_286;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v72 = Long.valueOf(v20);
            v20[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(89112, v397))) == 0) {
                v403 = Object.lookup();
                return null;
                v77 = new Class[3];
                v77[0] = MethodHandles.Lookup.class;
                v77[1] = String.class;
                v77[2] = MethodType.class;
                v83 = MethodType.methodType();
                v398 = v403.findStatic();
                return null;
                v88 = new Class[2];
                v88[0] = Integer.TYPE;
                v88[1] = Long.TYPE;
                v98 = MethodType.methodType();
                v100 = new Object[3];
                v100[0] = v403;
                v100[1] = "o";
                v100[2] = v98;
                v397 = InternalUtil.invokeMethodHandle();
                v397 = InternalUtil.spreadOf();
                v106 = NewGlobalRef(v397);
                v397 = sub_46EF4360ED20(a1, 89112, v106);
            }
            v108 = new Object[2];
            v112 = Integer.valueOf();
            v108[0] = v112;
            v116 = Long.valueOf();
            v108[1] = v116;
            v120 = InternalUtil.invokeSpread();
            if (v120 == 0) {
                // goto LABEL_348;
            }
            v120[0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // goto LABEL_348;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v129 = Long.valueOf(v20);
            v20[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(89113, v397))) == 0) {
                v398 = Object.lookup();
                return null;
                v135 = new Class[3];
                v135[0] = MethodHandles.Lookup.class;
                v135[1] = String.class;
                v135[2] = MethodType.class;
                v141 = MethodType.methodType();
                v398 = v398.findStatic();
                return null;
                v146 = new Class[2];
                v146[0] = Integer.TYPE;
                v146[1] = Long.TYPE;
                v156 = MethodType.methodType();
                v158 = new Object[3];
                v158[0] = v398;
                v158[1] = "o";
                v158[2] = v156;
                v397 = InternalUtil.invokeMethodHandle();
                v397 = InternalUtil.spreadOf();
                v164 = NewGlobalRef(v397);
                v397 = sub_46EF4360ED20(a1, 89113, v164);
            }
            v166 = new Object[2];
            v170 = Integer.valueOf();
            v166[0] = v170;
            v174 = Long.valueOf();
            v166[1] = v174;
            v178 = InternalUtil.invokeSpread();
            return null;
            if (v178 == 0) {
                // goto LABEL_348;
            }
            v178[0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // goto LABEL_348;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v187 = Long.valueOf(v20);
            v20[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(89114, v397))) == 0) {
                v398 = Object.lookup();
                return null;
                v193 = new Class[3];
                v193[0] = MethodHandles.Lookup.class;
                v193[1] = String.class;
                v193[2] = MethodType.class;
                v200 = MethodType.methodType();
                v398 = v398.findStatic();
                return null;
                v206 = new Class[2];
                v206[0] = Integer.TYPE;
                v206[1] = Long.TYPE;
                v216 = MethodType.methodType();
                v218 = new Object[3];
                v218[0] = v398;
                v218[1] = "o";
                v218[2] = v216;
                v397 = InternalUtil.invokeMethodHandle();
                v397 = InternalUtil.spreadOf();
                v224 = NewGlobalRef(v397);
                v397 = sub_46EF4360ED20(a1, 89114, v224);
            }
            v226 = new Object[2];
            v230 = Integer.valueOf();
            v226[0] = v230;
            v234 = Long.valueOf();
            v226[1] = v234;
            v238 = InternalUtil.invokeSpread();
            return null;
            if (v238 == 0) {
                // goto LABEL_348;
            }
            v238[0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // label LABEL_348:
                // label LABEL_288:
                return null;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v247 = Long.valueOf(v20);
            v20[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(89115, v397))) == 0) {
                v252 = Object.lookup();
                return null;
                v254 = new Class[3];
                v254[0] = MethodHandles.Lookup.class;
                v254[1] = String.class;
                v254[2] = MethodType.class;
                v261 = MethodType.methodType();
                v252.findStatic();
                return null;
                v266 = new Class[2];
                v266[0] = Integer.TYPE;
                v266[1] = Long.TYPE;
                v276 = MethodType.methodType();
                v278 = new Object[3];
                v278[0] = v252;
                v278[1] = "o";
                v278[2] = v276;
                v397 = InternalUtil.invokeMethodHandle();
                v397 = InternalUtil.spreadOf();
                v284 = NewGlobalRef(v397);
                v397 = sub_46EF4360ED20(a1, 89115, v284);
            }
            v286 = new Object[2];
            v290 = Integer.valueOf();
            v286[0] = v290;
            v294 = Long.valueOf();
            v286[1] = v294;
            v298 = InternalUtil.invokeSpread();
            v402 = 2;
            if (v298 == 0) {
                // goto LABEL_286;
            }
            v298[0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // goto LABEL_286;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v307 = Long.valueOf(v20);
            v20[0] = /*value unresolved*/ null;
            if (v22 != 0) {
                super.<init>(CJL.X(v19 ^ 0x461F14B9138C), CJL.X(v20), CJL.X(v20), CJL.X(v20), CJL.X(v20), CJL.X(v20));
                return null;
            }
            // goto LABEL_286;
        }
    }

    // native EA: 0x46ef3765bc40  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private static C0E i(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            byte v34;
            long v40;
            long v42;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v76;
            long v78;
            long v79;
            long v83;
            long v84;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v103;
            long v104;
            long v106;
            long v107;
            byte v108;
            long v110;
            long v117;
            long v119;
            long v123;
            long v128;
            long v130;
            long v134;
            long v136;
            long v142;
            long v144;
            long v146;
            long v151;
            long v152;
            long v156;
            long v157;
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v192;
            long v195;
            long v199;
            long v200;
            long v201;
            long v203;
            long v204;

        v201 = 2;
        if (arg0 == 0) {
            // goto LABEL_159;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_160;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_40;
        }
        if (arg0[2] == 0) {
            // goto LABEL_159;
        }
        v200 = arg0[2].longValue();
        v17 = CJL.a ^ v200;
        if (((int)(NativeSupport.raw(89116, v203))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v204 = v40.findStatic();
            return null;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v40;
            v65[1] = aWd;
            v65[2] = v63;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 89116, v71);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v201 = 0;
        if ((((int)v201) >= arg0.length) || (((int)v201) < 0)) {
            // goto LABEL_3;
        }
        v200 = arg0[v201];
        if ((v200 instanceof C0E) == 0) {
            // goto LABEL_41;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_3;
        }
        v34 = arg0[1] instanceof String;
        if (v34 == 0) {
            // label LABEL_40:
            // label LABEL_41:
            // goto LABEL_160;
        }
        if (v200 == 0) {
            // goto LABEL_159;
        }
        v200 = v200.k(arg0[1]);
        if (v29 == 0) {
            if (v200 == 0) {
                // label LABEL_76:
                v74 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_192;
                }
                v76 = NativeSupport.raw(a1, IllegalArgumentException.class);
                if (v76 != 0) {
                    if (v76 != 0) {
                        super.<init>(&0);
                        Throw(v76);
                    } else {
                        v106 = env;
                        if (NullPointerException.class == 0) {
                            v107 = NativeSupport.raw(a1);
                            // label LABEL_113:
                            v79 = env;
                            // goto LABEL_115;
                            // label LABEL_116:
                            NativeSupport.raw(a1);
                            // goto LABEL_192;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v107 = NativeSupport.exceptionOccurred();
                    // goto LABEL_113;
                }
                v78 = NativeSupport.exceptionOccurred();
                v79 = env;
                // label LABEL_105:
                // label LABEL_115:
                v108 = NativeSupport.raw(a1, v78, IllegalArgumentException.class);
                // label LABEL_146:
                if (v108 != 0) {
                    if (((int)(NativeSupport.raw(89119, v203))) == 0) {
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
                        v186[1] = aWd;
                        v186[2] = v184;
                        v203 = InternalUtil.invokeMethodHandle();
                        v203 = InternalUtil.spreadOf();
                        v192 = NewGlobalRef(v203);
                        v203 = sub_46EF4360ED20(a1, 89119, v192);
                    }
                    v146 = new Object[3];
                    v146[0] = v78;
                    v151 = Long.valueOf();
                    v146[1] = v151;
                    v152 = Long.valueOf();
                    v146[2] = v152;
                    v156 = InternalUtil.invokeSpread();
                    if (v156 != 0) {
                        v157 = env;
                        // label LABEL_193:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_159:
                    // label LABEL_160:
                    return null;
                }
                // label LABEL_192:
                v157 = env;
                // goto LABEL_193;
            }
            if (v156 != 0) {
                v199 = (int)(v156.p());
                if (((int)v199) != 0) {
                    // goto LABEL_36;
                }
                // goto LABEL_76;
            } else {
                v83 = env;
                if (NullPointerException.class == 0) {
                    v84 = NativeSupport.raw(a1);
                    // label LABEL_87:
                    v86 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        v79 = env;
                        // goto LABEL_116;
                    }
                    if ((NativeSupport.raw(a1, v84, IllegalArgumentException.class)) == 0) {
                        v79 = env;
                        // goto LABEL_105;
                    }
                    if (((int)(NativeSupport.raw(89118, v203))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        if (lookup == 0) {
                            // goto LABEL_109;
                        }
                        v103 = Object.lookup();
                        // goto LABEL_109;
                        v88 = env;
                        if (Class.class == 0) {
                            // goto LABEL_143;
                        }
                        v110 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v88 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_143;
                        }
                        NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
                        v88 = env;
                        if (String.class == 0) {
                            // goto LABEL_143;
                        }
                        NativeSupport.raw(a1, v110, 1, String.class);
                        v88 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_143;
                        }
                        NativeSupport.raw(a1, v110, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_109;
                        }
                        v117 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_109;
                        }
                        v119 = env;
                        if (self.findStatic == 0) {
                            v104 = NativeSupport.raw(a1);
                            // goto LABEL_144;
                        }
                        v195 = NativeSupport.raw(a1, "c");
                        v103.findStatic();
                        // goto LABEL_109;
                        v88 = env;
                        if (Class.class == 0) {
                            // goto LABEL_143;
                        }
                        v123 = NativeSupport.raw(a1, 3, Class.class, 0, v195, v117);
                        v88 = env;
                        if (Object.class == 0) {
                            // goto LABEL_143;
                        }
                        NativeSupport.raw(a1, v123, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_109;
                        }
                        v128 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_198;
                        }
                        v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v123[1] = v130;
                        v123[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_109;
                        }
                        v134 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        v88 = env;
                        if (Object.class == 0) {
                            // label LABEL_143:
                            v104 = NativeSupport.raw(a1);
                            // goto LABEL_144;
                        }
                        v136 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
                        v136[0] = v103;
                        v136[1] = aWd;
                        v136[2] = v134;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_109;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_109;
                        }
                        v203 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_109;
                        }
                        v203 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        v142 = NewGlobalRef(v203);
                        v203 = sub_46EF4360ED20(a1, 89118, v142);
                    }
                    v88 = env;
                    v89 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v89[0] = v84;
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_109;
                    }
                    v95 = Long.valueOf();
                    v89[1] = v95;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v96 = Long.valueOf();
                    v89[2] = v96;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_109;
                    }
                    v100 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (v100 != 0) {
                        Throw();
                        // label LABEL_109:
                        v104 = NativeSupport.exceptionOccurred();
                        // label LABEL_144:
                        v144 = env;
                        if (IllegalArgumentException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_192;
                        }
                        v108 = NativeSupport.raw(a1, v104, IllegalArgumentException.class);
                        // goto LABEL_146;
                    }
                    v128 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_109;
                    // label LABEL_198:
                    v104 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                    // goto LABEL_143;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_87;
        }
        // label LABEL_36:
        if (v100 != 0) {
            v199 = v100.e();
            return null;
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef3765de90  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String L(Object[] arg0) {
            byte v12;
            long v16;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v40;
            long v49;
            long v52;
            long v54;
            long v57;
            long v63;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v87;
            long v88;
            long v91;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v107;
            byte v111;
            long v113;
            long v114;
            long v116;
            long v123;
            long v125;
            long v129;
            long v134;
            long v136;
            long v139;
            long v141;
            long v147;
            long v149;
            long v151;
            long v156;
            long v157;
            long v161;
            long v162;
            long v166;
            long v168;
            long v175;
            long v180;
            long v189;
            long v191;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v206;
            long v210;
            long v213;
            long v214;
            long v216;

        if (arg0 == 0) {
            // goto LABEL_158;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_159;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v12 = arg0[2] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_50;
        }
        if (arg0[2] == 0) {
            // goto LABEL_158;
        }
        v16 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_158;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // goto LABEL_159;
        }
        v23 = CJL.a ^ v16;
        if (((int)(NativeSupport.raw(89120, v213))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v63 = MethodType.methodType();
            v216 = v52.findStatic();
            return null;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = aWd;
            v77[2] = v75;
            v213 = InternalUtil.invokeMethodHandle();
            v213 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 89120, v83);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v40 = Long.valueOf(v23 ^ 0x166657D033C4);
        // [invalid target] v23 ^ 0x166657D033C4[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_158;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_158;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v49 = CJL.M(arg0[0]);
        v214 = CJL.M(arg0[0]);
        if (v35 != 0) {
            // label LABEL_45:
            if (v214 != 0) {
                v214 = v214.s();
                return null;
            }
            // goto LABEL_158;
            return null;
        }
        if (CJQ.class == 0) {
            // goto LABEL_90;
        }
        if (self.T == 0) {
            // goto LABEL_90;
        }
        if (v214 != 0) {
            v214 = v214.T();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (C0N.class == 0) {
                // goto LABEL_90;
            }
            if (self.h == 0) {
                // goto LABEL_90;
            }
            if (v214 != 0) {
                v214 = (int)(v214.h());
                if (((int)v214) != 0) {
                    // goto LABEL_45;
                }
                v199 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                v201 = NativeSupport.raw(a1, IllegalArgumentException.class);
                if (v201 == 0) {
                    v203 = NativeSupport.exceptionOccurred();
                    if ((v203 instanceof IllegalArgumentException) == 0) {
                        v162 = env;
                        // goto LABEL_192;
                    }
                    // label LABEL_146:
                    if (((int)(NativeSupport.raw(89122, v213))) == 0) {
                        v166 = Object.lookup();
                        return null;
                        v168 = new Class[3];
                        v168[0] = MethodHandles.Lookup.class;
                        v168[1] = String.class;
                        v168[2] = MethodType.class;
                        v175 = MethodType.methodType();
                        return null;
                        v166.findStatic();
                        return null;
                        v180 = new Class[3];
                        v180[0] = Object.class;
                        v180[1] = Long.TYPE;
                        v180[2] = Long.TYPE;
                        v189 = MethodType.methodType();
                        v191 = new Object[3];
                        v191[0] = v166;
                        v191[1] = aWd;
                        v191[2] = v189;
                        v213 = InternalUtil.invokeMethodHandle();
                        v213 = InternalUtil.spreadOf();
                        v197 = NewGlobalRef(v213);
                        v213 = sub_46EF4360ED20(a1, 89122, v197);
                    }
                    v151 = new Object[3];
                    v151[0] = v203;
                    v156 = Long.valueOf();
                    v151[1] = v156;
                    v157 = Long.valueOf();
                    v151[2] = v157;
                    v161 = InternalUtil.invokeSpread();
                    if (v161 != 0) {
                        v162 = env;
                        // label LABEL_192:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_158:
                    // label LABEL_159:
                    return null;
                }
                if (v201 != 0) {
                    super.<init>(0);
                    Throw(v161);
                } else {
                    v205 = env;
                    if (NullPointerException.class == 0) {
                        v206 = NativeSupport.raw(a1);
                        // label LABEL_205:
                        v107 = env;
                        // goto LABEL_110;
                        // label LABEL_108:
                        NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v206 = NativeSupport.exceptionOccurred();
                // goto LABEL_205;
                // goto LABEL_90;
            }
        }
        v87 = env;
        if (NullPointerException.class == 0) {
            v88 = NativeSupport.raw(a1);
            // label LABEL_91:
            v91 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                v107 = env;
                // goto LABEL_108;
            }
            if ((NativeSupport.raw(a1, v88, IllegalArgumentException.class)) == 0) {
                v107 = env;
                // label LABEL_110:
                v111 = NativeSupport.raw(a1, v88, IllegalArgumentException.class);
                // label LABEL_144:
                if (v111 != 0) {
                    // goto LABEL_146;
                }
                // label LABEL_191:
                v162 = env;
                // goto LABEL_192;
            }
            if (((int)(NativeSupport.raw(89121, v213))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_114;
                }
                if (lookup == 0) {
                    // goto LABEL_114;
                }
                v113 = Object.lookup();
                // goto LABEL_114;
                v94 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v116 = NativeSupport.raw(a1, 3, Class.class, 0);
                v94 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
                v94 = env;
                if (String.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v116, 1, String.class);
                v94 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v116, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_114;
                }
                v123 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                // goto LABEL_114;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_114;
                }
                v125 = env;
                if (self.findStatic == 0) {
                    v114 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v210 = NativeSupport.raw(a1, "c");
                v113.findStatic();
                // goto LABEL_114;
                v94 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v129 = NativeSupport.raw(a1, 3, Class.class, 0, v210, v123, MethodHandles.Lookup.class, v213);
                v94 = env;
                if (Object.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v129, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                v134 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_212;
                }
                v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v129[1] = v136;
                v129[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_114;
                }
                v139 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                v94 = env;
                if (Object.class == 0) {
                    // label LABEL_141:
                    v114 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v141 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
                v141[0] = v113;
                v141[1] = aWd;
                v141[2] = v139;
                if (InternalUtil.class == 0) {
                    // goto LABEL_114;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_114;
                }
                v213 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_114;
                }
                v213 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                v147 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 89121, v147);
            }
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v88;
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_114;
            }
            v101 = Long.valueOf();
            v95[1] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v102 = Long.valueOf();
            v95[2] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_114;
            }
            v106 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (v106 != 0) {
                Throw();
                // label LABEL_114:
                v114 = NativeSupport.exceptionOccurred();
                // label LABEL_142:
                v149 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                v111 = NativeSupport.raw(a1, v114, IllegalArgumentException.class);
                // goto LABEL_144;
            }
            v134 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_114;
            // label LABEL_212:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_142;
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_90:
        v88 = NativeSupport.exceptionOccurred();
        // goto LABEL_91;
    }

    // native EA: 0x46ef376603f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean Y(Object[] arg0) {
            byte v14;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v47;
            long v51;
            long v53;
            long v56;
            long v62;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v88;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            long v108;
            long v115;
            long v117;
            long v121;
            long v126;
            long v128;
            long v131;
            long v133;
            long v139;
            long v142;
            long v147;
            long v148;
            long v152;
            long v153;
            long v157;
            long v159;
            long v166;
            long v171;
            long v180;
            long v182;
            long v188;
            long v190;
            long v191;
            long v193;
            long v195;
            long v200;
            long v202;
            long v204;
            long v206;
            long v207;
            long v211;
            long v214;
            long v215;
            long v217;

        if (arg0 == 0) {
            // goto LABEL_151;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_152;
        }
        if ((arg0[1] instanceof C0E) == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof String) == 0) {
            // label LABEL_51:
            // label LABEL_52:
            // goto LABEL_152;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v14 = arg0[0] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_52;
        }
        if (arg0[0] == 0) {
            // goto LABEL_151;
        }
        v17 = arg0[0].longValue();
        v21 = CJL.a ^ v17;
        if (((int)(NativeSupport.raw(89123, v214))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v62 = MethodType.methodType();
            v217 = v51.findStatic();
            return false;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v51;
            v76[1] = aWd;
            v76[2] = v74;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 89123, v82);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v38 = Long.valueOf(v21 ^ 0x337A299A4DBA);
        // [invalid target] v21 ^ 0x337A299A4DBA[0] = /*value unresolved*/ null;
        if (arg0[2] == 0) {
            // goto LABEL_151;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_151;
        }
        arg0[1][0] = /*value unresolved*/ null;
        v47 = CJL.M(arg0[1]);
        v215 = CJL.M(arg0[1]);
        if (v215 != 0) {
            v215 = v215.T();
            if (v33 != 0) {
                // label LABEL_47:
                if (v215 != 0) {
                    v215 = (int)(v215.i());
                    return false;
                }
                // goto LABEL_151;
                return false;
            }
            if (v215 != 0) {
                v215 = (int)(v215.W());
                if (((int)v215) != 0) {
                    // goto LABEL_47;
                }
                v200 = env;
                v202 = NativeSupport.raw(a1, IllegalArgumentException.class);
                if (v202 == 0) {
                    v204 = NativeSupport.exceptionOccurred();
                    if ((v204 instanceof IllegalArgumentException) == 0) {
                        v153 = env;
                        // goto LABEL_157;
                    }
                    // label LABEL_139:
                    if (((int)(NativeSupport.raw(89128, v214))) == 0) {
                        v157 = Object.lookup();
                        return false;
                        v159 = new Class[3];
                        v159[0] = MethodHandles.Lookup.class;
                        v159[1] = String.class;
                        v159[2] = MethodType.class;
                        v166 = MethodType.methodType();
                        return false;
                        v157.findStatic();
                        return false;
                        v171 = new Class[3];
                        v171[0] = Object.class;
                        v171[1] = Long.TYPE;
                        v171[2] = Long.TYPE;
                        v180 = MethodType.methodType();
                        v182 = new Object[3];
                        v182[0] = v157;
                        v182[1] = aWd;
                        v182[2] = v180;
                        v214 = InternalUtil.invokeMethodHandle();
                        v214 = InternalUtil.spreadOf();
                        v188 = NewGlobalRef(v214);
                        v214 = sub_46EF4360ED20(a1, 89128, v188);
                    }
                    v142 = new Object[3];
                    v142[0] = v204;
                    v147 = Long.valueOf();
                    v142[1] = v147;
                    v148 = Long.valueOf();
                    v142[2] = v148;
                    v152 = InternalUtil.invokeSpread();
                    if (v152 != 0) {
                        v153 = env;
                        // label LABEL_157:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_151:
                    // label LABEL_152:
                    return false;
                }
                if (v202 != 0) {
                    super.<init>(0);
                    Throw(v152);
                } else {
                    v206 = env;
                    if (NullPointerException.class == 0) {
                        v207 = NativeSupport.raw(a1);
                        // goto LABEL_209;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v207 = NativeSupport.exceptionOccurred();
                // label LABEL_209:
                v195 = env;
                // label LABEL_192:
                if ((NativeSupport.raw(a1, v207, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_156;
                }
                // goto LABEL_138;
                NativeSupport.raw(a1);
                // label LABEL_156:
                v153 = env;
                // goto LABEL_157;
                NativeSupport.raw(a1);
                // label LABEL_195:
                // goto LABEL_156;
            } else {
                v190 = env;
                if (NullPointerException.class == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_189;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v191 = NativeSupport.exceptionOccurred();
            // label LABEL_189:
            v193 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_195;
            }
            if ((NativeSupport.raw(a1, v191, IllegalArgumentException.class)) == 0) {
                v195 = env;
                // goto LABEL_192;
            }
            // goto LABEL_85;
        } else {
            v84 = env;
            if (NullPointerException.class == 0) {
                v85 = NativeSupport.raw(a1);
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v85 = NativeSupport.exceptionOccurred();
        // label LABEL_83:
        v88 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1, v85, IllegalArgumentException.class)) == 0) {
            // goto LABEL_156;
        }
        // label LABEL_85:
        if (((int)(NativeSupport.raw(89125, v214))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_102;
            }
            if (lookup == 0) {
                // goto LABEL_102;
            }
            v104 = Object.lookup();
            // goto LABEL_102;
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v90 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v90 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v108, 1, String.class);
            v90 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v108, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_102;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            // goto LABEL_102;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_102;
            }
            v117 = env;
            if (self.findStatic == 0) {
                v105 = NativeSupport.raw(a1);
                // goto LABEL_136;
            }
            v211 = NativeSupport.raw(a1, "c");
            v104.findStatic();
            // goto LABEL_102;
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v121 = NativeSupport.raw(a1, 3, Class.class, 0, v211, v115, MethodHandles.Lookup.class, v214);
            v90 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v121, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_102;
            }
            v126 = env;
            if (Long.TYPE == 0) {
                // label LABEL_217:
                v105 = NativeSupport.raw(a1);
                // label LABEL_136:
                v88 = env;
                if ((NativeSupport.raw(a1, v105, IllegalArgumentException.class)) != 0) {
                    // label LABEL_138:
                    // goto LABEL_139;
                }
                // goto LABEL_156;
                // label LABEL_155:
                NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v121[1] = v128;
            v121[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_102;
            }
            v131 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v90 = env;
            if (Object.class == 0) {
                // label LABEL_135:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_136;
            }
            v133 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
            v133[0] = v104;
            v133[1] = aWd;
            v133[2] = v131;
            if (InternalUtil.class == 0) {
                // goto LABEL_102;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_102;
            }
            v214 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_102;
            }
            v214 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            v139 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 89125, v139);
        }
        v90 = env;
        v91 = NativeSupport.raw(a1, 3, Object.class, 0);
        v91[0] = v105;
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        if (Long.class == 0) {
            // goto LABEL_102;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_102;
        }
        v97 = Long.valueOf();
        v91[1] = v97;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        v98 = Long.valueOf();
        v91[2] = v98;
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_102;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_102;
        }
        v102 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (v102 != 0) {
            Throw();
            // label LABEL_102:
            v105 = NativeSupport.exceptionOccurred();
            // goto LABEL_136;
        }
        v126 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_102;
        // goto LABEL_217;
        // goto LABEL_135;
    }

    // native EA: 0x46ef376629c0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int j(Object[] arg0) {
            byte v14;
            long v17;
            long v26;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_39;
        }
        if ((arg0[2] instanceof String) == 0) {
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // label LABEL_37:
            // label LABEL_38:
            // label LABEL_39:
            return 0;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v14 = arg0[1] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_38;
        }
        if (arg0[1] == 0) {
            // label LABEL_36:
            // goto LABEL_39;
        }
        v17 = arg0[1].longValue();
        v26 = Long.valueOf((v17 ^ CJL.a) ^ 0x7EEA308F347B);
        // [invalid target] (v17 ^ CJL.a) ^ 0x7EEA308F347B[0] = /*value unresolved*/ null;
        if (arg0[2] == 0) {
            // goto LABEL_36;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_36;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if ((CJL.M(arg0[0])) != 0) {
            return 0;
        }
        // goto LABEL_36;
    }

    // native EA: 0x46ef37663040  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double X(Object[] arg0) {
            byte v12;
            long v16;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v40;
            long v51;
            long v53;
            long v56;
            long v62;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v86;
            long v87;
            long v90;
            long v93;
            long v94;
            long v100;
            long v101;
            long v105;
            long v106;
            byte v110;
            long v112;
            long v113;
            long v115;
            long v117;
            long v120;
            long v127;
            long v129;
            long v133;
            long v138;
            long v140;
            long v143;
            long v145;
            long v151;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            long v166;
            long v170;
            long v172;
            long v179;
            long v184;
            long v193;
            long v195;
            long v201;
            long v202;
            long v204;
            long v205;
            long v209;
            long v212;
            long v213;
            long v215;

        if (arg0 == 0) {
            // goto LABEL_158;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_159;
        }
        if ((arg0[1] instanceof C0E) == 0) {
            // goto LABEL_50;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_51;
        }
        if (arg0[0] == 0) {
            // goto LABEL_158;
        }
        v16 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_158;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof String) == 0) {
            // label LABEL_50:
            // label LABEL_51:
            // goto LABEL_159;
        }
        v23 = CJL.a ^ v16;
        if (((int)(NativeSupport.raw(89131, v212))) == 0) {
            v51 = Object.lookup();
            return 0.0;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v62 = MethodType.methodType();
            v215 = v51.findStatic();
            return 0.0;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v51;
            v76[1] = aWd;
            v76[2] = v74;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 89131, v82);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v40 = Long.valueOf(v23 ^ 0x107EB831EF92);
        // [invalid target] v23 ^ 0x107EB831EF92[0] = /*value unresolved*/ null;
        if (arg0[2] == 0) {
            // goto LABEL_158;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_158;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if ((CJL.M(arg0[1])) != 0) {
            v213 = CJL.M(arg0[1]).b();
            if (v35 != 0) {
                return 0.0;
            }
            v86 = env;
            if (Double.isFinite == 0) {
                v87 = NativeSupport.raw(a1);
                // goto LABEL_84;
            }
            v213 = NativeSupport.raw(a1, Double.class, Double.isFinite, v213);
            if (((int)v213) != 0) {
                return 0.0;
            }
            v115 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            v117 = NativeSupport.raw(a1, IllegalArgumentException.class);
            if (v117 == 0) {
                v202 = NativeSupport.exceptionOccurred();
                if ((v202 instanceof IllegalArgumentException) == 0) {
                    v166 = env;
                    // goto LABEL_192;
                }
                // label LABEL_146:
                if (((int)(NativeSupport.raw(89135, v212))) == 0) {
                    v170 = Object.lookup();
                    return 0.0;
                    v172 = new Class[3];
                    v172[0] = MethodHandles.Lookup.class;
                    v172[1] = String.class;
                    v172[2] = MethodType.class;
                    v179 = MethodType.methodType();
                    return 0.0;
                    v170.findStatic();
                    return 0.0;
                    v184 = new Class[3];
                    v184[0] = Object.class;
                    v184[1] = Long.TYPE;
                    v184[2] = Long.TYPE;
                    v193 = MethodType.methodType();
                    v195 = new Object[3];
                    v195[0] = v170;
                    v195[1] = aWd;
                    v195[2] = v193;
                    v212 = InternalUtil.invokeMethodHandle();
                    v212 = InternalUtil.spreadOf();
                    v201 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(a1, 89135, v201);
                }
                v155 = new Object[3];
                v155[0] = v202;
                v160 = Long.valueOf();
                v155[1] = v160;
                v161 = Long.valueOf();
                v155[2] = v161;
                v165 = InternalUtil.invokeSpread();
                if (v165 != 0) {
                    v166 = env;
                    // label LABEL_192:
                    NativeSupport.raw(a1);
                    return 0.0;
                }
                // goto LABEL_158;
            }
            if (v117 != 0) {
                super.<init>(0);
                Throw(v165);
            } else {
                v204 = env;
                if (NullPointerException.class == 0) {
                    v205 = NativeSupport.raw(a1);
                    // label LABEL_199:
                    v106 = env;
                    // goto LABEL_103;
                    // label LABEL_101:
                    NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_199;
            v87 = NativeSupport.exceptionOccurred();
            // label LABEL_84:
            v90 = env;
            if ((NativeSupport.raw(a1, v87, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(89132, v212))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_107;
                    }
                    if (lookup == 0) {
                        // goto LABEL_107;
                    }
                    v112 = Object.lookup();
                    // goto LABEL_107;
                    v93 = env;
                    if (Class.class == 0) {
                        // goto LABEL_141;
                    }
                    v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v93 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_141;
                    }
                    NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                    v93 = env;
                    if (String.class == 0) {
                        // goto LABEL_141;
                    }
                    NativeSupport.raw(a1, v120, 1, String.class);
                    v93 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_141;
                    }
                    NativeSupport.raw(a1, v120, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_107;
                    }
                    v127 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_107;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_107;
                    }
                    v129 = env;
                    if (self.findStatic == 0) {
                        v113 = NativeSupport.raw(a1);
                        // goto LABEL_142;
                    }
                    v209 = NativeSupport.raw(a1, "c");
                    v112.findStatic();
                    // goto LABEL_107;
                    v93 = env;
                    if (Class.class == 0) {
                        // goto LABEL_141;
                    }
                    v133 = NativeSupport.raw(a1, 3, Class.class, 0, v209, v127, MethodHandles.Lookup.class, v212);
                    v93 = env;
                    if (Object.class == 0) {
                        // goto LABEL_141;
                    }
                    NativeSupport.raw(a1, v133, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_107;
                    }
                    v138 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_206;
                    }
                    v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v133[1] = v140;
                    v133[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_107;
                    }
                    v143 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    v93 = env;
                    if (Object.class == 0) {
                        // label LABEL_141:
                        v113 = NativeSupport.raw(a1);
                        // goto LABEL_142;
                    }
                    v145 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
                    v145[0] = v112;
                    v145[1] = aWd;
                    v145[2] = v143;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_107;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_107;
                    }
                    v212 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_107;
                    }
                    v212 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    v151 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(a1, 89132, v151);
                }
                v93 = env;
                v94 = NativeSupport.raw(a1, 3, Object.class, 0);
                v94[0] = v87;
                if (Long.class == 0) {
                    // goto LABEL_107;
                }
                if (Long.class == 0) {
                    // goto LABEL_107;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_107;
                }
                v100 = Long.valueOf();
                v94[1] = v100;
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                v101 = Long.valueOf();
                v94[2] = v101;
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_107;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_107;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_107;
                }
                v105 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (v105 != 0) {
                    Throw();
                    // label LABEL_107:
                    v113 = NativeSupport.exceptionOccurred();
                    // label LABEL_142:
                    v153 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v110 = NativeSupport.raw(a1, v113, IllegalArgumentException.class);
                    // goto LABEL_144;
                }
                v138 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_107;
                // label LABEL_206:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_142;
                // goto LABEL_141;
            }
            v106 = env;
            // label LABEL_103:
            v110 = NativeSupport.raw(a1, v113, IllegalArgumentException.class);
            // label LABEL_144:
            if (v110 != 0) {
                // goto LABEL_146;
            }
            // label LABEL_191:
            v166 = env;
            // goto LABEL_192;
            NativeSupport.raw(a1);
            v106 = env;
            // goto LABEL_101;
        }
        // label LABEL_158:
        // label LABEL_159:
    }

    // native EA: 0x46ef376654e0  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private static CJQ M(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            byte v34;
            long v39;
            long v41;
            long v48;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v73;
            long v75;
            long v77;
            long v78;
            long v82;
            long v83;
            long v85;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v102;
            long v103;
            long v105;
            long v106;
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
            long v150;
            long v151;
            long v155;
            long v156;
            long v160;
            long v162;
            long v169;
            long v174;
            long v183;
            long v185;
            long v191;
            long v194;
            long v198;
            long v199;
            long v200;
            long v202;
            long v203;

        v200 = 2;
        if (arg0 == 0) {
            // goto LABEL_155;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_156;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_37;
        }
        if (arg0[2] == 0) {
            // goto LABEL_155;
        }
        v199 = arg0[2].longValue();
        v17 = CJL.a ^ v199;
        if (((int)(NativeSupport.raw(89133, v202))) == 0) {
            v39 = Object.lookup();
            return null;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v203 = v39.findStatic();
            return null;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v39;
            v64[1] = aWd;
            v64[2] = v62;
            v202 = InternalUtil.invokeMethodHandle();
            v202 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 89133, v70);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v200 = 0;
        if ((((int)v200) >= arg0.length) || (((int)v200) < 0)) {
            // goto LABEL_3;
        }
        v199 = arg0[v200];
        if ((v199 instanceof C0E) == 0) {
            // goto LABEL_38;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_3;
        }
        v34 = arg0[1] instanceof String;
        if (v34 != 0) {
            if (v199 != 0) {
                v199 = v199.k(arg0[1]);
                if (v29 != 0) {
                    return null;
                }
                if (v199 == 0) {
                    // goto LABEL_72;
                }
                if (v199 != 0) {
                    v198 = (int)(v199.y());
                    if (((int)v198) != 0) {
                        return null;
                    }
                    // label LABEL_72:
                    v73 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_188;
                    }
                    v75 = NativeSupport.raw(a1, IllegalArgumentException.class);
                    if (v75 != 0) {
                        if (v75 != 0) {
                            super.<init>(&0);
                            Throw(v75);
                        } else {
                            v105 = env;
                            if (NullPointerException.class == 0) {
                                v106 = NativeSupport.raw(a1);
                                // label LABEL_109:
                                v78 = env;
                                // goto LABEL_111;
                                // label LABEL_112:
                                NativeSupport.raw(a1);
                                // goto LABEL_188;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v106 = NativeSupport.exceptionOccurred();
                        // goto LABEL_109;
                    }
                    v77 = NativeSupport.exceptionOccurred();
                    v78 = env;
                    // label LABEL_101:
                    // label LABEL_111:
                    v107 = NativeSupport.raw(a1, v77, IllegalArgumentException.class);
                    // label LABEL_142:
                    if (v107 != 0) {
                        if (((int)(NativeSupport.raw(89137, v202))) == 0) {
                            v160 = Object.lookup();
                            return null;
                            v162 = new Class[3];
                            v162[0] = MethodHandles.Lookup.class;
                            v162[1] = String.class;
                            v162[2] = MethodType.class;
                            v169 = MethodType.methodType();
                            return null;
                            v160.findStatic();
                            return null;
                            v174 = new Class[3];
                            v174[0] = Object.class;
                            v174[1] = Long.TYPE;
                            v174[2] = Long.TYPE;
                            v183 = MethodType.methodType();
                            v185 = new Object[3];
                            v185[0] = v160;
                            v185[1] = aWd;
                            v185[2] = v183;
                            v202 = InternalUtil.invokeMethodHandle();
                            v202 = InternalUtil.spreadOf();
                            v191 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(a1, 89137, v191);
                        }
                        v145 = new Object[3];
                        v145[0] = v77;
                        v150 = Long.valueOf();
                        v145[1] = v150;
                        v151 = Long.valueOf();
                        v145[2] = v151;
                        v155 = InternalUtil.invokeSpread();
                        if (v155 != 0) {
                            v156 = env;
                            // label LABEL_189:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_155;
                    }
                    // label LABEL_188:
                    v156 = env;
                    // goto LABEL_189;
                } else {
                    v82 = env;
                    if (NullPointerException.class == 0) {
                        v83 = NativeSupport.raw(a1);
                        // label LABEL_83:
                        v85 = env;
                        if (IllegalArgumentException.class == 0) {
                            NativeSupport.raw(a1);
                            v78 = env;
                            // goto LABEL_112;
                        }
                        if ((NativeSupport.raw(a1, v83, IllegalArgumentException.class)) == 0) {
                            v78 = env;
                            // goto LABEL_101;
                        }
                        if (((int)(NativeSupport.raw(89136, v202))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_105;
                            }
                            if (lookup == 0) {
                                // goto LABEL_105;
                            }
                            v102 = Object.lookup();
                            // goto LABEL_105;
                            v87 = env;
                            if (Class.class == 0) {
                                // goto LABEL_139;
                            }
                            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v87 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_139;
                            }
                            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
                            v87 = env;
                            if (String.class == 0) {
                                // goto LABEL_139;
                            }
                            NativeSupport.raw(a1, v109, 1, String.class);
                            v87 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_139;
                            }
                            NativeSupport.raw(a1, v109, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_105;
                            }
                            v116 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_105;
                            }
                            // goto LABEL_105;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_105;
                            }
                            v118 = env;
                            if (self.findStatic == 0) {
                                v103 = NativeSupport.raw(a1);
                                // goto LABEL_140;
                            }
                            v194 = NativeSupport.raw(a1, "c");
                            v102.findStatic();
                            // goto LABEL_105;
                            v87 = env;
                            if (Class.class == 0) {
                                // goto LABEL_139;
                            }
                            v122 = NativeSupport.raw(a1, 3, Class.class, 0, v194, v116);
                            v87 = env;
                            if (Object.class == 0) {
                                // goto LABEL_139;
                            }
                            NativeSupport.raw(a1, v122, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_105;
                            }
                            v127 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_194;
                            }
                            v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v122[1] = v129;
                            v122[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_105;
                            }
                            v133 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_105;
                            }
                            v87 = env;
                            if (Object.class == 0) {
                                // label LABEL_139:
                                v103 = NativeSupport.raw(a1);
                                // goto LABEL_140;
                            }
                            v135 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                            v135[0] = v102;
                            v135[1] = aWd;
                            v135[2] = v133;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_105;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_105;
                            }
                            v202 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_105;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_105;
                            }
                            v202 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_105;
                            }
                            v141 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(a1, 89136, v141);
                        }
                        v87 = env;
                        v88 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v88[0] = v83;
                        if (Long.class == 0) {
                            // goto LABEL_105;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_105;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_105;
                        }
                        v94 = Long.valueOf();
                        v88[1] = v94;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_105;
                        }
                        v95 = Long.valueOf();
                        v88[2] = v95;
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
                        v99 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_105;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_105;
                        }
                        if (v99 != 0) {
                            Throw();
                            // label LABEL_105:
                            v103 = NativeSupport.exceptionOccurred();
                            // label LABEL_140:
                            v143 = env;
                            if (IllegalArgumentException.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_188;
                            }
                            v107 = NativeSupport.raw(a1, v103, IllegalArgumentException.class);
                            // goto LABEL_142;
                        }
                        v127 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_105;
                        // label LABEL_194:
                        v103 = NativeSupport.raw(a1);
                        // goto LABEL_140;
                        // goto LABEL_139;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v83 = NativeSupport.exceptionOccurred();
                // goto LABEL_83;
            }
            // label LABEL_155:
            // label LABEL_156:
            return null;
            return null;
        }
        // label LABEL_37:
        // label LABEL_38:
        // goto LABEL_156;
    }

    // native EA: 0x46ef37667690  (([Ljava/lang/Object;)[La/CJL;)
    // lift confidence: high
    private static CJL[] o(Object[] arg0) {
            return new CJL[0];
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef376676e0  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef376676f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37667e80  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4675;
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
        if (CJL.class == 0) {
            // goto LABEL_186;
        }
        if (CJL.c == 0) {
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
        if (CJL.c == 0) {
            // goto LABEL_183;
        }
        v129 = CJL.c.get(v9);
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
        if (CJL.class == 0) {
            // goto LABEL_23;
        }
        if (CJL.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CJL.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CJL.class, CJL.d);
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
        if (((int)(NativeSupport.raw(89138, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 89138, v84);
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
        if (((int)(NativeSupport.raw(89139, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 89139, v108);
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
                    v129 = NativeSupport.raw(a1, CJL.class, CJL.d);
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
                                    if (CJL.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CJL.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(89141, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 89141, v112);
                                    }
                                    if (CJL.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CJL.b[0].getBytes(v106);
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
                                    v129 = CJL.a(v129);
                                    if (CJL.c == 0) {
                                        break;
                                    }
                                    v129 = CJL.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(89140, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x4A0043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 89140, v58);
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

    // native EA: 0x46ef37669b90  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37669c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CJL.a(v67);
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

    // native EA: 0x46ef3766a7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJL.class == 0) {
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
        if (CJL.class == 0) {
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
        if (((int)(NativeSupport.raw(89144, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x4A0043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 89144, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(89146, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 89146, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(89147, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 89147, v82);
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
            super.<init>(v89, CJL.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3766b960  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7A8B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CJL.f == 0) {
            // goto LABEL_206;
        }
        v158 = CJL.f.get(v9);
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
        if (CJL.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CJL.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CJL.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CJL.e, v40, 2);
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
        if (CJL.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CJL.g.get(v158);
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
            if (((int)(NativeSupport.raw(89142, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 89142, v119);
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
            if (((int)(NativeSupport.raw(89143, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 89143, v125);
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
                        if (((int)(NativeSupport.raw(89145, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 89145, v155);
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
            if (CJL.class == 0) {
                // goto LABEL_185;
            }
            if (CJL.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CJL.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CJL.class, CJL.g);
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
        if (CJL.f == 0) {
            // goto LABEL_206;
        }
        v158 = CJL.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3766dc50  ((IJIIJ)I)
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

    // native EA: 0x46ef3766dd20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CJL.b(v73);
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

    // native EA: 0x46ef3766e920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJL.class == 0) {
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
        if (((int)(NativeSupport.raw(89148, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4A0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 89148, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(89149, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 89149, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(89150, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 89150, v86);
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

    // native EA: 0x46ef3766fb90  ((JJ)I)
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
        if (CJL.class == 0) {
            // goto LABEL_138;
        }
        if (CJL.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJL.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CJL.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CJL.i[0] != 0) {
            // goto LABEL_7;
        }
        if (CJL.class == 0) {
            // goto LABEL_138;
        }
        if (CJL.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJL.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CJL.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CJL.h[0] != 0) && ((CJL.h[0] instanceof String) != 0)) {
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
                        v26 = CJL.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CJL.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CJL.h[0].toCharArray();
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
                        if (CJL.class == 0) {
                            break;
                        }
                        if (CJL.i == 0) {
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
                        if (CJL.i == 0) {
                            // goto LABEL_135;
                        }
                        CJL.i[(int)v6] = v50;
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

    // native EA: 0x46ef37670a50  (()V)
    // lift confidence: low
    private static void a() {
            long v46;
            long v48;
            long v50;
            long v52;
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
            long v84;
            long v86;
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
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            Object[] v320 = new Object[3];
            Object[] v322 = new Object[3];
            Object[] v324 = new Object[4];
            Object[] v326 = new Object[4];
            Object[] v328 = new Object[6];
            Object[] v330 = new Object[6];
            Object[] v332 = new Object[6];
            Object[] v334 = new Object[6];
            Object[] v336 = new Object[6];
            Object[] v338 = new Object[6];
            Object[] v340 = new Object[6];
            Object[] v342 = new Object[6];
            Object[] v344 = new Object[5];
            Object[] v356 = new Object[8];
            Object[] v359 = new Object[8];
            Object[] v362 = new Object[4];
            Object[] v363 = new Object[4];
            Object[] v364 = new Object[4];
            Object[] v365 = new Object[6];
            Object[] v367 = new Object[8];
            Object[] v369 = new Object[6];
            Object[] v370 = new Object[6];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[6];
            Object[] v377 = new Object[6];
            Object[] v378 = new Object[6];
            Object[] v379 = new Object[10];
            Object[] v380 = new Object[15];

        if (((int)(NativeSupport.raw(89151, v259))) != 0) {
            if (CJL.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(&0x13002F006A002E);
            v259 = v50.intern();
            v52 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(env, 89151, v52);
            if (CJL.h != 0) {
                // label LABEL_7:
                CJL.h[0] = v259;
                if (((int)(NativeSupport.raw(89152, v258))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v258 = v54.intern();
                    v56 = NewGlobalRef(v258);
                    v258 = sub_46EF4360ED20(env, 89152, v56);
                }
                CJL.h[1] = v258;
                if (((int)(NativeSupport.raw(89153, v257))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x4F002D0003000B);
                    v257 = v57.intern();
                    v59 = NewGlobalRef(v257);
                    v257 = sub_46EF4360ED20(env, 89153, v59);
                }
                CJL.h[2] = v257;
                if (((int)(NativeSupport.raw(89154, v256))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v256 = v60.intern();
                    v62 = NewGlobalRef(v256);
                    v256 = sub_46EF4360ED20(env, 89154, v62);
                }
                CJL.h[3] = v256;
                if (((int)(NativeSupport.raw(89155, v255))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x2C007000180043);
                    v255 = v63.intern();
                    v65 = NewGlobalRef(v255);
                    v255 = sub_46EF4360ED20(env, 89155, v65);
                }
                CJL.h[4] = v255;
                CJL.h[5] = Double.TYPE;
                if (((int)(NativeSupport.raw(89156, v254))) != 0) {
                    if (CJL.i != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v254 = v66.intern();
                    v68 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(env, 89156, v68);
                    if (CJL.i != 0) {
                        // label LABEL_29:
                        CJL.i[5] = v254;
                        if (((int)(NativeSupport.raw(89157, v253))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x6C0005002C003A);
                            v253 = v69.intern();
                            v71 = NewGlobalRef(v253);
                            v253 = sub_46EF4360ED20(env, 89157, v71);
                        }
                        CJL.h[6] = v253;
                        CJL.h[7] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(89158, v252))) != 0) {
                            if (CJL.i != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v252 = v72.intern();
                            v74 = NewGlobalRef(v252);
                            v252 = sub_46EF4360ED20(env, 89158, v74);
                            if (CJL.i != 0) {
                                // label LABEL_42:
                                CJL.i[7] = v252;
                                if (((int)(NativeSupport.raw(89159, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x27005200150041);
                                    v251 = v75.intern();
                                    v77 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 89159, v77);
                                }
                                CJL.h[8] = v251;
                                if (((int)(NativeSupport.raw(89160, v250))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&8060963);
                                    v250 = v78.intern();
                                    v80 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 89160, v80);
                                }
                                CJL.h[9] = v250;
                                if (((int)(NativeSupport.raw(89161, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x30004F0056003A);
                                    v249 = v81.intern();
                                    v83 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 89161, v83);
                                }
                                CJL.h[10] = v249;
                                CJL.h[11] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(89162, v248))) != 0) {
                                    if (CJL.i != 0) {
                                        // label LABEL_61:
                                        CJL.i[11] = v248;
                                        CJL.h[12] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(89163, v247))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v46 = NativeSupport.newString(stack);
                                            v247 = v46.intern();
                                            v48 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 89163, v48);
                                        }
                                        if (CJL.i != 0) {
                                            CJL.i[12] = v247;
                                            if (((int)(NativeSupport.raw(89164, v246))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x6B006800090072);
                                                v246 = v87.intern();
                                                v89 = NewGlobalRef(v246);
                                                v246 = sub_46EF4360ED20(env, 89164, v89);
                                            }
                                            CJL.h[13] = v246;
                                            if (((int)(NativeSupport.raw(89165, v245))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x7E0006007E005C);
                                                v245 = v91.intern();
                                                v93 = NewGlobalRef(v245);
                                                v245 = sub_46EF4360ED20(env, 89165, v93);
                                            }
                                            CJL.h[14] = v245;
                                            if (((int)(NativeSupport.raw(89166, v244))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x4D003100560077);
                                                v244 = v95.intern();
                                                v97 = NewGlobalRef(v244);
                                                v244 = sub_46EF4360ED20(env, 89166, v97);
                                            }
                                            CJL.h[15] = v244;
                                            if (((int)(NativeSupport.raw(89167, v243))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x6D00450039002C);
                                                v243 = v99.intern();
                                                v101 = NewGlobalRef(v243);
                                                v243 = sub_46EF4360ED20(env, 89167, v101);
                                            }
                                            CJL.h[16] = v243;
                                            if (((int)(NativeSupport.raw(89168, v242))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v242 = v103.intern();
                                                v105 = NewGlobalRef(v242);
                                                v242 = sub_46EF4360ED20(env, 89168, v105);
                                            }
                                            CJL.h[17] = v242;
                                            if (((int)(NativeSupport.raw(89169, v241))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x4400570017006E);
                                                v241 = v107.intern();
                                                v109 = NewGlobalRef(v241);
                                                v241 = sub_46EF4360ED20(env, 89169, v109);
                                            }
                                            CJL.h[18] = v241;
                                            if (((int)(NativeSupport.raw(89170, v240))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v240 = v111.intern();
                                                v113 = NewGlobalRef(v240);
                                                v240 = sub_46EF4360ED20(env, 89170, v113);
                                            }
                                            CJL.h[19] = v240;
                                            if (((int)(NativeSupport.raw(89171, v239))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v239 = v115.intern();
                                                v117 = NewGlobalRef(v239);
                                                v239 = sub_46EF4360ED20(env, 89171, v117);
                                            }
                                            CJL.h[20] = v239;
                                            if (((int)(NativeSupport.raw(89172, v238))) != 0) {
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
                                                v119 = NativeSupport.newString(stack);
                                                v238 = v119.intern();
                                                v121 = NewGlobalRef(v238);
                                                v238 = sub_46EF4360ED20(env, 89172, v121);
                                            }
                                            CJL.h[21] = v238;
                                            if (((int)(NativeSupport.raw(89173, v237))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v237 = v123.intern();
                                                v125 = NewGlobalRef(v237);
                                                v237 = sub_46EF4360ED20(env, 89173, v125);
                                            }
                                            CJL.h[22] = v237;
                                            if (((int)(NativeSupport.raw(89174, v236))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v236 = v127.intern();
                                                v129 = NewGlobalRef(v236);
                                                v236 = sub_46EF4360ED20(env, 89174, v129);
                                            }
                                            CJL.h[23] = v236;
                                            if (((int)(NativeSupport.raw(89175, v235))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v235 = v131.intern();
                                                v133 = NewGlobalRef(v235);
                                                v235 = sub_46EF4360ED20(env, 89175, v133);
                                            }
                                            CJL.h[24] = v235;
                                            if (((int)(NativeSupport.raw(89176, v234))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v234 = v135.intern();
                                                v137 = NewGlobalRef(v234);
                                                v234 = sub_46EF4360ED20(env, 89176, v137);
                                            }
                                            CJL.h[25] = v234;
                                            if (((int)(NativeSupport.raw(89177, v233))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v233 = v139.intern();
                                                v141 = NewGlobalRef(v233);
                                                v233 = sub_46EF4360ED20(env, 89177, v141);
                                            }
                                            CJL.h[26] = v233;
                                            if (((int)(NativeSupport.raw(89178, v232))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v232 = v143.intern();
                                                v145 = NewGlobalRef(v232);
                                                v232 = sub_46EF4360ED20(env, 89178, v145);
                                            }
                                            CJL.h[27] = v232;
                                            if (((int)(NativeSupport.raw(89179, v231))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v231 = v147.intern();
                                                v149 = NewGlobalRef(v231);
                                                v231 = sub_46EF4360ED20(env, 89179, v149);
                                            }
                                            CJL.h[28] = v231;
                                            if (((int)(NativeSupport.raw(89180, v230))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v230 = v151.intern();
                                                v153 = NewGlobalRef(v230);
                                                v230 = sub_46EF4360ED20(env, 89180, v153);
                                            }
                                            CJL.h[29] = v230;
                                            if (((int)(NativeSupport.raw(89181, v229))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v229 = v155.intern();
                                                v157 = NewGlobalRef(v229);
                                                v229 = sub_46EF4360ED20(env, 89181, v157);
                                            }
                                            CJL.h[30] = v229;
                                            if (((int)(NativeSupport.raw(89182, v228))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v228 = v159.intern();
                                                v161 = NewGlobalRef(v228);
                                                v228 = sub_46EF4360ED20(env, 89182, v161);
                                            }
                                            CJL.h[31] = v228;
                                            if (((int)(NativeSupport.raw(89183, v227))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v227 = v163.intern();
                                                v165 = NewGlobalRef(v227);
                                                v227 = sub_46EF4360ED20(env, 89183, v165);
                                            }
                                            CJL.h[32] = v227;
                                            if (((int)(NativeSupport.raw(89184, v226))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v226 = v167.intern();
                                                v169 = NewGlobalRef(v226);
                                                v226 = sub_46EF4360ED20(env, 89184, v169);
                                            }
                                            CJL.h[33] = v226;
                                            if (((int)(NativeSupport.raw(89185, v225))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v225 = v171.intern();
                                                v173 = NewGlobalRef(v225);
                                                v225 = sub_46EF4360ED20(env, 89185, v173);
                                            }
                                            CJL.h[34] = v225;
                                            if (((int)(NativeSupport.raw(89186, v224))) != 0) {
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
                                                v175 = NativeSupport.newString(&0x32003300610063);
                                                v224 = v175.intern();
                                                v177 = NewGlobalRef(v224);
                                                v224 = sub_46EF4360ED20(env, 89186, v177);
                                            }
                                            CJL.h[35] = v224;
                                            if (((int)(NativeSupport.raw(89187, v223))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v223 = v179.intern();
                                                v181 = NewGlobalRef(v223);
                                                v223 = sub_46EF4360ED20(env, 89187, v181);
                                            }
                                            CJL.h[36] = v223;
                                            if (((int)(NativeSupport.raw(89188, v222))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v222 = v183.intern();
                                                v185 = NewGlobalRef(v222);
                                                v222 = sub_46EF4360ED20(env, 89188, v185);
                                            }
                                            CJL.h[37] = v222;
                                            if (((int)(NativeSupport.raw(89189, v221))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v221 = v187.intern();
                                                v189 = NewGlobalRef(v221);
                                                v221 = sub_46EF4360ED20(env, 89189, v189);
                                            }
                                            CJL.h[38] = v221;
                                            if (((int)(NativeSupport.raw(89190, v220))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v220 = v191.intern();
                                                v193 = NewGlobalRef(v220);
                                                v220 = sub_46EF4360ED20(env, 89190, v193);
                                            }
                                            CJL.h[39] = v220;
                                            if (((int)(NativeSupport.raw(89191, v219))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v219 = v195.intern();
                                                v197 = NewGlobalRef(v219);
                                                v219 = sub_46EF4360ED20(env, 89191, v197);
                                            }
                                            CJL.h[40] = v219;
                                            if (((int)(NativeSupport.raw(89192, v218))) != 0) {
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
                                                v199 = NativeSupport.newString(stack);
                                                v218 = v199.intern();
                                                v201 = NewGlobalRef(v218);
                                                v218 = sub_46EF4360ED20(env, 89192, v201);
                                            }
                                            CJL.h[41] = v218;
                                            if (((int)(NativeSupport.raw(89193, v217))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v217 = v203.intern();
                                                v205 = NewGlobalRef(v217);
                                                v217 = sub_46EF4360ED20(env, 89193, v205);
                                            }
                                            CJL.h[42] = v217;
                                            if (((int)(NativeSupport.raw(89194, v216))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v216 = v207.intern();
                                                v209 = NewGlobalRef(v216);
                                                v216 = sub_46EF4360ED20(env, 89194, v209);
                                            }
                                            CJL.h[43] = v216;
                                            if (((int)(NativeSupport.raw(89195, v215))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v215 = v211.intern();
                                                v213 = NewGlobalRef(v215);
                                                v215 = sub_46EF4360ED20(env, 89195, v213);
                                            }
                                            CJL.h[44] = v215;
                                            return;
                                        }
                                        // label LABEL_135:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v84 = NativeSupport.newString(stack);
                                    v248 = v84.intern();
                                    v86 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 89162, v86);
                                    if (CJL.i != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_135;
                            }
                        }
                        // goto LABEL_135;
                    }
                }
                // goto LABEL_135;
            }
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef37675770  ((JJ)Ljava/lang/Class;)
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

        v53 = CJL.a(arg0);
        v54 = v53;
        if (CJL.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CJL.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CJL.h[0] == 0) || (v15 = CJL.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CJL.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CJL.class == 0) {
            // goto LABEL_41;
        }
        if (CJL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CJL.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CJL.class, CJL.i);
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
        if (CJL.class == 0) {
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
        if (CJL.class == 0) {
            // goto LABEL_41;
        }
        if (CJL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CJL.class, CJL.h);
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

    // native EA: 0x46ef37676330  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37675f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        v30 = CJL.a(arg0);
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
                if (CJL.class == 0) {
                    // goto LABEL_4;
                }
                if (CJL.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CJL.b(v30);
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

    // native EA: 0x46ef376767b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        v150 = CJL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJL.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CJL.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CJL.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.h[0] != 0) {
            v16 = CJL.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CJL.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CJL.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CJL.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CJL.i[0] != 0) {
                        v150 = CJL.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CJL.i[0] != 0) {
                            v150 = CJL.i[0].substring(v151);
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
                            if (CJL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJL.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CJL.b(v150);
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
                            if (CJL.i[0] != 0) {
                                v150 = CJL.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CJL.i[0] != 0) {
                                    v150 = CJL.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CJL.i[0] != 0) {
                                        v150 = CJL.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CJL.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CJL.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CJL.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CJL.h == 0) {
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
                                                if (CJL.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CJL.h[(int)v151] = v124;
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
                                                        if (CJL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CJL.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CJL.b(v150);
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
                                            if (CJL.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJL.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(89196, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 89196, v94);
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
                                                if (((int)(NativeSupport.raw(89197, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 89197, v148);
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
                                            if (CJL.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJL.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CJL.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CJL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CJL.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CJL.b(&0x4E7A2A57AC353);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CJL.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CJL.class == 0) {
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
        v108 = CJL.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CJL.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CJL.h[0].getKey();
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

    // native EA: 0x46ef37678790  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37678f10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        v37 = CJL.a(arg0);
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
                if (CJL.class == 0) {
                    // goto LABEL_4;
                }
                if (CJL.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CJL.b(v37);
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

    // native EA: 0x46ef37679370  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        v315 = CJL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJL.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CJL.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CJL.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CJL.h[0] == 0) || (v16 = CJL.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CJL.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CJL.h[0] != 0) {
                v315 = CJL.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.b == 0) {
            // goto LABEL_4;
        }
        v315 = CJL.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (CJL.class == 0) {
                    // goto LABEL_4;
                }
                if (CJL.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CJL.b(v315);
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
        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CJL.a == 0) {
                // goto LABEL_4;
            }
            v315 = CJL.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(89198, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 89198, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CJL.b(&0x4E7A2A57AC353);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (CJL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJL.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CJL.b(v315);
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
                        if (CJL.h == 0) {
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
                        if (CJL.h == 0) {
                            // goto LABEL_289;
                        }
                        CJL.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(89199, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 89199, v172);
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
                        if (((int)(NativeSupport.raw(89200, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 89200, v197);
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
                        if (CJL.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJL.h[0].getName();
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
                        if (CJL.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJL.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(89201, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 89201, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (CJL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CJL.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CJL.b(&0x4E7A2A57AC353);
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
            if (CJL.class == 0) {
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

    // native EA: 0x46ef3767c890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 73)) > 0x1E) || (, !(_bittest(&1073742081, (int)(v139 - 73))))) {
            if (((int)v139) != 221) {
                if (CJL.class == 0) {
                    // goto LABEL_19;
                }
                if (CJL.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CJL.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CJL.class, CJL.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CJL.h == 0) {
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
                v139 = NativeSupport.raw(a1, CJL.class, CJL.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CJL.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CJL.class, CJL.a, arg4);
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
                                    if (v139 == 119) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 162) {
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
        if (CJL.class == 0) {
            // goto LABEL_19;
        }
        if (CJL.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CJL.class, CJL.c, arg4);
        v20 = env;
        if (CJL.h == 0) {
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
        v139 = NativeSupport.raw(a1, CJL.class, CJL.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CJL.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CJL.class, CJL.a, arg4);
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
                            case 73:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 103:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 221:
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
        if (((int)(NativeSupport.raw(89202, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 89202, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(89203, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 89203, v111);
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
        if (((int)(NativeSupport.raw(89204, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 89204, v114);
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

    // native EA: 0x46ef3767e6a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CJL.a(arg0);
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

    // native EA: 0x46ef3767ed20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJL.class == 0) {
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
        if (CJL.class == 0) {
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
        if (((int)(NativeSupport.raw(89205, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4A0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 89205, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(89206, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 89206, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(89207, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 89207, v79);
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
            super.<init>(v86, CJL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3767fee0  (()V)
    // lift confidence: low
    private static void _7b34c83bf92d09e747b88ab882294e42() {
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
            int v84;
            int v88;
            long v89;
            int v93;
            long v99;
            long v100;
            long v102;
            long v111;
            int v113;
            int v116;
            int v117;
            int v124;
            long v125;
            long v127;
            int v130;
            long v131;
            int v136;
            long v143;
            long v150;
            long v155;
            long v156;
            long v158;
            long v163;
            long v164;
            long v166;
            long v170;
            long v174;
            int v175;
            long v183;
            int v186;
            int v187;
            long v197;
            long v202;
            long v204;
            long v205;
            long v207;
            long v221;
            long v222;
            long v224;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            int v260;
            int v262;
            long v264;
            int v265;
            long v267;
            int v268;
            long v270;
            int v271;
            long v273;
            int v274;
            int v276;
            int v280;
            long v281;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v308;
            long v315;
            long v317;
            long v319;
            long v320;
            long v322;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            int v346;
            int v350;
            long v359;
            long v372;
            long v373;
            long v374;
            long v375;
            long v378;
            long v379;
            long v380;
            long v382;
            long v383;
            long v384;
            long v385;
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
            int v476;
            int v479;
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[2];
            Object[] v484 = new Object[2];
            Object[] v486 = new Object[4];
            Object[] v488 = new Object[4];
            Object[] v489 = new Object[4];
            Object[] v490 = new Object[8];
            Object[] v492 = new Object[6];
            Object[] v493 = new Object[81];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v372 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v372 == 0) {
            // goto LABEL_381;
        }
        v372 = v372.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Im == 0) {
            // goto LABEL_4;
        }
        v372 = odd.Im(v372);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        CJL.a = v372;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v372 = 45;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v372 = new Object[(int)v372];
        if (v372 == 0) {
            // goto LABEL_4;
        }
        if (CJL.h == 0) {
            // goto LABEL_4;
        }
        CJL.h = v372;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v372 = 45;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v372 = new String[(int)v372];
        if (v372 == 0) {
            // goto LABEL_4;
        }
        if (CJL.i == 0) {
            // goto LABEL_4;
        }
        CJL.i = v372;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        CJL.a();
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
        v374.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_381;
        }
        super.<init>(v374);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJL.class == 0) {
            // goto LABEL_4;
        }
        if (CJL.d == 0) {
            // goto LABEL_4;
        }
        CJL.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJL.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CJL.a ^ 0x22827D330584;
        if (((int)(NativeSupport.raw(89209, v410))) != 0) {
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
            v410 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v410);
            v31 = sub_46EF4360ED20(env, 89209, v51);
        }
        v372 = Cipher.getInstance(v31);
        v373 = (int)(((int)(v372 >>> 32)) >>> 32);
        v373 = 2;
        if (((int)(NativeSupport.raw(89210, v409))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v409 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v409);
            v36 = sub_46EF4360ED20(env, 89210, v54);
        }
        v374.m256i_i64[0] = v36;
        v374.m256i_i64[0] = SecretKeyFactory.getInstance(v374);
        v374.m256i_i32[2] = 8;
        v40 = new byte[8];
        v374.m256i_i64[1] = v40;
        if (v40 != 0) {
            v374.m256i_i64[2] = v40;
            v374.m256i_i32[6] = 0;
            v42 = HIBYTE(CJL.a);
            v375 = (int)(((int)(v42 >>> 32)) >>> 32);
            v384 = (byte)v42;
            v375 = (byte)v42;
            if ((v374.m256i_i32[6] >= v40.length) || (v374.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v374.m256i_u32[6], 1, v375);
            do {
                v374.m256i_i64[2] = v374.m256i_i64[1];
                v374.m256i_i32[6] = 1;
                v375 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v374.m256i_i64[1] == 0) {
                    // goto LABEL_381;
                }
                v58 = v374.m256i_i64[1].length;
                if ((v374.m256i_i32[6] >= v58) || (v374.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v375);
                if (0 >= 0xFF) {
                    v479 = *v374.m256i_i8;
                    *v374.m256i_i8 = v479;
                } else {
                    v56 = 0 + 1;
                }
                v374.m256i_i32[4] = ++v46;
                v374.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v374.m256i_i64[2] = new DESKeySpec();
            if (v374.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v374.m256i_u64[2]) = *(v374.m256i_u64[1]);
            v374.m256i_i64[1] = v374.m256i_i64[3];
            v374.m256i_i64[2] = v374.m256i_i64[3];
            v374.m256i_i64[3] = v374.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v374.m256i_i64[2] == 0) {
                // goto LABEL_381;
            }
            super.<init>(v374.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v374.m256i_i64[0] == 0) {
                // goto LABEL_381;
            }
            v374.m256i_i64[0] = v374.m256i_i64[0].generateSecret(v374.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v374.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v374.m256i_i64[2] = v65;
            v374.m256i_i32[6] = 8;
            v374.m256i_i64[3] = new byte[8];
            if (v374.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v374.m256i_i64[2] == 0) {
                // goto LABEL_381;
            }
            super.<init>(v374.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v372 == 0) {
                // goto LABEL_381;
            }
            v372.init(v373);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v372 = 17;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v372];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v372 = 0;
            if (((int)(NativeSupport.raw(89213, v408))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v408 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v408);
                v74 = sub_46EF4360ED20(env, 89213, v77);
            }
            v372 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v378 = v56;
            v88 = (-1) + 1;
            v373 = (-1) + 1;
            v89 = (int)(((int)(v373 >>> 32)) >>> 32);
            v374.m256i_i32[2] = 16;
            v89 = (16 + (-1)) + 1;
            v374.m256i_i64[0] = v89;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_381;
            }
            v372 = v74.substring(v373);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v380 = v378;
                v399 = 0;
                v382 = v372;
                v373 = -1;
                if (((int)(NativeSupport.raw(89224, v406))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v406 = v100.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v102 = NewGlobalRef(v406);
                    v99 = sub_46EF4360ED20(env, 89224, v102);
                }
                v374.m256i_i64[0] = v99;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v372 == 0) {
                    // goto LABEL_381;
                }
                v373 = v372.getBytes(v374);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v374.m256i_i64[0] = v373;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v372 == 0) {
                    // goto LABEL_381;
                }
                v373 = v372.doFinal(v374);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CJL.class == 0) {
                    // goto LABEL_4;
                }
                if (CJL.a == 0) {
                    // goto LABEL_4;
                }
                v373 = CJL.a(v373);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v373 == 0) {
                    // goto LABEL_381;
                }
                v373 = v373.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v380) >= 0xFF) {
                    v111 = v373;
                } else {
                    v113 = v380 + 1;
                }
                v383 = v113;
                v374.m256i_i32[0] = v399;
                v374.m256i_i64[0] = v373;
                if (((int)v111) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_381;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v372 = v88 + 16;
                v116 = v88 + 16;
                v373 = __PAIR64__((int)(v372 >>> 32), v382);
                if ((v88 + 16) < ((int)v382)) {
                    v373 = v116;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_381;
                    }
                    v372 = v74.charAt(v373);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v136 = v399 + 1;
                    v81 = v383 + 1;
                    v84 = v399 + 1;
                    if (((int)v383) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(89218, v407))) != 0) {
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
                    v125 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v407 = v125.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v127 = NewGlobalRef(v407);
                    v74 = sub_46EF4360ED20(env, 89218, v127);
                }
                v372 = sub_46EF4360F510(env, v74);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v378 = v383;
                v130 = (-1) + 1;
                v373 = v130;
                v131 = (int)(((int)(v373 >>> 32)) >>> 32);
                v374.m256i_i32[2] = 16;
                v131 = 16 + v130;
                v374.m256i_i64[0] = v131;
                if (v74 == 0) {
                    // goto LABEL_381;
                }
                v372 = v74.substring(v373);
                v93 = v399 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v378 == 0) {
                // goto LABEL_381;
            }
            v378[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v372 = v88 + 16;
            v117 = v88 + 16;
            v373 = __PAIR64__((int)(v372 >>> 32), v382);
            if ((v88 + 16) < ((int)v382)) {
                v373 = v117;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v372 == 0) {
                    // goto LABEL_381;
                }
                v372 = v372.charAt(v373);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v383) == 255) {
                } else {
                    v124 = v383 + 1;
                }
                // goto LABEL_146;
            }
            CJL.b = v378;
            v143 = new ConcurrentHashMap();
            if (v143 != 0) {
                if (v143 == 0) {
                    // goto LABEL_381;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CJL.class == 0) {
                    // goto LABEL_4;
                }
                if (CJL.c == 0) {
                    // goto LABEL_4;
                }
                CJL.c = v143;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v150 = new HashMap();
                if (v150 == 0) {
                    // goto LABEL_4;
                }
                v374.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v150 == 0) {
                    // goto LABEL_381;
                }
                super.<init>(v374);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CJL.class == 0) {
                    // goto LABEL_4;
                }
                if (CJL.g == 0) {
                    // goto LABEL_4;
                }
                CJL.g = v150;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(89227, v405))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v156 = NativeSupport.newString(stack);
                    v405 = v156.intern();
                    v158 = NewGlobalRef(v405);
                    v155 = sub_46EF4360ED20(env, 89227, v158);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v372 = Cipher.getInstance(v155);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v373 = (int)(((int)(v372 >>> 32)) >>> 32);
                v373 = 2;
                if (((int)(NativeSupport.raw(89228, v404))) == 0) {
                    __rdtsc();
                    v164 = NativeSupport.newString(&4522052);
                    v404 = v164.intern();
                    v166 = NewGlobalRef(v404);
                    v163 = sub_46EF4360ED20(env, 89228, v166);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v374.m256i_i64[0] = v163;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v374.m256i_i64[0] = SecretKeyFactory.getInstance(v374);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v374.m256i_i32[2] = 8;
                v170 = new byte[8];
                v374.m256i_i64[1] = v170;
                if (v170 == 0) {
                    // goto LABEL_4;
                }
                v374.m256i_i64[2] = v170;
                v374.m256i_i32[6] = 0;
                v375 = __PAIR64__((int)(v42 >>> 32), v384);
                if ((v374.m256i_i32[6] < v170.length) && (v374.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v170, v374.m256i_u32[6], 1, v375);
                    do {
                        v374.m256i_i64[2] = v374.m256i_i64[1];
                        v379 = 1;
                        v374.m256i_i32[6] = 1;
                        v183 = ((long)(v30 << 8)) >> 56;
                        v375 = (int)(((int)(v183 >>> 32)) >>> 32);
                        v375 = (byte)v183;
                        if (v374.m256i_i64[1] == 0) {
                            // goto LABEL_381;
                        }
                        v186 = v374.m256i_i64[1].length;
                        if ((v374.m256i_i32[6] >= v186) || (v374.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v375);
                        if (v383 >= 0xFF) {
                            v476 = *v374.m256i_i8;
                            *v374.m256i_i8 = v476;
                        } else {
                            v187 = v383 + 1;
                        }
                        v175 = v379 + 1;
                        v374.m256i_i32[4] = v379 + 1;
                        v374.m256i_i32[6] = 8;
                        v174 = 8 + 8;
                        v379 = v187;
                    } while (v174 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v374.m256i_i64[2] = new DESKeySpec();
                    if (v374.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v374.m256i_u64[2]) = *(v374.m256i_u64[1]);
                    v374.m256i_i64[1] = v374.m256i_i64[3];
                    v374.m256i_i64[2] = v374.m256i_i64[3];
                    v374.m256i_i64[3] = v374.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v374.m256i_i64[2] != 0) {
                        super.<init>(v374.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v374.m256i_i64[0] != 0) {
                            v374.m256i_i64[0] = v374.m256i_i64[0].generateSecret(v374.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v197 = new IvParameterSpec();
                            v374.m256i_i64[1] = v197;
                            if (v197 == 0) {
                                // goto LABEL_4;
                            }
                            v374.m256i_i64[2] = v197;
                            v374.m256i_i32[6] = 8;
                            v374.m256i_i64[3] = new byte[8];
                            if (v374.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v374.m256i_i64[2] != 0) {
                                super.<init>(v374.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v372 != 0) {
                                    v372.init(v373);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v372 = 4;
                                    v202 = new long[4];
                                    if (v202 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v372 = 0;
                                    if (((int)(NativeSupport.raw(89229, v403))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v205 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v403 = v205.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v207 = NewGlobalRef(v403);
                                    v204 = sub_46EF4360ED20(env, 89229, v207);
                                    // label LABEL_232:
                                    v372 = sub_46EF4360F510(env, v204);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v373 = 0;
                                    v374.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v385 = v372;
                                    v379 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v204 != 0) {
                                        v372 = v204.substring(v373);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(89230, v402))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v222 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v402 = v222.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v224 = NewGlobalRef(v402);
                                        v221 = sub_46EF4360ED20(env, 89230, v224);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v372 != 0) {
                                            v372 = v372.getBytes(v221);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v373 = 0;
                                            v374.m256i_i64[0] = v372;
                                            v374.m256i_i32[2] = 0;
                                            if (v372 != 0) {
                                                if ((v374.m256i_i32[2] < v372.length) && (v374.m256i_i32[2] >= 0)) {
                                                    v228 = GetPrimitiveArrayCritical(v372, 0);
                                                    v374.m256i_i32[0] = *(v228 + v374.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v372, v228, 2);
                                                    v374.m256i_i64[0] = ((long)v374.m256i_u32[0]) << 56;
                                                    v374.m256i_i64[1] = v372;
                                                    v374.m256i_i32[4] = 1;
                                                    if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                        v230 = GetPrimitiveArrayCritical(v372, 0);
                                                        v374.m256i_i32[2] = *(v230 + v374.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v372, v230, 2);
                                                        v374.m256i_i64[2] = 2;
                                                        v374.m256i_i64[0] = ((long)v374.m256i_u8[8]) << 48;
                                                        v374.m256i_i64[1] = v372;
                                                        if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                            v232 = GetPrimitiveArrayCritical(v372, 0);
                                                            v374.m256i_i32[2] = *(v232 + v374.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v372, v232, 2);
                                                            v374.m256i_i64[2] = 3;
                                                            v374.m256i_i64[0] = ((long)v374.m256i_u8[8]) << 40;
                                                            v374.m256i_i64[1] = v372;
                                                            if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                                v234 = GetPrimitiveArrayCritical(v372, 0);
                                                                v374.m256i_i32[2] = *(v234 + v374.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v372, v234, 2);
                                                                v374.m256i_i64[2] = 4;
                                                                v374.m256i_i64[0] = ((long)v374.m256i_u8[8]) << 32;
                                                                v374.m256i_i64[1] = v372;
                                                                if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                                    v236 = GetPrimitiveArrayCritical(v372, 0);
                                                                    v374.m256i_i32[2] = *(v236 + v374.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v372, v236, 2);
                                                                    v374.m256i_i64[2] = 5;
                                                                    v374.m256i_i64[0] = (int)(v374.m256i_i32[2] << 24);
                                                                    v374.m256i_i64[1] = v372;
                                                                    if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                                        v238 = GetPrimitiveArrayCritical(v372, 0);
                                                                        v374.m256i_i32[2] = *(v238 + v374.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v372, v238, 2);
                                                                        v374.m256i_i64[2] = 6;
                                                                        v374.m256i_i64[0] = v374.m256i_u8[8] << 16;
                                                                        v374.m256i_i64[1] = v372;
                                                                        if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                                            v240 = GetPrimitiveArrayCritical(v372, 0);
                                                                            v374.m256i_i32[2] = *(v240 + v374.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v372, v240, 2);
                                                                            v374.m256i_i64[2] = 7;
                                                                            v374.m256i_i64[0] = (int)(v374.m256i_i16[4] << 8);
                                                                            v374.m256i_i64[1] = v372;
                                                                            if ((v374.m256i_i32[4] < v372.length) && (v374.m256i_i32[4] >= 0)) {
                                                                                v242 = GetPrimitiveArrayCritical(v372, 0);
                                                                                v374.m256i_i32[2] = *(v242 + v374.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v372, v242, 2);
                                                                                v374.m256i_i64[0] = v374.m256i_u8[8];
                                                                                v374.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v374.m256i_u64[1]) = *v374.m256i_i8;
                                                                                v374.m256i_i64[0] = v374.m256i_i64[2];
                                                                                v374.m256i_i32[2] = 8;
                                                                                v244 = new byte[8];
                                                                                v374.m256i_i64[1] = v244;
                                                                                if (v244 != 0) {
                                                                                    v398 = 0 + 1;
                                                                                    while (1) {
                                                                                        v384 = v379;
                                                                                        v385 = v385;
                                                                                        v374.m256i_i64[2] = v244;
                                                                                        v374.m256i_i32[6] = 0;
                                                                                        v375 = (int)(SHIBYTE(v374.m256i_i64[1]));
                                                                                        if (v374.m256i_i32[6] >= v244.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v244, v374.m256i_u32[6], 1, v375, String.class);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 1;
                                                                                        v375 = (int)(SBYTE6(v374.m256i_i64[1]));
                                                                                        v260 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v260) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v375);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 2;
                                                                                        v375 = (int)(SBYTE5(v374.m256i_i64[1]));
                                                                                        v262 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v375);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 3;
                                                                                        v264 = (int)(v374.m256i_i64[1] >>> 32);
                                                                                        v264 = SBYTE4(v374.m256i_i64[1]);
                                                                                        v265 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v265) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v264);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 4;
                                                                                        v267 = v374.m256i_i64[1] >> 24;
                                                                                        v267 = SBYTE3(v374.m256i_i64[1]);
                                                                                        v268 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v268) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v267);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 5;
                                                                                        v270 = v374.m256i_i64[1] >> 16;
                                                                                        v270 = SBYTE2(v374.m256i_i64[1]);
                                                                                        v271 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v271) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v270);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 6;
                                                                                        v273 = v374.m256i_i64[1] >> 8;
                                                                                        v273 = SBYTE1(v374.m256i_i64[1]);
                                                                                        v274 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v274) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v273);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 7;
                                                                                        v375 = (int)(((int)(v374.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v375 = (byte)v374.m256i_i64[1];
                                                                                        v276 = v374.m256i_i64[1].length;
                                                                                        if ((v374.m256i_i32[6] >= v276) || (v374.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v374.m256i_i64[1], v374.m256i_u32[6], 1, v375);
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v374.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_381;
                                                                                        }
                                                                                        v374.m256i_i64[1] = v374.m256i_i64[1].doFinal(v374.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v374.m256i_i32[4] = 0;
                                                                                        if (v374.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_381;
                                                                                        }
                                                                                        v280 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[4] >= v280) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v281 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[2] = *(v281 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v281, 2);
                                                                                        v374.m256i_i64[1] = ((long)v374.m256i_u32[2]) << 56;
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v374.m256i_i32[6] = 1;
                                                                                        v282 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v283 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v283, 2);
                                                                                        v374.m256i_i64[3] = 2;
                                                                                        v374.m256i_i64[1] = ((long)v374.m256i_u8[16]) << 48;
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v284 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v285 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v285, 2);
                                                                                        v374.m256i_i64[3] = 3;
                                                                                        v374.m256i_i64[1] = ((long)v374.m256i_u8[16]) << 40;
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v286 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v287 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v287, 2);
                                                                                        v374.m256i_i64[3] = 4;
                                                                                        v374.m256i_i64[1] = ((long)v374.m256i_u8[16]) << 32;
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v288 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v289 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v289, 2);
                                                                                        v374.m256i_i64[3] = 5;
                                                                                        v374.m256i_i64[1] = (int)(v374.m256i_i32[4] << 24);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v290 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v291 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v291, 2);
                                                                                        v374.m256i_i64[3] = 6;
                                                                                        v374.m256i_i64[1] = v374.m256i_u8[16] << 16;
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v292 = v374.m256i_i64[1].length;
                                                                                        if (v374.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v293 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v293, 2);
                                                                                        v374.m256i_i64[3] = 7;
                                                                                        v374.m256i_i64[1] = (int)(v374.m256i_i16[8] << 8);
                                                                                        v374.m256i_i64[2] = v374.m256i_i64[1];
                                                                                        v294 = v374.m256i_i64[1].length;
                                                                                        if ((v374.m256i_i32[6] >= v294) || (v374.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v374.m256i_i64[1], 0);
                                                                                        v374.m256i_i32[4] = *(v295 + v374.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v374.m256i_i64[1], v295, 2);
                                                                                        v374.m256i_i64[3] = 255;
                                                                                        v374.m256i_i64[1] = v374.m256i_u8[16];
                                                                                        *(v374.m256i_u64[1]) = *v374.m256i_i8;
                                                                                        v374.m256i_i64[0] = v374.m256i_i64[2];
                                                                                        if (v379 >= 0xFF) {
                                                                                        } else {
                                                                                            v296 = v379 + 1;
                                                                                        }
                                                                                        if (v374.m256i_i32[2] != 0) {
                                                                                            if (v202 == 0) {
                                                                                                // goto LABEL_381;
                                                                                            }
                                                                                            if ((((int)v373) >= v202.length) || (((int)v373) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v202, (int)v373, 1, v374.m256i_i64[0], Cipher.class);
                                                                                            v372 = v384;
                                                                                            v373 = v385;
                                                                                            if (((int)v384) < ((int)v385)) {
                                                                                                if (v296 == 255) {
                                                                                                } else {
                                                                                                    v346 = v296 + 1;
                                                                                                }
                                                                                                v373 = v384;
                                                                                                v350 = v384 + 8;
                                                                                                v374.m256i_i32[0] = v384 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(89233, v401))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v315 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v401 = v315.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v317 = NewGlobalRef(v401);
                                                                                                v308 = sub_46EF4360ED20(env, 89233, v317);
                                                                                            }
                                                                                            v372 = sub_46EF4360F510(env, v308);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v372 == 0) {
                                                                                                // goto LABEL_381;
                                                                                            }
                                                                                            if ((((int)v308) >= v372.length) || (((int)v308) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v202, (int)v308, 1, v374.m256i_i64[0], String.class);
                                                                                            v372 = v384;
                                                                                            v373 = v385;
                                                                                            if (((int)v384) >= ((int)v385)) {
                                                                                                CJL.e = v202;
                                                                                                v359 = new ConcurrentHashMap();
                                                                                                if (v359 != 0) {
                                                                                                    if (v359 == 0) {
                                                                                                        // goto LABEL_381;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    CJL.f = v359;
                                                                                                    v372 = 0;
                                                                                                    v372 = new Object[(int)v372];
                                                                                                    if (v372 != 0) {
                                                                                                        v372 = CJL.o(v372);
                                                                                                        CJL.V = v372;
                                                                                                    }
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v296 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v296;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v380 = 0;
                                                                                        v385 = v385;
                                                                                        v373 = v384;
                                                                                        v382 = v384 + 8;
                                                                                        v374.m256i_i32[0] = v384 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v204 == 0) {
                                                                                            // goto LABEL_381;
                                                                                        }
                                                                                        v372 = v204.substring(v373);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(89236, v400))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v320 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v400 = v320.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v322 = NewGlobalRef(v400);
                                                                                            v319 = sub_46EF4360ED20(env, 89236, v322);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v372 == 0) {
                                                                                            // goto LABEL_381;
                                                                                        }
                                                                                        v372 = v372.getBytes(v319);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v373 = v398;
                                                                                        v374.m256i_i64[0] = v372;
                                                                                        v374.m256i_i32[2] = 0;
                                                                                        if (v372 == 0) {
                                                                                            // goto LABEL_381;
                                                                                        }
                                                                                        if (v374.m256i_i32[2] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v325 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[0] = *(v325 + v374.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v325, 2);
                                                                                        v374.m256i_i64[0] = ((long)v374.m256i_u32[0]) << 56;
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        v374.m256i_i32[4] = 1;
                                                                                        if (v374.m256i_i32[4] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v327 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v327, 2);
                                                                                        v374.m256i_i64[2] = 2;
                                                                                        v374.m256i_i64[0] = ((long)v374.m256i_u8[8]) << 48;
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        if (v374.m256i_i32[4] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v329 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v329, 2);
                                                                                        v374.m256i_i64[2] = 3;
                                                                                        v374.m256i_i64[0] = ((long)v374.m256i_u8[8]) << 40;
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        if (v374.m256i_i32[4] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v331 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v331, 2);
                                                                                        v374.m256i_i64[2] = 4;
                                                                                        v374.m256i_i64[0] = ((long)v374.m256i_u8[8]) << 32;
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        if (v374.m256i_i32[4] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v333 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v333, 2);
                                                                                        v374.m256i_i64[2] = 5;
                                                                                        v374.m256i_i64[0] = (int)(v374.m256i_i32[2] << 24);
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        if (v374.m256i_i32[4] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v335 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v335, 2);
                                                                                        v374.m256i_i64[2] = 6;
                                                                                        v374.m256i_i64[0] = v374.m256i_u8[8] << 16;
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        if (v374.m256i_i32[4] >= v372.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v374.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v337 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v337, 2);
                                                                                        v374.m256i_i64[2] = 7;
                                                                                        v374.m256i_i64[0] = (int)(v374.m256i_i16[4] << 8);
                                                                                        v374.m256i_i64[1] = v372;
                                                                                        if ((v374.m256i_i32[4] >= v372.length) || (v374.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v372, 0);
                                                                                        v374.m256i_i32[2] = *(v339 + v374.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v372, v339, 2);
                                                                                        *v374.m256i_i8 = v374.m256i_u8[8] | ((int)v374.m256i_u64[0]);
                                                                                        *(v374.m256i_u64[1]) = *v374.m256i_i8;
                                                                                        v374.m256i_i64[0] = v374.m256i_i64[2];
                                                                                        v374.m256i_i32[2] = 8;
                                                                                        v374.m256i_i64[1] = new byte[8];
                                                                                        v398 = v398 + 1;
                                                                                        if (v374.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_381:
                    // label LABEL_382:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_382;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
