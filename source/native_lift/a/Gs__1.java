package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Gs
public class Gs {

    private int l; // I
    private v4 P; // La/v4;
    private k7 k; // La/k7;
    private String D; // Ljava/lang/String;
    private boolean h; // Z
    private int H; // I
    private static int s; // I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Gs(int arg0, v4 arg1, k7 arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39316100  ((La/AY;)Ljava/lang/String;)
    // lift confidence: low
    public static String i(AY arg0) {
            long v9;
            long v10;
            long v14;
            int v20;
            long v22;
            long v26;
            long v30;
            long v35;
            long v36;
            long v38;
            long v104;
            long v111;
            long v113;
            long v117;
            long v120;
            long v124;
            long v127;
            long v133;
            long v140;
            long v144;
            long v150;
            long v157;
            long v163;
            long v167;
            long v178;
            long v180;
            long v185;
            long v187;
            long v194;
            long v199;
            long v203;
            long v207;
            long v209;
            long v211;
            long v217;
            long v219;
            long v221;
            long v228;
            long v233;
            long v243;
            long v245;
            long v251;
            long v253;
            long v255;
            long v262;
            long v267;
            long v277;
            long v279;
            long v285;
            long v287;
            long v289;
            long v296;
            long v301;
            long v311;
            long v313;
            long v319;
            long v321;
            long v323;
            long v330;
            long v335;
            long v345;
            long v347;
            long v353;
            long v355;
            long v357;
            long v364;
            long v369;
            long v379;
            long v381;
            long v387;
            long v389;
            long v391;
            long v398;
            long v403;
            long v413;
            long v415;
            long v421;
            long v425;
            long v434;
            long v436;
            long v437;

        if (((int)(NativeSupport.raw(81808, v434))) != 0) {
            // goto LABEL_6;
        }
        if (Object.class == 0) {
            // goto LABEL_37;
        }
        if (lookup == 0) {
            // goto LABEL_37;
        }
        v38 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (AQ.class == 0) {
            // goto LABEL_37;
        }
        if (AO.class == 0) {
            // goto LABEL_37;
        }
        if (bN.class == 0) {
            // goto LABEL_37;
        }
        if (bJ.class == 0) {
            // goto LABEL_37;
        }
        if (bP.class == 0) {
            // goto LABEL_37;
        }
        if (b0.class == 0) {
            // goto LABEL_37;
        }
        if (CallSite.class == 0) {
            // goto LABEL_37;
        }
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_211;
        }
        v104 = NativeSupport.raw(a1, 4, Class.class, 0);
        v9 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_211;
        }
        NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
        v9 = env;
        if (String.class == 0) {
            // goto LABEL_211;
        }
        NativeSupport.raw(a1, v104, 1, String.class);
        v9 = env;
        if (MethodType.class == 0) {
            // goto LABEL_211;
        }
        NativeSupport.raw(a1, v104, 2, MethodType.class);
        v9 = env;
        if (Object[].class == 0) {
            // goto LABEL_211;
        }
        NativeSupport.raw(a1, v104, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_37;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_37;
        }
        v111 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_37;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_37;
        }
        v113 = env;
        if (self.findStatic == 0) {
            // label LABEL_386:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_38;
        }
        NativeSupport.raw(a1, "typeSwitch");
        v437 = v38.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (Integer.class == 0) {
            // goto LABEL_37;
        }
        v117 = env;
        v436 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_211;
        }
        v120 = NativeSupport.raw(a1, 2, Class.class, 0);
        v9 = env;
        if (AY.class == 0) {
            // goto LABEL_211;
        }
        NativeSupport.raw(a1, v120, 0, AY.class);
        v120[1] = Integer.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_37;
        }
        v124 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_211;
        }
        v127 = NativeSupport.raw(a1, 9, Object.class, 0, v120, v111);
        v127[0] = v38;
        v127[1] = "typeSwitch";
        v127[2] = v124;
        v127[3] = AQ.class;
        v127[4] = AO.class;
        v127[5] = bN.class;
        v127[6] = bJ.class;
        v127[7] = bP.class;
        v127[8] = b0.class;
        if (InternalUtil.class == 0) {
            // goto LABEL_37;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_37;
        }
        v434 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_37;
        }
        v434 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        v133 = NewGlobalRef(v434);
        v434 = sub_46EF4360ED20(a1, 81808, v133);
        // label LABEL_6:
        v9 = env;
        if (Object.class == 0) {
            // label LABEL_211:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_38;
        }
        v10 = NativeSupport.raw(a1, 2, Object.class, 0);
        v10[0] = arg0;
        if (Integer.class == 0) {
            // goto LABEL_37;
        }
        if (Integer.class == 0) {
            // goto LABEL_37;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_37;
        }
        v14 = Integer.valueOf();
        v10[1] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        // label LABEL_37:
        v36 = NativeSupport.exceptionOccurred();
        // goto LABEL_38;
        switch (v20) {
            case -1:
                if (((int)(NativeSupport.raw(81813, v434))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_37;
                    }
                    if (lookup == 0) {
                        // goto LABEL_37;
                    }
                    v185 = Object.lookup();
                    // goto LABEL_37;
                    v9 = env;
                    if (Class.class == 0) {
                        // goto LABEL_211;
                    }
                    v187 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v9 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
                    v9 = env;
                    if (String.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v187, 1, String.class);
                    v9 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_211;
                    }
                    NativeSupport.raw(a1, v187, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_37;
                    }
                    v194 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_37;
                    }
                    // goto LABEL_37;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_37;
                    }
                    v113 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_386;
                    }
                    v425 = NativeSupport.raw(a1, "a");
                    v185.findStatic();
                    // goto LABEL_37;
                    v9 = env;
                    if (Class.class == 0) {
                        // goto LABEL_211;
                    }
                    v199 = NativeSupport.raw(a1, 2, Class.class, 0, v425, v194);
                    if (Integer.class == 0) {
                        // goto LABEL_37;
                    }
                    v117 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_387;
                    }
                    v203 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v199[0] = v203;
                    if (Long.class == 0) {
                        // goto LABEL_37;
                    }
                    v117 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_387;
                    }
                    v207 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v199[1] = v207;
                    if (MethodType.class == 0) {
                        // goto LABEL_37;
                    }
                    v209 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_37;
                    }
                    v9 = env;
                    if (Object.class == 0) {
                        // goto LABEL_211;
                    }
                    v211 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
                    v211[0] = v185;
                    v211[1] = "f";
                    v211[2] = v209;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_37;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_37;
                    }
                    v434 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_37;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_37;
                    }
                    v434 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_37;
                    }
                    v217 = NewGlobalRef(v434);
                    v434 = sub_46EF4360ED20(a1, 81813, v217);
                }
                v9 = env;
                if (Object.class == 0) {
                    // goto LABEL_211;
                }
                v22 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_37;
                }
                if (Integer.class == 0) {
                    // goto LABEL_37;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_37;
                }
                v26 = Integer.valueOf();
                v22[0] = v26;
                if (NativeSupport.hasException()) {
                    // goto LABEL_37;
                }
                if (Long.class == 0) {
                    // goto LABEL_37;
                }
                if (Long.class == 0) {
                    // goto LABEL_37;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_37;
                }
                v30 = Long.valueOf();
                v22[1] = v30;
                if (NativeSupport.hasException()) {
                    // goto LABEL_37;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_37;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_37;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_37;
                }
                InternalUtil.invokeSpread();
                v35 = env;
                if (NativeSupport.hasException()) {
                    v36 = NativeSupport.raw(a1);
                    // goto LABEL_38;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_37;
                }
                return null;
            case 0:
                if ((arg0 instanceof AQ) == 0) {
                    // goto LABEL_179;
                }
                if (((int)(NativeSupport.raw(81815, v434))) != 0) {
                    // goto LABEL_148;
                }
                v321 = Object.lookup();
                v323 = new Class[3];
                v323[0] = MethodHandles.Lookup.class;
                v323[1] = String.class;
                v323[2] = MethodType.class;
                v330 = MethodType.methodType();
                v321.findStatic();
                v335 = new Class[2];
                v335[0] = Integer.TYPE;
                v335[1] = Long.TYPE;
                v345 = MethodType.methodType();
                v347 = new Object[3];
                v347[0] = v321;
                v347[1] = "f";
                v347[2] = v345;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v353 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 81815, v353);
                // label LABEL_148:
                v150 = new Object[2];
                // goto LABEL_150;
                return null;
            case 1:
                if ((arg0 instanceof AO) == 0) {
                    // goto LABEL_179;
                }
                if (((int)(NativeSupport.raw(81816, v434))) != 0) {
                    // goto LABEL_132;
                }
                v253 = Object.lookup();
                v255 = new Class[3];
                v255[0] = MethodHandles.Lookup.class;
                v255[1] = String.class;
                v255[2] = MethodType.class;
                v262 = MethodType.methodType();
                v253.findStatic();
                v267 = new Class[2];
                v267[0] = Integer.TYPE;
                v267[1] = Long.TYPE;
                v277 = MethodType.methodType();
                v279 = new Object[3];
                v279[0] = v253;
                v279[1] = "f";
                v279[2] = v277;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v285 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 81816, v285);
                // label LABEL_132:
                v150 = new Object[2];
                // label LABEL_150:
                v163 = Integer.valueOf();
                v150[0] = v163;
                v167 = Long.valueOf();
                v150[1] = v167;
                InternalUtil.invokeSpread();
                // goto LABEL_178;
                return null;
            case 2:
                if ((arg0 instanceof bN) == 0) {
                    // label LABEL_179:
                    // goto LABEL_117;
                }
                if (((int)(NativeSupport.raw(81817, v434))) != 0) {
                    // goto LABEL_138;
                }
                v287 = Object.lookup();
                v289 = new Class[3];
                v289[0] = MethodHandles.Lookup.class;
                v289[1] = String.class;
                v289[2] = MethodType.class;
                v296 = MethodType.methodType();
                v287.findStatic();
                v301 = new Class[2];
                v301[0] = Integer.TYPE;
                v301[1] = Long.TYPE;
                v311 = MethodType.methodType();
                v313 = new Object[3];
                v313[0] = v287;
                v313[1] = "f";
                v313[2] = v311;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v319 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 81817, v319);
                // label LABEL_138:
                v140 = new Object[2];
                v157 = Integer.valueOf();
                v140[0] = v157;
                // goto LABEL_174;
                return null;
            case 3:
                if ((arg0 instanceof bJ) == 0) {
                    // goto LABEL_180;
                }
                if (((int)(NativeSupport.raw(81818, v434))) != 0) {
                    // goto LABEL_122;
                }
                v219 = Object.lookup();
                v221 = new Class[3];
                v221[0] = MethodHandles.Lookup.class;
                v221[1] = String.class;
                v221[2] = MethodType.class;
                v228 = MethodType.methodType();
                v219.findStatic();
                v233 = new Class[2];
                v233[0] = Integer.TYPE;
                v233[1] = Long.TYPE;
                v243 = MethodType.methodType();
                v245 = new Object[3];
                v245[0] = v219;
                v245[1] = "f";
                v245[2] = v243;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v251 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 81818, v251);
                // label LABEL_122:
                v140 = new Object[2];
                v144 = Integer.valueOf();
                v140[0] = v144;
                // goto LABEL_174;
                return null;
            case 4:
                if ((arg0 instanceof bP) == 0) {
                    // goto LABEL_180;
                }
                if (((int)(NativeSupport.raw(81819, v434))) != 0) {
                    // goto LABEL_162;
                }
                v355 = Object.lookup();
                v357 = new Class[3];
                v357[0] = MethodHandles.Lookup.class;
                v357[1] = String.class;
                v357[2] = MethodType.class;
                v364 = MethodType.methodType();
                v355.findStatic();
                v369 = new Class[2];
                v369[0] = Integer.TYPE;
                v369[1] = Long.TYPE;
                v379 = MethodType.methodType();
                v381 = new Object[3];
                v381[0] = v355;
                v381[1] = "f";
                v381[2] = v379;
                v434 = InternalUtil.invokeMethodHandle();
                v434 = InternalUtil.spreadOf();
                v387 = NewGlobalRef(v434);
                v434 = sub_46EF4360ED20(a1, 81819, v387);
                // label LABEL_162:
                v140 = new Object[2];
                // goto LABEL_170;
                return null;
            case 5:
                if ((arg0 instanceof b0) != 0) {
                    if (((int)(NativeSupport.raw(81820, v434))) == 0) {
                        v389 = Object.lookup();
                        return null;
                        v391 = new Class[3];
                        v391[0] = MethodHandles.Lookup.class;
                        v391[1] = String.class;
                        v391[2] = MethodType.class;
                        v398 = MethodType.methodType();
                        return null;
                        v389.findStatic();
                        return null;
                        v403 = new Class[2];
                        v403[0] = Integer.TYPE;
                        v403[1] = Long.TYPE;
                        v413 = MethodType.methodType();
                        v415 = new Object[3];
                        v415[0] = v389;
                        v415[1] = "f";
                        v415[2] = v413;
                        v434 = InternalUtil.invokeMethodHandle();
                        v434 = InternalUtil.spreadOf();
                        v421 = NewGlobalRef(v434);
                        v434 = sub_46EF4360ED20(a1, 81820, v421);
                    }
                    v140 = new Object[2];
                    // label LABEL_170:
                    v178 = Integer.valueOf();
                    v140[0] = v178;
                    // label LABEL_174:
                    v180 = Long.valueOf();
                    v140[1] = v180;
                    InternalUtil.invokeSpread();
                    // label LABEL_178:
                } else {
                    // label LABEL_180:
                    // goto LABEL_118;
                }
                break;
            default:
                return null;
        }
    }

    // native EA: 0x46ef3931b170  (()I)
    // lift confidence: high
    public int l() {
            return self.l;
    }

    // native EA: 0x46ef3931b270  (([Ljava/lang/Object;)La/v4;)
    // lift confidence: high
     v4 P(Object[] arg0) {
            return self.P;
    }

    // native EA: 0x46ef3931b370  (([Ljava/lang/Object;)La/k7;)
    // lift confidence: high
     k7 n(Object[] arg0) {
            return self.k;
    }

    // native EA: 0x46ef3931b470  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence s() {
        if (self.k != 0) {
            self.k.B2();
        }
            return self.k.B2();
    }

    // native EA: 0x46ef3931b630  (()Ljava/lang/String;)
    // lift confidence: high
    public String f() {
            return self.D;
    }

    // native EA: 0x46ef3931b730  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int Y(Object[] arg0) {
            return self.H;
    }

    // native EA: 0x46ef3931b830  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean Z(Object[] arg0) {
            long v7;

        if (self.k != 0) {
            v7 = self.k.Qi();
            if ((v7 != 0) && (bu.class != 0)) {
                v7 instanceof bu;
            }
        }
            return v7 instanceof bu;
    }

    // native EA: 0x46ef3931ba30  (()Ljava/lang/String;)
    // lift confidence: low
    public String d() {
            long v8;
            long v9;
            long v14;
            long v15;
            long v16;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v32;
            long v35;
            long v37;
            long v44;
            long v49;
            long v58;
            long v60;
            long v66;
            long v69;
            long v73;
            long v77;
            long v81;
            long v83;
            long v85;
            long v89;
            long v93;
            long v97;
            long v99;
            long v101;
            long v104;
            long v108;
            long v110;
            long v114;
            long v118;
            long v122;
            long v124;
            long v126;
            long v132;
            long v134;
            long v136;
            long v143;
            long v148;
            long v158;
            long v160;
            long v166;
            long v169;
            long v172;
            long v173;
            Object[] v174 = new Object[12];

        v8 = Gs.a ^ 0x6FBF675AB815;
        v9 = Gs.a ^ 0x23A6BF9270BD;
        if (Object.class == 0) {
            // goto LABEL_11;
        }
        // goto LABEL_11;
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        v14 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_122;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        v15 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        if (Gs.class == 0) {
            // goto LABEL_11;
        }
        if (self.h == 0) {
            // goto LABEL_11;
        }
        if (self == 0) {
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_11;
            // goto LABEL_123;
        }
        v173 = self.h(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        if (((int)v173) != 0) {
            v173 = 851;
            if (((int)(NativeSupport.raw(81821, v172))) != 0) {
                // goto LABEL_64;
            }
            // label LABEL_11:
            v16 = NativeSupport.exceptionOccurred();
            // goto LABEL_12;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            // label LABEL_122:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_12;
            NativeSupport.raw(a1, v101, 2, v104);
            if (methodType == 0) {
                // goto LABEL_11;
            }
            v108 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
            // goto LABEL_11;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_11;
            }
            v110 = env;
            if (self.findStatic == 0) {
                v16 = NativeSupport.raw(a1);
                // label LABEL_12:
                v19 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v16, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(81822, v172))) == 0) {
                            v35 = Object.lookup();
                            return null;
                            v37 = new Class[3];
                            v37[0] = MethodHandles.Lookup.class;
                            v37[1] = String.class;
                            v37[2] = MethodType.class;
                            v44 = MethodType.methodType();
                            return null;
                            v35.findStatic();
                            return null;
                            v49 = new Class[3];
                            v49[0] = Object.class;
                            v49[1] = Long.TYPE;
                            v49[2] = Long.TYPE;
                            v58 = MethodType.methodType();
                            v60 = new Object[3];
                            v60[0] = v35;
                            v60[1] = "\u00fa";
                            v60[2] = v58;
                            v172 = InternalUtil.invokeMethodHandle();
                            v172 = InternalUtil.spreadOf();
                            v66 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(a1, 81822, v66);
                        }
                        v21 = new Object[3];
                        v21[0] = v16;
                        v26 = Long.valueOf();
                        v21[1] = v26;
                        v27 = Long.valueOf();
                        v21[2] = v27;
                        v31 = InternalUtil.invokeSpread();
                        if (v31 == 0) {
                            return null;
                        }
                        v32 = env;
                        // label LABEL_28:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v32 = env;
                // goto LABEL_28;
            }
            v169 = NativeSupport.raw(a1, "a");
            v99.findStatic();
            // goto LABEL_11;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v114 = NativeSupport.raw(a1, 2, Class.class, 0, v169, v108, InternalUtil.class);
            if (Integer.class == 0) {
                // goto LABEL_11;
            }
            v83 = env;
            v118 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v114[0] = v118;
            if (Long.class == 0) {
                // goto LABEL_11;
            }
            v83 = env;
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v114[1] = v122;
            if (MethodType.class == 0) {
                // goto LABEL_11;
            }
            v124 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
            v14 = env;
            v126 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
            v126[0] = v99;
            v126[1] = "f";
            v126[2] = v124;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 81821, v132);
            // label LABEL_64:
            v14 = env;
            v69 = NativeSupport.raw(a1, 2, Object.class, 0);
            v73 = Integer.valueOf();
            v69[0] = v73;
            v77 = Long.valueOf();
            v69[1] = v77;
            v81 = InternalUtil.invokeSpread();
            return null;
            // goto LABEL_11;
            // goto LABEL_122;
            // goto LABEL_11;
            // goto LABEL_122;
            // label LABEL_123:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_12;
        }
        v173 = 27297;
        if (((int)(NativeSupport.raw(81823, v172))) == 0) {
            v134 = Object.lookup();
            return null;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return null;
            v134.findStatic();
            return null;
            v148 = new Class[2];
            v148[0] = Integer.TYPE;
            v148[1] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v134;
            v160[1] = "f";
            v160[2] = v158;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 81823, v166);
        }
        v85 = new Object[2];
        v89 = Integer.valueOf();
        v85[0] = v89;
        v93 = Long.valueOf();
        v85[1] = v93;
        v97 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3931da80  (()Ljava/lang/String;)
    // lift confidence: low
    public String s() {
            long v8;
            long v9;
            long v14;
            long v15;
            long v16;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v32;
            long v35;
            long v37;
            long v44;
            long v49;
            long v58;
            long v60;
            long v66;
            long v69;
            long v73;
            long v77;
            long v81;
            long v83;
            long v85;
            long v89;
            long v93;
            long v97;
            long v99;
            long v101;
            long v104;
            long v108;
            long v110;
            long v114;
            long v118;
            long v122;
            long v124;
            long v126;
            long v132;
            long v134;
            long v136;
            long v143;
            long v148;
            long v158;
            long v160;
            long v166;
            long v169;
            long v172;
            long v173;
            Object[] v174 = new Object[12];

        v8 = Gs.a ^ 0x2FD180C23193;
        v9 = Gs.a ^ 0x663A28B32D33;
        if (Object.class == 0) {
            // goto LABEL_11;
        }
        // goto LABEL_11;
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        v14 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_122;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        v15 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        if (Gs.class == 0) {
            // goto LABEL_11;
        }
        if (self.x == 0) {
            // goto LABEL_11;
        }
        if (self == 0) {
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_11;
            // goto LABEL_123;
        }
        v173 = self.x(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        if (((int)v173) != 0) {
            v173 = 23683;
            if (((int)(NativeSupport.raw(81824, v172))) != 0) {
                // goto LABEL_64;
            }
            // label LABEL_11:
            v16 = NativeSupport.exceptionOccurred();
            // goto LABEL_12;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v14 = env;
            // label LABEL_122:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_12;
            NativeSupport.raw(a1, v101, 2, v104);
            if (methodType == 0) {
                // goto LABEL_11;
            }
            v108 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
            // goto LABEL_11;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_11;
            }
            v110 = env;
            if (self.findStatic == 0) {
                v16 = NativeSupport.raw(a1);
                // label LABEL_12:
                v19 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v16, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(81825, v172))) == 0) {
                            v35 = Object.lookup();
                            return null;
                            v37 = new Class[3];
                            v37[0] = MethodHandles.Lookup.class;
                            v37[1] = String.class;
                            v37[2] = MethodType.class;
                            v44 = MethodType.methodType();
                            return null;
                            v35.findStatic();
                            return null;
                            v49 = new Class[3];
                            v49[0] = Object.class;
                            v49[1] = Long.TYPE;
                            v49[2] = Long.TYPE;
                            v58 = MethodType.methodType();
                            v60 = new Object[3];
                            v60[0] = v35;
                            v60[1] = "\u00fa";
                            v60[2] = v58;
                            v172 = InternalUtil.invokeMethodHandle();
                            v172 = InternalUtil.spreadOf();
                            v66 = NewGlobalRef(v172);
                            v172 = sub_46EF4360ED20(a1, 81825, v66);
                        }
                        v21 = new Object[3];
                        v21[0] = v16;
                        v26 = Long.valueOf();
                        v21[1] = v26;
                        v27 = Long.valueOf();
                        v21[2] = v27;
                        v31 = InternalUtil.invokeSpread();
                        if (v31 == 0) {
                            return null;
                        }
                        v32 = env;
                        // label LABEL_28:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v32 = env;
                // goto LABEL_28;
            }
            v169 = NativeSupport.raw(a1, "a");
            v99.findStatic();
            // goto LABEL_11;
            v14 = env;
            if (Class.class == 0) {
                // goto LABEL_122;
            }
            v114 = NativeSupport.raw(a1, 2, Class.class, 0, v169, v108, InternalUtil.class);
            if (Integer.class == 0) {
                // goto LABEL_11;
            }
            v83 = env;
            v118 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v114[0] = v118;
            if (Long.class == 0) {
                // goto LABEL_11;
            }
            v83 = env;
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v114[1] = v122;
            if (MethodType.class == 0) {
                // goto LABEL_11;
            }
            v124 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
            v14 = env;
            v126 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
            v126[0] = v99;
            v126[1] = "f";
            v126[2] = v124;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 81824, v132);
            // label LABEL_64:
            v14 = env;
            v69 = NativeSupport.raw(a1, 2, Object.class, 0);
            v73 = Integer.valueOf();
            v69[0] = v73;
            v77 = Long.valueOf();
            v69[1] = v77;
            v81 = InternalUtil.invokeSpread();
            return null;
            // goto LABEL_11;
            // goto LABEL_122;
            // goto LABEL_11;
            // goto LABEL_122;
            // label LABEL_123:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_12;
        }
        v173 = 2793;
        if (((int)(NativeSupport.raw(81826, v172))) == 0) {
            v134 = Object.lookup();
            return null;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return null;
            v134.findStatic();
            return null;
            v148 = new Class[2];
            v148[0] = Integer.TYPE;
            v148[1] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v134;
            v160[1] = "f";
            v160[2] = v158;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 81826, v166);
        }
        v85 = new Object[2];
        v89 = Integer.valueOf();
        v85[0] = v89;
        v93 = Long.valueOf();
        v85[1] = v93;
        v97 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3931f970  (([Ljava/lang/Object;)F)
    // lift confidence: low
     float I(Object[] arg0) {
            byte v8;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            int v31;
            long v35;
            long v41;
            long v42;
            long v46;
            long v53;
            long v55;
            long v61;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v93;
            long v97;
            int v99;
            long v102;
            long v108;
            long v109;
            long v114;
            long v115;
            long v117;
            long v119;
            long v126;
            long v134;
            long v137;
            long v146;
            long v148;
            long v154;
            long v160;
            long v168;
            long v172;
            long v178;
            long v181;
            long v185;
            long v188;
            long v194;
            long v197;
            long v200;
            long v201;
            long v207;
            long v210;
            long v212;
            long v214;
            long v215;
            long v216;
            byte v220;
            long v222;
            long v224;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v244;
            long v246;
            long v250;
            long v251;
            long v253;
            long v255;
            long v261;
            long v262;
            long v266;
            long v267;
            long v272;
            long v274;
            long v281;
            long v286;
            long v289;
            long v297;
            long v299;
            long v305;
            long v307;
            long v309;
            long v311;
            long v318;
            long v327;
            long v336;
            long v338;
            long v344;
            long v346;
            long v352;
            long v357;
            long v366;
            long v367;
            long v368;
            long v369;

        if (arg0 == 0) {
            // goto LABEL_226;
        }
        if (arg0.length <= 0) {
            // goto LABEL_227;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_48:
            // goto LABEL_227;
        }
        if (arg0[0] == 0) {
            // goto LABEL_226;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.k == 0) {
            // goto LABEL_226;
        }
        v17 = self.k.Qi();
        if (((int)(NativeSupport.raw(81827, v366))) == 0) {
            v53 = Object.lookup();
            return 0.0f;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v61 = MethodType.methodType();
            return 0.0f;
            v53.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v53;
            v80[1] = "\u00fa";
            v80[2] = v78;
            v366 = InternalUtil.invokeMethodHandle();
            v366 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 81827, v86);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v31 = v29.intValue();
        if (v31 != 0) {
            // goto LABEL_32;
        }
        if (((int)(NativeSupport.raw(81828, v366))) != 0) {
            // label LABEL_81:
            v88 = env;
            v89 = NativeSupport.raw(a1, 2, Object.class, 0);
            v89[0] = v17;
            v93 = Integer.valueOf();
            v89[1] = v93;
            v97 = InternalUtil.invokeSpread();
            v99 = v97.intValue();
            if (v99 != 0) {
                if (v99 != 1) {
                    return 0.0f;
                }
                if ((v17 instanceof bJ) != 0) {
                    if (((int)(NativeSupport.raw(81832, v366))) == 0) {
                        v309 = Object.lookup();
                        return 0.0f;
                        v311 = new Class[3];
                        v311[0] = MethodHandles.Lookup.class;
                        v311[1] = String.class;
                        v311[2] = MethodType.class;
                        v318 = MethodType.methodType();
                        return 0.0f;
                        v367 = v309.findStatic();
                        v327 = new Class[3];
                        v327[0] = Object.class;
                        v327[1] = Long.TYPE;
                        v327[2] = Long.TYPE;
                        v336 = MethodType.methodType();
                        v338 = new Object[3];
                        v338[0] = v309;
                        v338[1] = "\u00e2";
                        v338[2] = v336;
                        v366 = InternalUtil.invokeMethodHandle();
                        v366 = InternalUtil.spreadOf();
                        v344 = NewGlobalRef(v366);
                        v366 = sub_46EF4360ED20(a1, 81832, v344);
                    }
                    v102 = new Object[3];
                    v102[0] = v17;
                    v108 = Long.valueOf();
                    v102[1] = v108;
                    v109 = Long.valueOf();
                    v102[2] = v109;
                    v46 = InternalUtil.invokeSpread();
                    // goto LABEL_43;
                }
                // goto LABEL_111;
            }
            // label LABEL_32:
            if ((v17 instanceof bN) != 0) {
                if (((int)(NativeSupport.raw(81831, v366))) == 0) {
                    v117 = Object.lookup();
                    return 0.0f;
                    v119 = new Class[3];
                    v119[0] = MethodHandles.Lookup.class;
                    v119[1] = String.class;
                    v119[2] = MethodType.class;
                    v126 = MethodType.methodType();
                    return 0.0f;
                    v117.findStatic();
                    v134 = new Class[3];
                    v137 = env;
                    NativeSupport.raw(a1, v134, 0, Object.class);
                    v134[1] = Long.TYPE;
                    v134[2] = Long.TYPE;
                    v146 = MethodType.methodType();
                    v148 = new Object[3];
                    v148[0] = v117;
                    v148[1] = "\u00e2";
                    v148[2] = v146;
                    v366 = InternalUtil.invokeMethodHandle();
                    v366 = InternalUtil.spreadOf();
                    v154 = NewGlobalRef(v366);
                    v366 = sub_46EF4360ED20(a1, 81831, v154);
                }
                v35 = new Object[3];
                v35[0] = v17;
                v41 = Long.valueOf();
                v35[1] = v41;
                v42 = Long.valueOf();
                v35[2] = v42;
                v46 = InternalUtil.invokeSpread();
                // label LABEL_43:
                v46.doubleValue();
                return 0.0f;
            }
            // label LABEL_111:
            // goto LABEL_48;
            // goto LABEL_110;
            // label LABEL_169:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        v114 = Object.lookup();
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_169;
        }
        v160 = NativeSupport.raw(a1, 4, Class.class, 0);
        v88 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
        v88 = env;
        if (String.class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, v160, 1, String.class);
        v88 = env;
        if (MethodType.class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, v160, 2, MethodType.class);
        v88 = env;
        if (Object[].class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, v160, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_110;
        }
        v168 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_110;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v172 = env;
        if (self.findStatic == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, "typeSwitch");
        v368 = v114.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Integer.class == 0) {
            // goto LABEL_110;
        }
        v178 = env;
        if (Integer.TYPE == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        v369 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_169;
        }
        v181 = NativeSupport.raw(a1, 2, Class.class, 0);
        v88 = env;
        if (AY.class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, v181, 0, AY.class);
        v181[1] = Integer.TYPE;
        v185 = MethodType.methodType();
        v88 = env;
        if (Object.class == 0) {
            // goto LABEL_169;
        }
        v188 = NativeSupport.raw(a1, 5, Object.class, 0, v181, v168);
        v188[0] = v114;
        v188[1] = "typeSwitch";
        v188[2] = v185;
        v188[3] = bN.class;
        v188[4] = bJ.class;
        v366 = InternalUtil.invokeMethodHandle();
        v366 = InternalUtil.spreadOf();
        v194 = NewGlobalRef(v366);
        v366 = sub_46EF4360ED20(a1, 81828, v194);
        // goto LABEL_81;
        // label LABEL_110:
        v115 = NativeSupport.exceptionOccurred();
        // label LABEL_170:
        v197 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_259:
            v267 = env;
            // goto LABEL_260;
        }
        if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
            v216 = env;
            // label LABEL_186:
            v220 = NativeSupport.raw(a1, v115, Pl.class);
            // goto LABEL_213;
        }
        if (((int)(NativeSupport.raw(81829, v366))) != 0) {
            // goto LABEL_173;
        }
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        if (lookup == 0) {
            // goto LABEL_190;
        }
        v222 = Object.lookup();
        // goto LABEL_190;
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_210;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v200 = env;
        // label LABEL_210:
        v215 = NativeSupport.raw(a1);
        // goto LABEL_211;
        NativeSupport.raw(a1, v224, 2, v227);
        if (methodType == 0) {
            // goto LABEL_190;
        }
        v231 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // goto LABEL_190;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        v233 = env;
        if (self.findStatic == 0) {
            v215 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v357 = NativeSupport.raw(a1, "c");
        v222.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (Pl.class == 0) {
            v266 = NativeSupport.exceptionOccurred();
            // label LABEL_225:
            v267 = env;
            // label LABEL_260:
            NativeSupport.raw(a1, v266);
            return 0.0f;
        }
        v238 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v239 = NativeSupport.raw(a1, 3, Class.class, 0, v357, v231);
        v238 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v239, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        v244 = env;
        if (Long.TYPE == 0) {
            v251 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v246;
        v239[2] = Long.TYPE;
        // label LABEL_209:
        // label LABEL_309:
        v216 = env;
        // goto LABEL_186;
        v238 = env;
        if (Object.class == 0) {
            // label LABEL_308:
            v251 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v346 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
        v346[0] = v222;
        v346[1] = "\u00fa";
        v346[2] = v250;
        if (InternalUtil.class == 0) {
            // goto LABEL_209;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_209;
        }
        v366 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_209;
        }
        v366 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v352 = NewGlobalRef(v366);
        v366 = sub_46EF4360ED20(a1, 81829, v352);
        // label LABEL_173:
        v200 = env;
        if (Object.class == 0) {
            // goto LABEL_210;
        }
        v201 = NativeSupport.raw(a1, 3, Object.class, 0);
        v201[0] = v251;
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_190;
        }
        v207 = Long.valueOf();
        v201[1] = v207;
        // label LABEL_190:
        v215 = NativeSupport.exceptionOccurred();
        // goto LABEL_211;
        v212 = v210.method();
        v214 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v212 != 0) {
                Throw(v212);
            } else {
                v307 = env;
                if (NullPointerException.class == 0) {
                    v215 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_190;
        v215 = NativeSupport.raw(a1);
        // label LABEL_211:
        v253 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_259;
        }
        v220 = NativeSupport.raw(a1, v215, Pl.class);
        // label LABEL_213:
        if (v220 == 0) {
            // goto LABEL_259;
        }
        if (((int)(NativeSupport.raw(81830, v366))) == 0) {
            v272 = Object.lookup();
            return 0.0f;
            v274 = new Class[3];
            v274[0] = MethodHandles.Lookup.class;
            v274[1] = String.class;
            v274[2] = MethodType.class;
            v281 = MethodType.methodType();
            return 0.0f;
            v272.findStatic();
            return 0.0f;
            v286 = new Class[3];
            v289 = env;
            NativeSupport.raw(a1, v286, 0, Object.class);
            v286[1] = Long.TYPE;
            v286[2] = Long.TYPE;
            v297 = MethodType.methodType();
            v299 = new Object[3];
            v299[0] = v272;
            v299[1] = "\u00fa";
            v299[2] = v297;
            v366 = InternalUtil.invokeMethodHandle();
            v366 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 81830, v305);
        }
        v255 = new Object[3];
        v255[0] = v215;
        v261 = Long.valueOf();
        v255[1] = v261;
        v262 = Long.valueOf();
        v255[2] = v262;
        v266 = InternalUtil.invokeSpread();
        if (v266 != 0) {
            // goto LABEL_225;
        }
        // label LABEL_226:
        // label LABEL_227:
    }

    // native EA: 0x46ef39323550  (([Ljava/lang/Object;)F)
    // lift confidence: low
     float x(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v31;
            long v34;
            long v40;
            long v41;
            long v45;
            long v51;
            long v53;
            long v56;
            long v62;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v88;
            long v89;
            long v93;
            long v97;
            int v99;
            long v102;
            long v108;
            long v109;
            long v114;
            long v115;
            long v117;
            long v119;
            long v126;
            long v134;
            long v137;
            long v146;
            long v148;
            long v154;
            long v156;
            long v158;
            long v160;
            long v168;
            long v172;
            long v178;
            long v181;
            long v185;
            long v188;
            long v194;
            long v197;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            long v214;
            long v215;
            long v216;
            byte v220;
            long v222;
            long v224;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v244;
            long v246;
            long v250;
            long v251;
            long v253;
            long v255;
            long v261;
            long v262;
            long v266;
            long v267;
            long v272;
            long v274;
            long v281;
            long v286;
            long v289;
            long v297;
            long v299;
            long v305;
            long v307;
            long v309;
            long v311;
            long v318;
            long v327;
            long v336;
            long v338;
            long v344;
            long v346;
            long v352;
            long v356;
            long v365;
            long v366;
            long v367;
            long v368;

        if (arg0 == 0) {
            // goto LABEL_226;
        }
        if (arg0.length <= 0) {
            // goto LABEL_227;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_49:
            // goto LABEL_227;
        }
        if (arg0[0] == 0) {
            // goto LABEL_226;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(81833, v365))) == 0) {
            v51 = Object.lookup();
            return 0.0f;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v62 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "\u00fa";
            v79[2] = v77;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 81833, v85);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (self.k == 0) {
            // goto LABEL_226;
        }
        v31 = self.k.Qi();
        if (v27 != 0) {
            // goto LABEL_33;
        }
        if (((int)(NativeSupport.raw(81834, v365))) != 0) {
            // label LABEL_81:
            v88 = env;
            v89 = NativeSupport.raw(a1, 2, Object.class, 0);
            v89[0] = v31;
            v93 = Integer.valueOf();
            v89[1] = v93;
            v97 = InternalUtil.invokeSpread();
            v99 = v97.intValue();
            if (v99 != 0) {
                if (v99 != 1) {
                    return 0.0f;
                }
                if ((v31 instanceof bJ) != 0) {
                    if (((int)(NativeSupport.raw(81838, v365))) == 0) {
                        v309 = Object.lookup();
                        return 0.0f;
                        v311 = new Class[3];
                        v311[0] = MethodHandles.Lookup.class;
                        v311[1] = String.class;
                        v311[2] = MethodType.class;
                        v318 = MethodType.methodType();
                        return 0.0f;
                        v366 = v309.findStatic();
                        v327 = new Class[3];
                        v327[0] = Object.class;
                        v327[1] = Long.TYPE;
                        v327[2] = Long.TYPE;
                        v336 = MethodType.methodType();
                        v338 = new Object[3];
                        v338[0] = v309;
                        v338[1] = "\u00e2";
                        v338[2] = v336;
                        v365 = InternalUtil.invokeMethodHandle();
                        v365 = InternalUtil.spreadOf();
                        v344 = NewGlobalRef(v365);
                        v365 = sub_46EF4360ED20(a1, 81838, v344);
                    }
                    v102 = new Object[3];
                    v102[0] = v31;
                    v108 = Long.valueOf();
                    v102[1] = v108;
                    v109 = Long.valueOf();
                    v102[2] = v109;
                    v45 = InternalUtil.invokeSpread();
                    // goto LABEL_44;
                }
                // goto LABEL_111;
            }
            // label LABEL_33:
            if ((v31 instanceof bN) != 0) {
                if (((int)(NativeSupport.raw(81837, v365))) == 0) {
                    v117 = Object.lookup();
                    return 0.0f;
                    v119 = new Class[3];
                    v119[0] = MethodHandles.Lookup.class;
                    v119[1] = String.class;
                    v119[2] = MethodType.class;
                    v126 = MethodType.methodType();
                    return 0.0f;
                    v117.findStatic();
                    v134 = new Class[3];
                    v137 = env;
                    NativeSupport.raw(a1, v134, 0, Object.class);
                    v134[1] = Long.TYPE;
                    v134[2] = Long.TYPE;
                    v146 = MethodType.methodType();
                    v148 = new Object[3];
                    v148[0] = v117;
                    v148[1] = "\u00e2";
                    v148[2] = v146;
                    v365 = InternalUtil.invokeMethodHandle();
                    v365 = InternalUtil.spreadOf();
                    v154 = NewGlobalRef(v365);
                    v365 = sub_46EF4360ED20(a1, 81837, v154);
                }
                v34 = new Object[3];
                v34[0] = v31;
                v40 = Long.valueOf();
                v34[1] = v40;
                v41 = Long.valueOf();
                v34[2] = v41;
                v45 = InternalUtil.invokeSpread();
                // label LABEL_44:
                v45.doubleValue();
                return 0.0f;
            }
            // label LABEL_111:
            // goto LABEL_49;
            // goto LABEL_110;
            // goto LABEL_169;
        }
        // label LABEL_110:
        v115 = NativeSupport.exceptionOccurred();
        // goto LABEL_170;
        v88 = env;
        v160 = NativeSupport.raw(a1, 4, Class.class, 0);
        v88 = env;
        NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
        v88 = env;
        NativeSupport.raw(a1, v160, 1, String.class);
        v88 = env;
        NativeSupport.raw(a1, v160, 2, MethodType.class);
        v88 = env;
        NativeSupport.raw(a1, v160, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_110;
        }
        v168 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_110;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v172 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v367 = v114.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Integer.class == 0) {
                // goto LABEL_110;
            }
            v178 = env;
            v368 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v88 = env;
            v181 = NativeSupport.raw(a1, 2, Class.class, 0);
            v88 = env;
            NativeSupport.raw(a1, v181, 0, AY.class);
            v181[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v185 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v88 = env;
            v188 = NativeSupport.raw(a1, 5, Object.class, 0, v181, v168);
            v188[0] = v114;
            v188[1] = "typeSwitch";
            v188[2] = v185;
            v188[3] = v156;
            v188[4] = v158;
            v365 = InternalUtil.invokeMethodHandle();
            v365 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v365);
            v365 = sub_46EF4360ED20(a1, 81834, v194);
            // goto LABEL_81;
            // goto LABEL_110;
            // goto LABEL_169;
            v115 = NativeSupport.raw(a1);
        } else {
            v115 = NativeSupport.raw(a1);
        }
        // label LABEL_170:
        v197 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_259;
        }
        if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
            v216 = env;
            // label LABEL_186:
            v220 = NativeSupport.raw(a1, v115, Pl.class);
            // label LABEL_213:
            if (v220 != 0) {
                if (((int)(NativeSupport.raw(81836, v365))) == 0) {
                    v272 = Object.lookup();
                    return 0.0f;
                    v274 = new Class[3];
                    v274[0] = MethodHandles.Lookup.class;
                    v274[1] = String.class;
                    v274[2] = MethodType.class;
                    v281 = MethodType.methodType();
                    return 0.0f;
                    v272.findStatic();
                    return 0.0f;
                    v286 = new Class[3];
                    v289 = env;
                    NativeSupport.raw(a1, v286, 0, Object.class);
                    v286[1] = Long.TYPE;
                    v286[2] = Long.TYPE;
                    v297 = MethodType.methodType();
                    v299 = new Object[3];
                    v299[0] = v272;
                    v299[1] = "\u00fa";
                    v299[2] = v297;
                    v365 = InternalUtil.invokeMethodHandle();
                    v365 = InternalUtil.spreadOf();
                    v305 = NewGlobalRef(v365);
                    v365 = sub_46EF4360ED20(a1, 81836, v305);
                }
                v255 = new Object[3];
                v255[0] = v115;
                v261 = Long.valueOf();
                v255[1] = v261;
                v262 = Long.valueOf();
                v255[2] = v262;
                v266 = InternalUtil.invokeSpread();
                if (v266 != 0) {
                    // goto LABEL_225;
                }
                // label LABEL_226:
                // label LABEL_227:
                return 0.0f;
            }
            // label LABEL_259:
            v267 = env;
            // goto LABEL_260;
        }
        if (((int)(NativeSupport.raw(81835, v365))) != 0) {
            // goto LABEL_173;
        }
        if (Object.class == 0) {
            // goto LABEL_190;
        }
        if (lookup == 0) {
            // goto LABEL_190;
        }
        v222 = Object.lookup();
        // goto LABEL_190;
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_210;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v200 = env;
        // label LABEL_210:
        v215 = NativeSupport.raw(a1);
        // goto LABEL_211;
        NativeSupport.raw(a1, v224, 2, v227);
        if (methodType == 0) {
            // goto LABEL_190;
        }
        v231 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        // goto LABEL_190;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        v233 = env;
        if (self.findStatic == 0) {
            v215 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v356 = NativeSupport.raw(a1, "c");
        v222.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (Pl.class == 0) {
            v266 = NativeSupport.exceptionOccurred();
            // label LABEL_225:
            v267 = env;
            // label LABEL_260:
            NativeSupport.raw(a1, v266);
            return 0.0f;
        }
        v238 = env;
        v239 = NativeSupport.raw(a1, 3, Class.class, 0, v356, v231);
        v238 = env;
        NativeSupport.raw(a1, v239, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        v244 = env;
        if (Long.TYPE == 0) {
            v251 = NativeSupport.raw(a1);
            // goto LABEL_310;
        }
        v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v246;
        v239[2] = Long.TYPE;
        // label LABEL_209:
        // label LABEL_310:
        v216 = env;
        // goto LABEL_186;
        v238 = env;
        v346 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
        v346[0] = v222;
        v346[1] = "\u00fa";
        v346[2] = v250;
        v365 = InternalUtil.invokeMethodHandle();
        v365 = InternalUtil.spreadOf();
        v352 = NewGlobalRef(v365);
        v365 = sub_46EF4360ED20(a1, 81835, v352);
        // label LABEL_173:
        v200 = env;
        v201 = NativeSupport.raw(a1, 3, Object.class, 0);
        v201[0] = v251;
        v207 = Long.valueOf();
        v201[1] = v207;
        v208 = Long.valueOf();
        v201[2] = v208;
        v212 = InternalUtil.invokeSpread();
        v214 = env;
        if (NativeSupport.hasException()) {
            v215 = NativeSupport.raw(a1);
            // label LABEL_211:
            v253 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_259;
            }
            v220 = NativeSupport.raw(a1, v215, Pl.class);
            // goto LABEL_213;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v212 != 0) {
                Throw(v212);
            } else {
                v307 = env;
                if (NullPointerException.class == 0) {
                    v215 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_190:
        v215 = NativeSupport.exceptionOccurred();
        // goto LABEL_211;
        // goto LABEL_210;
        // goto LABEL_209;
        v251 = NativeSupport.raw(a1);
        // goto LABEL_310;
        // label LABEL_169:
        v115 = NativeSupport.raw(a1);
        // goto LABEL_170;
    }

     float H(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0f;
    }

    // native EA: 0x46ef393270f0  (()Ljava/lang/String;)
    // lift confidence: low
    public String i() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v25;
            long v30;
            long v34;
            long v36;
            long v39;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v75;
            long v79;
            long v83;
            long v94;
            long v98;
            long v104;
            long v105;
            long v109;
            long v116;
            long v118;
            long v125;
            long v130;
            long v140;
            long v142;
            long v148;
            long v150;
            long v154;
            long v159;
            long v160;
            long v163;
            long v165;
            long v167;
            long v174;
            long v179;
            long v188;
            long v190;
            long v194;
            long v196;
            long v201;
            long v202;
            long v206;
            long v208;
            long v210;
            long v217;
            long v222;
            long v232;
            long v234;
            long v238;
            long v240;
            long v244;
            long v248;
            long v251;
            long v252;
            long v254;
            long v257;
            long v267;
            long v274;
            long v276;
            long v279;
            long v283;
            long v285;
            long v287;
            long v289;
            long v290;
            long v295;
            long v297;
            long v305;
            long v309;
            long v315;
            long v319;
            long v323;
            long v326;
            long v332;
            long v335;
            long v338;
            long v339;
            long v345;
            long v346;
            long v350;
            byte v351;
            long v353;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v375;
            long v384;
            long v386;
            long v392;
            long v394;
            long v397;
            long v401;
            long v403;
            long v409;
            long v410;
            long v415;
            long v417;
            long v420;
            long v421;
            long v423;
            long v425;
            long v430;
            long v431;
            long v435;
            long v436;
            long v440;
            long v442;
            long v449;
            long v454;
            long v463;
            long v465;
            long v471;
            long v476;
            long v477;
            long v481;
            long v483;
            long v488;
            long v489;
            long v494;
            long v496;
            long v499;
            long v502;
            long v506;
            long v508;
            long v510;
            long v517;
            long v522;
            long v525;
            long v534;
            long v536;
            long v540;
            long v542;
            long v548;
            long v553;
            long v556;
            long v565;
            long v569;
            long v576;
            long v578;
            long v584;
            long v586;
            long v588;
            long v598;
            long v605;
            long v607;
            long v610;
            long v614;
            long v628;
            long v644;
            double v645;
            Object[] v646 = new Object[5];
            long v647;
            long v648;
            double v649;
            long v650;
            long v651;
            long v653;

        v645 = COERCE_DOUBLE(Gs.a);
        v8 = v645 ^ 0x3E83ECC7F2FE;
        v646 = 0x26404691E2DD;
        v645 = 9.489293442894401e-139;
        v646 = v8;
        if (((int)(NativeSupport.raw(81839, v644))) == 0) {
            v36 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v36.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v36;
            v65[1] = "\u00fa";
            v65[2] = v63;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 81839, v71);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v645 = v20.intValue();
        v646 = self;
        v646 = v646.k;
        if (v646 == 0) {
            // goto LABEL_390;
        }
        v646 = v646.Qi();
        v25 = (int)v645;
        if (v25 != 0) {
            // label LABEL_26:
            if ((COERCE_DOUBLE(v646[0]) instanceof bN) == 0) {
                // goto LABEL_391;
            }
            if (self != 0.0) {
                v645 = self.e();
                if (((int)(NativeSupport.raw(81843, v644))) == 0) {
                    v356 = Object.lookup();
                    return null;
                    v358 = new Class[3];
                    v358[0] = MethodHandles.Lookup.class;
                    v358[1] = String.class;
                    v358[2] = MethodType.class;
                    v365 = MethodType.methodType();
                    return null;
                    v356.findStatic();
                    return null;
                    v370 = new Class[3];
                    v375 = env;
                    NativeSupport.raw(a1, v370, 0, Double.TYPE);
                    v370[1] = Long.TYPE;
                    v370[2] = Long.TYPE;
                    v384 = MethodType.methodType();
                    v386 = new Object[3];
                    v386[0] = v356;
                    v386[1] = "\u00fa";
                    v386[2] = v384;
                    v644 = InternalUtil.invokeMethodHandle();
                    v644 = InternalUtil.spreadOf();
                    v392 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 81843, v392);
                }
                v30 = new Object[3];
                v34 = Double.valueOf();
                v30[0] = v34;
                v476 = Long.valueOf();
                v30[1] = v476;
                v477 = Long.valueOf();
                v30[2] = v477;
                v481 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (((int)(NativeSupport.raw(81844, v644))) == 0) {
                    v508 = Object.lookup();
                    return null;
                    v510 = new Class[3];
                    v510[0] = MethodHandles.Lookup.class;
                    v510[1] = String.class;
                    v510[2] = MethodType.class;
                    v517 = MethodType.methodType();
                    return null;
                    v508.findStatic();
                    return null;
                    v522 = COERCE_DOUBLE(new Class[3]);
                    v525 = env;
                    NativeSupport.raw(a1, v522, 0, Object.class);
                    COERCE_DOUBLE(v522)[1] = Long.TYPE;
                    COERCE_DOUBLE(v522)[2] = Long.TYPE;
                    v534 = MethodType.methodType();
                    v536 = new Object[3];
                    v536[0] = v508;
                    v536[1] = "\u00e2";
                    v536[2] = v534;
                    v644 = InternalUtil.invokeMethodHandle();
                    v644 = InternalUtil.spreadOf();
                    v540 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 81844, v540);
                }
                v483 = new Object[3];
                v483[0] = v646;
                v488 = Long.valueOf();
                v483[1] = v488;
                v489 = Long.valueOf();
                v483[2] = v489;
                v494 = InternalUtil.invokeSpread();
                v646 = v494;
                if (((int)(NativeSupport.raw(81845, v644))) == 0) {
                    v586 = Object.lookup();
                    v649 = COERCE_DOUBLE("\u0001\u0001");
                    return null;
                    v588 = new Class[5];
                    v588[0] = MethodHandles.Lookup.class;
                    v588[1] = String.class;
                    v588[2] = MethodType.class;
                    v588[3] = String.class;
                    v588[4] = Object[].class;
                    v598 = MethodType.methodType();
                    return null;
                    v586.findStatic();
                    v605 = new Class[2];
                    v605[0] = String.class;
                    v605[1] = String.class;
                    v607 = MethodType.methodType();
                    v610 = new Object[4];
                    v610[0] = v586;
                    v610[1] = "makeConcatWithConstants";
                    v610[2] = v607;
                    v610[3] = COERCE_DOUBLE(v649);
                    v644 = InternalUtil.invokeMethodHandle();
                    v644 = InternalUtil.spreadOf();
                    v614 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 81845, v614);
                }
                v496 = new Object[2];
                v496[0] = COERCE_DOUBLE(v481);
                v496[1] = v646;
                v287 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                // goto LABEL_267;
            }
            // label LABEL_390:
            // label LABEL_391:
            // goto LABEL_392;
        }
        if (((int)(NativeSupport.raw(81840, v644))) != 0) {
            // label LABEL_69:
            v74 = env;
            v75 = NativeSupport.raw(a1, 2, Object.class, 0);
            v75[0] = COERCE_DOUBLE(v481);
            v79 = Integer.valueOf();
            v75[1] = v79;
            v83 = InternalUtil.invokeSpread();
            v645 = v83.intValue();
            if (((int)v645) != 0) {
                if (((int)v645) != 1) {
                    if (((int)(NativeSupport.raw(81851, v653))) != 0) {
                    } else {
                        v499 = NativeSupport.newString(0);
                        v653 = COERCE_DOUBLE(v499.intern());
                        v506 = NewGlobalRef(v653);
                        v653 = COERCE_DOUBLE(sub_46EF4360ED20(a1, 81851, v506));
                    }
                    return null;
                }
                if ((COERCE_DOUBLE(v646[0]) instanceof bJ) != 0) {
                    v646 = v645 ^ 0x18C3AA561023;
                    v646 = new Object[(int)1];
                    if (v646 == 0) {
                        return null;
                    }
                    v646 = Long.valueOf(0);
                    v646[0] = /*value unresolved*/ null;
                    if (self != 0.0) {
                        v645 = COERCE_DOUBLE(self).Q(0);
                        if (((int)(NativeSupport.raw(81846, v644))) == 0) {
                            v647 = Object.lookup();
                            v553 = new Class[3];
                            v556 = env;
                            NativeSupport.raw(a1, v553, 0, MethodHandles.Lookup.class);
                            v553[1] = String.class;
                            v553[2] = MethodType.class;
                            v648 = MethodType.methodType();
                            v648 = v647.findStatic();
                            v565 = new Class[3];
                            v569 = env;
                            NativeSupport.raw(a1, v565, 0, Double.TYPE);
                            v565[1] = Long.TYPE;
                            v565[2] = Long.TYPE;
                            v576 = MethodType.methodType();
                            v578 = new Object[3];
                            v578[0] = v647;
                            v578[1] = "\u00fa";
                            v578[2] = v576;
                            v644 = InternalUtil.invokeMethodHandle();
                            v644 = InternalUtil.spreadOf();
                            v584 = NewGlobalRef(v644);
                            v644 = sub_46EF4360ED20(a1, 81846, v584);
                        }
                        v94 = new Object[3];
                        v98 = Double.valueOf();
                        v94[0] = v98;
                        v104 = Long.valueOf();
                        v94[1] = v104;
                        v105 = Long.valueOf();
                        v94[2] = v105;
                        v109 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        v646 = self;
                        v646 = v645 ^ 0x4FE7F57834FE;
                        v646 = new Object[(int)1];
                        if (v646 == 0) {
                            return null;
                        }
                        v646 = Long.valueOf(v649);
                        v649[0] = /*value unresolved*/ null;
                        if (v646 != 0) {
                            if (((int)(NativeSupport.raw(81847, v644))) == 0) {
                                v116 = Object.lookup();
                                return null;
                                v118 = new Class[3];
                                v118[0] = MethodHandles.Lookup.class;
                                v118[1] = String.class;
                                v118[2] = MethodType.class;
                                v125 = MethodType.methodType();
                                return null;
                                v648 = v116.findStatic();
                                return null;
                                v130 = new Class[3];
                                v130[0] = Double.TYPE;
                                v130[1] = Long.TYPE;
                                v130[2] = Long.TYPE;
                                v140 = MethodType.methodType();
                                v142 = new Object[3];
                                v142[0] = v116;
                                v142[1] = "\u00fa";
                                v142[2] = v140;
                                v644 = InternalUtil.invokeMethodHandle();
                                v644 = InternalUtil.spreadOf();
                                v148 = NewGlobalRef(v644);
                                v644 = sub_46EF4360ED20(a1, 81847, v148);
                            }
                            v150 = new Object[3];
                            v154 = Double.valueOf();
                            v150[0] = v154;
                            v159 = Long.valueOf();
                            v150[1] = v159;
                            v160 = Long.valueOf();
                            v150[2] = v160;
                            v163 = InternalUtil.invokeSpread();
                            v646 = v163;
                            if (((int)(NativeSupport.raw(81848, v644))) == 0) {
                                v165 = Object.lookup();
                                return null;
                                v167 = new Class[3];
                                v167[0] = MethodHandles.Lookup.class;
                                v167[1] = String.class;
                                v167[2] = MethodType.class;
                                v174 = MethodType.methodType();
                                return null;
                                v648 = v165.findStatic();
                                return null;
                                v179 = new Class[3];
                                v179[0] = Object.class;
                                v179[1] = Long.TYPE;
                                v179[2] = Long.TYPE;
                                v188 = MethodType.methodType();
                                v190 = new Object[3];
                                v190[0] = v165;
                                v190[1] = "\u00e2";
                                v190[2] = v188;
                                v644 = InternalUtil.invokeMethodHandle();
                                v644 = InternalUtil.spreadOf();
                                v194 = NewGlobalRef(v644);
                                v644 = sub_46EF4360ED20(a1, 81848, v194);
                            }
                            v196 = new Object[3];
                            v196[0] = v646;
                            v201 = Long.valueOf();
                            v196[1] = v201;
                            v202 = Long.valueOf();
                            v196[2] = v202;
                            v206 = InternalUtil.invokeSpread();
                            v646 = v206;
                            v646 = v645 ^ 0x6B5731535F3D2BEE;
                            if (((int)(NativeSupport.raw(81849, v644))) == 0) {
                                v208 = Object.lookup();
                                return null;
                                v210 = new Class[3];
                                v210[0] = MethodHandles.Lookup.class;
                                v210[1] = String.class;
                                v210[2] = MethodType.class;
                                v217 = MethodType.methodType();
                                return null;
                                v208.findStatic();
                                return null;
                                v222 = new Class[2];
                                v222[0] = Integer.TYPE;
                                v222[1] = Long.TYPE;
                                v232 = MethodType.methodType();
                                v234 = new Object[3];
                                v234[0] = v208;
                                v234[1] = "f";
                                v234[2] = v232;
                                v644 = InternalUtil.invokeMethodHandle();
                                v644 = InternalUtil.spreadOf();
                                v238 = NewGlobalRef(v644);
                                v644 = sub_46EF4360ED20(a1, 81849, v238);
                            }
                            v240 = new Object[2];
                            v244 = Integer.valueOf();
                            v240[0] = v244;
                            v248 = Long.valueOf();
                            v240[1] = v248;
                            v251 = COERCE_DOUBLE(InternalUtil.invokeSpread);
                            if (v251 == 0.0) {
                                return null;
                            }
                            v252 = InternalUtil.class.method();
                            v646 = v252;
                            v646 = v646;
                            v646 = v646;
                            if (((int)(NativeSupport.raw(81850, v644))) == 0) {
                                v254 = Object.lookup();
                                return null;
                                v257 = new Class[5];
                                v257[0] = MethodHandles.Lookup.class;
                                v257[1] = String.class;
                                v257[2] = MethodType.class;
                                v257[3] = String.class;
                                v257[4] = Object[].class;
                                v267 = MethodType.methodType();
                                return null;
                                v254.findStatic();
                                v274 = new Class[4];
                                v274[0] = String.class;
                                v274[1] = String.class;
                                v274[2] = String.class;
                                v274[3] = String.class;
                                v276 = MethodType.methodType();
                                v279 = new Object[4];
                                v279[0] = v254;
                                v279[1] = "makeConcatWithConstants";
                                v279[2] = v276;
                                v279[3] = "\u0001\u0001\u0001\u0001";
                                v644 = InternalUtil.invokeMethodHandle();
                                v644 = InternalUtil.spreadOf();
                                v283 = NewGlobalRef(v644);
                                v644 = sub_46EF4360ED20(a1, 81850, v283);
                            }
                            v285 = new Object[4];
                            v285[0] = COERCE_DOUBLE(v109);
                            v285[1] = v646;
                            v285[2] = v646;
                            v285[3] = v646;
                            v287 = COERCE_DOUBLE(InternalUtil.class.method());
                            // label LABEL_267:
                            return null;
                        }
                    }
        }
                // label LABEL_392:
                return null;
            }
            // goto LABEL_26;
            // goto LABEL_271;
            // goto LABEL_301;
        }
        // label LABEL_271:
        v290 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // goto LABEL_302;
        v74 = env;
        v297 = NativeSupport.raw(a1, 4, Class.class, 0);
        v74 = env;
        NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
        v74 = env;
        NativeSupport.raw(a1, v297, 1, String.class);
        v74 = env;
        NativeSupport.raw(a1, v297, 2, MethodType.class);
        v74 = env;
        NativeSupport.raw(a1, v297, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_271;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_271;
        }
        v305 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_271;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_271;
        }
        v309 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v650 = v289.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            if (Integer.class == 0) {
                // goto LABEL_271;
            }
            v315 = env;
            v651 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v74 = env;
            v319 = NativeSupport.raw(a1, 2, Class.class, 0);
            v74 = env;
            NativeSupport.raw(a1, v319, 0, AY.class);
            v319[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            v323 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
            v74 = env;
            v326 = NativeSupport.raw(a1, 5, Object.class, 0, v319, v305);
            v326[0] = v289;
            v326[1] = "typeSwitch";
            v326[2] = v323;
            v326[3] = v295;
            v326[4] = v646;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 81840, v332);
            // goto LABEL_69;
            // goto LABEL_271;
            // goto LABEL_301;
            v290 = COERCE_DOUBLE(NativeSupport.raw(a1));
        } else {
            v290 = COERCE_DOUBLE(NativeSupport.raw(a1));
        }
        // label LABEL_302:
        v335 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v290), Pl.class)) == 0) {
                v351 = COERCE_DOUBLE(v290) instanceof Pl;
                // label LABEL_376:
                if (v351 != 0) {
                    // label LABEL_378:
                    if (((int)(NativeSupport.raw(81842, v644))) == 0) {
                        v440 = Object.lookup();
                        return null;
                        v442 = new Class[3];
                        v442[0] = MethodHandles.Lookup.class;
                        v442[1] = String.class;
                        v442[2] = MethodType.class;
                        v449 = MethodType.methodType();
                        return null;
                        v440.findStatic();
                        return null;
                        v454 = new Class[3];
                        v454[0] = Object.class;
                        v454[1] = Long.TYPE;
                        v454[2] = Long.TYPE;
                        v463 = MethodType.methodType();
                        v465 = new Object[3];
                        v465[0] = v440;
                        v465[1] = "\u00fa";
                        v465[2] = v463;
                        v644 = InternalUtil.invokeMethodHandle();
                        v644 = InternalUtil.spreadOf();
                        v471 = NewGlobalRef(v644);
                        v644 = sub_46EF4360ED20(a1, 81842, v471);
                    }
                    v425 = new Object[3];
                    v425[0] = COERCE_DOUBLE(v290);
                    v430 = Long.valueOf();
                    v425[1] = v430;
                    v431 = Long.valueOf();
                    v425[2] = v431;
                    v435 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v435 == 0.0) {
                        // goto LABEL_390;
                    }
                    v436 = env;
                    // label LABEL_423:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_422:
                v436 = env;
                // goto LABEL_423;
            }
            if (((int)(NativeSupport.raw(81841, v644))) != 0) {
                // label LABEL_305:
                v338 = env;
                v339 = NativeSupport.raw(a1, 3, Object.class, 0);
                v339[0] = COERCE_DOUBLE(v290);
                v345 = Long.valueOf();
                v339[1] = v345;
                v346 = Long.valueOf();
                v339[2] = v346;
                v350 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v350 == 0.0) {
                    v502 = env;
                    if (NullPointerException.class == 0) {
                        v354 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // goto LABEL_374;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_324;
                // goto LABEL_373;
            }
            // label LABEL_324:
            v354 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_374:
            v423 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_422;
            }
            v351 = NativeSupport.raw(a1, COERCE_DOUBLE(v354), Pl.class);
            // goto LABEL_376;
            v338 = env;
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v394 = NativeSupport.raw(a1, 3, Class.class, 0);
            v338 = env;
            // label LABEL_373:
            v354 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_374;
            NativeSupport.raw(a1, v394, 2, v397);
            if (methodType == 0) {
                // goto LABEL_324;
            }
            v401 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            // goto LABEL_324;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_324;
            }
            v403 = env;
            if (self.findStatic == 0) {
                v354 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_374;
            }
            v628 = NativeSupport.raw(a1, "c");
            v353.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_324;
            }
            v409 = env;
            v410 = NativeSupport.raw(a1, 3, Class.class, 0, v628, v401, MethodHandles.Lookup.class);
            v409 = env;
            NativeSupport.raw(a1, v410, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            v415 = env;
            if (Long.TYPE == 0) {
                v421 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_502;
            }
            v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v410[1] = v417;
            v410[2] = Long.TYPE;
            // label LABEL_372:
            // label LABEL_502:
            if ((v421 instanceof Pl) == 0) {
                v436 = env;
                // goto LABEL_423;
            }
            // goto LABEL_378;
            v409 = env;
            v542 = NativeSupport.raw(a1, 3, Object.class, 0, v410);
            v542[0] = v353;
            v542[1] = "\u00fa";
            v542[2] = v420;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v548 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 81841, v548);
            // goto LABEL_305;
            // goto LABEL_372;
            v421 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_502;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_422;
        // label LABEL_301:
        v290 = COERCE_DOUBLE(NativeSupport.raw(a1));
        // goto LABEL_302;
    }

    // native EA: 0x46ef3932e630  (()Ljava/lang/String;)
    // lift confidence: medium
    public String c() {
            long v8;
            long v12;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v31;
            long v35;
            long v39;
            long v40;
            long v43;
            long v49;
            long v51;
            long v57;
            long v62;
            long v65;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v88;
            long v93;
            long v99;
            long v104;
            long v110;
            long v112;
            long v116;
            long v117;
            long v119;
            long v122;
            long v131;
            long v136;
            long v138;
            long v141;
            long v145;
            long v155;
            long v156;
            long v157;
            long v160;
            long v161;

        if (self == 0) {
            // goto LABEL_44;
        }
        v8 = self.d();
        if (self.P != 0) {
            v12 = self.P.G();
            if (((int)(NativeSupport.raw(81852, v155))) == 0) {
                v49 = Object.lookup();
                return null;
                v51 = new Class[3];
                v51[0] = MethodHandles.Lookup.class;
                v51[1] = String.class;
                v51[2] = MethodType.class;
                v57 = MethodType.methodType();
                return null;
                v49.findStatic();
                return null;
                v62 = new Class[3];
                v65 = env;
                NativeSupport.raw(a1, v62, 0, Object.class);
                v62[1] = Long.TYPE;
                v62[2] = Long.TYPE;
                v73 = MethodType.methodType();
                v75 = new Object[3];
                v75[0] = v49;
                v75[1] = "\u00e2";
                v75[2] = v73;
                v155 = InternalUtil.invokeMethodHandle();
                v155 = InternalUtil.spreadOf();
                v81 = NewGlobalRef(v155);
                v155 = sub_46EF4360ED20(a1, 81852, v81);
            }
            v15 = new Object[3];
            v15[0] = v12;
            v20 = Long.valueOf();
            v15[1] = v20;
            v21 = Long.valueOf();
            v15[2] = v21;
            v25 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(81853, v155))) == 0) {
                v83 = Object.lookup();
                return null;
                v85 = new Class[3];
                v88 = env;
                NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
                v85[1] = String.class;
                v85[2] = MethodType.class;
                v93 = MethodType.methodType();
                v156 = v83.findStatic();
                return null;
                v99 = new Class[2];
                v104 = env;
                NativeSupport.raw(a1, v99, 0, Integer.TYPE);
                v99[1] = Long.TYPE;
                v110 = MethodType.methodType();
                v112 = new Object[3];
                v112[0] = v83;
                v112[1] = "f";
                v112[2] = v110;
                v155 = InternalUtil.invokeMethodHandle();
                v155 = InternalUtil.spreadOf();
                v116 = NewGlobalRef(v155);
                v155 = sub_46EF4360ED20(a1, 81853, v116);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v39 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(81854, v161))) != 0) {
            } else {
                __rdtsc();
                v117 = NativeSupport.newString(&34);
                v161 = v117.intern();
                v119 = NewGlobalRef(v161);
                v40 = sub_46EF4360ED20(a1, 81854, v119);
            }
            if (((int)(NativeSupport.raw(81855, v155))) == 0) {
                v157 = Object.lookup();
                return null;
                v122 = new Class[5];
                v122[0] = MethodHandles.Lookup.class;
                v122[1] = String.class;
                v122[2] = MethodType.class;
                v122[3] = String.class;
                v122[4] = Object[].class;
                v131 = MethodType.methodType();
                return null;
                v160 = v157.findStatic();
                v136 = new Class[4];
                v136[0] = String.class;
                v136[1] = String.class;
                v136[2] = String.class;
                v136[3] = String.class;
                v138 = MethodType.methodType();
                v141 = new Object[4];
                v141[0] = v157;
                v141[1] = "makeConcatWithConstants";
                v141[2] = v138;
                v141[3] = "\u0001\u0001\u0001\u0001";
                v155 = InternalUtil.invokeMethodHandle();
                v155 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v155);
                v155 = sub_46EF4360ED20(a1, 81855, v145);
            }
            v43 = new Object[4];
            v43[0] = v8;
            v43[1] = v39;
            v43[2] = v25;
            v43[3] = v40;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_44:
        }
    }

    // native EA: 0x46ef393302b0  (()Ljava/lang/String;)
    // lift confidence: low
    public String n() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            byte v75;
            long v77;
            long v78;
            long v82;
            long v86;
            long v91;
            long v95;
            long v98;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v116;
            long v118;
            long v125;
            long v127;
            long v132;
            long v133;
            long v138;
            long v140;
            long v144;
            long v145;
            long v147;
            long v149;
            long v151;
            long v158;
            long v163;
            long v166;
            long v174;
            long v176;
            long v182;
            long v184;
            long v187;
            long v191;
            long v196;
            long v200;
            long v201;
            long v205;
            long v207;
            long v209;
            long v215;
            long v217;
            long v219;
            long v225;
            long v226;
            long v230;
            long v231;
            long v235;
            long v237;
            long v244;
            long v249;
            long v252;
            long v260;
            long v262;
            long v268;
            long v272;
            long v278;
            long v280;
            long v284;
            long v289;
            long v290;

        if (((int)(NativeSupport.raw(81856, v289))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00fa";
            v66[2] = v64;
            v289 = InternalUtil.invokeMethodHandle();
            v289 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 81856, v72);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 == 0) {
            // goto LABEL_64;
            v74 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_64:
            v74 = env;
            v75 = NativeSupport.raw(a1, self, self.h);
            if (v75 == 0) {
                // goto LABEL_18;
            }
            if (((int)(NativeSupport.raw(81858, v289))) != 0) {
                // goto LABEL_69;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v147 = Object.lookup();
            // goto LABEL_133;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v184 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            // label LABEL_188:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_189;
            NativeSupport.raw(a1, v184, 2, v187);
            if (methodType == 0) {
                // goto LABEL_133;
            }
            v191 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v127 = env;
            v284 = NativeSupport.raw(a1, "a");
            v290 = v147.findStatic();
            // goto LABEL_133;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v196 = NativeSupport.raw(a1, 2, Class.class, 0, v284, v191);
            if (Integer.class == 0) {
                // goto LABEL_133;
            }
            v200 = env;
            v201 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v196[0] = v201;
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            v200 = env;
            v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v196[1] = v205;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            v207 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v77 = env;
            v209 = NativeSupport.raw(a1, 3, Object.class, 0, v196);
            v209[0] = v147;
            v209[1] = "f";
            v209[2] = v207;
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_133;
            }
            v289 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_133;
            }
            v289 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v215 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 81858, v215);
            // label LABEL_69:
            v77 = env;
            v78 = NativeSupport.raw(a1, 2, Object.class, 0);
            v82 = Integer.valueOf();
            v78[0] = v82;
            v86 = Long.valueOf();
            v78[1] = v86;
            InternalUtil.invokeSpread();
            v91 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_133;
            // label LABEL_104:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_189;
            // goto LABEL_133;
            // goto LABEL_188;
            // goto LABEL_188;
            // goto LABEL_243;
            // label LABEL_239:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_189;
            // goto LABEL_89;
            // label LABEL_90:
            v95 = NativeSupport.raw(a1);
            // label LABEL_91:
            v98 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                if ((v95 instanceof Pl) != 0) {
                    // goto LABEL_191;
                }
                // goto LABEL_204;
            }
            if (((int)(NativeSupport.raw(81857, v289))) != 0) {
                // goto LABEL_94;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v116 = Object.lookup();
            // goto LABEL_133;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v77 = env;
            if (String.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v77 = env;
            if (MethodType.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v127 = env;
            if (self.findStatic == 0) {
                // goto LABEL_239;
            }
            v280 = NativeSupport.raw(a1, "c");
            v116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (Pl.class == 0) {
                v230 = NativeSupport.exceptionOccurred();
                // label LABEL_202:
                v231 = env;
                // label LABEL_205:
                NativeSupport.raw(a1, v230);
                return null;
            }
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Class.class, 0, v280, v125);
            v132 = env;
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_129:
                v145 = NativeSupport.exceptionOccurred();
                // goto LABEL_253;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v140;
            v133[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_129;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            v132 = env;
            v272 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v272[0] = v116;
            v272[1] = "\u00fa";
            v272[2] = v144;
            v289 = InternalUtil.invokeMethodHandle();
            v289 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 81857, v278);
            // label LABEL_94:
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_188;
            }
            v101 = NativeSupport.raw(a1, 3, Object.class, 0);
            v101[0] = v95;
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_133;
            }
            v107 = Long.valueOf();
            v101[1] = v107;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v108 = Long.valueOf();
            v101[2] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_133;
            }
            v112 = InternalUtil.invokeSpread();
            v91 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // label LABEL_133:
                v114 = NativeSupport.exceptionOccurred();
                // goto LABEL_189;
            }
            if (v112 != 0) {
                Throw(v112);
                // goto LABEL_133;
            }
            v200 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_133;
            // label LABEL_243:
            v114 = NativeSupport.raw(a1);
            // label LABEL_189:
            v217 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
                    // goto LABEL_191;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_204;
            // goto LABEL_129;
            v145 = NativeSupport.raw(a1);
            // label LABEL_253:
            if ((v145 instanceof Pl) != 0) {
                // label LABEL_191:
                if (((int)(NativeSupport.raw(81859, v289))) == 0) {
                    v235 = Object.lookup();
                    return null;
                    v237 = new Class[3];
                    v237[0] = MethodHandles.Lookup.class;
                    v237[1] = String.class;
                    v237[2] = MethodType.class;
                    v244 = MethodType.methodType();
                    return null;
                    v235.findStatic();
                    return null;
                    v249 = new Class[3];
                    v252 = env;
                    NativeSupport.raw(a1, v249, 0, Object.class);
                    v249[1] = Long.TYPE;
                    v249[2] = Long.TYPE;
                    v260 = MethodType.methodType();
                    v262 = new Object[3];
                    v262[0] = v235;
                    v262[1] = "\u00fa";
                    v262[2] = v260;
                    v289 = InternalUtil.invokeMethodHandle();
                    v289 = InternalUtil.spreadOf();
                    v268 = NewGlobalRef(v289);
                    v289 = sub_46EF4360ED20(a1, 81859, v268);
                }
                v219 = new Object[3];
                v219[0] = v145;
                v225 = Long.valueOf();
                v219[1] = v225;
                v226 = Long.valueOf();
                v219[2] = v226;
                v230 = InternalUtil.invokeSpread();
                if (v230 == 0) {
                    // label LABEL_234:
                    return null;
                }
                // goto LABEL_202;
            }
            // label LABEL_204:
            v231 = env;
            // goto LABEL_205;
            // label LABEL_89:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_91;
        }
        // label LABEL_18:
        if (self == 0) {
        }
        if (self.P == 0) {
            // goto LABEL_234;
        }
        v24 = self.P.G();
        if (((int)(NativeSupport.raw(81860, v289))) == 0) {
            v149 = Object.lookup();
            return null;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            return null;
            v149.findStatic();
            return null;
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, Object.class);
            v163[1] = Long.TYPE;
            v163[2] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v149;
            v176[1] = "\u00e2";
            v176[2] = v174;
            v289 = InternalUtil.invokeMethodHandle();
            v289 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 81860, v182);
        }
        v27 = new Object[3];
        v27[0] = v24;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef393333d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean h(Object[] arg0) {
            byte v8;
            long v15;
            long v16;
            long v18;
            long v22;
            long v28;
            long v32;
            long v34;
            long v40;
            long v41;
            long v45;
            long v46;
            long v51;
            long v53;
            long v59;
            long v64;
            long v67;
            long v75;
            long v77;
            long v83;
            long v87;

        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_48;
        }
        if (arg0[0] == 0) {
            // label LABEL_47:
            // label LABEL_48:
            return false;
        }
        arg0[0].longValue();
        if (self == 0) {
            v15 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_32;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_29;
            }
        }
        if (Gs.class == 0) {
            // goto LABEL_29;
        }
        v15 = env;
        v16 = NativeSupport.raw(a1, self, self.P);
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (v4.class == 0) {
            // goto LABEL_29;
        }
        if (self.E == 0) {
            // goto LABEL_29;
        }
        if (v16 != 0) {
            v18 = v16.E();
            v15 = env;
            v22 = NativeSupport.raw(a1, vL.class, vL.n);
            v15 = env;
            NativeSupport.raw(a1, v18, v22);
            return false;
            // goto LABEL_32;
            // label LABEL_29:
            v28 = NativeSupport.exceptionOccurred();
            // goto LABEL_33;
        }
        v15 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_29;
        // label LABEL_32:
        v28 = NativeSupport.raw(a1);
        // label LABEL_33:
        v32 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // label LABEL_52:
            v46 = env;
            // goto LABEL_53;
        }
        if (((int)(NativeSupport.raw(81861, v87))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v59 = MethodType.methodType();
            return false;
            v51.findStatic();
            return false;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, Object.class);
            v64[1] = Long.TYPE;
            v64[2] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v51;
            v77[1] = "\u00fa";
            v77[2] = v75;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(a1, 81861, v83);
        }
        v34 = new Object[3];
        v34[0] = v28;
        v40 = Long.valueOf();
        v34[1] = v40;
        v41 = Long.valueOf();
        v34[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v45 != 0) {
            v46 = env;
            // label LABEL_53:
            NativeSupport.raw(a1, v45);
            return false;
        }
        // goto LABEL_47;
    }

    // native EA: 0x46ef39334160  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean x(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v37;
            long v41;
            long v45;
            byte v48;
            long v54;
            long v56;
            long v63;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v91;
            long v92;
            long v94;
            long v96;
            long v98;
            long v106;
            long v110;
            long v115;
            long v118;
            long v122;
            long v125;
            long v131;
            long v134;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            byte v150;
            long v152;
            long v153;
            long v155;
            long v158;
            long v162;
            long v164;
            long v169;
            long v170;
            long v175;
            long v177;
            long v180;
            long v181;
            long v183;
            long v185;
            long v190;
            long v191;
            long v195;
            long v196;
            long v199;
            long v201;
            long v208;
            long v213;
            long v222;
            long v224;
            long v230;
            byte v232;
            long v235;
            long v237;
            long v243;
            long v248;
            long v254;
            long v255;
            long v257;
            long v259;

        if (arg0 == 0) {
            // goto LABEL_213;
        }
        if (arg0.length <= 0) {
            // goto LABEL_214;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_217;
        }
        if (arg0[0] == 0) {
            // goto LABEL_213;
        }
        v255 = arg0[0].longValue();
        v15 = Gs.a ^ v255;
        if (((int)(NativeSupport.raw(81862, v257))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v54;
            v82[1] = "\u00fa";
            v82[2] = v80;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 81862, v88);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v254 = v27.intValue();
        v255 = v254;
        if (v254 == 0) {
            // goto LABEL_206;
        }
        v255 = 0;
        if (((int)(NativeSupport.raw(81863, v257))) != 0) {
            // label LABEL_33:
            v36 = env;
            v37 = NativeSupport.raw(a1, 2, Object.class, 0);
            v37[0] = self.P;
            v41 = Integer.valueOf();
            v37[1] = v41;
            v45 = InternalUtil.invokeSpread();
            v254 = v45.intValue();
            if (((int)v254) != 0) {
                if (((int)v254) != 1) {
                    v254 = 1;
                    return false;
                }
                v48 = self.P instanceof vB;
                if (v48 != 0) {
                    // label LABEL_210:
                    if (self.P != 0) {
                        v254 = (int)(self.P.e());
                        return false;
                    }
                    // goto LABEL_213;
                }
                // goto LABEL_217;
                return false;
            }
            // label LABEL_206:
            v232 = self.P instanceof vS;
            if (v232 != 0) {
                // goto LABEL_210;
            }
            // label LABEL_217:
            // label LABEL_214:
            return false;
            // goto LABEL_85;
            // goto LABEL_114;
        }
        // label LABEL_85:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_115;
        v36 = env;
        v98 = NativeSupport.raw(a1, 4, Class.class, 0);
        v36 = env;
        NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
        v36 = env;
        NativeSupport.raw(a1, v98, 1, String.class);
        v36 = env;
        NativeSupport.raw(a1, v98, 2, MethodType.class);
        v36 = env;
        NativeSupport.raw(a1, v98, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_85;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_85;
        }
        v106 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_85;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_85;
        }
        v110 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v91.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (Integer.class == 0) {
                // goto LABEL_85;
            }
            v115 = env;
            v259 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v36 = env;
            v118 = NativeSupport.raw(a1, 2, Class.class, 0);
            v36 = env;
            NativeSupport.raw(a1, v118, 0, v4.class);
            v118[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v122 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v36 = env;
            v125 = NativeSupport.raw(a1, 5, Object.class, 0, v118, v106);
            v125[0] = v91;
            v125[1] = "typeSwitch";
            v125[2] = v122;
            v125[3] = v94;
            v125[4] = v96;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 81863, v131);
            // goto LABEL_33;
            // goto LABEL_85;
            // goto LABEL_114;
            v92 = NativeSupport.raw(a1);
        } else {
            v92 = NativeSupport.raw(a1);
        }
        // label LABEL_115:
        v134 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                v150 = v92 instanceof Pl;
                // label LABEL_160:
                if (v150 != 0) {
                    // goto LABEL_162;
                }
                // label LABEL_203:
                v196 = env;
                // goto LABEL_204;
            }
            if (((int)(NativeSupport.raw(81864, v257))) != 0) {
                // label LABEL_118:
                v137 = env;
                v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                v138[0] = v92;
                v144 = Long.valueOf();
                v138[1] = v144;
                v145 = Long.valueOf();
                v138[2] = v145;
                v149 = InternalUtil.invokeSpread();
                if (v149 != 0) {
                    Throw();
                } else {
                    v235 = env;
                    if (NullPointerException.class == 0) {
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_158;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_137;
                // goto LABEL_157;
            }
            // label LABEL_137:
            v153 = NativeSupport.exceptionOccurred();
            // label LABEL_158:
            v183 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v150 = NativeSupport.raw(a1, v153, Pl.class);
            // goto LABEL_160;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v155 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            // label LABEL_157:
            v153 = NativeSupport.raw(a1);
            // goto LABEL_158;
            NativeSupport.raw(a1, v155, 2, v158);
            if (methodType == 0) {
                // goto LABEL_137;
            }
            v162 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            // goto LABEL_137;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_137;
            }
            v164 = env;
            if (self.findStatic == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            v248 = NativeSupport.raw(a1, "c");
            v152.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_137;
            }
            v169 = env;
            v170 = NativeSupport.raw(a1, 3, Class.class, 0, v248, v162);
            v169 = env;
            NativeSupport.raw(a1, v170, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            v175 = env;
            if (Long.TYPE == 0) {
                v181 = NativeSupport.raw(a1);
                // goto LABEL_235;
            }
            v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v170[1] = v177;
            v170[2] = Long.TYPE;
            // label LABEL_156:
            // label LABEL_235:
            if ((v181 instanceof Pl) == 0) {
                v196 = env;
                // goto LABEL_204;
            }
            // label LABEL_162:
            if (((int)(NativeSupport.raw(81865, v257))) == 0) {
                v199 = Object.lookup();
                return false;
                v201 = new Class[3];
                v201[0] = MethodHandles.Lookup.class;
                v201[1] = String.class;
                v201[2] = MethodType.class;
                v208 = MethodType.methodType();
                return false;
                v199.findStatic();
                return false;
                v213 = new Class[3];
                v213[0] = Object.class;
                v213[1] = Long.TYPE;
                v213[2] = Long.TYPE;
                v222 = MethodType.methodType();
                v224 = new Object[3];
                v224[0] = v199;
                v224[1] = "\u00fa";
                v224[2] = v222;
                v257 = InternalUtil.invokeMethodHandle();
                v257 = InternalUtil.spreadOf();
                v230 = NewGlobalRef(v257);
                v257 = sub_46EF4360ED20(a1, 81865, v230);
            }
            v185 = new Object[3];
            v185[0] = v181;
            v190 = Long.valueOf();
            v185[1] = v190;
            v191 = Long.valueOf();
            v185[2] = v191;
            v195 = InternalUtil.invokeSpread();
            if (v195 != 0) {
                v196 = env;
                // label LABEL_204:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_213:
            // goto LABEL_214;
            v169 = env;
            v237 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
            v237[0] = v152;
            v237[1] = "\u00fa";
            v237[2] = v180;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v243 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 81864, v243);
            // goto LABEL_118;
            // goto LABEL_156;
            v181 = NativeSupport.raw(a1);
            // goto LABEL_235;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_203;
        // label LABEL_114:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_115;
    }

    // native EA: 0x46ef39336cc0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean V(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            byte v32;
            long v38;
            long v40;
            long v43;
            long v49;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v95;
            byte v99;
            long v101;
            long v103;
            long v104;
            long v106;
            long v108;
            long v114;
            long v115;
            long v119;
            long v121;
            long v123;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v154;
            long v156;
            long v159;
            long v163;
            long v165;
            long v170;
            long v171;
            long v176;
            long v178;
            long v182;
            long v183;
            long v197;
            long v237;
            long v239;
            long v245;
            long v249;
            long v256;

        if (arg0 == 0) {
            // goto LABEL_173;
        }
        if (arg0.length <= 0) {
            // goto LABEL_174;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_40;
        }
        if (arg0[0] == 0) {
            // goto LABEL_173;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(81866, v256))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v49 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00fa";
            v66[2] = v64;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 81866, v72);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (v27 == 0) {
            // goto LABEL_32;
        }
        if ((self.P == 0) || ((self.P instanceof vS) == 0)) {
            return false;
        }
        // label LABEL_32:
        v32 = self.P instanceof vS;
        if (v32 != 0) {
            if (self.P != 0) {
                self.P.Z();
                return false;
            } else {
                v103 = env;
                if (NullPointerException.class == 0) {
                    v104 = NativeSupport.raw(a1);
                    // label LABEL_95:
                    v106 = env;
                    if ((NativeSupport.raw(a1, v104, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(81869, v256))) == 0) {
                            v121 = Object.lookup();
                            return false;
                            v123 = new Class[3];
                            v123[0] = MethodHandles.Lookup.class;
                            v123[1] = String.class;
                            v123[2] = MethodType.class;
                            v130 = MethodType.methodType();
                            return false;
                            v121.findStatic();
                            return false;
                            v135 = new Class[3];
                            v138 = env;
                            NativeSupport.raw(a1, v135, 0, Object.class);
                            v135[1] = Long.TYPE;
                            v135[2] = Long.TYPE;
                            v146 = MethodType.methodType();
                            v148 = new Object[3];
                            v148[0] = v121;
                            v148[1] = "\u00fa";
                            v148[2] = v146;
                            v256 = InternalUtil.invokeMethodHandle();
                            v256 = InternalUtil.spreadOf();
                            v154 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(a1, 81869, v154);
                        }
                        v108 = new Object[3];
                        v108[0] = v104;
                        v114 = Long.valueOf();
                        v108[1] = v114;
                        v115 = Long.valueOf();
                        v108[2] = v115;
                        v119 = InternalUtil.invokeSpread();
                        if (v119 == 0) {
                            // goto LABEL_173;
                        }
                        // goto LABEL_172;
                        return false;
                    }
                    // label LABEL_178:
                    v197 = env;
                    // goto LABEL_179;
                    // label LABEL_177:
                    NativeSupport.raw(a1);
                    // goto LABEL_178;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v104 = NativeSupport.exceptionOccurred();
            // goto LABEL_95;
        }
        // label LABEL_40:
        // goto LABEL_174;
        v74 = NativeSupport.exceptionOccurred();
        v76 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            v95 = env;
            // label LABEL_87:
            v99 = NativeSupport.raw(a1, v74, Pl.class);
            // goto LABEL_160;
        }
        if (((int)(NativeSupport.raw(81867, v256))) != 0) {
            // goto LABEL_74;
        }
        if (Object.class == 0) {
            // goto LABEL_91;
        }
        if (lookup == 0) {
            // goto LABEL_91;
        }
        v101 = Object.lookup();
        // goto LABEL_91;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v156 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_157:
        v94 = NativeSupport.raw(a1);
        // goto LABEL_158;
        NativeSupport.raw(a1, v156, 2, v159);
        if (methodType == 0) {
            // goto LABEL_91;
        }
        v163 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        // goto LABEL_91;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_91;
        }
        v165 = env;
        if (self.findStatic == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        v249 = NativeSupport.raw(a1, "c");
        v101.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Pl.class == 0) {
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_172;
        }
        v170 = env;
        v171 = NativeSupport.raw(a1, 3, Class.class, 0, v249, v163);
        v170 = env;
        NativeSupport.raw(a1, v171, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            v183 = NativeSupport.raw(a1);
            // goto LABEL_225;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v171[1] = v178;
        v171[2] = Long.TYPE;
        // label LABEL_156:
        // label LABEL_225:
        v95 = env;
        // goto LABEL_87;
        v170 = env;
        v239 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
        v239[0] = v101;
        v239[1] = "\u00fa";
        v239[2] = v182;
        v256 = InternalUtil.invokeMethodHandle();
        v256 = InternalUtil.spreadOf();
        v245 = NewGlobalRef(v256);
        v256 = sub_46EF4360ED20(a1, 81867, v245);
        // label LABEL_74:
        v79 = env;
        v80 = NativeSupport.raw(a1, 3, Object.class, 0);
        v80[0] = v183;
        v86 = Long.valueOf();
        v80[1] = v86;
        v87 = Long.valueOf();
        v80[2] = v87;
        v91 = InternalUtil.invokeSpread();
        v93 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v91 != 0) {
                Throw(v91);
            } else {
                v237 = env;
                if (NullPointerException.class == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_158;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_91:
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_158;
        // goto LABEL_157;
        // goto LABEL_156;
        v183 = NativeSupport.raw(a1);
        // goto LABEL_225;
    }

    // native EA: 0x46ef393395e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean d(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            byte v31;
            long v37;
            long v39;
            long v42;
            long v48;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v131;
            long v139;
            long v141;
            long v147;
            long v148;
            byte v152;
            long v154;
            long v156;
            long v159;
            long v163;
            long v165;
            long v170;
            long v171;
            long v176;
            long v178;
            long v182;
            long v183;
            long v197;
            long v237;
            long v239;
            long v245;
            long v249;
            long v256;

        if (arg0 == 0) {
            // goto LABEL_174;
        }
        if (arg0.length <= 0) {
            // goto LABEL_175;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_37;
        }
        if (arg0[0] == 0) {
            // goto LABEL_174;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(81870, v256))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v42 = env;
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v48 = MethodType.methodType();
            v37.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "\u00fa";
            v65[2] = v63;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 81870, v71);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (v27 != 0) {
            // goto LABEL_29;
        }
        if ((self.P == 0) || ((self.P instanceof vS) == 0)) {
            return false;
        }
        // label LABEL_29:
        v31 = self.P instanceof vS;
        if (v31 != 0) {
            if (self.P != 0) {
                self.P.D();
                return false;
            } else {
                v96 = env;
                if (NullPointerException.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    // label LABEL_90:
                    v99 = env;
                    if ((NativeSupport.raw(a1, v97, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(81873, v256))) == 0) {
                            v114 = Object.lookup();
                            return false;
                            v116 = new Class[3];
                            v116[0] = MethodHandles.Lookup.class;
                            v116[1] = String.class;
                            v116[2] = MethodType.class;
                            v123 = MethodType.methodType();
                            return false;
                            v114.findStatic();
                            return false;
                            v128 = new Class[3];
                            v131 = env;
                            NativeSupport.raw(a1, v128, 0, Object.class);
                            v128[1] = Long.TYPE;
                            v128[2] = Long.TYPE;
                            v139 = MethodType.methodType();
                            v141 = new Object[3];
                            v141[0] = v114;
                            v141[1] = "\u00fa";
                            v141[2] = v139;
                            v256 = InternalUtil.invokeMethodHandle();
                            v256 = InternalUtil.spreadOf();
                            v147 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(a1, 81873, v147);
                        }
                        v101 = new Object[3];
                        v101[0] = v97;
                        v107 = Long.valueOf();
                        v101[1] = v107;
                        v108 = Long.valueOf();
                        v101[2] = v108;
                        v112 = InternalUtil.invokeSpread();
                        if (v112 == 0) {
                            // goto LABEL_174;
                        }
                        // goto LABEL_173;
                        return false;
                    }
                    // label LABEL_179:
                    v197 = env;
                    // goto LABEL_180;
                    // label LABEL_178:
                    NativeSupport.raw(a1);
                    // goto LABEL_179;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_90;
        }
        // label LABEL_37:
        // goto LABEL_175;
        v74 = NativeSupport.exceptionOccurred();
        v76 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            v148 = env;
            // label LABEL_133:
            v152 = NativeSupport.raw(a1, v74, Pl.class);
            // goto LABEL_161;
        }
        if (((int)(NativeSupport.raw(81871, v256))) != 0) {
            // goto LABEL_75;
        }
        if (Object.class == 0) {
            // goto LABEL_137;
        }
        if (lookup == 0) {
            // goto LABEL_137;
        }
        v154 = Object.lookup();
        // goto LABEL_137;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_158;
        }
        v156 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_158:
        v94 = NativeSupport.raw(a1);
        // goto LABEL_159;
        NativeSupport.raw(a1, v156, 2, v159);
        if (methodType == 0) {
            // goto LABEL_137;
        }
        v163 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        // goto LABEL_137;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_137;
        }
        v165 = env;
        if (self.findStatic == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        v249 = NativeSupport.raw(a1, "c");
        v154.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (Pl.class == 0) {
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_173;
        }
        v170 = env;
        v171 = NativeSupport.raw(a1, 3, Class.class, 0, v249, v163);
        v170 = env;
        NativeSupport.raw(a1, v171, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            v183 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v171[1] = v178;
        v171[2] = Long.TYPE;
        // label LABEL_157:
        // label LABEL_226:
        v148 = env;
        // goto LABEL_133;
        v170 = env;
        v239 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
        v239[0] = v154;
        v239[1] = "\u00fa";
        v239[2] = v182;
        v256 = InternalUtil.invokeMethodHandle();
        v256 = InternalUtil.spreadOf();
        v245 = NewGlobalRef(v256);
        v256 = sub_46EF4360ED20(a1, 81871, v245);
        // label LABEL_75:
        v79 = env;
        v80 = NativeSupport.raw(a1, 3, Object.class, 0);
        v80[0] = v183;
        v86 = Long.valueOf();
        v80[1] = v86;
        v87 = Long.valueOf();
        v80[2] = v87;
        v91 = InternalUtil.invokeSpread();
        v93 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v91 != 0) {
                Throw(v91);
            } else {
                v237 = env;
                if (NullPointerException.class == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_159;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_137:
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_159;
        // goto LABEL_158;
        // goto LABEL_157;
        v183 = NativeSupport.raw(a1);
        // goto LABEL_226;
    }

    // native EA: 0x46ef3933bf00  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean c(Object[] arg0) {
            return (self.h != 0);
    }

    // native EA: 0x46ef3933c000  (()Z)
    // lift confidence: low
    public boolean O() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v31;
            long v34;
            long v42;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v71;
            long v74;
            long v76;
            long v81;
            long v82;
            long v86;
            long v87;
            long v91;
            long v93;
            long v100;
            long v105;
            long v114;
            long v116;
            long v122;
            long v127;
            long v128;
            long v129;

        v8 = Gs.a ^ 0x361BC351F970;
        if (((int)(NativeSupport.raw(81874, v127))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v31.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v31;
            v61[1] = "\u00fa";
            v61[2] = v59;
            v127 = InternalUtil.invokeMethodHandle();
            v127 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(a1, 81874, v67);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v128 = v20.intValue();
        return false;
        v26 = Long.valueOf(Gs.a ^ 0x7C099BFB95B8);
        // [invalid target] Gs.a ^ 0x7C099BFB95B8[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_79;
        }
        v129 = self.H(Gs.a ^ 0x7C099BFB95B8);
        v129 = v128;
        if ((v128 != 0) && (v129 == 0)) {
            return false;
        }
        if (v129 != 0) {
            v128 = v129.P1();
            return false;
        } else {
            v70 = env;
            if (NullPointerException.class == 0) {
                v71 = NativeSupport.raw(a1);
                // label LABEL_65:
                v74 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v71, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(81876, v127))) == 0) {
                            v91 = Object.lookup();
                            return false;
                            v93 = new Class[3];
                            v93[0] = MethodHandles.Lookup.class;
                            v93[1] = String.class;
                            v93[2] = MethodType.class;
                            v100 = MethodType.methodType();
                            return false;
                            v91.findStatic();
                            return false;
                            v105 = new Class[3];
                            v105[0] = Object.class;
                            v105[1] = Long.TYPE;
                            v105[2] = Long.TYPE;
                            v114 = MethodType.methodType();
                            v116 = new Object[3];
                            v116[0] = v91;
                            v116[1] = "\u00fa";
                            v116[2] = v114;
                            v127 = InternalUtil.invokeMethodHandle();
                            v127 = InternalUtil.spreadOf();
                            v122 = NewGlobalRef(v127);
                            v127 = sub_46EF4360ED20(a1, 81876, v122);
                        }
                        v76 = new Object[3];
                        v76[0] = v71;
                        v81 = Long.valueOf();
                        v76[1] = v81;
                        v82 = Long.valueOf();
                        v76[2] = v82;
                        v86 = InternalUtil.invokeSpread();
                        if (v86 != 0) {
                            v87 = env;
                            // label LABEL_83:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_79:
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v87 = env;
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_65;
    }

    // native EA: 0x46ef3933d610  (()F)
    // lift confidence: low
    public float e() {
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            int v28;
            long v31;
            long v34;
            long v42;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v71;
            double v72;
            long v73;

        v72 = 5.4627739477706707e-45;
        v73 = Gs.a ^ 0x544A992BE705;
        if (((int)(NativeSupport.raw(81877, v71))) == 0) {
            v31 = Object.lookup();
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v31.findStatic();
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v31;
            v60[1] = "\u00fa";
            v60[2] = v58;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 81877, v66);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v72 = v19.intValue();
        return 0.0f;
        v25 = Long.valueOf(Gs.a ^ 0x7C099BFB95B8);
        // [invalid target] Gs.a ^ 0x7C099BFB95B8[0] = /*value unresolved*/ null;
        v73 = self.H(Gs.a ^ 0x7C099BFB95B8);
        v28 = (int)v72;
        v73 = v28;
        if ((v28 == 0) || (v73 != 0)) {
            if (v73 != 0.0) {
                v72 = v73.P1();
                return 0.0f;
            }
            // goto LABEL_60;
        }
    }

    // native EA: 0x46ef3933e290  (([Ljava/lang/Object;)F)
    // lift confidence: low
     float Q(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            int v37;
            long v45;
            long v47;
            long v50;
            long v56;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v83;
            double v84;
            long v85;

        if (arg0 == 0) {
            // label LABEL_44:
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_47:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ Gs.a;
        v84 = 7.335827294047042e-231;
        if (((int)(NativeSupport.raw(81880, v83))) == 0) {
            v45 = Object.lookup();
            return 0.0f;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00fa";
            v73[2] = v71;
            v83 = InternalUtil.invokeMethodHandle();
            v83 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(a1, 81880, v79);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v84 = v28.intValue();
        return 0.0f;
        v34 = Long.valueOf(v16 ^ 0x1C668C795426);
        // [invalid target] v16 ^ 0x1C668C795426[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_44;
        }
        v85 = self.H(v16 ^ 0x1C668C795426);
        v37 = (int)v84;
        v85 = v37;
        if ((v37 != 0) || (v85 != 0)) {
            if (v85 != 0.0) {
                v84 = v85.P1();
                if (v85 != 0) {
                    v85 = v85.PI();
                    v84 = sub_46EF4360F6C0(a1);
                    return 0.0f;
                }
            }
            // goto LABEL_44;
        }
    }

    // native EA: 0x46ef3933f0f0  (([Ljava/lang/Object;)F)
    // lift confidence: low
     float n(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            int v37;
            long v45;
            long v47;
            long v50;
            long v56;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v83;
            double v84;
            long v85;

        if (arg0 == 0) {
            // label LABEL_44:
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_47:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ Gs.a;
        v84 = 1.7985527393228132e-53;
        if (((int)(NativeSupport.raw(81883, v83))) == 0) {
            v45 = Object.lookup();
            return 0.0f;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v56 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00fa";
            v73[2] = v71;
            v83 = InternalUtil.invokeMethodHandle();
            v83 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(a1, 81883, v79);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v84 = v28.intValue();
        return 0.0f;
        v34 = Long.valueOf(v16 ^ 0x4B42D35770FB);
        // [invalid target] v16 ^ 0x4B42D35770FB[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_44;
        }
        v85 = self.H(v16 ^ 0x4B42D35770FB);
        v37 = (int)v84;
        v85 = v37;
        if ((v37 != 0) || (v85 != 0)) {
            if (v85 != 0.0) {
                v84 = v85.P1();
                if (v85 != 0) {
                    v85 = v85.PI();
                    v84 = sub_46EF4360F7D0(a1);
                    return 0.0f;
                }
            }
            // goto LABEL_44;
        }
    }

    // native EA: 0x46ef3933ff50  (([Ljava/lang/Object;)I)
    // lift confidence: low
     int m(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v44;
            long v46;
            long v49;
            long v54;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v81;
            long v83;
            long v84;

        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_43;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_43:
            return 0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_40;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ Gs.a;
        if (((int)(NativeSupport.raw(81886, v81))) == 0) {
            v44 = Object.lookup();
            return 0;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v44.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v44;
            v72[1] = "\u00fa";
            v72[2] = v70;
            v81 = InternalUtil.invokeMethodHandle();
            v81 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(a1, 81886, v78);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v83 = v28.intValue();
        return 0;
        v34 = Long.valueOf(v16 ^ 0xE69C51E41AA);
        // [invalid target] v16 ^ 0xE69C51E41AA[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_40:
            // goto LABEL_43;
        }
        v84 = self.H(v16 ^ 0xE69C51E41AA);
        v84 = v83;
        if ((v83 != 0) || (v84 != 0)) {
            if (v84 != 0) {
                v83 = v84.VH();
                return 0;
            }
            // goto LABEL_40;
        }
    }

    // native EA: 0x46ef39340d40  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
     List X(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v30;
            long v36;
            long v37;
            long v41;
            long v45;
            long v55;
            int v56;
            int v57;
            long v61;
            long v63;
            long v70;
            long v79;
            long v86;
            long v88;
            long v94;
            long v96;
            long v100;
            long v104;
            long v108;
            long v117;
            long v119;
            long v120;
            long v123;
            long v127;
            long v129;
            long v133;
            long v137;
            long v138;
            long v142;
            long v144;
            long v146;
            long v152;
            long v154;
            long v158;
            long v162;
            long v166;
            long v169;
            long v172;
            long v174;
            long v184;
            long v191;
            long v195;
            long v197;
            long v199;
            long v205;
            long v207;
            long v211;
            long v215;
            long v217;
            int v227;
            long v235;
            long v237;
            long v244;
            long v252;
            long v260;
            long v262;
            long v268;
            long v271;
            long v272;
            long v273;
            long v275;
            long v278;
            long v279;
            long v285;
            long v286;
            long v290;
            long v292;
            long v293;
            byte v294;
            long v298;
            long v300;
            long v302;
            long v303;
            long v311;
            long v315;
            long v321;
            long v324;
            long v328;
            long v331;
            long v337;
            long v339;
            long v342;
            long v346;
            long v348;
            long v354;
            long v355;
            long v360;
            long v362;
            long v365;
            long v366;
            long v368;
            long v370;
            long v375;
            long v376;
            long v380;
            long v382;
            long v384;
            long v391;
            long v396;
            long v405;
            long v407;
            long v413;
            long v417;
            long v422;
            long v423;
            long v427;
            long v441;
            long v443;
            long v444;
            long v447;
            long v451;
            long v453;
            long v457;
            long v462;
            long v464;
            long v467;
            long v469;
            long v475;
            long v477;
            long v478;
            long v480;
            long v484;
            long v485;
            long v489;
            long v491;
            long v493;
            long v500;
            long v505;
            long v511;
            long v514;
            long v516;
            long v522;
            long v524;
            long v530;
            long v531;
            long v535;
            int v537;
            long v550;
            long v552;
            long v558;
            long v563;
            long v566;
            long v574;
            long v576;
            long v582;
            long v586;
            long v587;
            long v589;
            long v595;
            long v598;
            long v599;
            long v602;
            long v604;
            long v606;
            long v613;
            long v618;
            long v627;
            long v629;
            long v635;
            long v642;
            long v644;
            long v651;
            long v656;
            long v665;
            long v667;
            long v674;
            long v679;
            long v680;
            long v684;
            long v686;
            long v688;
            long v690;
            long v693;
            long v695;
            long v704;
            long v705;
            long v706;
            long v707;
            long v710;
            long v713;
            long v714;
            long v716;
            long v717;
            long v721;
            long v722;
            long v723;

        v707 = 0;
        if (arg0 == 0) {
            // goto LABEL_637;
        }
        if (arg0.length <= 0) {
            // goto LABEL_638;
        }
        if (Long.class == 0) {
            // goto LABEL_640;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_207;
        }
        if (Long.class == 0) {
            // goto LABEL_640;
        }
        if (self.longValue == 0) {
            // goto LABEL_640;
        }
        if (arg0[0] == 0) {
            // goto LABEL_637;
        }
        v706 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (Gs.class == 0) {
            // goto LABEL_640;
        }
        if (Gs.a == 0) {
            // goto LABEL_640;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        v14 = Gs.a ^ v706;
        if (((int)(NativeSupport.raw(81889, v704))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            if (lookup == 0) {
                // goto LABEL_640;
            }
            v235 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            // goto LABEL_640;
            if (Class.class == 0) {
                // goto LABEL_640;
            }
            v237 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_640;
            }
            v237[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_640;
            }
            v237[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_640;
            }
            v237[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_640;
            }
            v244 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_640;
            }
            if (self.findStatic == 0) {
                // goto LABEL_640;
            }
            v235.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (Integer.class == 0) {
                // goto LABEL_640;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_640;
            }
            if (Class.class == 0) {
                // goto LABEL_640;
            }
            v252 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_640;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_640;
            }
            v252[0] = Long.TYPE;
            v252[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_640;
            }
            v260 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            v262 = new Object[3];
            v262[0] = v235;
            v262[1] = "\u00fa";
            v262[2] = v260;
            if (InternalUtil.class == 0) {
                // goto LABEL_640;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_640;
            }
            v704 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_640;
            }
            v704 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            v268 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81889, v268);
        }
        if (Object.class == 0) {
            // goto LABEL_640;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_640;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_640;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_640;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_640;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (Integer.class == 0) {
            // goto LABEL_640;
        }
        if (self.intValue == 0) {
            // goto LABEL_640;
        }
        v705 = v26.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_640;
        }
        v30 = new ArrayList();
        if (v30 == 0) {
            // goto LABEL_640;
        }
        if (self. >= init>) {
            // goto LABEL_640;
        }
        if (v30 == 0) {
            // goto LABEL_637;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        v714 = v705;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_640;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
        }
        if (Gs.class == 0) {
            // goto LABEL_640;
        }
        if (self.k == 0) {
            // goto LABEL_640;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (k7.class == 0) {
            // goto LABEL_640;
        }
        if (self.Qi == 0) {
            // goto LABEL_640;
        }
        if (self.k == 0) {
            // goto LABEL_637;
        }
        v705 = self.k.Qi();
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        v706 = v714;
        if (((int)v714) == 0) {
            // label LABEL_364:
            if (bP.class == 0) {
                // goto LABEL_640;
            }
            if ((v705 instanceof bP) == 0) {
                // goto LABEL_484;
            }
            if (((int)(NativeSupport.raw(81893, v704))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_640;
                }
                if (lookup == 0) {
                    // goto LABEL_640;
                }
                v550 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                // goto LABEL_640;
                if (Class.class == 0) {
                    // goto LABEL_640;
                }
                v552 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_640;
                }
                v552[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_640;
                }
                v552[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_640;
                }
                v552[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_640;
                }
                v558 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                // goto LABEL_640;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_640;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_640;
                }
                v550.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                // goto LABEL_640;
                if (Class.class == 0) {
                    // goto LABEL_640;
                }
                v563 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_640;
                }
                v566 = env;
                NativeSupport.raw(a1, v563, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_640;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_640;
                }
                v563[1] = Long.TYPE;
                v563[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_640;
                }
                v574 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                if (Object.class == 0) {
                    // goto LABEL_640;
                }
                v576 = new Object[3];
                v576[0] = v550;
                v576[1] = "\u00e2";
                v576[2] = v574;
                if (InternalUtil.class == 0) {
                    // goto LABEL_640;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_640;
                }
                v704 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_640;
                }
                v704 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                v582 = NewGlobalRef(v704);
                v704 = sub_46EF4360ED20(a1, 81893, v582);
            }
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            v417 = new Object[3];
            v417[0] = v705;
            if (Long.class == 0) {
                // goto LABEL_640;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_640;
            }
            v422 = Long.valueOf();
            v417[1] = v422;
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            v423 = Long.valueOf();
            v417[2] = v423;
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_640;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_640;
            }
            v427 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (List.class == 0) {
                // goto LABEL_640;
            }
            if (self.iterator == 0) {
                // goto LABEL_640;
            }
            if (v427 == 0) {
                // goto LABEL_637;
            }
            v705 = v427.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (Iterator.class == 0) {
                // goto LABEL_640;
            }
            while (1) {
                v713 = 0;
                if (self.hasNext == 0) {
                    // goto LABEL_640;
                }
                if (v705 == 0) {
                    // goto LABEL_637;
                }
                v705 = (int)(v705.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                if (((int)v705) == 0) {
                    if (((int)v714) != 0) {
                        // goto LABEL_514;
                    }
                    // goto LABEL_54;
                }
                if (self.next == 0) {
                    // goto LABEL_640;
                }
                if (v705 == 0) {
                    // goto LABEL_637;
                }
                v705 = v705.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_640;
                }
                if (rK.class == 0) {
                    // goto LABEL_640;
                }
                if ((v705 instanceof rK) == 0) {
                    // goto LABEL_484;
                }
                if (v14 <= 0) {
                    v705 = v714;
                    if (((int)v714) == 0) {
                        if (v14 < 0) {
                            // label LABEL_514:
                            if (0 != 0) {
                                PopLocalFrame();
                            }
                            return null;
                        }
                        // label LABEL_54:
                        if (b0.class == 0) {
                            // goto LABEL_640;
                        }
                        if ((v705 instanceof b0) != 0) {
                            v55 = v705 & 0xFFFFFFFF00000000;
                            v721 = v14 ^ 0x445BFCD1C934127A;
                            v56 = -(v14 != 1);
                            if (v14 >= 2) {
                            }
                            v717 = 1;
                            v722 = v14 ^ 0xC03FB6A1D8B42C;
                            while (1) {
                                v716 = 0;
                                v705 = v55;
                                v706 = 12165;
                                if (((int)(NativeSupport.raw(81897, v704))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_640;
                                    }
                                    v61 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_640;
                                    }
                                    // goto LABEL_640;
                                    if (Class.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v63 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v63[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v63[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v63[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_640;
                                    }
                                    v70 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_640;
                                    }
                                    // goto LABEL_640;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_640;
                                    }
                                    v61.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_640;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_640;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v79 = new Class[2];
                                    v79[0] = Integer.TYPE;
                                    if (Long.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_640;
                                    }
                                    v79[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v86 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_640;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    v88 = new Object[3];
                                    v88[0] = v61;
                                    v88[1] = "l";
                                    v88[2] = v86;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_640;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_640;
                                    }
                                    v704 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_640;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_640;
                                    }
                                    v704 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_640;
                                    }
                                    v94 = NewGlobalRef(v704);
                                    v704 = sub_46EF4360ED20(a1, 81897, v94);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_640;
                                }
                                v96 = new Object[2];
                                if (Integer.class == 0) {
                                    // goto LABEL_640;
                                }
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_640;
                                }
                                v100 = Integer.valueOf();
                                v96[0] = v100;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_640;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_640;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_640;
                                }
                                v104 = Long.valueOf();
                                v96[1] = v104;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_640;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_640;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_640;
                                }
                                v108 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_640;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_640;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_640;
                                }
                                v706 = v108.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_640;
                                }
                                if (((int)v705) >= ((int)v706)) {
                                    // label LABEL_529:
                                    // goto LABEL_514;
                                }
                                v705 = v714;
                                v706 = __PAIR64__((int)(v14 >>> 32), v717);
                                if (v14 > 1) {
                                    if (((int)v714) == 0) {
                                        // goto LABEL_529;
                                    }
                                    v706 = v55 + 1;
                                    v707 = 12456;
                                    if (((int)(NativeSupport.raw(81898, v704))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_550;
                                        }
                                        v117 = Object.lookup();
                                        // goto LABEL_550;
                                        v119 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v119 = env;
                                        // label LABEL_528:
                                        v587 = NativeSupport.raw(a1);
                                        // goto LABEL_551;
                                        NativeSupport.raw(a1, v120, 2, v123);
                                        if (methodType == 0) {
                                            // goto LABEL_550;
                                        }
                                        v127 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        // goto LABEL_550;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v129 = env;
                                        if (self.findStatic == 0) {
                                            // goto LABEL_546;
                                        }
                                        v686 = NativeSupport.raw(a1, "a");
                                        v117.findStatic();
                                        // goto LABEL_550;
                                        v119 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        v133 = NativeSupport.raw(a1, 2, Class.class, 0, v686, v127, MethodHandles.Lookup.class);
                                        if (Integer.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v137 = env;
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_582;
                                        }
                                        v138 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v133[0] = v138;
                                        if (Long.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v137 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_582;
                                        }
                                        v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v133[1] = v142;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v144 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        v119 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        v146 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
                                        v146[0] = v117;
                                        v146[1] = "f";
                                        v146[2] = v144;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_550;
                                        }
                                        v704 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_550;
                                        }
                                        v704 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        v152 = NewGlobalRef(v704);
                                        v704 = sub_46EF4360ED20(a1, 81898, v152);
                                    }
                                    v119 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_528;
                                    }
                                    v154 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    if (Integer.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_550;
                                    }
                                    v158 = Integer.valueOf();
                                    v154[0] = v158;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_550;
                                    }
                                    v162 = Long.valueOf();
                                    v154[1] = v162;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_550;
                                    }
                                    v166 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (((int)(NativeSupport.raw(81899, v704))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_550;
                                        }
                                        v169 = Object.lookup();
                                        v129 = env;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_547;
                                        }
                                        v172 = NativeSupport.raw(a1, "\u0001\u0001");
                                        // goto LABEL_550;
                                        v119 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        v174 = NativeSupport.raw(a1, 5, Class.class, 0);
                                        v119 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
                                        v119 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        NativeSupport.raw(a1, v174, 1, String.class);
                                        v119 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        NativeSupport.raw(a1, v174, 2, MethodType.class);
                                        v119 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        NativeSupport.raw(a1, v174, 3, String.class);
                                        v119 = env;
                                        if (Object[].class == 0) {
                                            // goto LABEL_528;
                                        }
                                        NativeSupport.raw(a1, v174, 4, Object[].class);
                                        if (MethodType.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_550;
                                        }
                                        v184 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        // goto LABEL_550;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v129 = env;
                                        if (self.findStatic == 0) {
                                            // label LABEL_546:
                                            // label LABEL_547:
                                            v587 = NativeSupport.raw(a1);
                                            // goto LABEL_551;
                                        }
                                        v688 = NativeSupport.raw(a1, "makeConcatWithConstants");
                                        v169.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        if (String.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v119 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        v191 = NativeSupport.raw(a1, 2, Class.class, 0, v688, v184, MethodHandles.Lookup.class);
                                        v191[0] = String.class;
                                        if (Integer.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v137 = env;
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_582;
                                        }
                                        v195 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v191[1] = v195;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        v197 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        v119 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_528;
                                        }
                                        v199 = NativeSupport.raw(a1, 4, Object.class, 0, v191);
                                        v199[0] = v169;
                                        v199[1] = "makeConcatWithConstants";
                                        v199[2] = v197;
                                        v199[3] = v172;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_550;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_550;
                                        }
                                        v704 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_550;
                                        }
                                        v704 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_550;
                                        }
                                        v205 = NewGlobalRef(v704);
                                        v704 = sub_46EF4360ED20(a1, 81899, v205);
                                    }
                                    v119 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_528;
                                    }
                                    v207 = NativeSupport.raw(a1, 2, Object.class, 0, v154);
                                    v207[0] = v166;
                                    if (Integer.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_550;
                                    }
                                    v211 = Integer.valueOf();
                                    v207[1] = v211;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_550;
                                    }
                                    v215 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_550;
                                    }
                                    if (v30 == 0) {
                                        v137 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // label LABEL_550:
                                        v587 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_551;
                                        // label LABEL_582:
                                        v587 = NativeSupport.raw(a1);
                                        // label LABEL_551:
                                        v602 = env;
                                        if ((NativeSupport.raw(a1, v587, Pl.class)) != 0) {
                                            if (((int)(NativeSupport.raw(81900, v704))) == 0) {
                                                v604 = Object.lookup();
                                                v606 = new Class[3];
                                                v606[0] = MethodHandles.Lookup.class;
                                                v606[1] = String.class;
                                                v606[2] = MethodType.class;
                                                v613 = MethodType.methodType();
                                                v604.findStatic();
                                                v618 = new Class[3];
                                                v618[0] = Object.class;
                                                v618[1] = Long.TYPE;
                                                v618[2] = Long.TYPE;
                                                v627 = MethodType.methodType();
                                                v629 = new Object[3];
                                                v629[0] = v604;
                                                v629[1] = "\u00fa";
                                                v629[2] = v627;
                                                v704 = InternalUtil.invokeMethodHandle();
                                                v704 = InternalUtil.spreadOf();
                                                v635 = NewGlobalRef(v704);
                                                // goto LABEL_624;
                                                // label LABEL_640:
                                                if (0 != 0) {
                                                    // label LABEL_641:
                                                    PopLocalFrame(0);
                                                }
                                                return null;
                                            }
                                            // label LABEL_625:
                                            if (Object.class == 0) {
                                                // goto LABEL_640;
                                            }
                                            v674 = new Object[3];
                                            v674[0] = v587;
                                            if (Long.class == 0) {
                                                // goto LABEL_640;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_640;
                                            }
                                            v679 = Long.valueOf();
                                            v674[1] = v679;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_640;
                                            }
                                            v680 = Long.valueOf();
                                            v674[2] = v680;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_640;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_640;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_640;
                                            }
                                            v684 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_640;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_640;
                                            }
                                            if (v684 != 0) {
                                                Throw();
                                                if (0 != 0) {
                                                    // goto LABEL_641;
                                                }
                                                return null;
                                            }
                                            // label LABEL_637:
                                            // label LABEL_638:
                                            // goto LABEL_640;
                                        }
                                        // label LABEL_587:
                                        Throw(v587);
                                        if (0 != 0) {
                                            // goto LABEL_641;
                                        }
                                        return null;
                                        // label LABEL_586:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_587;
                                    }
                                    v705 = v684.add(&0x1FA4231C4C544DF4);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_550;
                                    }
                                    v705 = v714;
                                    v217 = ((int)(v55 + 1)) | (v55 & 0xFFFFFFFF00000000);
                                } else {
                                    if (((int)v714) != 0) {
                                    } else {
                                        do {
                                            v705 = __PAIR64__((int)(v14 >>> 32), v717);
                                            if (v716 >= 0xFF) {
                                            } else {
                                                v227 = v716 + 1;
                                            }
                                            v705 = 0;
                                            v706 = __PAIR64__((int)(v14 >>> 32), v717);
                                        } while (((int)v714) == 0);
                                    }
                                }
                                v57 = v227 + 1;
                                if (((int)(v227 + 1)) >= 0x100) {
                                }
                            }
                        }
                        // label LABEL_484:
                        // label LABEL_207:
                        // goto LABEL_638;
                    }
                } else {
                    if (((int)v714) == 0) {
                        // goto LABEL_514;
                    }
                    if (((int)(NativeSupport.raw(81894, v704))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_592;
                        }
                        if (lookup == 0) {
                            // goto LABEL_592;
                        }
                        v441 = Object.lookup();
                        // goto LABEL_592;
                        v443 = env;
                        if (Class.class == 0) {
                            // goto LABEL_542;
                        }
                        v444 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v443 = env;
                        // label LABEL_542:
                        v598 = NativeSupport.raw(a1);
                        // goto LABEL_593;
                        NativeSupport.raw(a1, v444, 2, v447);
                        if (methodType == 0) {
                            // goto LABEL_592;
                        }
                        v451 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        // goto LABEL_592;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_592;
                        }
                        v453 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_589;
                        }
                        v693 = NativeSupport.raw(a1, "c");
                        v723 = v441.findStatic();
                        // goto LABEL_592;
                        v443 = env;
                        if (Class.class == 0) {
                            // goto LABEL_542;
                        }
                        v457 = NativeSupport.raw(a1, 3, Class.class, 0, v693, v451, MethodHandles.Lookup.class);
                        v443 = env;
                        if (Object.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, v457, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_592;
                        }
                        v462 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_646;
                        }
                        v464 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v457[1] = v464;
                        v457[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_592;
                        }
                        v467 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        v443 = env;
                        if (Object.class == 0) {
                            // goto LABEL_542;
                        }
                        v469 = NativeSupport.raw(a1, 3, Object.class, 0, v457);
                        v469[0] = v441;
                        v469[1] = "\u00e2";
                        v469[2] = v467;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_592;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_592;
                        }
                        v704 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_592;
                        }
                        v704 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        v475 = NewGlobalRef(v704);
                        v704 = sub_46EF4360ED20(a1, 81894, v475);
                    }
                    v477 = env;
                    if (Object.class == 0) {
                        v599 = NativeSupport.raw(a1);
                        // label LABEL_585:
                        v602 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_586;
                        }
                        if ((NativeSupport.raw(a1, v599, Pl.class)) == 0) {
                            // goto LABEL_587;
                        }
                        // label LABEL_595:
                        if (((int)(NativeSupport.raw(81896, v704))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_640;
                            }
                            if (lookup == 0) {
                                // goto LABEL_640;
                            }
                            v642 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_640;
                            }
                            // goto LABEL_640;
                            if (Class.class == 0) {
                                // goto LABEL_640;
                            }
                            v644 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_640;
                            }
                            v644[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_640;
                            }
                            v644[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_640;
                            }
                            v644[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_640;
                            }
                            v651 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_640;
                            }
                            // goto LABEL_640;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_640;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_640;
                            }
                            v642.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_640;
                            }
                            // goto LABEL_640;
                            if (Class.class == 0) {
                                // goto LABEL_640;
                            }
                            v656 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_640;
                            }
                            v656[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_640;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_640;
                            }
                            v656[1] = Long.TYPE;
                            v656[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_640;
                            }
                            v665 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_640;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_640;
                            }
                            v667 = new Object[3];
                            v667[0] = v642;
                            v667[1] = "\u00fa";
                            v667[2] = v665;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_640;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_640;
                            }
                            v704 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_640;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_640;
                            }
                            v704 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_640;
                            }
                            v635 = NewGlobalRef(v704);
                            // label LABEL_624:
                            v704 = sub_46EF4360ED20(a1, 81896, v635);
                        }
                        // goto LABEL_625;
                    }
                    v478 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v478[0] = 0x1FA4231C4C544DF4;
                    v599 = NativeSupport.exceptionOccurred();
                    // goto LABEL_585;
                    v484 = v480.method();
                    v478[1] = v484;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    v485 = InternalUtil.class.method();
                    v478[2] = v485;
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
                    v489 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    if (((int)(NativeSupport.raw(81895, v704))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_592;
                        }
                        if (lookup == 0) {
                            // goto LABEL_592;
                        }
                        v491 = Object.lookup();
                        // goto LABEL_592;
                        v443 = env;
                        if (Class.class == 0) {
                            // goto LABEL_542;
                        }
                        v493 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v443 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, v493, 0, MethodHandles.Lookup.class);
                        v443 = env;
                        if (String.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, v493, 1, String.class);
                        v443 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, v493, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_592;
                        }
                        v500 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        // goto LABEL_592;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_592;
                        }
                        v453 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_589:
                            v598 = NativeSupport.raw(a1);
                            // goto LABEL_593;
                        }
                        v695 = NativeSupport.raw(a1, "c");
                        v723 = v491.findStatic();
                        // goto LABEL_592;
                        v443 = env;
                        if (Class.class == 0) {
                            // goto LABEL_542;
                        }
                        v505 = NativeSupport.raw(a1, 3, Class.class, 0, v695, v500, MethodHandles.Lookup.class);
                        v443 = env;
                        if (Object.class == 0) {
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, v505, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_592;
                        }
                        v462 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_646;
                        }
                        v511 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v505[1] = v511;
                        v505[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_592;
                        }
                        v514 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        v443 = env;
                        if (Object.class == 0) {
                            // goto LABEL_542;
                        }
                        v516 = NativeSupport.raw(a1, 3, Object.class, 0, v505);
                        v516[0] = v491;
                        v516[1] = "\u00fa";
                        v516[2] = v514;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_592;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_592;
                        }
                        v704 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_592;
                        }
                        v704 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_592;
                        }
                        v522 = NewGlobalRef(v704);
                        v704 = sub_46EF4360ED20(a1, 81895, v522);
                    }
                    v443 = env;
                    if (Object.class == 0) {
                        // goto LABEL_542;
                    }
                    v524 = NativeSupport.raw(a1, 3, Object.class, 0, v478);
                    v524[0] = v489;
                    if (Long.class == 0) {
                        // goto LABEL_592;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_592;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_592;
                    }
                    v530 = Long.valueOf();
                    v524[1] = v530;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    v531 = Long.valueOf();
                    v524[2] = v531;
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
                    v535 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    if (List.class == 0) {
                        // goto LABEL_592;
                    }
                    if (self.add == 0) {
                        // goto LABEL_592;
                    }
                    if (v599 == 0) {
                        v462 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_592:
                            v598 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_646:
                            v598 = NativeSupport.raw(a1);
                        }
                        // label LABEL_593:
                        v368 = env;
                        if ((NativeSupport.raw(a1, v598, Pl.class)) != 0) {
                            // goto LABEL_595;
                        }
                        // label LABEL_644:
                        Throw(v598);
                        if (0 != 0) {
                            // goto LABEL_641;
                        }
                        return null;
                        // label LABEL_643:
                        NativeSupport.raw(a1);
                        // goto LABEL_644;
                    }
                    v705 = v599.add(v535);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_592;
                    }
                    v705 = v714;
                }
                if (((int)self) >= 0xFF) {
                } else {
                    v537 = self + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_640;
                }
            }
        }
        v706 = 0;
        if (((int)(NativeSupport.raw(81890, v704))) != 0) {
            // goto LABEL_39;
        }
        // label LABEL_241:
        v272 = NativeSupport.exceptionOccurred();
        // goto LABEL_242;
        v302 = env;
        if (Class.class == 0) {
            // goto LABEL_362;
        }
        v303 = NativeSupport.raw(a1, 4, Class.class, 0);
        v302 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
        v302 = env;
        if (String.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v303, 1, String.class);
        v302 = env;
        if (MethodType.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v303, 2, MethodType.class);
        v302 = env;
        if (Object[].class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v303, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_241;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_241;
        }
        v311 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_241;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_241;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_241;
        }
        v315 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v710 = v271.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_241;
            }
            if (Integer.class == 0) {
                // goto LABEL_241;
            }
            v321 = env;
            v713 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v302 = env;
            v324 = NativeSupport.raw(a1, 2, Class.class, 0);
            v302 = env;
            NativeSupport.raw(a1, v324, 0, AY.class);
            v324[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_241;
            }
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_241;
            }
            v302 = env;
            v331 = NativeSupport.raw(a1, 5, Object.class, 0, v324, v311);
            v331[0] = v271;
            v331[1] = "typeSwitch";
            v331[2] = v328;
            v331[3] = v298;
            v331[4] = v300;
            v704 = InternalUtil.invokeMethodHandle();
            v704 = InternalUtil.spreadOf();
            v337 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81890, v337);
            // label LABEL_39:
            v36 = env;
            if (Object.class == 0) {
                v273 = NativeSupport.raw(a1);
                v275 = env;
                if ((NativeSupport.raw(a1, v273, Pl.class)) == 0) {
                    if ((v273 instanceof Pl) == 0) {
                        // goto LABEL_644;
                    }
                    // goto LABEL_320;
                }
                // goto LABEL_244;
                // label LABEL_267:
                NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            v37 = NativeSupport.raw(a1, 2, Object.class, 0);
            v37[0] = v30;
            v41 = Integer.valueOf();
            v37[1] = v41;
            v45 = InternalUtil.invokeSpread();
            v705 = v45.intValue();
            if (((int)v705) != 0) {
                if (((int)v705) != 1) {
                    // goto LABEL_514;
                }
                // goto LABEL_54;
            }
            // goto LABEL_364;
            // goto LABEL_241;
            // goto LABEL_241;
            // label LABEL_362:
            v272 = NativeSupport.raw(a1);
            // goto LABEL_242;
            v272 = NativeSupport.raw(a1);
        } else {
            v272 = NativeSupport.raw(a1);
        }
        // label LABEL_242:
        v275 = env;
        if (Pl.class == 0) {
            // goto LABEL_267;
        }
        if ((NativeSupport.raw(a1, v272, Pl.class)) != 0) {
            // label LABEL_244:
            if (((int)(NativeSupport.raw(81891, v704))) != 0) {
                // goto LABEL_245;
            }
            // label LABEL_261:
            v293 = NativeSupport.exceptionOccurred();
            // label LABEL_317:
            v368 = env;
            if (Pl.class == 0) {
                // goto LABEL_643;
            }
            v294 = NativeSupport.raw(a1, v293, Pl.class);
            // goto LABEL_319;
            v278 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v339 = NativeSupport.raw(a1, 3, Class.class, 0);
            v278 = env;
            // label LABEL_316:
            v293 = NativeSupport.raw(a1);
            // goto LABEL_317;
            NativeSupport.raw(a1, v339, 2, v342);
            if (methodType == 0) {
                // goto LABEL_261;
            }
            v346 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v348 = env;
            if (self.findStatic == 0) {
                v293 = NativeSupport.raw(a1);
                // goto LABEL_317;
            }
            v690 = NativeSupport.raw(a1, "c");
            v292.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v354 = env;
            v355 = NativeSupport.raw(a1, 3, Class.class, 0, v690, v346, MethodHandles.Lookup.class);
            v354 = env;
            NativeSupport.raw(a1, v355, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            v360 = env;
            if (Long.TYPE == 0) {
                v366 = NativeSupport.raw(a1);
                // goto LABEL_538;
            }
            v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v355[1] = v362;
            v355[2] = Long.TYPE;
            // label LABEL_315:
            // label LABEL_538:
            if ((v366 instanceof Pl) == 0) {
                Throw(v366);
                if (0 != 0) {
                    // goto LABEL_641;
                }
                return null;
            }
            // goto LABEL_321;
            v354 = env;
            v589 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
            v589[0] = v292;
            v589[1] = "\u00fa";
            v589[2] = v365;
            v704 = InternalUtil.invokeMethodHandle();
            v704 = InternalUtil.spreadOf();
            v595 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81891, v595);
            // label LABEL_245:
            v278 = env;
            v279 = NativeSupport.raw(a1, 3, Object.class, 0);
            v279[0] = v366;
            v285 = Long.valueOf();
            v279[1] = v285;
            v286 = Long.valueOf();
            v279[2] = v286;
            v290 = InternalUtil.invokeSpread();
            if (v290 != 0) {
                Throw();
            } else {
                v586 = env;
                if (NullPointerException.class == 0) {
                    v293 = NativeSupport.raw(a1);
                    // goto LABEL_317;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_261;
            // goto LABEL_316;
            // goto LABEL_315;
            v366 = NativeSupport.raw(a1);
            // goto LABEL_538;
            v273 = NativeSupport.exceptionOccurred();
            // label LABEL_268:
            // goto LABEL_644;
        }
        v294 = v273 instanceof Pl;
        // label LABEL_319:
        if (v294 == 0) {
            // goto LABEL_644;
        }
        // label LABEL_320:
        // label LABEL_321:
        if (((int)(NativeSupport.raw(81892, v704))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            if (lookup == 0) {
                // goto LABEL_640;
            }
            v382 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            // goto LABEL_640;
            if (Class.class == 0) {
                // goto LABEL_640;
            }
            v384 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_640;
            }
            v384[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_640;
            }
            v384[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_640;
            }
            v384[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_640;
            }
            v391 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            // goto LABEL_640;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_640;
            }
            if (self.findStatic == 0) {
                // goto LABEL_640;
            }
            v382.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            // goto LABEL_640;
            if (Class.class == 0) {
                // goto LABEL_640;
            }
            v396 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            v396[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_640;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_640;
            }
            v396[1] = Long.TYPE;
            v396[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_640;
            }
            v405 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            v407 = new Object[3];
            v407[0] = v382;
            v407[1] = "\u00fa";
            v407[2] = v405;
            if (InternalUtil.class == 0) {
                // goto LABEL_640;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_640;
            }
            v704 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_640;
            }
            v704 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_640;
            }
            v413 = NewGlobalRef(v704);
            v704 = sub_46EF4360ED20(a1, 81892, v413);
        }
        if (Object.class == 0) {
            // goto LABEL_640;
        }
        v370 = new Object[3];
        v370[0] = v273;
        if (Long.class == 0) {
            // goto LABEL_640;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_640;
        }
        v375 = Long.valueOf();
        v370[1] = v375;
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        v376 = Long.valueOf();
        v370[2] = v376;
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_640;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_640;
        }
        v380 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (v380 != 0) {
            Throw();
            if (0 != 0) {
                // goto LABEL_641;
            }
        } else {
            if (NullPointerException.class == 0) {
                // goto LABEL_640;
            }
            if (0 != 0) {
                // goto LABEL_641;
            }
        }
    }

    // native EA: 0x46ef39348b90  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean A(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            long v48;
            long v50;
            long v53;
            long v59;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v87;
            byte v88;
            long v91;
            long v93;
            long v96;
            long v97;
            long v100;
            long v102;
            long v103;
            long v109;
            long v110;
            long v114;
            long v116;
            long v117;
            long v119;
            long v122;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v139;
            long v141;
            long v148;
            long v150;
            long v156;
            long v157;
            long v162;
            long v164;
            long v168;
            long v170;
            long v176;
            long v180;
            long v182;
            long v189;
            long v194;
            long v203;
            long v205;
            long v211;
            long v215;
            long v222;
            long v224;
            long v230;
            long v231;
            long v236;
            long v238;
            long v241;
            long v243;
            long v249;
            long v252;
            long v257;
            long v258;
            long v262;
            long v263;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v299;
            long v301;
            long v304;
            long v307;
            long v308;
            long v311;
            long v316;
            long v317;
            long v318;

        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_259;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_55;
        }
        if (arg0[1] == 0) {
            // goto LABEL_258;
        }
        v318 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_55:
            // goto LABEL_259;
        }
        if (arg0[0] == 0) {
            // goto LABEL_258;
        }
        v318 = arg0[0].longValue();
        v24 = Gs.a ^ v318;
        if (((int)(NativeSupport.raw(81901, v316))) == 0) {
            v48 = Object.lookup();
            return false;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v59 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00fa";
            v76[2] = v74;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 81901, v82);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v317 = v36.intValue();
        return false;
        v42 = Long.valueOf(v24 ^ 0x5B7BB1FB35D9);
        // [invalid target] v24 ^ 0x5B7BB1FB35D9[0] = /*value unresolved*/ null;
        v318 = self.H(v24 ^ 0x5B7BB1FB35D9);
        if (v317 == 0) {
            if (v318 == 0) {
                return false;
            }
            v318 = 0;
            if (v318 != 0) {
                v317 = v318.qH();
                v87 = env;
                v318 = NativeSupport.raw(a1, CV.class, CV.Q);
                v88 = v317 == v318;
                if (v88 == 0) {
                    // goto LABEL_46;
                }
                if (cS.class == 0) {
                    // goto LABEL_156;
                }
                if (self.e9 == 0) {
                    // goto LABEL_156;
                }
                if (v318 == 0) {
                    // goto LABEL_294;
                }
                v317 = v318.e9();
                // label LABEL_156:
                v139 = NativeSupport.exceptionOccurred();
                // label LABEL_243:
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_262;
                }
                if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                    // goto LABEL_263;
                }
                // goto LABEL_245;
                v93 = env;
                v318 = NativeSupport.raw(a1, v91, cS.valueOf, v318);
                if (v317 != 0) {
                    v317 = v317.contains(v318);
                    return false;
                    // goto LABEL_156;
                }
                // label LABEL_294:
                v299 = env;
                if (NullPointerException.class == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_156;
                // goto LABEL_156;
                // label LABEL_242:
                v139 = NativeSupport.raw(a1);
                // goto LABEL_243;
                // goto LABEL_132;
                // label LABEL_215:
                v119 = NativeSupport.raw(a1);
                // label LABEL_133:
                v122 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_150:
                    // goto LABEL_263;
                }
                if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
                    if ((v119 instanceof Pl) == 0) {
                        // goto LABEL_263;
                    }
                    // label LABEL_245:
                    // goto LABEL_246;
                }
                if (((int)(NativeSupport.raw(81904, v316))) != 0) {
                    // label LABEL_136:
                    v93 = env;
                    v125 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v125[0] = v119;
                    v131 = Long.valueOf();
                    v125[1] = v131;
                    v132 = Long.valueOf();
                    v125[2] = v132;
                    v136 = InternalUtil.invokeSpread();
                    if (v136 == 0) {
                        // goto LABEL_294;
                    }
                    Throw();
                    // goto LABEL_156;
                    // goto LABEL_242;
                }
                if (Object.class == 0) {
                    // goto LABEL_156;
                }
                if (lookup == 0) {
                    // goto LABEL_156;
                }
                v138 = Object.lookup();
                // goto LABEL_156;
                v93 = env;
                if (Class.class == 0) {
                    // goto LABEL_242;
                }
                v215 = NativeSupport.raw(a1, 3, Class.class, 0);
                v93 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_242;
                }
                NativeSupport.raw(a1, v215, 0, MethodHandles.Lookup.class);
                v93 = env;
                if (String.class == 0) {
                    // goto LABEL_242;
                }
                NativeSupport.raw(a1, v215, 1, String.class);
                v93 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_242;
                }
                NativeSupport.raw(a1, v215, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_156;
                }
                v222 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                // goto LABEL_156;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_156;
                }
                v224 = env;
                if (self.findStatic == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                }
                v311 = NativeSupport.raw(a1, "c");
                v138.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                if (Pl.class == 0) {
                    // label LABEL_301:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_150;
                }
                v230 = env;
                v231 = NativeSupport.raw(a1, 3, Class.class, 0, v311, v222, MethodHandles.Lookup.class, v316);
                v230 = env;
                NativeSupport.raw(a1, v231, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_241;
                }
                v236 = env;
                if (Long.TYPE == 0) {
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_310;
                }
                v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v231[1] = v238;
                v231[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_241;
                }
                v241 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_241;
                }
                v230 = env;
                v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
                v243[0] = v138;
                v243[1] = "\u00fa";
                v243[2] = v241;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v307 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(a1, 81904, v307);
                // goto LABEL_136;
                // label LABEL_241:
                v249 = NativeSupport.exceptionOccurred();
                // label LABEL_310:
                if ((v249 instanceof Pl) == 0) {
                    // goto LABEL_312;
                }
                // label LABEL_246:
                if (((int)(NativeSupport.raw(81905, v316))) == 0) {
                    v267 = Object.lookup();
                    return false;
                    v269 = new Class[3];
                    v269[0] = MethodHandles.Lookup.class;
                    v269[1] = String.class;
                    v269[2] = MethodType.class;
                    v276 = MethodType.methodType();
                    return false;
                    v267.findStatic();
                    return false;
                    v281 = new Class[3];
                    v281[0] = Object.class;
                    v281[1] = Long.TYPE;
                    v281[2] = Long.TYPE;
                    v290 = MethodType.methodType();
                    v292 = new Object[3];
                    v292[0] = v267;
                    v292[1] = "\u00fa";
                    v292[2] = v290;
                    v316 = InternalUtil.invokeMethodHandle();
                    v316 = InternalUtil.spreadOf();
                    v211 = NewGlobalRef(v316);
                    // goto LABEL_293;
                }
                // label LABEL_247:
                v252 = new Object[3];
                v252[0] = v249;
                v257 = Long.valueOf();
                v252[1] = v257;
                v258 = Long.valueOf();
                v252[2] = v258;
                v262 = InternalUtil.invokeSpread();
                if (v262 != 0) {
                    v263 = env;
                    // label LABEL_264:
                    NativeSupport.raw(a1);
                    return false;
                }
                // goto LABEL_258;
                v249 = NativeSupport.raw(a1);
                // goto LABEL_310;
            } else {
                v87 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_215;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_132:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v318 = v317;
        // label LABEL_46:
        if (cS.class == 0) {
            // goto LABEL_108;
        }
        if (self.VH == 0) {
            // goto LABEL_108;
        }
        if (v262 == 0) {
            v96 = env;
            if (NullPointerException.class == 0) {
                v97 = NativeSupport.raw(a1);
                // label LABEL_109:
                v100 = env;
                if (Pl.class == 0) {
                    // goto LABEL_262;
                }
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    // goto LABEL_263;
                }
                if (((int)(NativeSupport.raw(81906, v316))) != 0) {
                    // label LABEL_112:
                    v102 = env;
                    v103 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v103[0] = v97;
                    if (Long.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_128;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_128;
                    }
                    v109 = Long.valueOf();
                    v103[1] = v109;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    v110 = Long.valueOf();
                    v103[2] = v110;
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
                    v114 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (v114 != 0) {
                        Throw();
                        // label LABEL_128:
                        v117 = NativeSupport.exceptionOccurred();
                        // goto LABEL_183;
                    }
                    v301 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_128;
                    v117 = NativeSupport.raw(a1);
                    // label LABEL_183:
                    v100 = env;
                    if ((NativeSupport.raw(a1, v117, Pl.class)) != 0) {
                        // goto LABEL_186;
                    }
                    // label LABEL_263:
                    v263 = env;
                    // goto LABEL_264;
                    // label LABEL_262:
                    NativeSupport.raw(a1);
                    // goto LABEL_263;
                    // label LABEL_182:
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                if (Object.class == 0) {
                    // goto LABEL_128;
                }
                if (lookup == 0) {
                    // goto LABEL_128;
                }
                v116 = Object.lookup();
                // goto LABEL_128;
                v102 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                v102 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
                v102 = env;
                if (String.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v141, 1, String.class);
                v102 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v141, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_128;
                }
                v148 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                // goto LABEL_128;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_128;
                }
                v150 = env;
                if (self.findStatic == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v308 = NativeSupport.raw(a1, "c");
                v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v156 = env;
                v157 = NativeSupport.raw(a1, 3, Class.class, 0, v308, v148, MethodHandles.Lookup.class, v316);
                v156 = env;
                NativeSupport.raw(a1, v157, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_181;
                }
                v162 = env;
                if (Long.TYPE == 0) {
                    v176 = NativeSupport.raw(a1);
                    // label LABEL_306:
                    if ((v176 instanceof Pl) != 0) {
                        // label LABEL_186:
                        if (((int)(NativeSupport.raw(81907, v316))) == 0) {
                            v180 = Object.lookup();
                            return false;
                            v182 = new Class[3];
                            v182[0] = MethodHandles.Lookup.class;
                            v182[1] = String.class;
                            v182[2] = MethodType.class;
                            v189 = MethodType.methodType();
                            return false;
                            v180.findStatic();
                            return false;
                            v194 = new Class[3];
                            v194[0] = Object.class;
                            v194[1] = Long.TYPE;
                            v194[2] = Long.TYPE;
                            v203 = MethodType.methodType();
                            v205 = new Object[3];
                            v205[0] = v180;
                            v205[1] = "\u00fa";
                            v205[2] = v203;
                            v316 = InternalUtil.invokeMethodHandle();
                            v316 = InternalUtil.spreadOf();
                            v211 = NewGlobalRef(v316);
                            // label LABEL_293:
                            v316 = sub_46EF4360ED20(a1, 81907, v211);
                            // goto LABEL_247;
                        }
                        // goto LABEL_247;
                    }
                    // label LABEL_312:
                    v263 = env;
                    // goto LABEL_264;
                }
                v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v157[1] = v164;
                v157[2] = Long.TYPE;
                // label LABEL_181:
                // goto LABEL_306;
                v156 = env;
                v170 = NativeSupport.raw(a1, 3, Object.class, 0, v157);
                v170[0] = v116;
                v170[1] = "\u00fa";
                v170[2] = v168;
                v316 = InternalUtil.invokeMethodHandle();
                v316 = InternalUtil.spreadOf();
                v304 = NewGlobalRef(v316);
                v316 = sub_46EF4360ED20(a1, 81906, v304);
                // goto LABEL_112;
                // goto LABEL_181;
                v176 = NativeSupport.raw(a1);
                // goto LABEL_306;
                // goto LABEL_301;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_108:
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        v317 = v176.VH();
        if (NativeSupport.hasException()) {
            // goto LABEL_108;
        }
        if ((v24 < 0) || (v317 == 0)) {
            if (v24 < 0) {
            }
            v317 = v317 == v317;
        }
    }

    // native EA: 0x46ef3934c310  (()Ljava/lang/CharSequence;)
    // lift confidence: low
    public CharSequence v() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x4, CallObjectMethodA x4, CallStaticObjectMethodA x3, ExceptionCheck x285, ExceptionClear x37, ExceptionOccurred x77, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x31, NewGlobalRef x27, NewObjectArray x111, NewStringUTF x54, PopLocalFrame x2, SetObjectArrayElement x304, Throw x14, ThrowNew x15
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3935d470  ((La/fS;)V)
    // lift confidence: high
    public void N(fS arg0) {
            long v12;

        if (self.P != 0) {
            v12 = self.P.z(arg0);
        }
    }

    // native EA: 0x46ef3935d640  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Y(Object[] arg0) {
            byte v11;
            byte v14;
            byte v17;
            long v20;
            long v26;
            long v27;
            long v35;
            long v38;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v55;
            long v61;
            long v66;
            long v69;
            long v77;
            long v79;
            long v85;
            long v92;
            long v93;
            long v94;
            long v95;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Boolean;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] != 0) {
            v14 = arg0[1].booleanValue();
            v95 = 0;
            if (arg0.length <= 0) {
                // goto LABEL_92;
            }
            v17 = arg0[0] instanceof Long;
            if (v17 == 0) {
                // goto LABEL_92;
            }
            if (arg0[0] != 0) {
                v20 = arg0[0].longValue();
                // goto LABEL_24;
                v26 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_39;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_24:
                v26 = env;
                v27 = NativeSupport.raw(a1, self, self.P);
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                if (v14 == 0) {
                    // goto LABEL_87;
                }
                if (vL.class == 0) {
                    // goto LABEL_38;
                }
                if (vL.class == 0) {
                    // goto LABEL_38;
                }
                v26 = env;
                v94 = NativeSupport.raw(a1, vL.class, vL.n);
                // label LABEL_87:
                if (v27 != 0) {
                    v93 = v27.L(v94);
                    return;
                }
                // goto LABEL_91;
                // goto LABEL_38;
                // label LABEL_39:
                v35 = NativeSupport.raw(a1);
                // label LABEL_40:
                v38 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v35, Pl.class)) != 0) {
                        v95 = v20 ^ Gs.a;
                        if (((int)(NativeSupport.raw(81937, v92))) == 0) {
                            v53 = Object.lookup();
                            return;
                            v55 = new Class[3];
                            v55[0] = MethodHandles.Lookup.class;
                            v55[1] = String.class;
                            v55[2] = MethodType.class;
                            v61 = MethodType.methodType();
                            return;
                            v53.findStatic();
                            return;
                            v66 = new Class[3];
                            v69 = env;
                            NativeSupport.raw(a1, v66, 0, Object.class);
                            v66[1] = Long.TYPE;
                            v66[2] = Long.TYPE;
                            v77 = MethodType.methodType();
                            v79 = new Object[3];
                            v79[0] = v53;
                            v79[1] = "\u00fa";
                            v79[2] = v77;
                            v92 = InternalUtil.invokeMethodHandle();
                            v92 = InternalUtil.spreadOf();
                            v85 = NewGlobalRef(v92);
                            v92 = sub_46EF4360ED20(a1, 81937, v85);
                        }
                        v40 = new Object[3];
                        v40[0] = v35;
                        v46 = Long.valueOf();
                        v40[1] = v46;
                        v47 = Long.valueOf();
                        v40[2] = v47;
                        v51 = InternalUtil.invokeSpread();
                        if (v51 != 0) {
                            Throw(v51);
                            return;
                        }
                        // goto LABEL_91;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v35);
                return;
                // label LABEL_38:
                v35 = NativeSupport.exceptionOccurred();
                // goto LABEL_40;
            }
        }
        // label LABEL_91:
        // label LABEL_92:
    }

    // native EA: 0x46ef3935e5d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void v(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v43;
            long v44;
            long v48;
            long v52;
            long v61;
            long v63;
            long v66;
            long v71;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v98;
            long v99;
            long v100;
            long v102;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            byte v121;
            long v125;
            long v126;
            long v133;
            long v135;
            long v140;
            long v142;
            long v146;
            long v148;
            long v154;
            long v156;
            long v159;
            long v163;
            long v165;
            long v170;
            long v171;
            long v176;
            long v178;
            long v181;
            long v183;
            long v189;
            long v191;
            long v193;
            long v198;
            long v199;
            long v203;
            long v205;
            long v207;
            long v214;
            long v219;
            long v228;
            long v230;
            long v236;
            int v238;
            long v245;
            long v248;
            long v250;
            long v256;
            long v257;
            long v259;
            long v262;
            long v265;

        if (arg0 == 0) {
            // goto LABEL_60;
        }
        if (arg0.length <= 0) {
            // goto LABEL_60;
        }
        v8 = arg0[0] instanceof Boolean;
        if (v8 == 0) {
            // label LABEL_60:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_246;
        }
        v257 = (int)(arg0[0].booleanValue());
        if (arg0 == 0) {
            // goto LABEL_246;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_247;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // label LABEL_64:
            // goto LABEL_247;
        }
        if (arg0[1] == 0) {
            // goto LABEL_246;
        }
        v257 = arg0[1].longValue();
        v22 = Gs.a ^ v257;
        if (((int)(NativeSupport.raw(81938, v259))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v61.findStatic();
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = "\u00fa";
            v89[2] = v87;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81938, v95);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v256 = v34.intValue();
        1 = self.P;
        1 = Objects.requireNonNull(1);
        v257 = v256;
        if (v256 == 0) {
            // label LABEL_228:
            if ((self.P instanceof vS) == 0) {
                // label LABEL_239:
                // goto LABEL_64;
            }
            1 = 1;
            if (v22 < 2) {
                v238 = -(v22 != 1);
            }
            v257 = v238;
            if (v22 < 2) {
                // label LABEL_233:
                if ((self.P instanceof vB) != 0) {
                    v257 = v257;
                    if (self.P != 0) {
                        v256 = self.P.p(v257);
                        return;
                    }
                    // goto LABEL_246;
                    return;
                }
                // goto LABEL_239;
            }
            v256 = v256;
            if (v256 != 0) {
                v257 = v256.C(v257);
                // goto LABEL_245;
            }
            // label LABEL_246:
            // label LABEL_247:
            return;
        }
        v257 = 0;
        if (((int)(NativeSupport.raw(81939, v259))) != 0) {
            // goto LABEL_42;
        }
        // label LABEL_98:
        v99 = NativeSupport.exceptionOccurred();
        // goto LABEL_99;
        v125 = env;
        if (Class.class == 0) {
            // goto LABEL_226;
        }
        v126 = NativeSupport.raw(a1, 4, Class.class, 0);
        v125 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
        v125 = env;
        if (String.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v126, 1, String.class);
        v125 = env;
        if (MethodType.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v126, 2, MethodType.class);
        v125 = env;
        if (Object[].class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v126, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_98;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_98;
        }
        v133 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_98;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_98;
        }
        v135 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "typeSwitch");
            v262 = v98.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (Integer.class == 0) {
                // goto LABEL_98;
            }
            v140 = env;
            v265 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v125 = env;
            v142 = NativeSupport.raw(a1, 2, Class.class, 0);
            v125 = env;
            NativeSupport.raw(a1, v142, 0, v4.class);
            v142[1] = Integer.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_98;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v125 = env;
            v148 = NativeSupport.raw(a1, 5, Object.class, 0, v142, v133);
            v148[0] = v98;
            v148[1] = "typeSwitch";
            v148[2] = v146;
            v148[3] = MethodType.methodType;
            v148[4] = v61;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 81939, v154);
            // label LABEL_42:
            v43 = env;
            if (Object.class == 0) {
                v100 = NativeSupport.raw(a1);
                v102 = env;
                if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                    if ((v100 instanceof Pl) != 0) {
                        // label LABEL_183:
                        // label LABEL_184:
                        v257 = v22;
                        if (((int)(NativeSupport.raw(81941, v259))) == 0) {
                            v205 = Object.lookup();
                            return;
                            v207 = new Class[3];
                            v207[0] = MethodHandles.Lookup.class;
                            v207[1] = String.class;
                            v207[2] = MethodType.class;
                            v214 = MethodType.methodType();
                            return;
                            v205.findStatic();
                            return;
                            v219 = new Class[3];
                            v219[0] = Object.class;
                            v219[1] = Long.TYPE;
                            v219[2] = Long.TYPE;
                            v228 = MethodType.methodType();
                            v230 = new Object[3];
                            v230[0] = v205;
                            v230[1] = "\u00fa";
                            v230[2] = v228;
                            v259 = InternalUtil.invokeMethodHandle();
                            v259 = InternalUtil.spreadOf();
                            v236 = NewGlobalRef(v259);
                            v259 = sub_46EF4360ED20(a1, 81941, v236);
                        }
                        v193 = new Object[3];
                        v193[0] = v100;
                        v198 = Long.valueOf();
                        v193[1] = v198;
                        v199 = Long.valueOf();
                        v193[2] = v199;
                        v203 = InternalUtil.invokeSpread();
                        if (v203 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_246;
                    }
                    // label LABEL_225:
                    Throw(v100);
                    return;
                }
                // label LABEL_101:
                v257 = v22;
                if (((int)(NativeSupport.raw(81940, v259))) != 0) {
                    // goto LABEL_102;
                }
                // label LABEL_118:
                v120 = NativeSupport.exceptionOccurred();
                // label LABEL_180:
                v191 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_225;
                }
                v121 = NativeSupport.raw(a1, v120, Pl.class);
                // goto LABEL_182;
                v105 = env;
                if (Class.class == 0) {
                    // goto LABEL_179;
                }
                v156 = NativeSupport.raw(a1, 3, Class.class, 0);
                v105 = env;
                // label LABEL_179:
                v120 = NativeSupport.raw(a1);
                // goto LABEL_180;
                NativeSupport.raw(a1, v156, 2, v159);
                if (methodType == 0) {
                    // goto LABEL_118;
                }
                v163 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                // goto LABEL_118;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_118;
                }
                v165 = env;
                if (self.findStatic == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_180;
                }
                v250 = NativeSupport.raw(a1, "c");
                v119.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v170 = env;
                v171 = NativeSupport.raw(a1, 3, Class.class, 0, v250, v163);
                v170 = env;
                NativeSupport.raw(a1, v171, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_178;
                }
                v176 = env;
                if (Long.TYPE == 0) {
                    v189 = NativeSupport.raw(a1);
                    // goto LABEL_255;
                }
                v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v171[1] = v178;
                v171[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_178;
                }
                v181 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_178;
                }
                v170 = env;
                v183 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
                v183[0] = v119;
                v183[1] = "\u00fa";
                v183[2] = v181;
                v259 = InternalUtil.invokeMethodHandle();
                v259 = InternalUtil.spreadOf();
                v248 = NewGlobalRef(v259);
                v259 = sub_46EF4360ED20(a1, 81940, v248);
                // label LABEL_102:
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                v106[0] = v100;
                v112 = Long.valueOf();
                v106[1] = v112;
                v113 = Long.valueOf();
                v106[2] = v113;
                v117 = InternalUtil.invokeSpread();
                if (v117 != 0) {
                    Throw();
                } else {
                    v245 = env;
                    if (NullPointerException.class == 0) {
                        v120 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_118;
                // goto LABEL_179;
                // label LABEL_178:
                v189 = NativeSupport.exceptionOccurred();
                // label LABEL_255:
                if ((v189 instanceof Pl) == 0) {
                    Throw(v189);
                    return;
                }
                // goto LABEL_184;
                v189 = NativeSupport.raw(a1);
                // goto LABEL_255;
                v100 = NativeSupport.exceptionOccurred();
                // label LABEL_125:
                // goto LABEL_225;
                // label LABEL_124:
                NativeSupport.raw(a1);
                // goto LABEL_125;
            }
            v44 = NativeSupport.raw(a1, 2, Object.class, 0);
            v44[0] = v189;
            v48 = Integer.valueOf();
            v44[1] = v48;
            v52 = InternalUtil.invokeSpread();
            v256 = v52.intValue();
            if (((int)v256) != 0) {
                if (((int)v256) != 1) {
                    return;
                }
                // label LABEL_245:
                // goto LABEL_233;
            }
            // goto LABEL_228;
            // goto LABEL_98;
            // goto LABEL_98;
            // label LABEL_226:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_99;
            v99 = NativeSupport.raw(a1);
        } else {
            v99 = NativeSupport.raw(a1);
        }
        // label LABEL_99:
        v102 = env;
        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
            v121 = v99 instanceof Pl;
            // label LABEL_182:
            if (v121 != 0) {
                // goto LABEL_183;
            }
            // goto LABEL_225;
        }
        // goto LABEL_101;
        // goto LABEL_124;
    }

    // native EA: 0x46ef39361460  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void X(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v48;
            long v50;
            long v53;
            long v58;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v85;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v103;
            long v105;
            long v106;
            long v108;
            long v111;
            long v115;
            long v117;
            long v122;
            long v123;
            long v128;
            long v131;
            long v134;
            long v136;
            long v142;
            long v144;
            long v146;
            long v151;
            long v152;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v192;
            long v195;
            long v196;
            long v201;
            long v203;
            long v204;
            long v205;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Boolean;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_154;
        }
        v204 = (int)(arg0[1].booleanValue());
        v205 = 0;
        if (arg0 == 0) {
            // goto LABEL_154;
        }
        if ((((int)v205) >= arg0.length) || (((int)v205) < 0)) {
            // goto LABEL_155;
        }
        v204 = arg0[v205];
        v18 = v204 instanceof Long;
        if (v18 == 0) {
            // label LABEL_53:
            // goto LABEL_155;
        }
        if (v204 == 0) {
            // goto LABEL_154;
        }
        v204 = v204.longValue();
        v25 = Gs.a ^ v204;
        if (((int)(NativeSupport.raw(81942, v201))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00fa";
            v76[2] = v74;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 81942, v82);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v203 = v37.intValue();
        if (self == 0) {
        }
        if (v203 == 0) {
            if ((self.P == 0) || ((self.P instanceof vS) == 0)) {
                return;
            }
            // goto LABEL_42;
            v85 = NativeSupport.exceptionOccurred();
            v87 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                    v103 = v85 instanceof Pl;
                    // label LABEL_140:
                    if (v103 != 0) {
                        // label LABEL_142:
                        if (((int)(NativeSupport.raw(81944, v201))) == 0) {
                            v159 = Object.lookup();
                            return;
                            v161 = new Class[3];
                            v161[0] = MethodHandles.Lookup.class;
                            v161[1] = String.class;
                            v161[2] = MethodType.class;
                            v168 = MethodType.methodType();
                            return;
                            v159.findStatic();
                            return;
                            v173 = new Class[3];
                            v173[0] = Object.class;
                            v173[1] = Long.TYPE;
                            v173[2] = Long.TYPE;
                            v182 = MethodType.methodType();
                            v184 = new Object[3];
                            v184[0] = v159;
                            v184[1] = "\u00fa";
                            v184[2] = v182;
                            v201 = InternalUtil.invokeMethodHandle();
                            v201 = InternalUtil.spreadOf();
                            v190 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(a1, 81944, v190);
                        }
                        v146 = new Object[3];
                        v146[0] = v85;
                        v151 = Long.valueOf();
                        v146[1] = v151;
                        v152 = Long.valueOf();
                        v146[2] = v152;
                        v156 = InternalUtil.invokeSpread();
                        if (v156 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_154;
                    }
                    // label LABEL_187:
                    Throw(v85);
                    return;
                }
                if (((int)(NativeSupport.raw(81943, v201))) != 0) {
                    // label LABEL_92:
                    v90 = env;
                    v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v91[0] = v85;
                    v97 = Long.valueOf();
                    v91[1] = v97;
                    v98 = Long.valueOf();
                    v91[2] = v98;
                    v102 = InternalUtil.invokeSpread();
                    if (v102 != 0) {
                        Throw();
                    } else {
                        v192 = env;
                        if (NullPointerException.class == 0) {
                            v106 = NativeSupport.raw(a1);
                            // goto LABEL_138;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_111;
                    // goto LABEL_137;
                }
                // label LABEL_111:
                v106 = NativeSupport.exceptionOccurred();
                // label LABEL_138:
                v144 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_187;
                }
                v103 = NativeSupport.raw(a1, v106, Pl.class);
                // goto LABEL_140;
                v90 = env;
                if (Class.class == 0) {
                    // goto LABEL_137;
                }
                v108 = NativeSupport.raw(a1, 3, Class.class, 0);
                v90 = env;
                // label LABEL_137:
                v106 = NativeSupport.raw(a1);
                // goto LABEL_138;
                NativeSupport.raw(a1, v108, 2, v111);
                if (methodType == 0) {
                    // goto LABEL_111;
                }
                v115 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                // goto LABEL_111;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_111;
                }
                v117 = env;
                if (self.findStatic == 0) {
                    v106 = NativeSupport.raw(a1);
                    // goto LABEL_138;
                }
                v196 = NativeSupport.raw(a1, "c");
                v105.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v122 = env;
                v123 = NativeSupport.raw(a1, 3, Class.class, 0, v196, v115);
                v122 = env;
                NativeSupport.raw(a1, v123, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_136;
                }
                v128 = env;
                if (Long.TYPE == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_192;
                }
                v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v123[1] = v131;
                v123[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_136;
                }
                v134 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
                v122 = env;
                v136 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
                v136[0] = v105;
                v136[1] = "\u00fa";
                v136[2] = v134;
                v201 = InternalUtil.invokeMethodHandle();
                v201 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v201);
                v201 = sub_46EF4360ED20(a1, 81943, v195);
                // goto LABEL_92;
                // label LABEL_136:
                v142 = NativeSupport.exceptionOccurred();
                // label LABEL_192:
                if ((v142 instanceof Pl) == 0) {
                    Throw(v142);
                    return;
                }
                // goto LABEL_142;
                v142 = NativeSupport.raw(a1);
                // goto LABEL_192;
                v85 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_187;
        }
        // label LABEL_42:
        if ((v142 instanceof vS) == 0) {
            // goto LABEL_53;
        }
        v204 = v204;
        v205 = v203;
        if (v203 == 0) {
            v204 = v204 == 0;
        }
        if (v142 != 0) {
            v203 = v142.H(v204);
            return;
        }
        // label LABEL_154:
        // label LABEL_155:
    }

    // native EA: 0x46ef39363690  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void o(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v48;
            long v50;
            long v53;
            long v58;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v85;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v103;
            long v105;
            long v106;
            long v108;
            long v111;
            long v115;
            long v117;
            long v122;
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
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v192;
            long v195;
            long v196;
            long v201;
            long v203;
            long v204;
            long v205;

        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v8 = arg0[0] instanceof Boolean;
        if (v8 == 0) {
            // label LABEL_49:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_154;
        }
        v204 = (int)(arg0[0].booleanValue());
        v205 = 1;
        if (arg0 == 0) {
            // goto LABEL_154;
        }
        if ((((int)v205) >= arg0.length) || (((int)v205) < 0)) {
            // goto LABEL_155;
        }
        v204 = arg0[v205];
        v15 = v204 instanceof Long;
        if (v15 == 0) {
            // goto LABEL_53;
        }
        if (v204 == 0) {
            // label LABEL_154:
            // label LABEL_155:
            return;
        }
        v204 = v204.longValue();
        v22 = Gs.a ^ v204;
        if (((int)(NativeSupport.raw(81946, v201))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00fa";
            v76[2] = v74;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 81946, v82);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v203 = v34.intValue();
        if (v203 != 0) {
            // label LABEL_38:
            if ((self.P instanceof vS) != 0) {
                v204 = v204;
                v205 = v203;
                if (v203 == 0) {
                    v204 = v204 == 0;
                }
                if (self.P != 0) {
                    v203 = self.P.I(v204);
                    return;
                }
                // goto LABEL_154;
                return;
            }
            // label LABEL_53:
            // goto LABEL_155;
        }
        if ((v203 == 0) || ((v203 instanceof vS) == 0)) {
            return;
        }
        // goto LABEL_38;
        v85 = NativeSupport.exceptionOccurred();
        v87 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                v103 = v85 instanceof Pl;
                // label LABEL_140:
                if (v103 != 0) {
                    // label LABEL_142:
                    if (((int)(NativeSupport.raw(81948, v201))) == 0) {
                        v159 = Object.lookup();
                        return;
                        v161 = new Class[3];
                        v161[0] = MethodHandles.Lookup.class;
                        v161[1] = String.class;
                        v161[2] = MethodType.class;
                        v168 = MethodType.methodType();
                        return;
                        v159.findStatic();
                        return;
                        v173 = new Class[3];
                        v173[0] = Object.class;
                        v173[1] = Long.TYPE;
                        v173[2] = Long.TYPE;
                        v182 = MethodType.methodType();
                        v184 = new Object[3];
                        v184[0] = v159;
                        v184[1] = "\u00fa";
                        v184[2] = v182;
                        v201 = InternalUtil.invokeMethodHandle();
                        v201 = InternalUtil.spreadOf();
                        v190 = NewGlobalRef(v201);
                        v201 = sub_46EF4360ED20(a1, 81948, v190);
                    }
                    v146 = new Object[3];
                    v146[0] = v85;
                    v151 = Long.valueOf();
                    v146[1] = v151;
                    v152 = Long.valueOf();
                    v146[2] = v152;
                    v156 = InternalUtil.invokeSpread();
                    if (v156 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_154;
                    return;
                }
                // label LABEL_187:
                Throw(v85);
                return;
            }
            if (((int)(NativeSupport.raw(81947, v201))) != 0) {
                // label LABEL_92:
                v90 = env;
                v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                v91[0] = v85;
                v97 = Long.valueOf();
                v91[1] = v97;
                v98 = Long.valueOf();
                v91[2] = v98;
                v102 = InternalUtil.invokeSpread();
                if (v102 != 0) {
                    Throw();
                } else {
                    v192 = env;
                    if (NullPointerException.class == 0) {
                        v106 = NativeSupport.raw(a1);
                        // goto LABEL_138;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_111;
                // goto LABEL_137;
            }
            // label LABEL_111:
            v106 = NativeSupport.exceptionOccurred();
            // label LABEL_138:
            v144 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            v103 = NativeSupport.raw(a1, v106, Pl.class);
            // goto LABEL_140;
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_137;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v90 = env;
            // label LABEL_137:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_138;
            NativeSupport.raw(a1, v108, 2, v111);
            if (methodType == 0) {
                // goto LABEL_111;
            }
            v115 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            // goto LABEL_111;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            v117 = env;
            if (self.findStatic == 0) {
                v106 = NativeSupport.raw(a1);
                // goto LABEL_138;
            }
            v196 = NativeSupport.raw(a1, "c");
            v105.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Class.class, 0, v196, v115);
            v122 = env;
            NativeSupport.raw(a1, v123, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v128 = env;
            if (Long.TYPE == 0) {
                v142 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[1] = v130;
            v123[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v134 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v122 = env;
            v136 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v136[0] = v105;
            v136[1] = "\u00fa";
            v136[2] = v134;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 81947, v195);
            // goto LABEL_92;
            // label LABEL_136:
            v142 = NativeSupport.exceptionOccurred();
            // label LABEL_192:
            if ((v142 instanceof Pl) == 0) {
                Throw(v142);
                return;
            }
            // goto LABEL_142;
            v142 = NativeSupport.raw(a1);
            // goto LABEL_192;
            v85 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_187;
    }

    // native EA: 0x46ef393658e0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void U(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Boolean;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].booleanValue();
                        self.h = v11;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef39365b90  ((Z)V)
    // lift confidence: low
    public void L(boolean arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v40;
            byte v41;
            long v45;
            long v47;
            long v49;
            long v52;
            long v57;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            byte v104;
            long v106;
            long v107;
            long v109;
            long v114;
            long v120;
            long v121;
            long v125;
            byte v126;
            long v128;
            long v129;
            long v131;
            long v134;
            long v138;
            long v140;
            long v145;
            long v146;
            long v152;
            long v154;
            long v157;
            long v158;
            long v160;
            long v162;
            long v164;
            long v171;
            long v176;
            long v185;
            long v187;
            long v193;
            long v197;
            long v204;
            long v206;
            long v212;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v227;
            long v232;
            long v233;
            long v237;
            long v238;
            long v241;
            long v243;
            long v250;
            long v255;
            long v264;
            long v266;
            long v276;
            long v278;
            long v280;
            long v286;
            long v290;
            long v296;
            long v299;
            long v301;
            long v306;
            long v307;
            long v308;

        v10 = Gs.a ^ 0x736B2390A0F0;
        if (((int)(NativeSupport.raw(81950, v306))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "\u00fa";
            v75[2] = v73;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 81950, v81);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v307 = v22.intValue();
        return;
        v28 = Long.valueOf(Gs.a ^ 0x7C099BFB95B8);
        // [invalid target] Gs.a ^ 0x7C099BFB95B8[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_260;
        }
        v308 = self.H(Gs.a ^ 0x7C099BFB95B8);
        v308 = v307;
        if (v307 == 0) {
            // goto LABEL_35;
        }
        if ((self.P == 0) || ((self.P instanceof vB) == 0)) {
            return;
        }
        // label LABEL_35:
        if ((self.P instanceof vB) == 0) {
            // goto LABEL_261;
        }
        if (v308 == 0) {
            return;
        }
        if (v307 == 0) {
            // goto LABEL_256;
        }
        if (v308 != 0) {
            v308 = v308.qH();
            v40 = env;
            v41 = v308 == NativeSupport.raw(a1, CV.class, CV.m);
            v308 = arg0;
            if (v41 == 0) {
                v308 = cS.K(v308);
                // goto LABEL_256;
            }
            if (cS.class == 0) {
                // goto LABEL_130;
            }
            if (cS.class == 0) {
                // goto LABEL_130;
            }
            v45 = env;
            v308 = NativeSupport.raw(a1, cS.class, cS.Q, v308);
            // label LABEL_256:
            if (self.P != 0) {
                v307 = self.P.S(v308);
                return;
            }
            // label LABEL_260:
            // label LABEL_261:
            return;
            // goto LABEL_130;
            // goto LABEL_204;
            // goto LABEL_107;
            // label LABEL_184:
            v109 = NativeSupport.raw(a1);
            // label LABEL_108:
            v85 = env;
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                v126 = v109 instanceof Pl;
                // goto LABEL_207;
            }
            if (((int)(NativeSupport.raw(81954, v306))) != 0) {
                // label LABEL_111:
                v45 = env;
                v114 = NativeSupport.raw(a1, 3, Object.class, 0);
                v114[0] = v109;
                if (Long.class == 0) {
                    // goto LABEL_130;
                }
                if (Long.class == 0) {
                    // goto LABEL_130;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_130;
                }
                v120 = Long.valueOf();
                v114[1] = v120;
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                v121 = Long.valueOf();
                v114[2] = v121;
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_130;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_130;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_130;
                }
                v125 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                if (v125 != 0) {
                    Throw();
                    // label LABEL_130:
                    v129 = NativeSupport.exceptionOccurred();
                    // goto LABEL_205;
                }
                v278 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_130;
                v129 = NativeSupport.raw(a1);
                // label LABEL_205:
                v160 = env;
                v126 = NativeSupport.raw(a1, v129, Pl.class);
                // label LABEL_207:
                if (v126 != 0) {
                    // label LABEL_209:
                    if (((int)(NativeSupport.raw(81955, v306))) == 0) {
                        v241 = Object.lookup();
                        return;
                        v243 = new Class[3];
                        v243[0] = MethodHandles.Lookup.class;
                        v243[1] = String.class;
                        v243[2] = MethodType.class;
                        v250 = MethodType.methodType();
                        return;
                        v241.findStatic();
                        return;
                        v255 = new Class[3];
                        v255[0] = Object.class;
                        v255[1] = Long.TYPE;
                        v255[2] = Long.TYPE;
                        v264 = MethodType.methodType();
                        v266 = new Object[3];
                        v266[0] = v241;
                        v266[1] = "\u00fa";
                        v266[2] = v264;
                        v306 = InternalUtil.invokeMethodHandle();
                        v306 = InternalUtil.spreadOf();
                        v193 = NewGlobalRef(v306);
                        // label LABEL_252:
                        v306 = sub_46EF4360ED20(a1, 81955, v193);
                    }
                    // label LABEL_210:
                    v227 = new Object[3];
                    v227[0] = v129;
                    v232 = Long.valueOf();
                    v227[1] = v232;
                    v233 = Long.valueOf();
                    v227[2] = v233;
                    v237 = InternalUtil.invokeSpread();
                    if (v237 == 0) {
                        // goto LABEL_260;
                    }
                    v238 = env;
                    // label LABEL_223:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_222:
                v238 = env;
                // goto LABEL_223;
                // label LABEL_221:
                NativeSupport.raw(a1);
                // goto LABEL_222;
                // label LABEL_204:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            if (Object.class == 0) {
                // goto LABEL_130;
            }
            if (lookup == 0) {
                // goto LABEL_130;
            }
            v128 = Object.lookup();
            // goto LABEL_130;
            v45 = env;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v197 = NativeSupport.raw(a1, 3, Class.class, 0);
            v45 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v197, 0, MethodHandles.Lookup.class);
            v45 = env;
            if (String.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v197, 1, String.class);
            v45 = env;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, v197, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_130;
            }
            v204 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_130;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            v206 = env;
            if (self.findStatic == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            v301 = NativeSupport.raw(a1, "c");
            v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v212 = env;
            v213 = NativeSupport.raw(a1, 3, Class.class, 0, v301, v204, MethodHandles.Lookup.class, v306);
            v212 = env;
            NativeSupport.raw(a1, v213, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_203:
                v224 = NativeSupport.exceptionOccurred();
                // goto LABEL_292;
            }
            v218 = env;
            if (Long.TYPE == 0) {
                v224 = NativeSupport.raw(a1);
                // goto LABEL_292;
            }
            v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v213[1] = v220;
            v213[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_203;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            v212 = env;
            v290 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
            v290[0] = v128;
            v290[1] = "\u00fa";
            v290[2] = v223;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 81954, v296);
            // goto LABEL_111;
            // goto LABEL_203;
            v224 = NativeSupport.raw(a1);
            // label LABEL_292:
            if ((v224 instanceof Pl) != 0) {
                // goto LABEL_209;
            }
            // label LABEL_294:
            v238 = env;
            // goto LABEL_223;
            // goto LABEL_267;
            // label LABEL_124:
            NativeSupport.raw(a1);
            // label LABEL_125:
            // goto LABEL_222;
        } else {
            v40 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_107:
        v109 = NativeSupport.exceptionOccurred();
        // goto LABEL_108;
        v83 = NativeSupport.exceptionOccurred();
        v85 = env;
        if (Pl.class == 0) {
            // goto LABEL_124;
        }
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            v104 = v83 instanceof Pl;
            // label LABEL_153:
            if (v104 == 0) {
                // goto LABEL_222;
            }
            // goto LABEL_155;
        }
        if (((int)(NativeSupport.raw(81951, v306))) != 0) {
            // label LABEL_86:
            v88 = env;
            v89 = NativeSupport.raw(a1, 3, Object.class, 0);
            v89[0] = v83;
            v95 = Long.valueOf();
            v89[1] = v95;
            v96 = Long.valueOf();
            v89[2] = v96;
            v100 = InternalUtil.invokeSpread();
            if (v100 != 0) {
                Throw();
            } else {
                v276 = env;
                if (NullPointerException.class == 0) {
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_104;
            // goto LABEL_150;
        }
        // label LABEL_104:
        v107 = NativeSupport.exceptionOccurred();
        // label LABEL_151:
        v160 = env;
        if (Pl.class == 0) {
            // goto LABEL_221;
        }
        v104 = NativeSupport.raw(a1, v107, Pl.class);
        // goto LABEL_153;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_150;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        // label LABEL_150:
        v107 = NativeSupport.raw(a1);
        // goto LABEL_151;
        NativeSupport.raw(a1, v131, 2, v134);
        if (methodType == 0) {
            // goto LABEL_104;
        }
        v138 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v107 = NativeSupport.raw(a1);
            // goto LABEL_151;
        }
        v299 = NativeSupport.raw(a1, "c");
        v106.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (Pl.class == 0) {
            // label LABEL_267:
            NativeSupport.exceptionOccurred();
            // goto LABEL_125;
        }
        v145 = env;
        v146 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v138, MethodHandles.Lookup.class, v306);
        v145 = env;
        NativeSupport.raw(a1, v146, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        v152 = env;
        if (Long.TYPE == 0) {
            v158 = NativeSupport.raw(a1);
            // goto LABEL_281;
        }
        v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v146[1] = v154;
        v146[2] = Long.TYPE;
        // label LABEL_149:
        v158 = NativeSupport.exceptionOccurred();
        // label LABEL_281:
        if ((v158 instanceof Pl) == 0) {
            // goto LABEL_294;
        }
        // label LABEL_155:
        if (((int)(NativeSupport.raw(81952, v306))) != 0) {
            // goto LABEL_210;
        }
        v162 = Object.lookup();
        return;
        v164 = new Class[3];
        v164[0] = MethodHandles.Lookup.class;
        v164[1] = String.class;
        v164[2] = MethodType.class;
        v171 = MethodType.methodType();
        return;
        v162.findStatic();
        return;
        v176 = new Class[3];
        v176[0] = Object.class;
        v176[1] = Long.TYPE;
        v176[2] = Long.TYPE;
        v185 = MethodType.methodType();
        v187 = new Object[3];
        v187[0] = v162;
        v187[1] = "\u00fa";
        v187[2] = v185;
        v306 = InternalUtil.invokeMethodHandle();
        v306 = InternalUtil.spreadOf();
        v193 = NewGlobalRef(v306);
        // goto LABEL_252;
        v145 = env;
        v280 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
        v280[0] = v106;
        v280[1] = "\u00fa";
        v280[2] = v157;
        v306 = InternalUtil.invokeMethodHandle();
        v306 = InternalUtil.spreadOf();
        v286 = NewGlobalRef(v306);
        v306 = sub_46EF4360ED20(a1, 81951, v286);
        // goto LABEL_86;
        // goto LABEL_149;
        v158 = NativeSupport.raw(a1);
        // goto LABEL_281;
    }

    // native EA: 0x46ef393690e0  ((F)V)
    // lift confidence: low
    public void i(float arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v24;
            long v33;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v74;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v95;
            byte v99;
            long v101;
            long v103;
            long v106;
            long v109;
            long v111;
            long v116;
            long v117;
            long v122;
            long v124;
            long v128;
            long v129;
            long v131;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v154;
            long v159;
            long v162;
            long v170;
            long v172;
            long v178;
            long v180;
            long v182;
            long v188;
            long v190;
            long v197;
            long v198;
            double v199;

        v10 = Gs.a ^ 0x7A783690E6BA;
        if (((int)(NativeSupport.raw(81956, v197))) == 0) {
            v33 = Object.lookup();
            return;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v33.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v33;
            v61[1] = "\u00fa";
            v61[2] = v59;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 81956, v67);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.intValue();
        if (v24 != 0) {
            // label LABEL_22:
            if ((self.P instanceof vB) == 0) {
                // goto LABEL_66;
            }
            v199 = COERCE_DOUBLE(cS.p(arg0));
            if (self.P != 0) {
                v198 = self.P.S(v199);
                return;
            }
            // label LABEL_154:
            // label LABEL_66:
            return;
        }
        if ((self.P == 0) || ((self.P instanceof vB) == 0)) {
            return;
        }
        // goto LABEL_22;
        v74 = NativeSupport.exceptionOccurred();
        v76 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_153;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            v95 = env;
            // label LABEL_84:
            v99 = NativeSupport.raw(a1, v74, Pl.class);
            // label LABEL_111:
            if (v99 != 0) {
                v199 = 1.689401162932641e-43;
                if (((int)(NativeSupport.raw(81958, v197))) == 0) {
                    v146 = Object.lookup();
                    return;
                    v148 = new Class[3];
                    v148[0] = MethodHandles.Lookup.class;
                    v148[1] = String.class;
                    v148[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return;
                    v146.findStatic();
                    return;
                    v159 = new Class[3];
                    v162 = env;
                    NativeSupport.raw(a1, v159, 0, Object.class);
                    v159[1] = Long.TYPE;
                    v159[2] = Long.TYPE;
                    v170 = MethodType.methodType();
                    v172 = new Object[3];
                    v172[0] = v146;
                    v172[1] = "\u00fa";
                    v172[2] = v170;
                    v197 = InternalUtil.invokeMethodHandle();
                    v197 = InternalUtil.spreadOf();
                    v178 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(a1, 81958, v178);
                }
                v133 = new Object[3];
                v133[0] = v74;
                v139 = Long.valueOf();
                v133[1] = v139;
                v140 = Long.valueOf();
                v133[2] = v140;
                v144 = InternalUtil.invokeSpread();
                if (v144 == 0) {
                    // goto LABEL_154;
                }
                // label LABEL_123:
                Throw(v144);
                return;
            }
            // label LABEL_153:
            Throw(v74);
            return;
        }
        v199 = 1.689401162932641e-43;
        if (((int)(NativeSupport.raw(81957, v197))) != 0) {
            // goto LABEL_71;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v101 = Object.lookup();
        // goto LABEL_88;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_108;
        }
        v103 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_108:
        v94 = NativeSupport.raw(a1);
        // goto LABEL_109;
        NativeSupport.raw(a1, v103, 2, v106);
        if (methodType == 0) {
            // goto LABEL_88;
        }
        v109 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // goto LABEL_88;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v111 = env;
        if (self.findStatic == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v190 = NativeSupport.raw(a1, "c");
        v101.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Pl.class == 0) {
            v144 = NativeSupport.exceptionOccurred();
            // goto LABEL_123;
        }
        v116 = env;
        v117 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v109);
        v116 = env;
        NativeSupport.raw(a1, v117, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v122 = env;
        if (Long.TYPE == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v117[1] = v124;
        v117[2] = Long.TYPE;
        // label LABEL_107:
        // label LABEL_172:
        v95 = env;
        // goto LABEL_84;
        v116 = env;
        v182 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
        v182[0] = v101;
        v182[1] = "\u00fa";
        v182[2] = v128;
        v197 = InternalUtil.invokeMethodHandle();
        v197 = InternalUtil.spreadOf();
        v188 = NewGlobalRef(v197);
        v197 = sub_46EF4360ED20(a1, 81957, v188);
        // label LABEL_71:
        v79 = env;
        v80 = NativeSupport.raw(a1, 3, Object.class, 0);
        v80[0] = v129;
        v86 = Long.valueOf();
        v80[1] = v86;
        v87 = Long.valueOf();
        v80[2] = v87;
        v91 = InternalUtil.invokeSpread();
        v93 = env;
        if (NativeSupport.hasException()) {
            v94 = NativeSupport.raw(a1);
            // label LABEL_109:
            v131 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_153;
            }
            v99 = NativeSupport.raw(a1, v94, Pl.class);
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v91 != 0) {
                Throw(v91);
            } else {
                v180 = env;
                if (NullPointerException.class == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_109;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_88:
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        // goto LABEL_108;
        // goto LABEL_107;
        v129 = NativeSupport.raw(a1);
        // goto LABEL_172;
    }

    // native EA: 0x46ef3936b0e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void i(Object[] arg0) {
            long v9;
            byte v11;
            byte v18;
            int v22;
            int v25;
            double v29;
            long v31;
            long v36;
            long v37;
            long v41;
            double v48;
            double v49;
            long v58;
            long v60;
            long v67;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            byte v112;
            long v114;
            long v115;
            long v117;
            long v120;
            long v124;
            long v126;
            long v131;
            long v132;
            long v137;
            long v139;
            long v143;
            long v145;
            long v151;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            long v168;
            long v170;
            long v177;
            long v182;
            long v191;
            long v193;
            long v199;
            long v201;
            long v204;
            long v206;
            long v211;
            double v212;
            double v213;
            long v215;

        v213 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v9 = COERCE_DOUBLE(arg0[1]);
        v11 = v9 instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v9 == 0.0) {
            // goto LABEL_163;
        }
        v212 = COERCE_DOUBLE(v9.longValue());
        v213 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_163;
        }
        if ((((int)v213) >= arg0.length) || (((int)v213) < 0)) {
            // goto LABEL_64;
        }
        v212 = COERCE_DOUBLE(arg0[v213]);
        v18 = COERCE_DOUBLE(v212) instanceof Float;
        if (v18 == 0) {
            // label LABEL_66:
            // goto LABEL_164;
        }
        if (v212 == 0.0) {
            // goto LABEL_163;
        }
        v212 = v212.floatValue();
        v22 = (int)v212;
        v213 = 2;
        if (arg0 == 0.0) {
            // goto LABEL_163;
        }
        if ((((int)v213) >= arg0.length) || (((int)v213) < 0)) {
            // label LABEL_64:
            // goto LABEL_164;
        }
        v212 = COERCE_DOUBLE(arg0[v213]);
        if ((COERCE_DOUBLE(v212) instanceof Float) == 0) {
            // label LABEL_67:
            // goto LABEL_66;
        }
        if (v212 == 0.0) {
            // label LABEL_163:
            // label LABEL_164:
            return;
        }
        v212 = v212.floatValue();
        v25 = (int)v212;
        arg0 = COERCE_DOUBLE(Gs.a);
        v29 = arg0 ^ v212;
        arg0 = -1.0220531405070464e-266;
        if (((int)(NativeSupport.raw(81959, v215))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            v58.findStatic();
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "\u00fa";
            v86[2] = v84;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 81959, v92);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v211 = v41.intValue();
        v212 = COERCE_DOUBLE(COERCE_DOUBLE(self).P);
        v211 = v212;
        v212 = v211;
        if (v211 == 0) {
            // goto LABEL_52;
        }
        if ((v211 == 0.0) || ((v211 instanceof vB) == 0)) {
            return;
        }
        // label LABEL_52:
        if ((v212 instanceof vB) != 0) {
            v212 = v22;
            v213 = v25;
            v48 = sub_46EF4360F650(a1);
            v212 = (int)v48;
            v213 = v22;
            v49 = sub_46EF4360F760(a1);
            v213 = (int)v49;
            v212 = COERCE_DOUBLE(cS.Q(v212));
            if (v212 != 0.0) {
                v212 = COERCE_DOUBLE(v212.S(v212));
                return;
            }
            // goto LABEL_163;
        }
        // goto LABEL_67;
        v94 = NativeSupport.exceptionOccurred();
        v96 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                v112 = v94 instanceof Pl;
                // label LABEL_149:
                if (v112 != 0) {
                    // label LABEL_151:
                    v212 = -1.3184478264797784e-266;
                    if (((int)(NativeSupport.raw(81961, v215))) == 0) {
                        v168 = Object.lookup();
                        return;
                        v170 = new Class[3];
                        v170[0] = MethodHandles.Lookup.class;
                        v170[1] = String.class;
                        v170[2] = MethodType.class;
                        v177 = MethodType.methodType();
                        return;
                        v168.findStatic();
                        return;
                        v182 = new Class[3];
                        v182[0] = Object.class;
                        v182[1] = Long.TYPE;
                        v182[2] = Long.TYPE;
                        v191 = MethodType.methodType();
                        v193 = new Object[3];
                        v193[0] = v168;
                        v193[1] = "\u00fa";
                        v193[2] = v191;
                        v215 = InternalUtil.invokeMethodHandle();
                        v215 = InternalUtil.spreadOf();
                        v199 = NewGlobalRef(v215);
                        v215 = sub_46EF4360ED20(a1, 81961, v199);
                    }
                    v155 = new Object[3];
                    v155[0] = v94;
                    v160 = Long.valueOf();
                    v155[1] = v160;
                    v161 = Long.valueOf();
                    v155[2] = v161;
                    v165 = InternalUtil.invokeSpread();
                    if (v165 != 0.0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_163;
                }
                // label LABEL_196:
                Throw(v94);
                return;
            }
            v212 = -1.3184478264797784e-266;
            if (((int)(NativeSupport.raw(81960, v215))) != 0) {
                // label LABEL_101:
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                v100[0] = v94;
                v106 = Long.valueOf();
                v100[1] = v106;
                v107 = Long.valueOf();
                v100[2] = v107;
                v111 = InternalUtil.invokeSpread();
                if (v111 == 0.0) {
                    v201 = env;
                    if (NullPointerException.class == 0) {
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_120;
                // goto LABEL_146;
            }
            // label LABEL_120:
            v115 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v153 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            v112 = NativeSupport.raw(a1, v115, Pl.class);
            // goto LABEL_149;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v117 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            // label LABEL_146:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v117, 2, v120);
            if (methodType == 0) {
                // goto LABEL_120;
            }
            v124 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v126 = env;
            if (self.findStatic == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v206 = NativeSupport.raw(a1, "c");
            v114.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v131 = env;
            v132 = NativeSupport.raw(a1, 3, Class.class, 0, v206, v124);
            v131 = env;
            NativeSupport.raw(a1, v132, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            v137 = env;
            if (Long.TYPE == 0) {
                v151 = NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v132[1] = v139;
            v132[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            v143 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v131 = env;
            v145 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
            v145[0] = v114;
            v145[1] = "\u00fa";
            v145[2] = v143;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 81960, v204);
            // goto LABEL_101;
            // label LABEL_145:
            v151 = NativeSupport.exceptionOccurred();
            // label LABEL_204:
            if ((v151 instanceof Pl) == 0) {
                Throw(v151);
                return;
            }
            // goto LABEL_151;
            v151 = NativeSupport.raw(a1);
            // goto LABEL_204;
            v94 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_196;
    }

    // native EA: 0x46ef3936d4f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void c(Object[] arg0) {
            byte v11;
            long v14;
            byte v16;
            int v19;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            int v42;
            long v50;
            long v52;
            long v55;
            long v60;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v89;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v109;
            long v113;
            long v114;
            byte v117;
            long v121;
            long v124;
            long v125;
            long v127;
            long v134;
            long v137;
            long v138;
            long v142;
            long v148;
            long v149;
            long v153;
            byte v154;
            long v156;
            long v157;
            long v159;
            long v166;
            long v168;
            long v174;
            long v175;
            long v176;
            long v180;
            long v183;
            long v186;
            long v188;
            long v189;
            long v195;
            long v198;
            long v201;
            long v205;
            long v206;
            long v210;
            long v211;
            long v217;
            long v218;
            long v222;
            byte v223;
            long v225;
            long v226;
            long v228;
            long v235;
            long v237;
            long v242;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v256;
            long v257;
            long v263;
            long v265;
            long v269;
            long v276;
            long v278;
            long v284;
            long v285;
            long v286;
            long v290;
            long v293;
            long v296;
            long v298;
            long v299;
            long v305;
            long v308;
            long v312;
            long v314;
            long v319;
            long v320;
            long v324;
            long v326;
            long v328;
            long v335;
            long v340;
            long v347;
            long v350;
            long v352;
            long v358;
            long v365;
            long v367;
            long v374;
            long v379;
            long v382;
            long v391;
            long v393;
            long v399;
            long v403;
            long v410;
            long v412;
            long v419;
            long v424;
            long v433;
            long v435;
            long v442;
            long v444;
            long v447;
            long v452;
            long v453;
            long v457;
            long v460;
            long v462;
            long v469;
            long v474;
            long v481;
            long v484;
            long v486;
            long v499;
            long v504;
            long v512;
            long v514;
            long v515;
            long v517;
            long v520;
            long v521;
            long v522;
            long v523;
            long v525;
            long v529;
            long v531;
            long v538;
            long v540;
            long v546;
            long v547;
            long v552;
            long v554;
            long v557;
            long v559;
            long v565;
            byte v566;
            long v567;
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
            long v614;
            long v616;
            long v622;
            long v623;
            long v627;
            long v629;
            long v631;
            long v633;
            long v634;
            long v641;
            Object[] v645 = new Object[4];
            long v647;
            long v648;
            long v649;
            long v650;
            Object[] v651 = new Object[4];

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
            // goto LABEL_457;
        }
        v14 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_457;
        }
        if (((int)0) >= arg0.length) {
            // goto LABEL_458;
        }
        v16 = arg0[0] instanceof Integer;
        if (v16 == 0) {
            // goto LABEL_57;
        }
        if (arg0[0] == 0) {
            // goto LABEL_457;
        }
        v19 = arg0[0].intValue();
        v23 = Gs.a ^ v14;
        if (((int)(NativeSupport.raw(81962, v649))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v50.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v50;
            v78[1] = "\u00fa";
            v78[2] = v76;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 81962, v84);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v650 = v35.intValue();
        if (v650 != 0) {
            // label LABEL_41:
            if ((self.P instanceof vB) != 0) {
                if ((v23 >= 0) && (v650 != 0)) {
                    return;
                }
                v42 = -(v23 != 1);
                if (v23 < 2) {
                    if (v23 <= 0) {
                    }
                    if (v23 <= 0) {
                        if (v650 < 0) {
                            sub_46EF43746ED0(stack, (int)(__PAIR64__((int)(v23 >>> 32), v650)));
                            if (v645[3] >= 0x10) {
                            }
                            NativeSupport.raw(stack);
                            // goto LABEL_226;
                        }
                        // goto LABEL_132;
                    }
                    // label LABEL_111:
                    if (v650 != 0) {
                        // goto LABEL_112;
                    }
                    // label LABEL_132:
                    v650 = self.Z(new Object[(int)0]);
                    if (NativeSupport.hasException()) {
                        v87 = NativeSupport.exceptionOccurred();
                        v121 = env;
                        if ((NativeSupport.raw(a1, v87, Pl.class)) != 0) {
                            // goto LABEL_229;
                        }
                        if ((v87 instanceof Pl) != 0) {
                            // label LABEL_363:
                            // label LABEL_364:
                            if (((int)(NativeSupport.raw(81969, v649))) != 0) {
                                // goto LABEL_446;
                            }
                            v365 = Object.lookup();
                            return;
                            v367 = new Class[3];
                            v367[0] = MethodHandles.Lookup.class;
                            v367[1] = String.class;
                            v367[2] = MethodType.class;
                            v374 = MethodType.methodType();
                            return;
                            v365.findStatic();
                            return;
                            v379 = new Class[3];
                            v382 = env;
                            NativeSupport.raw(a1, v379, 0, Object.class);
                            v379[1] = Long.TYPE;
                            v379[2] = Long.TYPE;
                            v391 = MethodType.methodType();
                            v393 = new Object[3];
                            v393[0] = v365;
                            v393[1] = "\u00fa";
                            v393[2] = v391;
                            v649 = InternalUtil.invokeMethodHandle();
                            v649 = InternalUtil.spreadOf();
                            v399 = NewGlobalRef(v649);
                            // goto LABEL_491;
                        }
                        // label LABEL_671:
                        Throw(v87);
                        return;
                        // goto LABEL_596;
                    }
                    if (((int)v87) == 0) {
                        if (cS.class == 0) {
                            // goto LABEL_249;
                        }
                        if (cS.class == 0) {
                            // goto LABEL_249;
                        }
                        v210 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_249;
                        }
                        if (vB.class == 0) {
                            // goto LABEL_249;
                        }
                        if (self.S == 0) {
                            // goto LABEL_249;
                        }
                        if (self.P != 0) {
                            v650 = self.P.S(NativeSupport.raw(a1, cS.class, cS.u, stack));
                            return;
                            // goto LABEL_249;
                        }
                        // label LABEL_436:
                        v442 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_249;
                        v226 = NativeSupport.raw(a1);
                        // label LABEL_360:
                        v127 = env;
                        v223 = NativeSupport.raw(a1, v226, Pl.class);
                        // label LABEL_362:
                        if (v223 != 0) {
                            // goto LABEL_363;
                        }
                        // label LABEL_462:
                        Throw(v226);
                        return;
                        // label LABEL_461:
                        NativeSupport.raw(a1);
                        // goto LABEL_462;
                        // label LABEL_359:
                        v226 = NativeSupport.raw(a1);
                        // goto LABEL_360;
                    }
                    // label LABEL_112:
                    return;
                    v109 = Long.valueOf(v379 ^ 0x740AEB559B68);
        // [invalid target] v379 ^ 0x740AEB559B68[0] = /*value unresolved*/ null;
                    if (self == 0) {
                        // goto LABEL_457;
                    }
                    v650 = self.H(v379 ^ 0x740AEB559B68);
                    v113 = env;
                    if (ArrayList.class != 0) {
                        v114 = NativeSupport.raw(a1, ArrayList.class);
                        if (v114 != 0) {
                            if (v650 != 0) {
                                if (v650 == 0) {
                                    // goto LABEL_528;
                                }
                                // goto LABEL_495;
                            }
                            // label LABEL_495:
                            if (v114 == 0) {
                                // goto LABEL_644;
                            }
                            super.<init>(List.of());
                            if ((v379 <= 0x5F2143B7DB0CAC4B) && (v650 != 0)) {
                                return;
                            }
                            v499 = env;
                            if (Integer.valueOf == 0) {
                                v523 = NativeSupport.raw(a1);
                                // goto LABEL_565;
                            }
                            if (v114 != 0) {
                                v650 = v114.remove(NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack));
                                if (((int)v650) != 0) {
                                    // goto LABEL_521;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_664;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_664;
                                }
                                v504 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_664;
                                }
                                if (List.class == 0) {
                                    // goto LABEL_664;
                                }
                                if (self.add == 0) {
                                    // goto LABEL_664;
                                }
                                if (v114 != 0) {
                                    v650 = v114.add(NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack));
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    if (self.sort == 0) {
                                        // goto LABEL_664;
                                    }
                                    if (v114 != 0) {
                                        v114.sort(0);
                                        // label LABEL_521:
                                        if (self.P != 0) {
                                            v650 = self.P.S(cS.Q(v114));
                                            return;
                                        }
                                        // label LABEL_528:
                                        // goto LABEL_529;
                                        // goto LABEL_664;
                                    }
                                }
                                // goto LABEL_662;
                                // goto LABEL_661;
                            } else {
                                v525 = env;
                                if (NullPointerException.class == 0) {
                                    v523 = NativeSupport.raw(a1);
                                    // label LABEL_565:
                                    v121 = env;
                                    if ((NativeSupport.raw(a1, v523, Pl.class)) == 0) {
                                        v566 = v523 instanceof Pl;
                                        // label LABEL_668:
                                        if (v566 == 0) {
                                            // goto LABEL_671;
                                        }
                                        // label LABEL_605:
                                        if (((int)(NativeSupport.raw(81972, v649))) == 0) {
                                            v570 = Object.lookup();
                                            return;
                                            v572 = new Class[3];
                                            v572[0] = MethodHandles.Lookup.class;
                                            v572[1] = String.class;
                                            v572[2] = MethodType.class;
                                            v579 = MethodType.methodType();
                                            return;
                                            v648 = v570.findStatic();
                                            return;
                                            v584 = new Class[3];
                                            v584[0] = Object.class;
                                            v584[1] = Long.TYPE;
                                            v584[2] = Long.TYPE;
                                            v593 = MethodType.methodType();
                                            v595 = new Object[3];
                                            v595[0] = v570;
                                            v595[1] = "\u00fa";
                                            v595[2] = v593;
                                            v649 = InternalUtil.invokeMethodHandle();
                                            v649 = InternalUtil.spreadOf();
                                            v601 = NewGlobalRef(v649);
                                            v649 = sub_46EF4360ED20(a1, 81972, v601);
                                        }
                                        v603 = new Object[3];
                                        v603[0] = v523;
                                        v608 = Long.valueOf();
                                        v603[1] = v608;
                                        v609 = Long.valueOf();
                                        v603[2] = v609;
                                        v613 = InternalUtil.invokeSpread();
                                        if (v613 == 0) {
                                            // label LABEL_644:
                                            // label LABEL_529:
                                            return;
                                        }
                                        // label LABEL_321:
                                        Throw();
                                        return;
                                    }
                                    if (((int)(NativeSupport.raw(81971, v649))) != 0) {
                                        // goto LABEL_648;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_664;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_664;
                                    }
                                    v529 = Object.lookup();
                                    // goto LABEL_664;
                                    v504 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_661;
                                    }
                                    v531 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v504 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_661;
                                    }
                                    NativeSupport.raw(a1, v531, 0, MethodHandles.Lookup.class);
                                    v504 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_661;
                                    }
                                    NativeSupport.raw(a1, v531, 1, String.class);
                                    v504 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_661;
                                    }
                                    NativeSupport.raw(a1, v531, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_664;
                                    }
                                    v538 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    // goto LABEL_664;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_664;
                                    }
                                    v540 = env;
                                    if (self.findStatic == 0) {
                                        v567 = NativeSupport.raw(a1);
                                        // goto LABEL_666;
                                    }
                                    v641 = NativeSupport.raw(a1, "c");
                                    v647 = v529.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    v546 = env;
                                    v547 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v538);
                                    v546 = env;
                                    NativeSupport.raw(a1, v547, 0, Object.class);
                                    if (Long.class == 0) {
                                        // label LABEL_595:
                                        v565 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_603;
                                    }
                                    v552 = env;
                                    if (Long.TYPE == 0) {
                                        v565 = NativeSupport.raw(a1);
                                        // label LABEL_603:
                                        if ((v565 instanceof Pl) != 0) {
                                            // goto LABEL_605;
                                        }
                                        // label LABEL_646:
                                        Throw(v565);
                                        return;
                                    }
                                    v554 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v547[1] = v554;
                                    v547[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_595;
                                    }
                                    v557 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_595;
                                    }
                                    v546 = env;
                                    v559 = NativeSupport.raw(a1, 3, Object.class, 0, v547);
                                    v559[0] = v529;
                                    v559[1] = "\u00fa";
                                    v559[2] = v557;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_595;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_595;
                                    }
                                    v649 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_595;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_595;
                                    }
                                    v649 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_595;
                                    }
                                    v614 = NewGlobalRef(v649);
                                    v649 = sub_46EF4360ED20(a1, 81971, v614);
                                    // label LABEL_648:
                                    v504 = env;
                                    v616 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v616[0] = v565;
                                    if (Long.class == 0) {
                                        // goto LABEL_664;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_664;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_664;
                                    }
                                    v622 = Long.valueOf();
                                    v616[1] = v622;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    v623 = Long.valueOf();
                                    v616[2] = v623;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_664;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_664;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_664;
                                    }
                                    v627 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_664;
                                    }
                                    if (v627 != 0) {
                                        Throw();
                                        // goto LABEL_664;
                                    }
                                    // label LABEL_662:
                                    v629 = env;
                                    if (NullPointerException.class == 0) {
                                        v567 = NativeSupport.raw(a1);
                                        // label LABEL_666:
                                        v312 = env;
                                        v566 = NativeSupport.raw(a1, v567, Pl.class);
                                        // goto LABEL_668;
                                        // label LABEL_670:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_671;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_664:
                                    v567 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_666;
                                    // label LABEL_661:
                                    v567 = NativeSupport.raw(a1);
                                    // goto LABEL_666;
                                    v565 = NativeSupport.raw(a1);
                                    // goto LABEL_603;
                                    // label LABEL_598:
                                    v87 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_597;
                                    // label LABEL_596:
                                    NativeSupport.raw(a1);
                                    // label LABEL_597:
                                    // goto LABEL_671;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            v523 = NativeSupport.exceptionOccurred();
                            // goto LABEL_565;
                        }
                        v87 = NativeSupport.exceptionOccurred();
                        v312 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_670;
                        }
                        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                            // goto LABEL_671;
                        }
                    } else {
                        v87 = NativeSupport.raw(a1);
                        v127 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_461;
                        }
                        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                            // goto LABEL_462;
                        }
                    }
                    if (((int)(NativeSupport.raw(81970, v649))) != 0) {
                        // goto LABEL_446;
                    }
                    v410 = Object.lookup();
                    return;
                    v412 = new Class[3];
                    v412[0] = MethodHandles.Lookup.class;
                    v412[1] = String.class;
                    v412[2] = MethodType.class;
                    v419 = MethodType.methodType();
                    return;
                    v648 = v410.findStatic();
                    return;
                    v424 = new Class[3];
                    v424[0] = Object.class;
                    v424[1] = Long.TYPE;
                    v424[2] = Long.TYPE;
                    v433 = MethodType.methodType();
                    v435 = new Object[3];
                    v435[0] = v410;
                    v435[1] = "\u00fa";
                    v435[2] = v433;
                    v649 = InternalUtil.invokeMethodHandle();
                    v649 = InternalUtil.spreadOf();
                    v399 = NewGlobalRef(v649);
                    // goto LABEL_491;
                    v205 = env;
                    if (NullPointerException.class == 0) {
                        v206 = NativeSupport.raw(a1);
                        // label LABEL_227:
                        v89 = env;
                        if ((NativeSupport.raw(a1, v206, Pl.class)) == 0) {
                            v223 = v206 instanceof Pl;
                            // goto LABEL_362;
                        }
                        // label LABEL_229:
                        if (((int)(NativeSupport.raw(81968, v649))) != 0) {
                            // goto LABEL_230;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_249;
                        }
                        if (lookup == 0) {
                            // goto LABEL_249;
                        }
                        v225 = Object.lookup();
                        // goto LABEL_249;
                        v210 = env;
                        if (Class.class == 0) {
                            // goto LABEL_359;
                        }
                        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v210 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_359;
                        }
                        NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
                        v210 = env;
                        if (String.class == 0) {
                            // goto LABEL_359;
                        }
                        NativeSupport.raw(a1, v228, 1, String.class);
                        v210 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_359;
                        }
                        NativeSupport.raw(a1, v228, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_249;
                        }
                        v235 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_249;
                        }
                        // goto LABEL_249;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_249;
                        }
                        v237 = env;
                        if (self.findStatic == 0) {
                            v226 = NativeSupport.raw(a1);
                            // goto LABEL_360;
                        }
                        v633 = NativeSupport.raw(a1, "c");
                        v225.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_249;
                        }
                        v242 = env;
                        NativeSupport.raw(a1, v243, 0, v244);
                        if (Long.class != 0) {
                            v249 = env;
                            v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v243[1] = v251;
                            v243[2] = Long.TYPE;
                            v254 = MethodType.methodType();
                            v256 = env;
                            if (Object.class == 0) {
                                v263 = NativeSupport.raw(a1);
                                // goto LABEL_277;
                            }
                            v257 = NativeSupport.raw(a1, 3, Object.class, 0, v243);
                            v257[0] = v225;
                            v257[1] = "\u00fa";
                            v257[2] = v254;
                            v649 = InternalUtil.invokeMethodHandle();
                            v649 = InternalUtil.spreadOf();
                            v521 = NewGlobalRef(v649);
                            v649 = sub_46EF4360ED20(a1, 81968, v521);
                            // label LABEL_230:
                            v210 = env;
                            v211 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v211[0] = v206;
                            if (Long.class == 0) {
                                // goto LABEL_249;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_249;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_249;
                            }
                            v217 = Long.valueOf();
                            v211[1] = v217;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_249;
                            }
                            v218 = Long.valueOf();
                            v211[2] = v218;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_249;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_249;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_249;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_249;
                            }
                            v222 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_249;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_249;
                            }
                            if (v222 != 0) {
                                Throw();
                                // label LABEL_249:
                                v226 = NativeSupport.exceptionOccurred();
                                // goto LABEL_360;
                            }
                            // goto LABEL_436;
                            // goto LABEL_359;
                            v263 = NativeSupport.exceptionOccurred();
                            // label LABEL_277:
                            v265 = env;
                            // goto LABEL_537;
                            v515 = NativeSupport.raw(a1);
                        } else {
                            v515 = NativeSupport.exceptionOccurred();
                        }
                        v265 = env;
                        // label LABEL_537:
                        if ((NativeSupport.raw(a1, v515, Pl.class)) != 0) {
                            // goto LABEL_364;
                        }
                        // label LABEL_549:
                        Throw(v515);
                        return;
                        // goto LABEL_494;
                        // label LABEL_243:
                        NativeSupport.raw(a1);
                        // label LABEL_244:
                        // goto LABEL_462;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_226:
                    v206 = NativeSupport.exceptionOccurred();
                    // goto LABEL_227;
                }
                if (v650 != 0) {
                    // label LABEL_110:
                    // goto LABEL_111;
                }
                // goto LABEL_674;
                v137 = env;
                if (NullPointerException.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    v121 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_596;
                    }
                    if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                        if ((v87 instanceof Pl) == 0) {
                            // goto LABEL_671;
                        }
                        // label LABEL_309:
                        // goto LABEL_310;
                    }
                    // goto LABEL_174;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_674:
                if (v87.k != 0) {
                    v650 = v87.k.Qi();
                    if ((v650 == 0) || ((v650 instanceof b0) == 0)) {
                        // goto LABEL_110;
                    }
                    if (cS.class == 0) {
                        // goto LABEL_192;
                    }
                    if (cS.class == 0) {
                        // goto LABEL_192;
                    }
                    v134 = env;
                    if (self.P != 0) {
                        v650 = self.P.S(NativeSupport.raw(a1, cS.class, cS.f, stack));
                        return;
                        // goto LABEL_192;
                    }
                    // label LABEL_533:
                    v514 = env;
                    if (NullPointerException.class == 0) {
                        v157 = NativeSupport.raw(a1);
                        // goto LABEL_306;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_192;
                    // goto LABEL_192;
                    // goto LABEL_305;
                } else {
                    v403 = env;
                    if (NullPointerException.class == 0) {
                        v138 = NativeSupport.raw(a1);
                        // label LABEL_172:
                        v121 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_596;
                        }
                        if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                            v154 = v138 instanceof Pl;
                            // label LABEL_308:
                            if (v154 == 0) {
                                // goto LABEL_671;
                            }
                            // goto LABEL_309;
                        }
                        // label LABEL_174:
                        if (((int)(NativeSupport.raw(81966, v649))) != 0) {
                            // goto LABEL_175;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_192;
                        }
                        if (lookup == 0) {
                            // goto LABEL_192;
                        }
                        v156 = Object.lookup();
                        // goto LABEL_192;
                        v134 = env;
                        if (Class.class == 0) {
                            // goto LABEL_305;
                        }
                        v269 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v134 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_305;
                        }
                        NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
                        v134 = env;
                        if (String.class == 0) {
                            // goto LABEL_305;
                        }
                        NativeSupport.raw(a1, v269, 1, String.class);
                        v134 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_305;
                        }
                        NativeSupport.raw(a1, v269, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_192;
                        }
                        v276 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_192;
                        }
                        // goto LABEL_192;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_192;
                        }
                        v278 = env;
                        if (self.findStatic == 0) {
                            v157 = NativeSupport.raw(a1);
                            // goto LABEL_306;
                        }
                        v634 = NativeSupport.raw(a1, "c");
                        v156.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_192;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_598;
                        }
                        v284 = env;
                        NativeSupport.raw(a1, v285, 0, v286);
                        if (Long.class != 0) {
                            v290 = env;
                            v293 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v285[1] = v293;
                            v285[2] = Long.TYPE;
                            v296 = MethodType.methodType();
                            v298 = env;
                            if (Object.class == 0) {
                                v305 = NativeSupport.raw(a1);
                                // goto LABEL_304;
                            }
                            v299 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
                            v299[0] = v156;
                            v299[1] = "\u00fa";
                            v299[2] = v296;
                            v649 = InternalUtil.invokeMethodHandle();
                            v649 = InternalUtil.spreadOf();
                            v522 = NewGlobalRef(v649);
                            v649 = sub_46EF4360ED20(a1, 81966, v522);
                            // label LABEL_175:
                            v134 = env;
                            v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v142[0] = v138;
                            v148 = Long.valueOf();
                            v142[1] = v148;
                            v149 = Long.valueOf();
                            v142[2] = v149;
                            v153 = InternalUtil.invokeSpread();
                            if (v153 == 0) {
                                // goto LABEL_533;
                            }
                            Throw();
                            // label LABEL_192:
                            v157 = NativeSupport.exceptionOccurred();
                            // label LABEL_306:
                            v312 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_670;
                            }
                            v154 = NativeSupport.raw(a1, v157, Pl.class);
                            // goto LABEL_308;
                            // label LABEL_305:
                            v157 = NativeSupport.raw(a1);
                            // goto LABEL_306;
                            v305 = NativeSupport.exceptionOccurred();
                            // label LABEL_304:
                            v308 = env;
                            // label LABEL_543:
                            if ((NativeSupport.raw(a1, v305, Pl.class)) == 0) {
                                // goto LABEL_646;
                            }
                            // label LABEL_310:
                            if (((int)(NativeSupport.raw(81967, v649))) == 0) {
                                v326 = Object.lookup();
                                return;
                                v328 = new Class[3];
                                v328[0] = MethodHandles.Lookup.class;
                                v328[1] = String.class;
                                v328[2] = MethodType.class;
                                v335 = MethodType.methodType();
                                return;
                                v326.findStatic();
                                return;
                                v340 = new Class[3];
                                v340[0] = Object.class;
                                v347 = GetStaticObjectField(Long.class);
                                v340[1] = v347;
                                v340[2] = Long.TYPE;
                                v350 = MethodType.methodType();
                                v352 = new Object[3];
                                v352[0] = v326;
                                v352[1] = "\u00fa";
                                v352[2] = v350;
                                v649 = InternalUtil.invokeMethodHandle();
                                v649 = InternalUtil.spreadOf();
                                v358 = NewGlobalRef(v649);
                                v649 = sub_46EF4360ED20(a1, 81967, v358);
                            }
                            v314 = new Object[3];
                            v314[0] = v305;
                            v319 = Long.valueOf();
                            v314[1] = v319;
                            v320 = Long.valueOf();
                            v314[2] = v320;
                            v324 = InternalUtil.invokeSpread();
                            if (v324 == 0) {
                                // goto LABEL_528;
                            }
                            // goto LABEL_321;
                            v517 = NativeSupport.raw(a1);
                        } else {
                            v517 = NativeSupport.exceptionOccurred();
                        }
                        v308 = env;
                        // goto LABEL_543;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v138 = NativeSupport.exceptionOccurred();
                // goto LABEL_172;
            }
            // label LABEL_57:
            // goto LABEL_458;
        }
        if ((v324 == 0) || ((v324 instanceof vB) == 0)) {
            return;
        }
        // goto LABEL_41;
        v87 = NativeSupport.exceptionOccurred();
        v89 = env;
        if (Pl.class == 0) {
            // goto LABEL_243;
        }
        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
            v117 = v87 instanceof Pl;
            // label LABEL_443:
            if (v117 == 0) {
                // goto LABEL_462;
            }
            // label LABEL_444:
            // goto LABEL_445;
        }
        if (((int)(NativeSupport.raw(81963, v649))) != 0) {
            // label LABEL_96:
            v92 = env;
            v93 = NativeSupport.raw(a1, 3, Object.class, 0);
            v93[0] = v87;
            v99 = Long.valueOf();
            v93[1] = v99;
            v100 = Long.valueOf();
            v93[2] = v100;
            v104 = InternalUtil.invokeSpread();
            if (v104 != 0) {
                Throw();
            } else {
                v444 = env;
                if (NullPointerException.class == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_441;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_440;
            // label LABEL_219:
            v201 = NativeSupport.raw(a1);
            // label LABEL_441:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_461;
            }
            v117 = NativeSupport.raw(a1, v201, Pl.class);
            // goto LABEL_443;
        }
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        if (lookup == 0) {
            // goto LABEL_440;
        }
        v124 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        // goto LABEL_440;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
        v92 = env;
        if (String.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v159, 1, String.class);
        v92 = env;
        if (MethodType.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v159, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_440;
        }
        v166 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        // label LABEL_440:
        v201 = NativeSupport.exceptionOccurred();
        // goto LABEL_441;
        v168 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        v631 = NativeSupport.raw(a1, "c");
        v124.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_145:
            v125 = NativeSupport.exceptionOccurred();
            // label LABEL_146:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_461;
            }
            if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                // goto LABEL_462;
            }
            // goto LABEL_444;
        }
        if (Pl.class == 0) {
            // label LABEL_494:
            v87 = NativeSupport.exceptionOccurred();
            // goto LABEL_244;
        }
        v174 = env;
        NativeSupport.raw(a1, v175, 0, v176);
        if (Long.class != 0) {
            v180 = env;
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v175[1] = v183;
            v175[2] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = env;
            if (Object.class == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v189 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
            v189[0] = v124;
            v189[1] = "\u00fa";
            v189[2] = v186;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v520 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 81963, v520);
            // goto LABEL_96;
            v195 = NativeSupport.exceptionOccurred();
            // label LABEL_218:
            v198 = env;
            // label LABEL_547:
            if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
                // goto LABEL_549;
            }
            // label LABEL_445:
            if (((int)(NativeSupport.raw(81964, v649))) == 0) {
                v460 = Object.lookup();
                return;
                v462 = new Class[3];
                v462[0] = MethodHandles.Lookup.class;
                v462[1] = String.class;
                v462[2] = MethodType.class;
                v469 = MethodType.methodType();
                return;
                v460.findStatic();
                return;
                v474 = new Class[3];
                v474[0] = Object.class;
                v481 = GetStaticObjectField(Long.class);
                v474[1] = v481;
                v474[2] = Long.TYPE;
                v484 = MethodType.methodType();
                v486 = new Object[3];
                v486[0] = v460;
                v486[1] = "\u00fa";
                v486[2] = v484;
                v649 = InternalUtil.invokeMethodHandle();
                v649 = InternalUtil.spreadOf();
                v399 = NewGlobalRef(v649);
                // label LABEL_491:
                v649 = sub_46EF4360ED20(a1, 81964, v399);
            }
            // label LABEL_446:
            v447 = new Object[3];
            v447[0] = v195;
            v452 = Long.valueOf();
            v447[1] = v452;
            v453 = Long.valueOf();
            v447[2] = v453;
            v457 = InternalUtil.invokeSpread();
            if (v457 != 0) {
                Throw();
                return;
            }
            // label LABEL_457:
            // label LABEL_458:
            return;
            v512 = NativeSupport.raw(a1);
        } else {
            v512 = NativeSupport.exceptionOccurred();
        }
        v198 = env;
        // goto LABEL_547;
    }

    // native EA: 0x46ef393745c0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void P(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Integer;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].intValue();
                        self.H = v11;
        }
                    return;
                }
            }
        }
    }

    private cS H(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static void q(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int C() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int J() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39374870  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39374880  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef39375010  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1B23;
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
        if (Gs.class == 0) {
            // goto LABEL_186;
        }
        if (Gs.c == 0) {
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
        if (Gs.c == 0) {
            // goto LABEL_183;
        }
        v129 = Gs.c.get(v9);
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
        if (Gs.class == 0) {
            // goto LABEL_23;
        }
        if (Gs.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Gs.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Gs.class, Gs.d);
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
        if (((int)(NativeSupport.raw(81973, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 81973, v84);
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
        if (((int)(NativeSupport.raw(81974, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 81974, v108);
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
                    v129 = NativeSupport.raw(a1, Gs.class, Gs.d);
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
                                    if (Gs.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Gs.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(81976, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 81976, v112);
                                    }
                                    if (Gs.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Gs.b[0].getBytes(v106);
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
                                    v129 = Gs.a(v129);
                                    if (Gs.c == 0) {
                                        break;
                                    }
                                    v129 = Gs.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(81975, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x730047002F0061);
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
                v30 = sub_46EF4360ED20(a1, 81975, v58);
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

    // native EA: 0x46ef39376d10  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef39376de0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Gs.a(v67);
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

    // native EA: 0x46ef39377920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Gs.class == 0) {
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
        if (Gs.class == 0) {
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
        if (((int)(NativeSupport.raw(81977, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 81977, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(81978, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 81978, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(81979, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 81979, v82);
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
            super.<init>(v89, Gs.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef39378ad0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2253;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Gs.f == 0) {
            // goto LABEL_206;
        }
        v158 = Gs.f.get(v9);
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
        if (Gs.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Gs.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Gs.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Gs.e, v40, 2);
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
        if (Gs.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Gs.g.get(v158);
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
            if (((int)(NativeSupport.raw(81980, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 81980, v119);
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
            if (((int)(NativeSupport.raw(81981, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 81981, v125);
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
                        if (((int)(NativeSupport.raw(81982, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x730047002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 81982, v155);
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
            if (Gs.class == 0) {
                // goto LABEL_185;
            }
            if (Gs.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Gs.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Gs.class, Gs.g);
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
        if (Gs.f == 0) {
            // goto LABEL_206;
        }
        v158 = Gs.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3937adb0  ((IJIIJ)I)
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

    // native EA: 0x46ef3937ae80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Gs.b(v73);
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

    // native EA: 0x46ef3937ba80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Gs.class == 0) {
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
        if (((int)(NativeSupport.raw(81983, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81983, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81984, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81984, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81985, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81985, v86);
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

    // native EA: 0x46ef3937ccf0  ((JJ)I)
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
        if (Gs.class == 0) {
            // goto LABEL_138;
        }
        if (Gs.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Gs.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Gs.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Gs.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Gs.class == 0) {
            // goto LABEL_138;
        }
        if (Gs.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Gs.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Gs.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Gs.i[0] != 0) && ((Gs.i[0] instanceof String) != 0)) {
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
                    v62 = ((-48) + ((v5 >> 35) & 0x7F)) + ((((-48) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Gs.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Gs.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Gs.i[0].toCharArray();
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
                        if (Gs.class == 0) {
                            break;
                        }
                        if (Gs.j == 0) {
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
                        if (Gs.j == 0) {
                            // goto LABEL_135;
                        }
                        Gs.j[(int)v6] = v50;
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

    // native EA: 0x46ef3937dbb0  (()V)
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
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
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
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            Object[] v214 = new Object[38];
            Object[] v224 = new Object[3];
            Object[] v226 = new Object[3];
            Object[] v228 = new Object[4];
            Object[] v230 = new Object[5];
            Object[] v233 = new Object[5];
            Object[] v236 = new Object[5];
            Object[] v238 = new Object[8];
            Object[] v241 = new Object[8];
            Object[] v254 = new Object[8];
            Object[] v257 = new Object[4];
            Object[] v258 = new Object[4];
            Object[] v259 = new Object[4];
            Object[] v260 = new Object[6];
            Object[] v261 = new Object[6];
            Object[] v262 = new Object[6];
            Object[] v263 = new Object[6];
            Object[] v264 = new Object[6];
            Object[] v265 = new Object[6];
            Object[] v266 = new Object[6];
            Object[] v267 = new Object[6];
            Object[] v268 = new Object[6];
            Object[] v269 = new Object[6];
            Object[] v270 = new Object[6];
            Object[] v271 = new Object[6];
            Object[] v272 = new Object[11];

        if (((int)(NativeSupport.raw(81986, v212))) != 0) {
            if (Gs.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x900560051005A);
            v212 = v35.intern();
            v37 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(env, 81986, v37);
            if (Gs.i != 0) {
                // label LABEL_7:
                Gs.i[0] = v212;
                if (((int)(NativeSupport.raw(81987, v211))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v211 = v39.intern();
                    v41 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(env, 81987, v41);
                }
                Gs.i[1] = v211;
                if (((int)(NativeSupport.raw(81988, v210))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x7F0061005E0024);
                    v210 = v42.intern();
                    v44 = NewGlobalRef(v210);
                    v210 = sub_46EF4360ED20(env, 81988, v44);
                }
                Gs.i[2] = v210;
                Gs.i[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(81989, v209))) != 0) {
                    if (Gs.j != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v209 = v45.intern();
                    v47 = NewGlobalRef(v209);
                    v209 = sub_46EF4360ED20(env, 81989, v47);
                    if (Gs.j != 0) {
                        // label LABEL_23:
                        Gs.j[3] = v209;
                        if (((int)(NativeSupport.raw(81990, v208))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x1A007B001A005F);
                            v208 = v48.intern();
                            v50 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 81990, v50);
                        }
                        Gs.i[4] = v208;
                        if (((int)(NativeSupport.raw(81991, v207))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&6094973);
                            v207 = v51.intern();
                            v53 = NewGlobalRef(v207);
                            v207 = sub_46EF4360ED20(env, 81991, v53);
                        }
                        Gs.i[5] = v207;
                        if (((int)(NativeSupport.raw(81992, v206))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x4C004C001A0039);
                            v206 = v54.intern();
                            v56 = NewGlobalRef(v206);
                            v206 = sub_46EF4360ED20(env, 81992, v56);
                        }
                        Gs.i[6] = v206;
                        if (((int)(NativeSupport.raw(81993, v205))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v205 = v57.intern();
                            v59 = NewGlobalRef(v205);
                            v205 = sub_46EF4360ED20(env, 81993, v59);
                        }
                        Gs.i[7] = v205;
                        if (((int)(NativeSupport.raw(81994, v204))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x1A00120049007F);
                            v204 = v60.intern();
                            v62 = NewGlobalRef(v204);
                            v204 = sub_46EF4360ED20(env, 81994, v62);
                        }
                        Gs.i[8] = v204;
                        if (((int)(NativeSupport.raw(81995, v203))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0xF006E0065006F);
                            v203 = v63.intern();
                            v65 = NewGlobalRef(v203);
                            v203 = sub_46EF4360ED20(env, 81995, v65);
                        }
                        Gs.i[9] = v203;
                        if (((int)(NativeSupport.raw(81996, v202))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v66 = NativeSupport.newString(stack);
                            v202 = v66.intern();
                            v68 = NewGlobalRef(v202);
                            v202 = sub_46EF4360ED20(env, 81996, v68);
                        }
                        Gs.i[10] = v202;
                        if (((int)(NativeSupport.raw(81997, v201))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x3004000150028);
                            v201 = v69.intern();
                            v71 = NewGlobalRef(v201);
                            v201 = sub_46EF4360ED20(env, 81997, v71);
                        }
                        Gs.i[11] = v201;
                        if (((int)(NativeSupport.raw(81998, v200))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x13005C00550060);
                            v200 = v72.intern();
                            v74 = NewGlobalRef(v200);
                            v200 = sub_46EF4360ED20(env, 81998, v74);
                        }
                        Gs.i[12] = v200;
                        Gs.i[13] = Double.TYPE;
                        if (((int)(NativeSupport.raw(81999, v199))) != 0) {
                            if (Gs.j != 0) {
                                // label LABEL_60:
                                Gs.j[13] = v199;
                                if (((int)(NativeSupport.raw(82000, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x4003200140068);
                                    v198 = v78.intern();
                                    v80 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 82000, v80);
                                }
                                Gs.i[14] = v198;
                                if (((int)(NativeSupport.raw(82001, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v197 = v81.intern();
                                    v83 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 82001, v83);
                                }
                                Gs.i[15] = v197;
                                if (((int)(NativeSupport.raw(82002, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v196 = v85.intern();
                                    v87 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 82002, v87);
                                }
                                Gs.i[16] = v196;
                                Gs.i[17] = Void.TYPE;
                                if (((int)(NativeSupport.raw(82003, v195))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v195 = v96.intern();
                                    v98 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 82003, v98);
                                }
                                if (Gs.j != 0) {
                                    Gs.j[17] = v195;
                                    if (((int)(NativeSupport.raw(82004, v194))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v194 = v100.intern();
                                        v102 = NewGlobalRef(v194);
                                        v194 = sub_46EF4360ED20(env, 82004, v102);
                                    }
                                    Gs.i[18] = v194;
                                    if (((int)(NativeSupport.raw(82005, v193))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v193 = v104.intern();
                                        v106 = NewGlobalRef(v193);
                                        v193 = sub_46EF4360ED20(env, 82005, v106);
                                    }
                                    Gs.i[19] = v193;
                                    if (((int)(NativeSupport.raw(82007, v192))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v192 = v108.intern();
                                        v110 = NewGlobalRef(v192);
                                        v192 = sub_46EF4360ED20(env, 82007, v110);
                                    }
                                    Gs.i[20] = v192;
                                    if (((int)(NativeSupport.raw(82009, v191))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v191 = v112.intern();
                                        v114 = NewGlobalRef(v191);
                                        v191 = sub_46EF4360ED20(env, 82009, v114);
                                    }
                                    Gs.i[21] = v191;
                                    if (((int)(NativeSupport.raw(82010, v190))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v190 = v116.intern();
                                        v118 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 82010, v118);
                                    }
                                    Gs.i[22] = v190;
                                    if (((int)(NativeSupport.raw(82011, v189))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v189 = v120.intern();
                                        v122 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 82011, v122);
                                    }
                                    Gs.i[23] = v189;
                                    if (((int)(NativeSupport.raw(82012, v188))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v188 = v124.intern();
                                        v126 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 82012, v126);
                                    }
                                    Gs.i[24] = v188;
                                    if (((int)(NativeSupport.raw(82013, v187))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v187 = v128.intern();
                                        v130 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 82013, v130);
                                    }
                                    Gs.i[25] = v187;
                                    if (((int)(NativeSupport.raw(82014, v186))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v186 = v132.intern();
                                        v134 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 82014, v134);
                                    }
                                    Gs.i[26] = v186;
                                    if (((int)(NativeSupport.raw(82015, v185))) != 0) {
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
                                        v136 = NativeSupport.newString(stack);
                                        v185 = v136.intern();
                                        v138 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 82015, v138);
                                    }
                                    Gs.i[27] = v185;
                                    if (((int)(NativeSupport.raw(82016, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v184 = v140.intern();
                                        v142 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 82016, v142);
                                    }
                                    Gs.i[28] = v184;
                                    if (((int)(NativeSupport.raw(82017, v183))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v183 = v144.intern();
                                        v146 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 82017, v146);
                                    }
                                    Gs.i[29] = v183;
                                    if (((int)(NativeSupport.raw(82018, v182))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v182 = v148.intern();
                                        v150 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 82018, v150);
                                    }
                                    Gs.i[30] = v182;
                                    if (((int)(NativeSupport.raw(82019, v181))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v181 = v152.intern();
                                        v154 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 82019, v154);
                                    }
                                    Gs.i[31] = v181;
                                    if (((int)(NativeSupport.raw(82020, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v180 = v156.intern();
                                        v158 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 82020, v158);
                                    }
                                    Gs.i[32] = v180;
                                    if (((int)(NativeSupport.raw(82021, v179))) != 0) {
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
                                        v160 = NativeSupport.newString(&0x40003000470045);
                                        v179 = v160.intern();
                                        v162 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 82021, v162);
                                    }
                                    Gs.i[33] = v179;
                                    if (((int)(NativeSupport.raw(82023, v178))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v178 = v164.intern();
                                        v166 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 82023, v166);
                                    }
                                    Gs.i[34] = v178;
                                    if (((int)(NativeSupport.raw(82025, v177))) != 0) {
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
                                        v168 = NativeSupport.newString(stack);
                                        v177 = v168.intern();
                                        v170 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 82025, v170);
                                    }
                                    Gs.i[35] = v177;
                                    if (((int)(NativeSupport.raw(82027, v176))) != 0) {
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
                                        v172 = NativeSupport.newString(stack);
                                        v176 = v172.intern();
                                        v174 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 82027, v174);
                                    }
                                    Gs.i[36] = v176;
                                    return;
                                }
                                // label LABEL_161:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v199 = v75.intern();
                            v77 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(env, 81999, v77);
                            if (Gs.j != 0) {
                                // goto LABEL_60;
                            }
                        }
                        // goto LABEL_161;
                    }
                }
                // goto LABEL_161;
            }
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef393819e0  ((JJ)Ljava/lang/Class;)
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

        v53 = Gs.a(arg0);
        v54 = v53;
        if (Gs.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Gs.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Gs.i[0] == 0) || (v15 = Gs.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Gs.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Gs.class == 0) {
            // goto LABEL_41;
        }
        if (Gs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Gs.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Gs.class, Gs.j);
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
        if (Gs.class == 0) {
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
        if (Gs.class == 0) {
            // goto LABEL_41;
        }
        if (Gs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Gs.class, Gs.i);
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

    // native EA: 0x46ef393821c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39382640  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.a == 0) {
            // goto LABEL_4;
        }
        v30 = Gs.a(arg0);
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
                if (Gs.class == 0) {
                    // goto LABEL_4;
                }
                if (Gs.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Gs.b(v30);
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

    // native EA: 0x46ef39382a20  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.a == 0) {
            // goto LABEL_4;
        }
        v150 = Gs.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gs.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Gs.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Gs.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.i[0] != 0) {
            v16 = Gs.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Gs.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Gs.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Gs.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Gs.j[0] != 0) {
                        v150 = Gs.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Gs.j[0] != 0) {
                            v150 = Gs.j[0].substring(v151);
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
                            if (Gs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Gs.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Gs.b(v150);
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
                            if (Gs.j[0] != 0) {
                                v150 = Gs.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Gs.j[0] != 0) {
                                    v150 = Gs.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Gs.j[0] != 0) {
                                        v150 = Gs.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Gs.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Gs.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Gs.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Gs.i == 0) {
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
                                                if (Gs.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Gs.i[(int)v151] = v124;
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
                                                        if (Gs.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Gs.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Gs.b(v150);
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
                                            if (Gs.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Gs.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82006, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82006, v94);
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
                                                if (((int)(NativeSupport.raw(82008, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82008, v148);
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
                                            if (Gs.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Gs.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Gs.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Gs.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Gs.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Gs.b(&0x4826ED8FD4FDB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Gs.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Gs.class == 0) {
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
        v108 = Gs.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Gs.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Gs.i[0].getKey();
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

    // native EA: 0x46ef39384a00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39385180  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.a == 0) {
            // goto LABEL_4;
        }
        v37 = Gs.a(arg0);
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
                if (Gs.class == 0) {
                    // goto LABEL_4;
                }
                if (Gs.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Gs.b(v37);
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

    // native EA: 0x46ef393855e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.a == 0) {
            // goto LABEL_4;
        }
        v315 = Gs.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gs.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Gs.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Gs.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Gs.i[0] == 0) || (v16 = Gs.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Gs.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Gs.i[0] != 0) {
                v315 = Gs.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.b == 0) {
            // goto LABEL_4;
        }
        v315 = Gs.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (Gs.class == 0) {
                    // goto LABEL_4;
                }
                if (Gs.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Gs.b(v315);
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
        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Gs.a == 0) {
                // goto LABEL_4;
            }
            v315 = Gs.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(82022, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82022, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Gs.b(&0x4826ED8FD4FDB);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (Gs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Gs.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Gs.b(v315);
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
                        if (Gs.i == 0) {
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
                        if (Gs.i == 0) {
                            // goto LABEL_289;
                        }
                        Gs.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82024, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82024, v172);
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
                        if (((int)(NativeSupport.raw(82026, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82026, v197);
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
                        if (Gs.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Gs.i[0].getName();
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
                        if (Gs.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Gs.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(82028, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82028, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (Gs.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Gs.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Gs.b(&0x4826ED8FD4FDB);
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
            if (Gs.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39388b00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 169) {
            if ((((int)v138) != 90) && (((int)v138) != 105)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 251) || (((int)v138) == 170)) {
            // label LABEL_11:
            if (Gs.class == 0) {
                // goto LABEL_22;
            }
            if (Gs.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Gs.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Gs.class, Gs.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Gs.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Gs.class, Gs.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Gs.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Gs.class, Gs.a, arg4);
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
                        case 90:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 105:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 170:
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
        if (Gs.class == 0) {
            // goto LABEL_22;
        }
        if (Gs.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Gs.class, Gs.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Gs.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Gs.class, Gs.i);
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
        if (Gs.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Gs.class, Gs.a, arg4);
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
                                if (v138 == 250) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 226) {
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
        if (((int)(NativeSupport.raw(82044, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 82044, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82045, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 82045, v110);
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
        if (((int)(NativeSupport.raw(82046, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 82046, v113);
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

    // native EA: 0x46ef3938a920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Gs.a(arg0);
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

    // native EA: 0x46ef3938afa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Gs.class == 0) {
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
        if (Gs.class == 0) {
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
        if (((int)(NativeSupport.raw(82029, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82029, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82030, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82030, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82031, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82031, v79);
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
            super.<init>(v86, Gs.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3938c150  (()V)
    // lift confidence: low
    private static void _dfd8996b3475ab47ce331f24e49788a0() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v82;
            long v87;
            long v96;
            long v98;
            long v104;
            long v105;
            long v107;
            long v108;
            long v110;
            int v112;
            int v115;
            long v122;
            long v129;
            long v131;
            long v132;
            long v134;
            int v139;
            int v142;
            int v147;
            long v148;
            int v152;
            long v158;
            long v159;
            long v161;
            long v170;
            int v172;
            int v175;
            long v176;
            int v177;
            int v185;
            long v186;
            long v188;
            int v192;
            long v193;
            int v198;
            long v205;
            long v212;
            long v217;
            long v218;
            long v220;
            long v225;
            long v226;
            long v228;
            long v232;
            long v235;
            int v236;
            long v244;
            int v247;
            int v248;
            long v258;
            long v263;
            long v265;
            long v266;
            long v268;
            long v269;
            long v280;
            long v281;
            long v283;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            int v319;
            int v321;
            long v323;
            int v324;
            long v326;
            int v327;
            long v329;
            int v330;
            long v332;
            int v333;
            int v335;
            int v339;
            long v340;
            int v341;
            long v342;
            int v343;
            long v344;
            int v345;
            long v346;
            int v347;
            long v348;
            int v349;
            long v350;
            int v351;
            long v352;
            int v353;
            long v354;
            int v355;
            long v372;
            long v374;
            long v376;
            long v377;
            long v379;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v396;
            int v403;
            int v407;
            long v416;
            long v425;
            long v426;
            long v427;
            long v428;
            long v431;
            long v432;
            long v433;
            long v434;
            long v436;
            long v437;
            long v438;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;
            int v530;
            int v533;
            Object[] v534 = new Object[2];
            Object[] v536 = new Object[2];
            Object[] v538 = new Object[2];
            Object[] v540 = new Object[4];
            Object[] v542 = new Object[4];
            Object[] v543 = new Object[8];
            Object[] v545 = new Object[6];
            Object[] v546 = new Object[6];
            Object[] v547 = new Object[63];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v425 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v425 == 0) {
            // goto LABEL_415;
        }
        v425 = v425.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wL == 0) {
            // goto LABEL_4;
        }
        v425 = odd.wL(v425);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.a == 0) {
            // goto LABEL_4;
        }
        Gs.a = v425;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Gs.a ^ 0x491FC8A27E10;
        v425 = (int)(((Gs.a ^ 0x491FC8A27E10) >> 32) >>> 32);
        v425 = 37;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v425 = new Object[(int)v425];
        if (v425 == 0) {
            // goto LABEL_4;
        }
        if (Gs.i == 0) {
            // goto LABEL_4;
        }
        Gs.i = v425;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v425 = 37;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v425 = new String[(int)v425];
        if (v425 == 0) {
            // goto LABEL_4;
        }
        if (Gs.j == 0) {
            // goto LABEL_4;
        }
        Gs.j = v425;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gs.a == 0) {
            // goto LABEL_4;
        }
        Gs.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v425 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v427.m256i_i64[0] = v25;
        v427.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v427.m256i_i64[0] == 0) {
            // goto LABEL_415;
        }
        super.<init>(v427.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Gs.class == 0) {
            // goto LABEL_4;
        }
        if (Gs.d == 0) {
            // goto LABEL_4;
        }
        Gs.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v427.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(82032, v453))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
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
            v82 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = env;
            NativeSupport.raw(a1, v82, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v64;
            v98[1] = "\u00fa";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v453 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v453 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 82032, v104);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(82033, v464))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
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
            v464 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v464);
            v45 = sub_46EF4360ED20(a1, 82033, v107);
        }
        v425 = Cipher.getInstance(v45);
        v426 = (int)(((int)(v425 >>> 32)) >>> 32);
        v426 = 2;
        if (((int)(NativeSupport.raw(82034, v463))) != 0) {
        } else {
            __rdtsc();
            v108 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v463 = v108.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v110 = NewGlobalRef(v463);
            v50 = sub_46EF4360ED20(a1, 82034, v110);
        }
        v427.m256i_i64[0] = v50;
        v427.m256i_i64[0] = SecretKeyFactory.getInstance(v427);
        v427.m256i_i32[2] = 8;
        v54 = new byte[8];
        v427.m256i_i64[1] = v54;
        if (v54 != 0) {
            v427.m256i_i64[2] = v54;
            v427.m256i_i32[6] = 0;
            v56 = HIBYTE(Gs.a);
            v428 = (int)(((int)(v56 >>> 32)) >>> 32);
            v436 = (byte)v56;
            v428 = (byte)v56;
            if ((v427.m256i_i32[6] >= v54.length) || (v427.m256i_i32[6] < 0)) {
                // goto LABEL_403;
            }
            NativeSupport.setByteArrayRegion(v54, v427.m256i_u32[6], 1, v428);
            do {
                v427.m256i_i64[2] = v427.m256i_i64[1];
                v427.m256i_i32[6] = 1;
                v428 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v427.m256i_i64[1] == 0) {
                    // goto LABEL_415;
                }
                v115 = v427.m256i_i64[1].length;
                if ((v427.m256i_i32[6] >= v115) || (v427.m256i_i32[6] < 0)) {
                    // goto LABEL_403;
                }
                NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v428);
                if (0 < 0xFF) {
                    v112 = 0 + 1;
                } else {
                    v533 = *v427.m256i_i8;
                    *v427.m256i_i8 = v533;
                }
                v427.m256i_i32[4] = ++v60;
                v427.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v427.m256i_i64[2] = new DESKeySpec();
            if (v427.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v427.m256i_u64[2]) = *(v427.m256i_u64[1]);
            v427.m256i_i64[1] = v427.m256i_i64[3];
            v427.m256i_i64[2] = v427.m256i_i64[3];
            v427.m256i_i64[3] = v427.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v427.m256i_i64[2] == 0) {
                // goto LABEL_415;
            }
            super.<init>(v427.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v427.m256i_i64[0] == 0) {
                // goto LABEL_415;
            }
            v427.m256i_i64[0] = v427.m256i_i64[0].generateSecret(v427.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v122 = new IvParameterSpec();
            v427.m256i_i64[1] = v122;
            if (v122 == 0) {
                // goto LABEL_4;
            }
            v427.m256i_i64[2] = v122;
            v427.m256i_i32[6] = 8;
            v427.m256i_i64[3] = new byte[8];
            if (v427.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v427.m256i_i64[2] == 0) {
                // goto LABEL_415;
            }
            super.<init>(v427.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v425 == 0) {
                // goto LABEL_415;
            }
            v425.init(v426);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v425 = 17;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v129 = new String[(int)v425];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v425 = 0;
            if (((int)(NativeSupport.raw(82035, v462))) != 0) {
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
                v132 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v462 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v462);
                v131 = sub_46EF4360ED20(a1, 82035, v134);
            }
            v425 = sub_46EF4360F510(a1, v131);
            // label LABEL_136:
            v431 = 0;
            v147 = (-1) + 1;
            v426 = (-1) + 1;
            v148 = (int)(((int)(v426 >>> 32)) >>> 32);
            v427.m256i_i32[2] = 16;
            v148 = (16 + (-1)) + 1;
            v427.m256i_i64[0] = v148;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v131 == 0) {
                // goto LABEL_415;
            }
            v425 = v131.substring(v426);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v433 = v431;
                v451 = 0;
                v437 = v425;
                v426 = -1;
                if (((int)(NativeSupport.raw(82037, v460))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v159 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v460 = v159.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v161 = NewGlobalRef(v460);
                    v158 = sub_46EF4360ED20(a1, 82037, v161);
                }
                v427.m256i_i64[0] = v158;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v425 == 0) {
                    // goto LABEL_415;
                }
                v426 = v425.getBytes(v427);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v427.m256i_i64[0] = v426;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v425 == 0) {
                    // goto LABEL_415;
                }
                v426 = v425.doFinal(v427);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Gs.class == 0) {
                    // goto LABEL_4;
                }
                if (Gs.a == 0) {
                    // goto LABEL_4;
                }
                v426 = Gs.a(v426);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v426 == 0) {
                    // goto LABEL_415;
                }
                v426 = v426.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v433) >= 0xFF) {
                    v170 = v426;
                } else {
                    v172 = v433 + 1;
                }
                v438 = v172;
                v427.m256i_i32[0] = v451;
                v427.m256i_i64[0] = v426;
                if (((int)v170) == 0) {
                    break;
                }
                if (v129 == 0) {
                    // goto LABEL_415;
                }
                v129[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v425 = v147 + 16;
                v175 = v147 + 16;
                v426 = __PAIR64__((int)(v425 >>> 32), v437);
                if ((v147 + 16) < ((int)v437)) {
                    v426 = v175;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v131 == 0) {
                        // goto LABEL_415;
                    }
                    v425 = v131.charAt(v426);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v198 = v451 + 1;
                    v139 = v438 + 1;
                    v142 = v451 + 1;
                    if (((int)v438) == 255) {
                    }
                    // goto LABEL_136;
                }
                if (((int)(NativeSupport.raw(82036, v461))) != 0) {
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
                    v186 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v461 = v186.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v188 = NewGlobalRef(v461);
                    v176 = sub_46EF4360ED20(a1, 82036, v188);
                }
                v425 = sub_46EF4360F510(a1, v176);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_187:
                v431 = v438;
                v192 = (-1) + 1;
                v426 = v192;
                v193 = (int)(((int)(v426 >>> 32)) >>> 32);
                v427.m256i_i32[2] = 16;
                v193 = 16 + v192;
                v427.m256i_i64[0] = v193;
                if (v176 == 0) {
                    // goto LABEL_415;
                }
                v425 = v176.substring(v426);
                v152 = v451 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v431 == 0) {
                // goto LABEL_415;
            }
            v431[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v425 = v147 + 16;
            v177 = v147 + 16;
            v426 = __PAIR64__((int)(v425 >>> 32), v437);
            if ((v147 + 16) < ((int)v437)) {
                v426 = v177;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v425 == 0) {
                    // goto LABEL_415;
                }
                v425 = v425.charAt(v426);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v438) == 255) {
                } else {
                    v185 = v438 + 1;
                }
                // goto LABEL_187;
            }
            Gs.b = v431;
            v205 = new ConcurrentHashMap();
            if (v205 != 0) {
                if (v205 == 0) {
                    // goto LABEL_415;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Gs.class == 0) {
                    // goto LABEL_4;
                }
                if (Gs.c == 0) {
                    // goto LABEL_4;
                }
                Gs.c = v205;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v212 = new HashMap();
                if (v212 == 0) {
                    // goto LABEL_4;
                }
                v427.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v212 == 0) {
                    // goto LABEL_415;
                }
                super.<init>(v427);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Gs.class == 0) {
                    // goto LABEL_4;
                }
                if (Gs.g == 0) {
                    // goto LABEL_4;
                }
                Gs.g = v212;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(82038, v459))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v218 = NativeSupport.newString(stack);
                    v459 = v218.intern();
                    v220 = NewGlobalRef(v459);
                    v217 = sub_46EF4360ED20(a1, 82038, v220);
                    // goto LABEL_223;
                    // goto LABEL_4;
                }
                // label LABEL_223:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v425 = Cipher.getInstance(v217);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v426 = (int)(((int)(v425 >>> 32)) >>> 32);
                v426 = 2;
                if (((int)(NativeSupport.raw(82039, v458))) == 0) {
                    __rdtsc();
                    v226 = NativeSupport.newString(&4522052);
                    v458 = v226.intern();
                    v228 = NewGlobalRef(v458);
                    v225 = sub_46EF4360ED20(a1, 82039, v228);
                    // goto LABEL_232;
                    // goto LABEL_4;
                }
                // label LABEL_232:
                v427.m256i_i64[0] = v225;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v427.m256i_i64[0] = SecretKeyFactory.getInstance(v427);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v427.m256i_i32[2] = 8;
                v232 = new byte[8];
                v427.m256i_i64[1] = v232;
                if (v232 == 0) {
                    // goto LABEL_4;
                }
                v427.m256i_i64[2] = v232;
                v427.m256i_i32[6] = 0;
                v428 = __PAIR64__((int)(v56 >>> 32), v436);
                if ((v427.m256i_i32[6] < v232.length) && (v427.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v232, v427.m256i_u32[6], 1, v428);
                    do {
                        v427.m256i_i64[2] = v427.m256i_i64[1];
                        v432 = 1;
                        v427.m256i_i32[6] = 1;
                        v244 = ((long)(v14 << 8)) >> 56;
                        v428 = (int)(((int)(v244 >>> 32)) >>> 32);
                        v428 = (byte)v244;
                        if (v427.m256i_i64[1] == 0) {
                            // goto LABEL_415;
                        }
                        v247 = v427.m256i_i64[1].length;
                        if ((v427.m256i_i32[6] >= v247) || (v427.m256i_i32[6] < 0)) {
                            // goto LABEL_403;
                        }
                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v428);
                        if (v438 >= 0xFF) {
                            v530 = *v427.m256i_i8;
                            *v427.m256i_i8 = v530;
                        } else {
                            v248 = v438 + 1;
                        }
                        v236 = v432 + 1;
                        v427.m256i_i32[4] = v432 + 1;
                        v427.m256i_i32[6] = 8;
                        v235 = 8 + 8;
                        v432 = v248;
                    } while (v235 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v427.m256i_i64[2] = new DESKeySpec();
                    if (v427.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v427.m256i_u64[2]) = *(v427.m256i_u64[1]);
                    v427.m256i_i64[1] = v427.m256i_i64[3];
                    v427.m256i_i64[2] = v427.m256i_i64[3];
                    v427.m256i_i64[3] = v427.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v427.m256i_i64[2] != 0) {
                        super.<init>(v427.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v427.m256i_i64[0] != 0) {
                            v427.m256i_i64[0] = v427.m256i_i64[0].generateSecret(v427.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v258 = new IvParameterSpec();
                            v427.m256i_i64[1] = v258;
                            if (v258 == 0) {
                                // goto LABEL_4;
                            }
                            v427.m256i_i64[2] = v258;
                            v427.m256i_i32[6] = 8;
                            v427.m256i_i64[3] = new byte[8];
                            if (v427.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v427.m256i_i64[2] != 0) {
                                super.<init>(v427.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v425 != 0) {
                                    v425.init(v426);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v425 = 5;
                                    v263 = new long[5];
                                    if (v263 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v425 = 0;
                                    if (((int)(NativeSupport.raw(82040, v457))) != 0) {
                                        // goto LABEL_273;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v266 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v457 = v266.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v268 = NewGlobalRef(v457);
                                    v265 = sub_46EF4360ED20(a1, 82040, v268);
                                    // label LABEL_273:
                                    v425 = sub_46EF4360F510(a1, v265);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v426 = 0;
                                    v427.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_276:
                                    v434 = v425;
                                    v432 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v265 != 0) {
                                        v425 = v265.substring(v426);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(82041, v456))) != 0) {
                                            // goto LABEL_284;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v281 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v456 = v281.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v283 = NewGlobalRef(v456);
                                        v280 = sub_46EF4360ED20(a1, 82041, v283);
                                        // label LABEL_284:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v425 != 0) {
                                            v425 = v425.getBytes(v280);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v426 = 0;
                                            v427.m256i_i64[0] = v425;
                                            v427.m256i_i32[2] = 0;
                                            if (v425 != 0) {
                                                if ((v427.m256i_i32[2] < v425.length) && (v427.m256i_i32[2] >= 0)) {
                                                    v287 = GetPrimitiveArrayCritical(v425, 0);
                                                    v427.m256i_i32[0] = *(v287 + v427.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v425, v287, 2);
                                                    v427.m256i_i64[0] = ((long)v427.m256i_u32[0]) << 56;
                                                    v427.m256i_i64[1] = v425;
                                                    v427.m256i_i32[4] = 1;
                                                    if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                        v289 = GetPrimitiveArrayCritical(v425, 0);
                                                        v427.m256i_i32[2] = *(v289 + v427.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v425, v289, 2);
                                                        v427.m256i_i64[2] = 2;
                                                        v427.m256i_i64[0] = ((long)v427.m256i_u8[8]) << 48;
                                                        v427.m256i_i64[1] = v425;
                                                        if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                            v291 = GetPrimitiveArrayCritical(v425, 0);
                                                            v427.m256i_i32[2] = *(v291 + v427.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v425, v291, 2);
                                                            v427.m256i_i64[2] = 3;
                                                            v427.m256i_i64[0] = ((long)v427.m256i_u8[8]) << 40;
                                                            v427.m256i_i64[1] = v425;
                                                            if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                                v293 = GetPrimitiveArrayCritical(v425, 0);
                                                                v427.m256i_i32[2] = *(v293 + v427.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v425, v293, 2);
                                                                v427.m256i_i64[2] = 4;
                                                                v427.m256i_i64[0] = ((long)v427.m256i_u8[8]) << 32;
                                                                v427.m256i_i64[1] = v425;
                                                                if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                                    v295 = GetPrimitiveArrayCritical(v425, 0);
                                                                    v427.m256i_i32[2] = *(v295 + v427.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v425, v295, 2);
                                                                    v427.m256i_i64[2] = 5;
                                                                    v427.m256i_i64[0] = (int)(v427.m256i_i32[2] << 24);
                                                                    v427.m256i_i64[1] = v425;
                                                                    if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                                        v297 = GetPrimitiveArrayCritical(v425, 0);
                                                                        v427.m256i_i32[2] = *(v297 + v427.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v425, v297, 2);
                                                                        v427.m256i_i64[2] = 6;
                                                                        v427.m256i_i64[0] = v427.m256i_u8[8] << 16;
                                                                        v427.m256i_i64[1] = v425;
                                                                        if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                                            v299 = GetPrimitiveArrayCritical(v425, 0);
                                                                            v427.m256i_i32[2] = *(v299 + v427.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v425, v299, 2);
                                                                            v427.m256i_i64[2] = 7;
                                                                            v427.m256i_i64[0] = (int)(v427.m256i_i16[4] << 8);
                                                                            v427.m256i_i64[1] = v425;
                                                                            if ((v427.m256i_i32[4] < v425.length) && (v427.m256i_i32[4] >= 0)) {
                                                                                v301 = GetPrimitiveArrayCritical(v425, 0);
                                                                                v427.m256i_i32[2] = *(v301 + v427.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v425, v301, 2);
                                                                                v427.m256i_i64[0] = v427.m256i_u8[8];
                                                                                v427.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v427.m256i_u64[1]) = *v427.m256i_i8;
                                                                                v427.m256i_i64[0] = v427.m256i_i64[2];
                                                                                v427.m256i_i32[2] = 8;
                                                                                v303 = new byte[8];
                                                                                v427.m256i_i64[1] = v303;
                                                                                if (v303 != 0) {
                                                                                    v452 = 0 + 1;
                                                                                    while (1) {
                                                                                        v436 = v432;
                                                                                        v434 = v434;
                                                                                        v427.m256i_i64[2] = v303;
                                                                                        v427.m256i_i32[6] = 0;
                                                                                        v428 = (int)(SHIBYTE(v427.m256i_i64[1]));
                                                                                        if (v427.m256i_i32[6] >= v303.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v303, v427.m256i_u32[6], 1, v428);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 1;
                                                                                        v428 = (int)(SBYTE6(v427.m256i_i64[1]));
                                                                                        v319 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v319) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v428);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 2;
                                                                                        v428 = (int)(SBYTE5(v427.m256i_i64[1]));
                                                                                        v321 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v321) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v428);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 3;
                                                                                        v323 = (int)(v427.m256i_i64[1] >>> 32);
                                                                                        v323 = SBYTE4(v427.m256i_i64[1]);
                                                                                        v324 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v324) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v323);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 4;
                                                                                        v326 = v427.m256i_i64[1] >> 24;
                                                                                        v326 = SBYTE3(v427.m256i_i64[1]);
                                                                                        v327 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v327) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v326);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 5;
                                                                                        v329 = v427.m256i_i64[1] >> 16;
                                                                                        v329 = SBYTE2(v427.m256i_i64[1]);
                                                                                        v330 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v330) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v329);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 6;
                                                                                        v332 = v427.m256i_i64[1] >> 8;
                                                                                        v332 = SBYTE1(v427.m256i_i64[1]);
                                                                                        v333 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v333) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v332);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 7;
                                                                                        v428 = (int)(((int)(v427.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v428 = (byte)v427.m256i_i64[1];
                                                                                        v335 = v427.m256i_i64[1].length;
                                                                                        if ((v427.m256i_i32[6] >= v335) || (v427.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v427.m256i_i64[1], v427.m256i_u32[6], 1, v428);
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v427.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v427.m256i_i64[1] = v427.m256i_i64[1].doFinal(v427.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v427.m256i_i32[4] = 0;
                                                                                        if (v427.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v339 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[4] >= v339) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v340 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[2] = *(v340 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v340, 2);
                                                                                        v427.m256i_i64[1] = ((long)v427.m256i_u32[2]) << 56;
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v427.m256i_i32[6] = 1;
                                                                                        v341 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v341) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v342 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v342 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v342, 2);
                                                                                        v427.m256i_i64[3] = 2;
                                                                                        v427.m256i_i64[1] = ((long)v427.m256i_u8[16]) << 48;
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v343 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v343) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v344 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v344 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v344, 2);
                                                                                        v427.m256i_i64[3] = 3;
                                                                                        v427.m256i_i64[1] = ((long)v427.m256i_u8[16]) << 40;
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v345 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v345) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v346 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v346 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v346, 2);
                                                                                        v427.m256i_i64[3] = 4;
                                                                                        v427.m256i_i64[1] = ((long)v427.m256i_u8[16]) << 32;
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v347 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v347) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v348 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v348 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v348, 2);
                                                                                        v427.m256i_i64[3] = 5;
                                                                                        v427.m256i_i64[1] = (int)(v427.m256i_i32[4] << 24);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v349 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v349) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v350 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v350 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v350, 2);
                                                                                        v427.m256i_i64[3] = 6;
                                                                                        v427.m256i_i64[1] = v427.m256i_u8[16] << 16;
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v351 = v427.m256i_i64[1].length;
                                                                                        if (v427.m256i_i32[6] >= v351) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v352 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v352 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v352, 2);
                                                                                        v427.m256i_i64[3] = 7;
                                                                                        v427.m256i_i64[1] = (int)(v427.m256i_i16[8] << 8);
                                                                                        v427.m256i_i64[2] = v427.m256i_i64[1];
                                                                                        v353 = v427.m256i_i64[1].length;
                                                                                        if ((v427.m256i_i32[6] >= v353) || (v427.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v354 = GetPrimitiveArrayCritical(v427.m256i_i64[1], 0);
                                                                                        v427.m256i_i32[4] = *(v354 + v427.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v427.m256i_i64[1], v354, 2);
                                                                                        v427.m256i_i64[3] = 255;
                                                                                        v427.m256i_i64[1] = v427.m256i_u8[16];
                                                                                        *(v427.m256i_u64[1]) = *v427.m256i_i8;
                                                                                        v427.m256i_i64[0] = v427.m256i_i64[2];
                                                                                        if (v432 >= 0xFF) {
                                                                                        } else {
                                                                                            v355 = v432 + 1;
                                                                                        }
                                                                                        if (v427.m256i_i32[2] != 0) {
                                                                                            if (v263 == 0) {
                                                                                                // goto LABEL_415;
                                                                                            }
                                                                                            if ((((int)v426) >= v263.length) || (((int)v426) < 0)) {
                                                                                                // goto LABEL_403;
                                                                                            }
                                                                                            SetLongArrayRegion(v263, (int)v426, 1, v427.m256i_i64[0]);
                                                                                            v425 = v436;
                                                                                            v426 = v434;
                                                                                            if (((int)v436) < ((int)v434)) {
                                                                                                if (v355 == 255) {
                                                                                                } else {
                                                                                                    v403 = v355 + 1;
                                                                                                }
                                                                                                v433 = v403;
                                                                                                v426 = v436;
                                                                                                v407 = v436 + 8;
                                                                                                v427.m256i_i32[0] = v436 + 8;
                                                                                                // goto LABEL_276;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(82042, v455))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v372 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v455 = v372.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v374 = NewGlobalRef(v455);
                                                                                                v269 = sub_46EF4360ED20(a1, 82042, v374);
                                                                                            }
                                                                                            v425 = sub_46EF4360F510(a1, v269);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v425 == 0) {
                                                                                                // goto LABEL_415;
                                                                                            }
                                                                                            if ((((int)v269) >= v425.length) || (((int)v269) < 0)) {
                                                                                                // goto LABEL_403;
                                                                                            }
                                                                                            SetLongArrayRegion(v263, (int)v269, 1, v427.m256i_i64[0]);
                                                                                            v425 = v436;
                                                                                            v426 = v434;
                                                                                            if (((int)v436) >= ((int)v434)) {
                                                                                                Gs.e = v263;
                                                                                                v416 = new ConcurrentHashMap();
                                                                                                if (v416 != 0) {
                                                                                                    if (v416 == 0) {
                                                                                                        // goto LABEL_415;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    Gs.f = v416;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v355 == 255) {
                                                                                                // goto LABEL_367;
                                                                                            }
                                                                                            ++v355;
                                                                                        }
                                                                                        // label LABEL_367:
                                                                                        v437 = 0;
                                                                                        v434 = v434;
                                                                                        v426 = v436;
                                                                                        v438 = v436 + 8;
                                                                                        v427.m256i_i32[0] = v436 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v269 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v425 = v269.substring(v426);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(82043, v454))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v377 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v454 = v377.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v379 = NewGlobalRef(v454);
                                                                                            v376 = sub_46EF4360ED20(a1, 82043, v379);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v425 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v425 = v425.getBytes(v376);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v426 = v452;
                                                                                        v427.m256i_i64[0] = v425;
                                                                                        v427.m256i_i32[2] = 0;
                                                                                        if (v425 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        if (v427.m256i_i32[2] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v382 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[0] = *(v382 + v427.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v382, 2);
                                                                                        v427.m256i_i64[0] = ((long)v427.m256i_u32[0]) << 56;
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        v427.m256i_i32[4] = 1;
                                                                                        if (v427.m256i_i32[4] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v384 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v384 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v384, 2);
                                                                                        v427.m256i_i64[2] = 2;
                                                                                        v427.m256i_i64[0] = ((long)v427.m256i_u8[8]) << 48;
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        if (v427.m256i_i32[4] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v386 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v386 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v386, 2);
                                                                                        v427.m256i_i64[2] = 3;
                                                                                        v427.m256i_i64[0] = ((long)v427.m256i_u8[8]) << 40;
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        if (v427.m256i_i32[4] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v388 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v388 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v388, 2);
                                                                                        v427.m256i_i64[2] = 4;
                                                                                        v427.m256i_i64[0] = ((long)v427.m256i_u8[8]) << 32;
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        if (v427.m256i_i32[4] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v390 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v390 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v390, 2);
                                                                                        v427.m256i_i64[2] = 5;
                                                                                        v427.m256i_i64[0] = (int)(v427.m256i_i32[2] << 24);
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        if (v427.m256i_i32[4] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v392 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v392 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v392, 2);
                                                                                        v427.m256i_i64[2] = 6;
                                                                                        v427.m256i_i64[0] = v427.m256i_u8[8] << 16;
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        if (v427.m256i_i32[4] >= v425.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v427.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v394 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v394 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v394, 2);
                                                                                        v427.m256i_i64[2] = 7;
                                                                                        v427.m256i_i64[0] = (int)(v427.m256i_i16[4] << 8);
                                                                                        v427.m256i_i64[1] = v425;
                                                                                        if ((v427.m256i_i32[4] >= v425.length) || (v427.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v396 = GetPrimitiveArrayCritical(v425, 0);
                                                                                        v427.m256i_i32[2] = *(v396 + v427.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v425, v396, 2);
                                                                                        *v427.m256i_i8 = v427.m256i_u8[8] | ((int)v427.m256i_u64[0]);
                                                                                        *(v427.m256i_u64[1]) = *v427.m256i_i8;
                                                                                        v427.m256i_i64[0] = v427.m256i_i64[2];
                                                                                        v427.m256i_i32[2] = 8;
                                                                                        v427.m256i_i64[1] = new byte[8];
                                                                                        v452 = v452 + 1;
                                                                                        if (v427.m256i_i64[1] == 0) {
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
                                                // goto LABEL_403;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_415:
                    // label LABEL_416:
                    // goto LABEL_4;
                }
                // label LABEL_403:
                // goto LABEL_416;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
