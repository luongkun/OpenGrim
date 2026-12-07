package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xs  (readable: AttributeSwap)
// module: Attribute Swap
public class xs extends xC {

     bZ h; // La/bZ;
     ri v; // La/ri;
     ri w; // La/ri;
     bN A; // La/bN;
     bD I; // La/bD;
     bJ l; // La/bJ;
     NJ c; // La/NJ;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] d; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public xs() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42bb46c0  (()V)
    // lift confidence: medium
    public void W() {
        super.W();
        if (self.c != 0) {
            self.c.a();
            return;
        }
        // goto LABEL_12;
    }

    // native EA: 0x46ef42bb4910  ((La/Y4;)V)
    // lift confidence: low
    public void O(Y4 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v68;
            double v69;
            long v71;
            double v72;
            long v74;
            long v76;
            long v83;
            long v91;
            long v99;
            long v101;
            long v107;
            long v109;
            long v110;
            long v111;
            long v113;
            long v114;
            long v116;
            long v118;
            long v123;
            long v124;
            long v128;
            long v130;
            long v132;
            long v139;
            long v144;
            long v153;
            long v155;
            long v161;
            long v165;
            long v172;
            long v174;
            long v180;
            long v182;
            long v188;
            long v191;
            long v193;
            long v199;
            long v200;
            long v203;
            long v208;
            long v209;
            long v213;
            long v215;
            long v217;
            long v219;
            long v226;
            long v232;
            long v238;
            long v241;
            long v243;
            long v249;
            long v250;
            long v252;
            long v256;
            long v258;
            long v265;
            long v270;
            long v279;
            long v281;
            long v289;
            long v291;
            long v298;
            long v306;
            long v309;
            long v318;
            long v320;
            long v326;
            long v328;
            long v330;
            long v336;
            long v341;
            long v347;
            long v351;
            long v353;
            long v359;
            long v361;
            long v366;
            long v367;
            long v371;
            double v373;
            long v380;
            long v382;
            long v388;
            long v396;
            long v404;
            long v406;
            long v410;
            long v411;
            long v413;
            long v415;
            long v418;
            long v420;
            long v421;
            long v424;
            long v428;
            long v430;
            long v436;
            long v437;
            long v442;
            long v444;
            long v447;
            long v449;
            long v455;
            byte v456;
            long v457;
            long v460;
            long v462;
            long v468;
            long v469;
            long v473;
            long v475;
            long v478;
            long v480;
            long v487;
            long v492;
            long v501;
            long v503;
            long v509;
            long v511;
            long v516;
            long v517;
            long v521;
            long v525;
            long v528;
            long v531;
            long v539;
            long v540;
            Object[] v541 = new Object[8];
            double v542;
            long v543;
            long v544;
            long v546;

        v7 = xs.a ^ 0x773D23338B44;
        v541 = 0x22D158748D2F;
        v541 = v7;
        if (((int)(NativeSupport.raw(3518, v539))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v74.findStatic();
            v91 = new Class[2];
            v91[0] = Long.TYPE;
            v91[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v74;
            v101[1] = "\u00fd";
            v101[2] = v99;
            v539 = InternalUtil.invokeMethodHandle();
            v539 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 3518, v107);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v540 = v19.intValue();
        v543 = v540;
        if (((int)(NativeSupport.raw(3519, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v109 = Object.lookup();
            // goto LABEL_101;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v165 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v165, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v165, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_101;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            // goto LABEL_101;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v174 = env;
            if (self.findStatic == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, aBxes);
            v109.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (Boolean.class == 0) {
                // goto LABEL_101;
            }
            v180 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_331;
            }
            v544 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v182 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v182, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_101;
            }
            v180 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_331;
            }
            v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v182[1] = v188;
            v182[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            v191 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v193 = NativeSupport.raw(a1, 3, Object.class, 0, v182, v172);
            v193[0] = v109;
            v193[1] = "\u00aa";
            v193[2] = v191;
            if (InternalUtil.class == 0) {
                // goto LABEL_101;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_101;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_101;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v199 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 3519, v199);
        }
        v22 = env;
        if (Object.class == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v23 = NativeSupport.raw(a1, 3, Object.class, 0);
        v23[0] = self;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v30 = Long.valueOf();
        v23[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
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
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // label LABEL_105:
        v114 = NativeSupport.exceptionOccurred();
        // label LABEL_107:
        v116 = env;
        if (Pl.class == 0) {
            // goto LABEL_267;
        }
        if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
            // goto LABEL_268;
        }
        // label LABEL_109:
        if (((int)(NativeSupport.raw(3522, v539))) != 0) {
            // label LABEL_110:
            v118 = new Object[3];
            v118[0] = v114;
            v123 = Long.valueOf();
            v118[1] = v123;
            v124 = Long.valueOf();
            v118[2] = v124;
            v128 = InternalUtil.invokeSpread();
            if (v128 == 0) {
                // goto LABEL_352;
            }
            // label LABEL_120:
            Throw();
            return;
        }
        v130 = Object.lookup();
        return;
        v132 = new Class[3];
        v132[0] = MethodHandles.Lookup.class;
        v132[1] = String.class;
        v132[2] = MethodType.class;
        v139 = MethodType.methodType();
        return;
        v130.findStatic();
        return;
        v144 = new Class[3];
        v144[0] = Object.class;
        v144[1] = Long.TYPE;
        v144[2] = Long.TYPE;
        v153 = MethodType.methodType();
        v155 = new Object[3];
        v155[0] = v130;
        v155[1] = "\u00fd";
        v155[2] = v153;
        v539 = InternalUtil.invokeMethodHandle();
        v539 = InternalUtil.spreadOf();
        v161 = NewGlobalRef(v539);
        // label LABEL_149:
        v539 = sub_46EF4360ED20(a1, 3522, v161);
        // goto LABEL_110;
        v540 = (int)(v34.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)v540) == 0) {
            // label LABEL_176:
            v72 = 0.0;
            // goto LABEL_177;
        }
        if (((int)(NativeSupport.raw(3520, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v217 = Object.lookup();
            // goto LABEL_101;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v219, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_101;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (xs.class == 0) {
                // goto LABEL_101;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v174 = env;
            if (self.findStatic == 0) {
                // goto LABEL_330;
            }
            v525 = NativeSupport.raw(a1, aBxes);
            v544 = v217.findStatic();
            // goto LABEL_101;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v232 = NativeSupport.raw(a1, 2, Class.class, 0, v525, v226, MethodHandles.Lookup.class, v539);
            if (Long.class == 0) {
                // goto LABEL_101;
            }
            v180 = env;
            v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v232[0] = v238;
            v232[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v232);
            v243[0] = v217;
            v243[1] = "\u00fd";
            v243[2] = v241;
            if (InternalUtil.class == 0) {
                // goto LABEL_101;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_101;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_101;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v249 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 3520, v249);
            // goto LABEL_33;
            // label LABEL_331:
            v110 = NativeSupport.raw(a1);
            // label LABEL_102:
            v113 = env;
            if (Pl.class == 0) {
                // goto LABEL_491;
            }
            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                // label LABEL_268:
                Throw(v110);
                return;
            }
            // goto LABEL_109;
        }
        // label LABEL_33:
        v37 = env;
        if (Object.class == 0) {
            // label LABEL_329:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_101;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_101;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(3521, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_101;
            }
            if (lookup == 0) {
                // goto LABEL_101;
            }
            v328 = Object.lookup();
            // goto LABEL_101;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v330 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v330, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v330, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_101;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            // goto LABEL_101;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            v174 = env;
            v528 = NativeSupport.raw(a1, aBxes);
            v546 = v328.findStatic();
            // goto LABEL_101;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v341 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v336, MethodHandles.Lookup.class);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v341, 0, Object.class);
            v180 = env;
            v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v341[1] = v347;
            v341[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            v351 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v353 = NativeSupport.raw(a1, 3, Object.class, 0, v341);
            v353[0] = v328;
            v353[1] = "\u00aa";
            v353[2] = v351;
            if (InternalUtil.class == 0) {
                // goto LABEL_101;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_101;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_101;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            v359 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 3521, v359);
            // goto LABEL_45;
            // goto LABEL_331;
            // label LABEL_101:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
            // label LABEL_330:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        // label LABEL_45:
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        v51 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v51[0] = v49;
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_101;
        }
        v57 = Long.valueOf();
        v51[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v58 = Long.valueOf();
        v51[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_101;
        }
        v62 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (v62 == 0) {
            // goto LABEL_176;
        }
        v541 = xs.a ^ 0x55EC7B47066B;
        if (Object.class == 0) {
            // goto LABEL_384;
        }
        v541 = new Object[(int)1];
        if (v541 == 0) {
            // goto LABEL_384;
        }
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        if (Long.class == 0) {
            // goto LABEL_384;
        }
        v68 = env;
        if (Long.valueOf == 0) {
            v411 = NativeSupport.raw(a1);
            // goto LABEL_385;
        }
        v541 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        v69 = 1.7241085389547988e-75;
        v541[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (xs.class == 0) {
            // goto LABEL_384;
        }
        if (self.a == 0) {
            // goto LABEL_384;
        }
        if (self == 0) {
            v413 = env;
            if (NullPointerException.class == 0) {
                v411 = NativeSupport.raw(a1);
                // label LABEL_385:
                v415 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v411, Pl.class)) == 0) {
                        v456 = v411 instanceof Pl;
                        // label LABEL_449:
                        if (v456 == 0) {
                            // goto LABEL_268;
                        }
                        // goto LABEL_451;
                    }
                    if (((int)(NativeSupport.raw(3523, v539))) != 0) {
                        // label LABEL_429:
                        v420 = env;
                        v462 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v462[0] = v411;
                        v468 = Long.valueOf();
                        v462[1] = v468;
                        v469 = Long.valueOf();
                        v462[2] = v469;
                        v473 = InternalUtil.invokeSpread();
                        if (v473 != 0) {
                            Throw();
                        } else {
                            v475 = env;
                            if (NullPointerException.class == 0) {
                                v457 = NativeSupport.raw(a1);
                                // goto LABEL_447;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_445;
                        // goto LABEL_442;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_445;
                    }
                    if (lookup == 0) {
                        // goto LABEL_445;
                    }
                    v418 = Object.lookup();
                    // goto LABEL_445;
                    v420 = env;
                    if (Class.class == 0) {
                        // goto LABEL_442;
                    }
                    v421 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v420 = env;
                    // label LABEL_442:
                    v457 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                    NativeSupport.raw(a1, v421, 2, v424);
                    if (methodType == 0) {
                        // goto LABEL_445;
                    }
                    v428 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_445;
                    }
                    // goto LABEL_445;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_445;
                    }
                    v430 = env;
                    if (self.findStatic == 0) {
                        v457 = NativeSupport.raw(a1);
                        // label LABEL_447:
                        v113 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_491;
                        }
                        v456 = NativeSupport.raw(a1, v457, Pl.class);
                        // goto LABEL_449;
                    }
                    v531 = NativeSupport.raw(a1, aBxes);
                    v418.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_445:
                        v457 = NativeSupport.exceptionOccurred();
                        // goto LABEL_447;
                    }
                    v436 = env;
                    v437 = NativeSupport.raw(a1, 3, Class.class, 0, v531, v428, MethodHandles.Lookup.class);
                    v436 = env;
                    NativeSupport.raw(a1, v437, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_415;
                    }
                    v442 = env;
                    if (Long.TYPE == 0) {
                        v455 = NativeSupport.raw(a1);
                        // goto LABEL_425;
                    }
                    v444 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v437[1] = v444;
                    v437[2] = Long.TYPE;
                    // label LABEL_415:
                    // label LABEL_425:
                    if ((v455 instanceof Pl) == 0) {
                        Throw(v455);
                        return;
                    }
                    // label LABEL_451:
                    if (((int)(NativeSupport.raw(3524, v539))) == 0) {
                        v478 = Object.lookup();
                        return;
                        v480 = new Class[3];
                        v480[0] = MethodHandles.Lookup.class;
                        v480[1] = String.class;
                        v480[2] = MethodType.class;
                        v487 = MethodType.methodType();
                        return;
                        v478.findStatic();
                        return;
                        v492 = new Class[3];
                        v492[0] = Object.class;
                        v492[1] = Long.TYPE;
                        v492[2] = Long.TYPE;
                        v501 = MethodType.methodType();
                        v503 = new Object[3];
                        v503[0] = v478;
                        v503[1] = "\u00fd";
                        v503[2] = v501;
                        v539 = InternalUtil.invokeMethodHandle();
                        v539 = InternalUtil.spreadOf();
                        v509 = NewGlobalRef(v539);
                        v539 = sub_46EF4360ED20(a1, 3524, v509);
                    }
                    v511 = new Object[3];
                    v511[0] = v455;
                    v516 = Long.valueOf();
                    v511[1] = v516;
                    v517 = Long.valueOf();
                    v511[2] = v517;
                    v521 = InternalUtil.invokeSpread();
                    if (v521 == 0) {
                        // label LABEL_494:
                        return;
                    }
                    // goto LABEL_120;
                    v436 = env;
                    v449 = NativeSupport.raw(a1, 3, Object.class, 0, v437);
                    v449[0] = v418;
                    v449[1] = "\u00fd";
                    v449[2] = v447;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_415;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_415;
                    }
                    v539 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_415;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_415;
                    }
                    v539 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_415;
                    }
                    v460 = NewGlobalRef(v539);
                    v539 = sub_46EF4360ED20(a1, 3523, v460);
                    // goto LABEL_429;
                    v455 = NativeSupport.raw(a1);
                    // goto LABEL_425;
                    v111 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_268;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_384:
            v411 = NativeSupport.exceptionOccurred();
            // goto LABEL_385;
        }
        v540 = v521.a(1.979082925982144e-75);
        if (NativeSupport.hasException()) {
            // goto LABEL_384;
        }
        if (((int)v543) == 0) {
            v71 = ((int)v540) >= 0;
        }
        // label LABEL_177:
        if (self == 0) {
            v252 = env;
            if (NullPointerException.class == 0) {
                v250 = NativeSupport.raw(a1);
                // label LABEL_236:
                v116 = env;
                if ((NativeSupport.raw(a1, v250, Pl.class)) != 0) {
                    // label LABEL_238:
                    if (((int)(NativeSupport.raw(3525, v539))) != 0) {
                        // goto LABEL_110;
                    }
                    v256 = Object.lookup();
                    return;
                    v258 = new Class[3];
                    v258[0] = MethodHandles.Lookup.class;
                    v258[1] = String.class;
                    v258[2] = MethodType.class;
                    v265 = MethodType.methodType();
                    return;
                    v256.findStatic();
                    return;
                    v270 = new Class[3];
                    v270[0] = Object.class;
                    v270[1] = Long.TYPE;
                    v270[2] = Long.TYPE;
                    v279 = MethodType.methodType();
                    v281 = new Object[3];
                    v281[0] = v256;
                    v281[1] = "\u00fd";
                    v281[2] = v279;
                    v539 = InternalUtil.invokeMethodHandle();
                    v539 = InternalUtil.spreadOf();
                    v161 = NewGlobalRef(v539);
                    // goto LABEL_149;
                }
                // goto LABEL_268;
                // label LABEL_267:
                NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_232:
                v111 = NativeSupport.exceptionOccurred();
                v113 = env;
                if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                    // goto LABEL_268;
                }
                // goto LABEL_238;
                // label LABEL_491:
                NativeSupport.raw(a1);
                // goto LABEL_268;
            }
        }
        v250 = NativeSupport.exceptionOccurred();
        // goto LABEL_236;
        v540 = NativeSupport.getField(v250, v200);
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (!v71) {
            v72 = 0.0;
        }
        v541 = self;
        v541 = v541.l;
        if (((int)(NativeSupport.raw(3526, v539))) == 0) {
            v289 = Object.lookup();
            return;
            v291 = new Class[3];
            v291[0] = MethodHandles.Lookup.class;
            v291[1] = String.class;
            v291[2] = MethodType.class;
            v298 = MethodType.methodType();
            return;
            v289.findStatic();
            v306 = new Class[3];
            v309 = env;
            NativeSupport.raw(a1, v306, 0, Object.class);
            v306[1] = Long.TYPE;
            v306[2] = Long.TYPE;
            v318 = MethodType.methodType();
            v320 = new Object[3];
            v320[0] = v289;
            v320[1] = "\u00aa";
            v320[2] = v318;
            v539 = InternalUtil.invokeMethodHandle();
            v539 = InternalUtil.spreadOf();
            v326 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 3526, v326);
        }
        v203 = new Object[3];
        v203[0] = v541;
        v208 = Long.valueOf();
        v203[1] = v208;
        v209 = Long.valueOf();
        v203[2] = v209;
        v213 = InternalUtil.invokeSpread();
        if (isnan(v213.doubleValue())) {
        } else {
            if ((v213.doubleValue()) >= 9.223372036854776e18) {
            } else {
                v215 = (long)(fmax(-9.223372036854776e18, v213.doubleValue()));
            }
        }
        v541 = v215;
        if (((int)(NativeSupport.raw(3532, v539))) == 0) {
            v380 = Object.lookup();
            return;
            v382 = new Class[3];
            v382[0] = MethodHandles.Lookup.class;
            v382[1] = String.class;
            v382[2] = MethodType.class;
            v388 = MethodType.methodType();
            return;
            v542 = COERCE_DOUBLE(v380.findStatic());
            v396 = new Class[2];
            v396[0] = Long.TYPE;
            v396[1] = Long.TYPE;
            v404 = MethodType.methodType();
            v406 = new Object[3];
            v406[0] = v380;
            v406[1] = "\u00fd";
            v406[2] = v404;
            v539 = InternalUtil.invokeMethodHandle();
            v539 = InternalUtil.spreadOf();
            v410 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 3532, v410);
        }
        v361 = new Object[2];
        v366 = Long.valueOf();
        v361[0] = v366;
        v367 = Long.valueOf();
        v361[1] = v367;
        v371 = InternalUtil.invokeSpread();
        v373 = v371.floatValue();
        if (v540 != 0) {
            v540.T(v72, Qh.U(v213.doubleValue(), v541));
            return;
        }
        // label LABEL_352:
        // goto LABEL_494;
    }

    // native EA: 0x46ef42bbacd0  ((La/JT;)V)
    // lift confidence: low
    public void q(JT arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v27;
            long v33;
            long v34;
            long v36;
            long v38;
            long v48;
            long v53;
            long v54;
            long v58;
            long v61;
            long v64;
            long v68;
            long v72;
            long v74;
            long v79;
            long v80;
            long v85;
            long v87;
            long v90;
            long v95;
            long v102;
            long v108;
            long v111;
            long v113;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v128;
            byte v130;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v151;
            long v152;
            long v158;
            long v162;
            long v167;
            long v169;
            long v170;
            long v174;
            long v178;
            long v180;
            long v186;
            long v188;
            long v191;
            long v195;
            long v197;
            long v203;
            long v204;
            long v209;
            long v211;
            long v214;
            long v215;
            long v217;
            long v219;
            long v224;
            long v225;
            long v229;
            long v230;
            long v233;
            long v235;
            long v242;
            long v247;
            long v256;
            long v258;
            long v264;
            long v267;
            long v269;
            long v276;
            long v282;
            long v288;
            long v291;
            long v293;
            long v299;
            long v301;
            long v303;
            long v309;
            long v313;
            long v319;
            long v331;
            long v337;
            long v342;
            long v344;
            long v346;
            long v354;
            long v360;
            long v366;
            long v370;
            long v376;
            long v378;
            long v380;
            long v387;
            long v395;
            long v405;
            long v407;
            long v411;
            long v414;
            long v425;
            long v426;
            long v427;
            long v429;
            long v430;
            long v431;

        v10 = xs.a ^ 0xFADCA201406;
        v427.m256i_i64[1] = 0x46BEBFCCFDC1;
        v427.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(3535, v425))) == 0) {
            v85 = Object.lookup();
            return;
            v87 = new Class[3];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v95 = MethodType.methodType();
            v85.findStatic();
            v102 = new Class[2];
            v108 = GetStaticObjectField(Long.class);
            v102[0] = v108;
            v102[1] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v85;
            v113[1] = "\u00fd";
            v113[2] = v111;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3535, v119);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v426 = v22.intValue();
        if (v426 != 0) {
            v427.m256i_i64[0] = 0xAF2B905D0B8EE673;
            v427.m256i_i64[1] = v10;
            if (((int)(NativeSupport.raw(3537, v425))) != 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v121 = Object.lookup();
            // goto LABEL_110;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_170;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v151 = env;
            if (String.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v152, 1, String.class);
            v151 = env;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            NativeSupport.raw(a1, v152, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v158 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (xs.class == 0) {
                // goto LABEL_110;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v162 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v121.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_110;
                }
                v167 = env;
                v430 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v151 = env;
                // label LABEL_170:
                v122 = NativeSupport.raw(a1);
                // goto LABEL_111;
                NativeSupport.raw(a1, v169, 0, v170);
                if (Long.class == 0) {
                    // goto LABEL_110;
                }
                v167 = env;
                v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v169[1] = v174;
                v169[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_110;
                }
                v178 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                v151 = env;
                v180 = NativeSupport.raw(a1, 3, Object.class, 0, v169, v158);
                v180[0] = v121;
                v180[1] = "\u00aa";
                v180[2] = v178;
                if (InternalUtil.class == 0) {
                    // goto LABEL_110;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_110;
                }
                v425 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_110;
                }
                v425 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                v186 = NewGlobalRef(v425);
                v425 = sub_46EF4360ED20(a1, 3537, v186);
                // label LABEL_19:
                v26 = env;
                if (Object.class == 0) {
                    v123 = NativeSupport.raw(a1);
                    v128 = env;
                    if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                        if ((v123 instanceof Pl) != 0) {
                            // label LABEL_194:
                            // label LABEL_195:
                            v427.m256i_i64[0] = 0xAF2EDDA0A77D860A;
                            v427.m256i_i64[1] = v10;
                            if (((int)(NativeSupport.raw(3541, v425))) == 0) {
                                v233 = Object.lookup();
                                return;
                                v235 = new Class[3];
                                v235[0] = MethodHandles.Lookup.class;
                                v235[1] = String.class;
                                v235[2] = MethodType.class;
                                v242 = MethodType.methodType();
                                return;
                                v233.findStatic();
                                return;
                                v247 = new Class[3];
                                v247[0] = Object.class;
                                v247[1] = Long.TYPE;
                                v247[2] = Long.TYPE;
                                v256 = MethodType.methodType();
                                v258 = new Object[3];
                                v258[0] = v233;
                                v258[1] = "\u00fd";
                                v258[2] = v256;
                                v425 = InternalUtil.invokeMethodHandle();
                                v425 = InternalUtil.spreadOf();
                                v264 = NewGlobalRef(v425);
                                v425 = sub_46EF4360ED20(a1, 3541, v264);
                            }
                            v219 = new Object[3];
                            v219[0] = v123;
                            v224 = Long.valueOf();
                            v219[1] = v224;
                            v225 = Long.valueOf();
                            v219[2] = v225;
                            v229 = InternalUtil.invokeSpread();
                            if (v229 == 0) {
                                // goto LABEL_238;
                            }
                            v230 = env;
                            // label LABEL_237:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_236:
                        v230 = env;
                        // goto LABEL_237;
                    }
                    // goto LABEL_122;
                    // label LABEL_140:
                    NativeSupport.raw(a1);
                    // goto LABEL_141;
                }
                v27 = NativeSupport.raw(a1, 3, Object.class, 0);
                v27[0] = v229;
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_115;
                }
                v33 = Long.valueOf();
                v27[1] = v33;
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                v34 = Long.valueOf();
                v27[2] = v34;
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                // label LABEL_115:
                v123 = NativeSupport.exceptionOccurred();
                v128 = env;
                if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                    v130 = v123 instanceof Pl;
                    // label LABEL_193:
                    if (v130 != 0) {
                        // goto LABEL_194;
                    }
                    // goto LABEL_236;
                }
                // goto LABEL_122;
                // goto LABEL_140;
                v38 = v36.method();
                v426 = (int)(v38.booleanValue());
                if (((int)v426) == 0) {
                    return;
                }
                // goto LABEL_34;
                // goto LABEL_110;
                // goto LABEL_115;
                // label LABEL_110:
                v122 = NativeSupport.exceptionOccurred();
                // goto LABEL_111;
                // goto LABEL_170;
                v122 = NativeSupport.raw(a1);
            } else {
                v122 = NativeSupport.raw(a1);
            }
            // label LABEL_111:
            v125 = env;
            if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
                if ((v122 instanceof Pl) == 0) {
                    // goto LABEL_119;
                }
                // goto LABEL_194;
            }
            // label LABEL_122:
            v427.m256i_i64[0] = 0xAF2EDDA0A77D860A;
            v427.m256i_i64[1] = v10;
            if (((int)(NativeSupport.raw(3539, v425))) != 0) {
                // goto LABEL_123;
            }
            // label LABEL_139:
            v149 = NativeSupport.exceptionOccurred();
            // label LABEL_191:
            v217 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            v130 = NativeSupport.raw(a1, v149, Pl.class);
            // goto LABEL_193;
            v134 = env;
            if (Class.class == 0) {
                // goto LABEL_190;
            }
            v188 = NativeSupport.raw(a1, 3, Class.class, 0);
            v134 = env;
            // label LABEL_190:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_191;
            NativeSupport.raw(a1, v188, 2, v191);
            if (methodType == 0) {
                // goto LABEL_139;
            }
            v195 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            v197 = env;
            if (self.findStatic == 0) {
                v149 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            v414 = NativeSupport.raw(a1, aBxes);
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            v203 = env;
            v204 = NativeSupport.raw(a1, 3, Class.class, 0, v414, v195);
            v203 = env;
            NativeSupport.raw(a1, v204, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_189;
            }
            v209 = env;
            if (Long.TYPE == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_283;
            }
            v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v204[1] = v211;
            v204[2] = Long.TYPE;
            // label LABEL_189:
            // label LABEL_283:
            if ((v215 instanceof Pl) == 0) {
                v230 = env;
                // goto LABEL_237;
            }
            // goto LABEL_195;
            v203 = env;
            v303 = NativeSupport.raw(a1, 3, Object.class, 0, v204);
            v303[0] = v148;
            v303[1] = "\u00fd";
            v303[2] = v214;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3539, v309);
            // label LABEL_123:
            v134 = env;
            v135 = NativeSupport.raw(a1, 3, Object.class, 0);
            v135[0] = v215;
            v141 = Long.valueOf();
            v135[1] = v141;
            v142 = Long.valueOf();
            v135[2] = v142;
            v146 = InternalUtil.invokeSpread();
            if (v146 != 0) {
                Throw();
            } else {
                v301 = env;
                if (NullPointerException.class == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_139;
            // goto LABEL_190;
            // goto LABEL_189;
            v215 = NativeSupport.raw(a1);
            // goto LABEL_283;
            NativeSupport.exceptionOccurred();
            // label LABEL_141:
            // goto LABEL_236;
        }
        // label LABEL_34:
        v427.m256i_i64[0] = xs.a ^ 0x55EC7B47066B;
        v427.m256i_i32[2] = 1;
        v427.m256i_i64[1] = new Object[v427.m256i_u32[2]];
        if (v427.m256i_i64[1] == 0) {
            return;
        }
        *(v427.m256i_u64[1]) = *v427.m256i_i8;
        v427.m256i_i64[0] = v427.m256i_i64[2];
        *(v427.m256i_u64[2]) = *(v427.m256i_u64[1]);
        v427.m256i_i64[1] = v427.m256i_i64[3];
        v427.m256i_i64[2] = Long.valueOf(v427.m256i_u64[2]);
        v427.m256i_i32[6] = 0;
        v427.m256i_i64[2] = v427.m256i_i64[3];
        v427.m256i_i64[3] = v427.m256i_i64[2];
        v427.m256i_i64[1][0] = /*value unresolved*/ null;
        if (v146 == 0) {
            // goto LABEL_238;
        }
        v426 = v146.a(v427);
        if (v426 == 0) {
            return;
        }
        if (((int)v426) < 0) {
            return;
        }
        v427.m256i_i64[0] = 0xAF346E612A9D3FC7;
        v427.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(3544, v425))) == 0) {
            v267 = Object.lookup();
            return;
            v269 = new Class[3];
            v269[0] = MethodHandles.Lookup.class;
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v276 = MethodType.methodType();
            v429 = v267.findStatic();
            return;
            v282 = new Class[2];
            v288 = GetStaticObjectField(Long.class);
            v282[0] = v288;
            v282[1] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v267;
            v293[1] = "\u00e4";
            v293[2] = v291;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3544, v299);
        }
        v48 = new Object[2];
        v53 = Long.valueOf();
        v48[0] = v53;
        v54 = Long.valueOf();
        v48[1] = v54;
        v58 = InternalUtil.invokeSpread();
        v427.m256i_i64[0] = v58;
        v61 = new C01();
        v427.m256i_i64[1] = v61;
        if (v61 == 0) {
            return;
        }
        v427.m256i_i64[2] = v61;
        v427.m256i_i32[6] = v426;
        if (v427.m256i_i64[2] == 0) {
            // label LABEL_238:
            return;
        }
        super.<init>(v427.m256i_u64[3]);
        v427.m256i_i64[2] = self;
        v427.m256i_i64[3] = xs.a ^ 0x491375ECE9C7;
        if (((int)(NativeSupport.raw(3545, v425))) == 0) {
            v313 = Object.lookup();
            v319 = new Class[1];
            v319[0] = Object.class;
            v429 = MethodType.methodType();
            v331 = new Class[2];
            v331[0] = Long.TYPE;
            v331[1] = C01.class;
            v337 = MethodType.methodType();
            v430 = MethodHandleNatives.linkMethodHandleConstant();
            v342 = new Class[1];
            v342[0] = C01.class;
            v344 = MethodType.methodType();
            return;
            v346 = new Class[6];
            v346[0] = MethodHandles.Lookup.class;
            v346[1] = String.class;
            v346[2] = MethodType.class;
            v346[3] = MethodType.class;
            v346[4] = MethodHandle.class;
            v346[5] = MethodType.class;
            v354 = MethodType.methodType();
            return;
            v313.findStatic();
            return;
            v360 = new Class[2];
            v360[0] = xs.class;
            v360[1] = Long.TYPE;
            v366 = MethodType.methodType();
            v370 = new Object[6];
            v370[0] = v313;
            v370[1] = "test";
            v370[2] = v366;
            v370[3] = v429;
            v370[4] = v430;
            v370[5] = v344;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v376 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3545, v376);
        }
        v64 = new Object[2];
        v64[0] = v427.m256i_i64[2];
        v68 = Long.valueOf();
        v64[1] = v68;
        v72 = InternalUtil.invokeSpread();
        v427.m256i_i64[2] = v72;
        v427.m256i_i64[3] = 0xAF2B3A492F93FA0F;
        if (((int)(NativeSupport.raw(3548, v425))) == 0) {
            v378 = Object.lookup();
            return;
            v380 = new Class[3];
            v380[0] = MethodHandles.Lookup.class;
            v380[1] = String.class;
            v380[2] = MethodType.class;
            v387 = MethodType.methodType();
            return;
            v431 = v378.findStatic();
            v395 = new Class[6];
            v395[0] = Object.class;
            v395[1] = Object.class;
            v395[2] = Object.class;
            v395[3] = Object.class;
            v395[4] = Long.TYPE;
            v395[5] = Long.TYPE;
            v405 = MethodType.methodType();
            v407 = new Object[3];
            v407[0] = v378;
            v407[1] = "\u00aa";
            v407[2] = v405;
            v425 = InternalUtil.invokeMethodHandle();
            v425 = InternalUtil.spreadOf();
            v411 = NewGlobalRef(v425);
            v425 = sub_46EF4360ED20(a1, 3548, v411);
        }
        v74 = new Object[6];
        v74[0] = arg0;
        v74[1] = v427.m256i_i64[0];
        v74[2] = v427.m256i_i64[1];
        v74[3] = v427.m256i_i64[2];
        v79 = Long.valueOf();
        v74[4] = v79;
        v80 = Long.valueOf();
        v74[5] = v80;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42bbf720  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int a(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v30;
            long v32;
            long v33;
            long v35;
            long v37;
            long v43;
            long v44;
            long v46;
            long v48;
            byte v50;
            long v52;
            long v57;
            long v58;
            long v62;
            long v65;
            long v70;
            long v71;
            long v75;
            long v77;
            long v83;
            long v88;
            long v97;
            long v99;
            long v103;
            long v106;
            long v111;
            long v112;
            long v119;
            long v121;
            long v127;
            long v132;
            long v141;
            long v143;
            long v149;
            long v152;
            long v157;
            long v158;
            long v162;
            long v164;
            int v168;
            byte v170;
            long v172;
            byte v174;
            int v177;
            long v181;
            long v183;
            long v190;
            long v199;
            long v206;
            long v208;
            long v214;
            long v216;
            long v220;
            long v224;
            long v228;
            int v230;
            long v232;
            long v234;
            long v235;
            long v242;
            long v244;
            long v248;
            long v253;
            long v254;
            long v259;
            long v262;
            long v264;
            long v270;
            long v272;
            long v276;
            long v282;
            long v283;
            long v288;
            long v290;
            long v292;
            long v299;
            long v307;
            long v308;
            long v314;
            long v317;
            long v319;
            long v325;
            long v328;
            long v334;
            long v335;
            long v339;
            byte v341;
            int v342;
            int v345;
            long v355;
            long v358;
            long v363;
            long v370;
            long v376;
            long v379;
            long v381;
            long v387;
            long v392;
            long v397;
            long v398;
            long v402;
            long v405;
            long v408;
            long v410;
            long v414;
            long v415;
            long v421;
            long v422;
            long v426;
            long v428;
            long v429;
            long v432;
            long v433;
            byte v437;
            long v439;
            long v441;
            long v442;
            long v448;
            long v452;
            long v457;
            long v459;
            long v464;
            long v468;
            long v470;
            long v476;
            long v478;
            long v480;
            long v487;
            long v495;
            long v498;
            long v507;
            long v509;
            long v515;
            long v517;
            long v520;
            long v524;
            long v526;
            long v531;
            long v532;
            long v537;
            long v539;
            long v543;
            long v544;
            long v546;
            long v548;
            long v554;
            long v555;
            long v559;
            long v562;
            long v564;
            long v571;
            long v576;
            long v579;
            long v587;
            long v589;
            long v595;
            long v597;
            long v599;
            long v601;
            long v608;
            long v614;
            long v620;
            long v622;
            long v628;
            long v630;
            long v636;
            long v640;
            long v643;
            long v648;
            long v652;
            long v655;
            long v664;
            long v666;
            long v670;
            long v671;
            long v677;
            long v679;
            long v686;
            long v690;
            long v699;
            long v701;
            long v707;
            long v709;
            long v714;
            long v715;
            long v725;
            long v731;
            long v742;
            long v743;
            long v744;
            long v745;
            long v751;
            long v778;
            long v779;

        if (arg0 == 0) {
            // goto LABEL_484;
        }
        if (arg0.length <= 0) {
            // goto LABEL_485;
        }
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_485;
        }
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (self.longValue == 0) {
            // goto LABEL_487;
        }
        if (arg0[0] == 0) {
            // label LABEL_484:
            // label LABEL_485:
            if (NullPointerException.class == 0) {
                // goto LABEL_487;
            }
            // goto LABEL_486;
        }
        v11 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (xs.class == 0) {
            // goto LABEL_487;
        }
        if (xs.a == 0) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (((int)(NativeSupport.raw(3546, v742))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v743 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v355 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v358 = env;
            NativeSupport.raw(a1, v355, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_487;
            }
            v355[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v355[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            if (self.findStatic == 0) {
                // goto LABEL_487;
            }
            v743.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Integer.class == 0) {
                // goto LABEL_487;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_487;
            }
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v370 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_487;
            }
            v376 = GetStaticObjectField(Long.class);
            v370[0] = v376;
            v370[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v379 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v381 = new Object[3];
            v381[0] = v743;
            v381[1] = "\u00fd";
            v381[2] = v379;
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v387 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3546, v387);
        }
        if (Object.class == 0) {
            // goto LABEL_487;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v23 = v11 ^ xs.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (Integer.class == 0) {
            // goto LABEL_487;
        }
        if (self.intValue == 0) {
            // goto LABEL_487;
        }
        v30 = v28.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (v30 == 0) {
            // goto LABEL_338;
        }
        if (self == 0) {
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
        }
        if (xs.class == 0) {
            // goto LABEL_364;
        }
        v32 = env;
        if (self.w == 0) {
            // label LABEL_363:
            v410 = NativeSupport.raw(a1);
            // goto LABEL_365;
        }
        v33 = NativeSupport.raw(a1, self, self.w);
        if (NativeSupport.hasException()) {
            // label LABEL_358:
            v405 = NativeSupport.exceptionOccurred();
            // goto LABEL_359;
        }
        if (((int)(NativeSupport.raw(3547, v742))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_358;
            }
            if (lookup == 0) {
                // goto LABEL_358;
            }
            v439 = Object.lookup();
            // goto LABEL_358;
            v441 = env;
            v442 = NativeSupport.raw(a1, 3, Class.class, 0);
            v441 = env;
            NativeSupport.raw(a1, v442, 0, MethodHandles.Lookup.class);
            v441 = env;
            NativeSupport.raw(a1, v442, 1, String.class);
            v441 = env;
            NativeSupport.raw(a1, v442, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_358;
            }
            v448 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (xs.class == 0) {
                // goto LABEL_358;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_358;
            }
            v452 = env;
            if (self.findStatic == 0) {
                v405 = NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, aBxes);
            v439.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (Boolean.class == 0) {
                // goto LABEL_358;
            }
            v457 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_556:
                v405 = NativeSupport.raw(a1);
                // label LABEL_359:
                v408 = env;
                if ((NativeSupport.raw(a1, v405, Pl.class)) == 0) {
                    if ((v405 instanceof Pl) == 0) {
                        // goto LABEL_390;
                    }
                    // label LABEL_472:
                    if (((int)(NativeSupport.raw(3552, v742))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_487;
                        }
                        if (lookup == 0) {
                            // goto LABEL_487;
                        }
                        v562 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        // goto LABEL_487;
                        if (Class.class == 0) {
                            // goto LABEL_487;
                        }
                        v564 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_487;
                        }
                        v564[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_487;
                        }
                        v564[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_487;
                        }
                        v564[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_487;
                        }
                        v571 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        // goto LABEL_487;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_487;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_487;
                        }
                        v562.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        // goto LABEL_487;
                        if (Class.class == 0) {
                            // goto LABEL_487;
                        }
                        v576 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_487;
                        }
                        v579 = env;
                        NativeSupport.raw(a1, v576, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_487;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_487;
                        }
                        v576[1] = Long.TYPE;
                        v576[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_487;
                        }
                        v587 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_487;
                        }
                        v589 = new Object[3];
                        v589[0] = v562;
                        v589[1] = "\u00fd";
                        v589[2] = v587;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_487;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_487;
                        }
                        v742 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_487;
                        }
                        v742 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        v595 = NewGlobalRef(v742);
                        v742 = sub_46EF4360ED20(a1, 3552, v595);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_487;
                    }
                    v548 = new Object[3];
                    v548[0] = v405;
                    if (Long.class == 0) {
                        // goto LABEL_487;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_487;
                    }
                    v554 = Long.valueOf();
                    v548[1] = v554;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_487;
                    }
                    v555 = Long.valueOf();
                    v548[2] = v555;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_487;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_487;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_487;
                    }
                    v559 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_487;
                    }
                    if (v559 != 0) {
                        // label LABEL_483:
                        Throw(v559);
                        // goto LABEL_487;
                    }
                    // goto LABEL_484;
                }
                // goto LABEL_367;
                // goto LABEL_389;
            }
            v744 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v441 = env;
            v459 = NativeSupport.raw(a1, 3, Class.class, 0);
            v441 = env;
            NativeSupport.raw(a1, v459, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_358;
            }
            v457 = env;
            v464 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v459[1] = v464;
            v459[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v468 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v441 = env;
            v470 = NativeSupport.raw(a1, 3, Object.class, 0, v459, v448);
            v470[0] = v439;
            v470[1] = "\u00aa";
            v470[2] = v468;
            if (InternalUtil.class == 0) {
                // goto LABEL_358;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_358;
            }
            v742 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_358;
            }
            v742 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v476 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3547, v476);
            // goto LABEL_30;
            // goto LABEL_519;
            // goto LABEL_556;
            // label LABEL_519:
            v405 = NativeSupport.raw(a1);
            // goto LABEL_359;
        }
        // label LABEL_30:
        v35 = env;
        if (Object.class == 0) {
            v410 = NativeSupport.raw(a1);
            // label LABEL_365:
            v408 = env;
            if ((NativeSupport.raw(a1, v410, Pl.class)) == 0) {
                v433 = env;
                // label LABEL_388:
                v437 = NativeSupport.raw(a1, v410, Pl.class);
                // goto LABEL_471;
            }
            // label LABEL_367:
            if (((int)(NativeSupport.raw(3549, v742))) != 0) {
                // goto LABEL_368;
            }
            if (Object.class == 0) {
                // goto LABEL_386;
            }
            if (lookup == 0) {
                // goto LABEL_386;
            }
            v432 = Object.lookup();
            // goto LABEL_386;
            v414 = env;
            if (Class.class == 0) {
                // goto LABEL_468;
            }
            v517 = NativeSupport.raw(a1, 3, Class.class, 0);
            v414 = env;
            // label LABEL_468:
            v429 = NativeSupport.raw(a1);
            // goto LABEL_469;
            NativeSupport.raw(a1, v517, 2, v520);
            if (methodType == 0) {
                // goto LABEL_386;
            }
            v524 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            // goto LABEL_386;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_386;
            }
            v526 = env;
            if (self.findStatic == 0) {
                v429 = NativeSupport.raw(a1);
                // goto LABEL_469;
            }
            v731 = NativeSupport.raw(a1, aBxes);
            v432.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            if (Pl.class == 0) {
                v559 = NativeSupport.exceptionOccurred();
                // goto LABEL_483;
            }
            v531 = env;
            v532 = NativeSupport.raw(a1, 3, Class.class, 0, v731, v524, MethodHandles.Lookup.class);
            v531 = env;
            NativeSupport.raw(a1, v532, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_467;
            }
            v537 = env;
            if (Long.TYPE == 0) {
                v544 = NativeSupport.raw(a1);
                // goto LABEL_566;
            }
            v539 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v532[1] = v539;
            v532[2] = Long.TYPE;
            // label LABEL_467:
            // label LABEL_566:
            v433 = env;
            // goto LABEL_388;
            v531 = env;
            v630 = NativeSupport.raw(a1, 3, Object.class, 0, v532);
            v630[0] = v432;
            v630[1] = "\u00fd";
            v630[2] = v543;
            v742 = InternalUtil.invokeMethodHandle();
            v742 = InternalUtil.spreadOf();
            v636 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3549, v636);
            // label LABEL_368:
            v414 = env;
            v415 = NativeSupport.raw(a1, 3, Object.class, 0);
            v415[0] = v544;
            v421 = Long.valueOf();
            v415[1] = v421;
            v422 = Long.valueOf();
            v415[2] = v422;
            v426 = InternalUtil.invokeSpread();
            v428 = env;
            if (NativeSupport.hasException()) {
                v429 = NativeSupport.raw(a1);
                // label LABEL_469:
                v546 = env;
                if (Pl.class == 0) {
                    // label LABEL_646:
                    NativeSupport.raw(a1);
                    // goto LABEL_390;
                }
                v437 = NativeSupport.raw(a1, v429, Pl.class);
                // label LABEL_471:
                if (v437 == 0) {
                    // goto LABEL_390;
                }
                // goto LABEL_472;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v426 != 0) {
                    Throw(v426);
                } else {
                    v597 = env;
                    if (NullPointerException.class == 0) {
                        v429 = NativeSupport.raw(a1);
                        // goto LABEL_469;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_386:
            v429 = NativeSupport.exceptionOccurred();
            // goto LABEL_469;
            // goto LABEL_468;
            // goto LABEL_467;
            v544 = NativeSupport.raw(a1);
            // goto LABEL_566;
            // label LABEL_389:
            NativeSupport.raw(a1);
            // goto LABEL_390;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0);
        v37[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.class == 0) {
            // goto LABEL_364;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_364;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        // label LABEL_364:
        v410 = NativeSupport.exceptionOccurred();
        // goto LABEL_365;
        v48 = v46.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (Boolean.class == 0) {
            // goto LABEL_364;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_364;
        }
        v50 = v48.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if (v50 == 0) {
            // label LABEL_338:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_487;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
            }
            if (xs.class == 0) {
                // goto LABEL_487;
            }
            if (self.A == 0) {
                // goto LABEL_487;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (((int)(NativeSupport.raw(3553, v742))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                if (lookup == 0) {
                    // goto LABEL_487;
                }
                v478 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                // goto LABEL_487;
                if (Class.class == 0) {
                    // goto LABEL_487;
                }
                v480 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_487;
                }
                v480[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_487;
                }
                v480[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_487;
                }
                v480[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_487;
                }
                v487 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                // goto LABEL_487;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_487;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_487;
                }
                v478.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (Integer.class == 0) {
                    // goto LABEL_487;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_487;
                }
                if (Class.class == 0) {
                    // goto LABEL_487;
                }
                v495 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                v498 = env;
                NativeSupport.raw(a1, v495, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_487;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_487;
                }
                v495[1] = Long.TYPE;
                v495[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_487;
                }
                v507 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                v509 = new Object[3];
                v509[0] = v478;
                v509[1] = "\u00aa";
                v509[2] = v507;
                if (InternalUtil.class == 0) {
                    // goto LABEL_487;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_487;
                }
                v742 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_487;
                }
                v742 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                v515 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 3553, v515);
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v392 = new Object[3];
            v392[0] = self.A;
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_487;
            }
            v397 = Long.valueOf();
            v392[1] = v397;
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v398 = Long.valueOf();
            v392[2] = v398;
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_487;
            }
            v402 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Integer.class == 0) {
                // goto LABEL_487;
            }
            if (self.intValue == 0) {
                // goto LABEL_487;
            }
            v402.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (0 == 0) {
                return 0;
            }
            // label LABEL_488:
            PopLocalFrame(0);
            return 0;
        }
        if (((int)(NativeSupport.raw(3555, v742))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v599 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v601 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v601[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_487;
            }
            v601[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v601[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v608 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (xs.class == 0) {
                // goto LABEL_487;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            if (self.findStatic == 0) {
                // goto LABEL_487;
            }
            v599.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v614 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_487;
            }
            v614[0] = Long.TYPE;
            v614[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v620 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v622 = new Object[3];
            v622[0] = v599;
            v622[1] = "\u00e4";
            v622[2] = v620;
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v628 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3555, v628);
        }
        if (Object.class == 0) {
            // goto LABEL_487;
        }
        v52 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v57 = Long.valueOf();
        v52[0] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v62 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_487;
        }
        if (((int)(NativeSupport.raw(3556, v742))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v743 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v640 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v643 = env;
            NativeSupport.raw(a1, v640, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_487;
            }
            v640[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v640[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v648 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (xs.class == 0) {
                // goto LABEL_487;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            if (self.findStatic == 0) {
                // goto LABEL_487;
            }
            v744 = v743.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (z1.class == 0) {
                // goto LABEL_487;
            }
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v652 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v655 = env;
            NativeSupport.raw(a1, v652, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_487;
            }
            v652[1] = Long.TYPE;
            v652[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v664 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v666 = new Object[3];
            v666[0] = v743;
            v666[1] = "\u00aa";
            v666[2] = v664;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v670 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3556, v670);
        }
        if (Object.class == 0) {
            // goto LABEL_487;
        }
        v65 = new Object[3];
        v65[0] = v62;
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v70 = Long.valueOf();
        v65[1] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v71 = Long.valueOf();
        v65[2] = v71;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v744 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_487;
        }
        if (((int)(NativeSupport.raw(3557, v742))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v75 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v77 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v77[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_487;
            }
            v77[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v77[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            if (self.findStatic == 0) {
                // goto LABEL_487;
            }
            v745 = v75.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v88 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v88[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_487;
            }
            v88[1] = Long.TYPE;
            v88[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v99 = new Object[3];
            v99[0] = v75;
            v99[1] = "\u00aa";
            v99[2] = v97;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v103 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3557, v103);
        }
        if (Object.class == 0) {
            // goto LABEL_487;
        }
        v106 = new Object[3];
        v106[0] = v744;
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v111 = Long.valueOf();
        v106[1] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v112 = Long.valueOf();
        v106[2] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v743 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_487;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
        }
        // label LABEL_487:
        if (0 == 0) {
            return 0;
        }
        // goto LABEL_488;
        if (((int)(NativeSupport.raw(3558, v742))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            if (lookup == 0) {
                // goto LABEL_487;
            }
            v119 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v121 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            v121[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_487;
            }
            v121[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v121[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_487;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_487;
            }
            if (self.findStatic == 0) {
                // goto LABEL_487;
            }
            v745 = v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            // goto LABEL_487;
            if (Class.class == 0) {
                // goto LABEL_487;
            }
            v132 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v132[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_487;
            }
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_487;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v143 = new Object[3];
            v143[0] = v119;
            v143[1] = "\u00aa";
            v143[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_487;
            }
            v742 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            v149 = NewGlobalRef(v742);
            v742 = sub_46EF4360ED20(a1, 3558, v149);
        }
        if (Object.class == 0) {
            // goto LABEL_487;
        }
        v152 = new Object[3];
        v152[0] = v744;
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v157 = Long.valueOf();
        v152[1] = v157;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        v158 = Long.valueOf();
        v152[2] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v162 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (List.class == 0) {
            // goto LABEL_487;
        }
        if (self.iterator == 0) {
            // goto LABEL_487;
        }
        if (v162 == 0) {
            // goto LABEL_643;
        }
        v164 = v162.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (Iterator.class == 0) {
            // goto LABEL_487;
        }
        v779 = v23 ^ 0x9324A1CEFFAAD8C;
        // label LABEL_151:
        if (self.hasNext == 0) {
            // goto LABEL_487;
        }
        if (v164 == 0) {
            // goto LABEL_643;
        }
        v170 = v164.hasNext();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (v170 == 0) {
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_488;
        }
        if (self.next == 0) {
            // goto LABEL_487;
        }
        v172 = v164.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_487;
        }
        if (RV.class == 0) {
            // goto LABEL_487;
        }
        v174 = v172 instanceof RV;
        if (v174 == 0) {
            // goto LABEL_644;
        }
        // label LABEL_159:
        while (1) {
            if (((int)(NativeSupport.raw(3559, v742))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                if (lookup == 0) {
                    // goto LABEL_487;
                }
                v181 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                // goto LABEL_487;
                if (Class.class == 0) {
                    // goto LABEL_487;
                }
                v183 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_487;
                }
                v183[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_487;
                }
                v183[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_487;
                }
                v183[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_487;
                }
                v190 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                // goto LABEL_487;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_487;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_487;
                }
                v181.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (Integer.class == 0) {
                    // goto LABEL_487;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_487;
                }
                if (Class.class == 0) {
                    // goto LABEL_487;
                }
                v199 = new Class[2];
                v199[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_487;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_487;
                }
                v199[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_487;
                }
                v206 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                v208 = new Object[3];
                v208[0] = v181;
                v208[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                v208[2] = v206;
                if (InternalUtil.class == 0) {
                    // goto LABEL_487;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_487;
                }
                v742 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_487;
                }
                v742 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                v214 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 3559, v214);
            }
            if (Object.class == 0) {
                // goto LABEL_487;
            }
            v216 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_487;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_487;
            }
            v220 = Integer.valueOf();
            v216[0] = v220;
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_487;
            }
            v224 = Long.valueOf();
            v216[1] = v224;
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_487;
            }
            v228 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (Integer.class == 0) {
                // goto LABEL_487;
            }
            if (self.intValue == 0) {
                // goto LABEL_487;
            }
            v230 = v228.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_487;
            }
            if (0 >= v230) {
                v345 = 0 + 1;
                if (v23 <= 0) {
                    if (v345 >= 0x100) {
                        // goto LABEL_306;
                    }
                } else {
                    if (v345 >= 0x100) {
                        // label LABEL_306:
                        // label LABEL_307:
                        // goto LABEL_151;
                        // goto LABEL_487;
                    }
                }
                // goto LABEL_307;
            }
            if (v23 <= 0) {
                v168 = 0 + 1;
                if (0 >= 0xFF) {
                }
                // goto LABEL_159;
            }
            if (((int)(NativeSupport.raw(3560, v742))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_596;
                }
                if (lookup == 0) {
                    // goto LABEL_596;
                }
                v232 = Object.lookup();
                // goto LABEL_596;
                v234 = env;
                if (Class.class == 0) {
                    // goto LABEL_595;
                }
                v235 = NativeSupport.raw(a1, 3, Class.class, 0);
                v234 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v235, 0, MethodHandles.Lookup.class);
                v234 = env;
                if (String.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v235, 1, String.class);
                v234 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v235, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_596;
                }
                v242 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                // goto LABEL_596;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_596;
                }
                v244 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_597;
                }
                v725 = NativeSupport.raw(a1, aBxes);
                v751 = v232.findStatic();
                // goto LABEL_596;
                v234 = env;
                if (Class.class == 0) {
                    // goto LABEL_595;
                }
                v248 = NativeSupport.raw(a1, 4, Class.class, 0, v725, v242, MethodHandles.Lookup.class);
                v234 = env;
                if (Object.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v248, 0, Object.class);
                if (Integer.class == 0) {
                    // goto LABEL_596;
                }
                v253 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_594;
                }
                v254 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v248[1] = v254;
                if (Long.class == 0) {
                    // goto LABEL_596;
                }
                v253 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_594:
                    v671 = NativeSupport.raw(a1);
                    // goto LABEL_602;
                }
                v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v248[2] = v259;
                v248[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_596;
                }
                v262 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                v234 = env;
                if (Object.class == 0) {
                    // goto LABEL_595;
                }
                v264 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
                v264[0] = v232;
                v264[1] = "\u00aa";
                v264[2] = v262;
                if (InternalUtil.class == 0) {
                    // goto LABEL_596;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_596;
                }
                v742 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_596;
                }
                v742 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                v270 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 3560, v270);
            }
            v234 = env;
            if (Object.class == 0) {
                // goto LABEL_595;
            }
            v272 = NativeSupport.raw(a1, 4, Object.class, 0);
            v272[0] = v743;
            if (Integer.class == 0) {
                // goto LABEL_596;
            }
            if (Integer.class == 0) {
                // goto LABEL_596;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_596;
            }
            v276 = Integer.valueOf();
            v272[1] = v276;
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            if (Long.class == 0) {
                // goto LABEL_596;
            }
            if (Long.class == 0) {
                // goto LABEL_596;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_596;
            }
            v282 = Long.valueOf();
            v272[2] = v282;
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            v283 = Long.valueOf();
            v272[3] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_596;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_596;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_596;
            }
            v751 = InternalUtil.invokeSpread();
            v288 = env;
            if (NativeSupport.hasException()) {
                v671 = NativeSupport.raw(a1);
                // label LABEL_602:
                v546 = env;
                if (Pl.class == 0) {
                    // goto LABEL_646;
                }
                if ((NativeSupport.raw(a1, v671, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(3562, v742))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_487;
                        }
                        if (lookup == 0) {
                            // goto LABEL_487;
                        }
                        v677 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        // goto LABEL_487;
                        if (Class.class == 0) {
                            // goto LABEL_487;
                        }
                        v679 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_487;
                        }
                        v679[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_487;
                        }
                        v679[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_487;
                        }
                        v679[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_487;
                        }
                        v686 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        // goto LABEL_487;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_487;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_487;
                        }
                        v744 = v677.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        // goto LABEL_487;
                        if (Class.class == 0) {
                            // goto LABEL_487;
                        }
                        v690 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_487;
                        }
                        v690[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_487;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_487;
                        }
                        v690[1] = Long.TYPE;
                        v690[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_487;
                        }
                        v699 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_487;
                        }
                        v701 = new Object[3];
                        v701[0] = v677;
                        v701[1] = "\u00fd";
                        v701[2] = v699;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_487;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_487;
                        }
                        v742 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_487;
                        }
                        v742 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_487;
                        }
                        v707 = NewGlobalRef(v742);
                        v742 = sub_46EF4360ED20(a1, 3562, v707);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_487;
                    }
                    v709 = new Object[3];
                    v709[0] = v671;
                    if (Long.class == 0) {
                        // goto LABEL_487;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_487;
                    }
                    v714 = Long.valueOf();
                    v709[1] = v714;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_487;
                    }
                    v715 = Long.valueOf();
                    v709[2] = v715;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_487;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_487;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_487;
                    }
                    v559 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_487;
                    }
                    if (v559 != 0) {
                        // goto LABEL_483;
                    }
                    // label LABEL_643:
                    // label LABEL_644:
                    // label LABEL_486:
                    // goto LABEL_487;
                    // goto LABEL_487;
                }
                // label LABEL_390:
                Throw(v671);
                // goto LABEL_487;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_596;
            }
            if (((int)(NativeSupport.raw(3561, v742))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_596;
                }
                if (lookup == 0) {
                    // goto LABEL_596;
                }
                v290 = Object.lookup();
                // goto LABEL_596;
                v234 = env;
                if (Class.class == 0) {
                    // goto LABEL_595;
                }
                v292 = NativeSupport.raw(a1, 3, Class.class, 0);
                v234 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
                v234 = env;
                if (String.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v292, 1, String.class);
                v234 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v292, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_596;
                }
                v299 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                // goto LABEL_596;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_596;
                }
                v244 = env;
                if (self.findStatic == 0) {
                    // label LABEL_597:
                    v671 = NativeSupport.raw(a1);
                    // goto LABEL_602;
                }
                NativeSupport.raw(a1, aBxes);
                v778 = v290.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_596;
                }
                v253 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_594;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v234 = env;
                // label LABEL_595:
                v671 = NativeSupport.raw(a1);
                // goto LABEL_602;
                NativeSupport.raw(a1, v307, 0, v308);
                v307[1] = v308;
                if (Long.class == 0) {
                    // goto LABEL_596;
                }
                v253 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_594;
                }
                v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v307[2] = v314;
                v307[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_596;
                }
                v317 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_596;
                }
                v234 = env;
                if (Object.class == 0) {
                    // goto LABEL_595;
                }
                v319 = NativeSupport.raw(a1, 3, Object.class, 0, v307, v299);
                v319[0] = v290;
                v319[1] = "\u00aa";
                v319[2] = v317;
                // label LABEL_596:
                v671 = NativeSupport.exceptionOccurred();
                // goto LABEL_602;
                v325 = NewGlobalRef(v742);
                v742 = sub_46EF4360ED20(a1, 3561, v325);
            }
            v234 = env;
            if (Object.class == 0) {
                // goto LABEL_595;
            }
            v328 = NativeSupport.raw(a1, 4, Object.class, 0, v272);
            v328[0] = v172;
            v328[1] = v751;
            if (Long.class == 0) {
                // goto LABEL_596;
            }
            if (Long.class == 0) {
                // goto LABEL_596;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_596;
            }
            v334 = Long.valueOf();
            v328[2] = v334;
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            v335 = Long.valueOf();
            v328[3] = v335;
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_596;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_596;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_596;
            }
            v339 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            if (Boolean.class == 0) {
                // goto LABEL_596;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_596;
            }
            v341 = v339.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_596;
            }
            if (v341 != 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v342 = 0 + 1;
            }
            v177 = 0 + 1;
        }
        if (0 != 0) {
            // goto LABEL_488;
        }
    }

    // native EA: 0x46ef42bc7950  ((JLa/C01;)Z)
    // lift confidence: medium
    private boolean lambda$onAttackItem$0(long arg0, C01 arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v43;
            long v48;
            long v49;
            long v53;
            long v59;
            long v62;
            long v70;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v102;
            long v110;
            long v113;
            long v122;
            long v124;
            long v128;
            long v132;
            long v134;
            long v141;
            long v150;
            long v156;
            long v158;
            long v164;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;

        v11 = xs.a ^ arg0;
        if (((int)(NativeSupport.raw(3550, v172))) == 0) {
            v59 = Object.lookup();
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v174 = v59.findStatic();
            return false;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v59;
            v86[1] = "\u00fd";
            v86[2] = v84;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 3550, v92);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(3551, v172))) == 0) {
            v94 = Object.lookup();
            return false;
            v96 = new Class[3];
            v96[0] = MethodHandles.Lookup.class;
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v102 = MethodType.methodType();
            return false;
            v94.findStatic();
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, Object.class);
            v110[1] = Long.TYPE;
            v110[2] = Long.TYPE;
            v122 = MethodType.methodType();
            v124 = new Object[3];
            v124[0] = v94;
            v124[1] = "\u00aa";
            v124[2] = v122;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 3551, v128);
        }
        v25 = new Object[3];
        v25[0] = arg1;
        v30 = Long.valueOf();
        v25[1] = v30;
        v31 = Long.valueOf();
        v25[2] = v31;
        v35 = InternalUtil.invokeSpread();
        v177 = v35.intValue();
        v176 = CFG.Q(self);
        v177 = 1;
        if (v176 == 0) {
            // label LABEL_115:
            return false;
        }
        v176 = v176.w(v177);
        if (((int)(NativeSupport.raw(3554, v172))) == 0) {
            v132 = Object.lookup();
            return false;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return false;
            v173 = v132.findStatic();
            v150 = new Class[3];
            v150[0] = Object.class;
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v132;
            v158[1] = "\u00aa";
            v158[2] = v156;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 3554, v164);
        }
        v43 = new Object[3];
        v43[0] = self.l;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v53 = InternalUtil.invokeSpread();
        v177 = v53.longValue();
        if (v176 != 0) {
            v176 = v176.R(v177);
            if (v176 != 0) {
                v176 = v176.d();
                if (v23 != 0) {
                    v175 = v23.W(v176);
                    return false;
                }
            }
        }
        // goto LABEL_115;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42bc9810  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42bc9820  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42bc9fb0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7E06;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xs.f == 0) {
            // goto LABEL_206;
        }
        v158 = xs.f.get(v9);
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
        if (xs.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xs.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xs.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xs.d, v40, 2);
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
        if (xs.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xs.g.get(v158);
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
            if (((int)(NativeSupport.raw(3563, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 3563, v119);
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
            if (((int)(NativeSupport.raw(3567, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 3567, v125);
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
                        if (((int)(NativeSupport.raw(3570, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x730078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 3570, v155);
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
            if (xs.class == 0) {
                // goto LABEL_185;
            }
            if (xs.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xs.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xs.class, xs.g);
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
        if (xs.f == 0) {
            // goto LABEL_206;
        }
        v158 = xs.f.putIfAbsent(v9);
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

    // native EA: 0x46ef42bcc290  ((IJIIJ)I)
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

    // native EA: 0x46ef42bcc360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xs.a(v73);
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

    // native EA: 0x46ef42bccf60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xs.class == 0) {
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
        if (((int)(NativeSupport.raw(3564, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 3564, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(3565, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 3565, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(3566, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 3566, v86);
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

    // native EA: 0x46ef42bce1d0  ((JJ)I)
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
        if (xs.class == 0) {
            // goto LABEL_138;
        }
        if (xs.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xs.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xs.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xs.k[0] != 0) {
            // goto LABEL_7;
        }
        if (xs.class == 0) {
            // goto LABEL_138;
        }
        if (xs.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xs.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xs.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xs.j[0] != 0) && ((xs.j[0] instanceof String) != 0)) {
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
                    v62 = ((-21) + ((v5 >> 35) & 0x7F)) + ((((-21) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xs.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xs.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xs.j[0].toCharArray();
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
                        if (xs.class == 0) {
                            break;
                        }
                        if (xs.k == 0) {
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
                        if (xs.k == 0) {
                            // goto LABEL_135;
                        }
                        xs.k[(int)v6] = v50;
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

    // native EA: 0x46ef42bcf090  (()V)
    // lift confidence: low
    private static void a() {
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
            long v115;
            long v117;
            long v126;
            long v128;
            long v130;
            long v132;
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
            long v315;
            long v317;
            long v319;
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
            Object[] v482 = new Object[3];
            Object[] v485 = new Object[2];
            Object[] v487 = new Object[3];
            Object[] v489 = new Object[3];
            Object[] v491 = new Object[3];
            Object[] v493 = new Object[4];
            Object[] v495 = new Object[4];
            Object[] v497 = new Object[5];
            Object[] v500 = new Object[5];
            Object[] v503 = new Object[5];
            Object[] v506 = new Object[6];
            Object[] v509 = new Object[8];
            Object[] v542 = new Object[8];
            Object[] v565 = new Object[8];
            Object[] v568 = new Object[8];
            Object[] v571 = new Object[8];
            Object[] v574 = new Object[4];
            Object[] v575 = new Object[4];
            Object[] v576 = new Object[4];
            Object[] v577 = new Object[8];
            Object[] v579 = new Object[8];
            Object[] v581 = new Object[8];
            Object[] v583 = new Object[8];
            Object[] v585 = new Object[6];
            Object[] v586 = new Object[6];
            Object[] v587 = new Object[6];
            Object[] v588 = new Object[6];
            Object[] v589 = new Object[6];
            Object[] v590 = new Object[6];
            Object[] v591 = new Object[6];
            Object[] v592 = new Object[6];
            Object[] v593 = new Object[6];
            Object[] v594 = new Object[6];
            Object[] v595 = new Object[6];
            Object[] v596 = new Object[6];
            Object[] v597 = new Object[6];
            Object[] v598 = new Object[8];
            Object[] v599 = new Object[8];
            Object[] v600 = new Object[14];
            Object[] v602 = new Object[15];

        if (((int)(NativeSupport.raw(3568, v388))) != 0) {
            if (xs.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x27000E005D0058);
            v388 = v39.intern();
            v41 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(env, 3568, v41);
            if (xs.j != 0) {
                // label LABEL_7:
                xs.j[0] = v388;
                xs.j[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(3569, v387))) != 0) {
                    if (xs.k != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v387 = v43.intern();
                    v45 = NewGlobalRef(v387);
                    v387 = sub_46EF4360ED20(env, 3569, v45);
                    if (xs.k != 0) {
                        // label LABEL_17:
                        xs.k[1] = v387;
                        if (((int)(NativeSupport.raw(3571, v386))) != 0) {
                        } else {
                            __rdtsc();
                            v46 = NativeSupport.newString(&0x47006300200026);
                            v386 = v46.intern();
                            v48 = NewGlobalRef(v386);
                            v386 = sub_46EF4360ED20(env, 3571, v48);
                        }
                        xs.j[2] = v386;
                        if (((int)(NativeSupport.raw(3572, v385))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v49 = NativeSupport.newString(stack);
                            v385 = v49.intern();
                            v51 = NewGlobalRef(v385);
                            v385 = sub_46EF4360ED20(env, 3572, v51);
                        }
                        xs.j[3] = v385;
                        if (((int)(NativeSupport.raw(3573, v384))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x6D0033007C0072);
                            v384 = v52.intern();
                            v54 = NewGlobalRef(v384);
                            v384 = sub_46EF4360ED20(env, 3573, v54);
                        }
                        xs.j[4] = v384;
                        if (((int)(NativeSupport.raw(3574, v383))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x4800750065005A);
                            v383 = v55.intern();
                            v57 = NewGlobalRef(v383);
                            v383 = sub_46EF4360ED20(env, 3574, v57);
                        }
                        xs.j[5] = v383;
                        if (((int)(NativeSupport.raw(3575, v382))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x2D004C005A000A);
                            v382 = v58.intern();
                            v60 = NewGlobalRef(v382);
                            v382 = sub_46EF4360ED20(env, 3575, v60);
                        }
                        xs.j[6] = v382;
                        if (((int)(NativeSupport.raw(3576, v381))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&5505140);
                            v381 = v61.intern();
                            v63 = NewGlobalRef(v381);
                            v381 = sub_46EF4360ED20(env, 3576, v63);
                        }
                        xs.j[7] = v381;
                        if (((int)(NativeSupport.raw(3577, v380))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v380 = v64.intern();
                            v66 = NewGlobalRef(v380);
                            v380 = sub_46EF4360ED20(env, 3577, v66);
                        }
                        xs.j[8] = v380;
                        if (((int)(NativeSupport.raw(3578, v379))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x57002D000E0057);
                            v379 = v67.intern();
                            v69 = NewGlobalRef(v379);
                            v379 = sub_46EF4360ED20(env, 3578, v69);
                        }
                        xs.j[9] = v379;
                        xs.j[10] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(3579, v378))) != 0) {
                            if (xs.k != 0) {
                                // goto LABEL_51;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v70 = NativeSupport.newString(stack);
                            v378 = v70.intern();
                            v72 = NewGlobalRef(v378);
                            v378 = sub_46EF4360ED20(env, 3579, v72);
                            if (xs.k != 0) {
                                // label LABEL_51:
                                xs.k[10] = v378;
                                xs.j[11] = Long.TYPE;
                                if (((int)(NativeSupport.raw(3580, v377))) != 0) {
                                    if (xs.k != 0) {
                                        // label LABEL_61:
                                        xs.k[11] = v377;
                                        if (((int)(NativeSupport.raw(3581, v376))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x7C007C003F0022);
                                            v376 = v76.intern();
                                            v78 = NewGlobalRef(v376);
                                            v376 = sub_46EF4360ED20(env, 3581, v78);
                                        }
                                        xs.j[12] = v376;
                                        if (((int)(NativeSupport.raw(3582, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x14007C00770010);
                                            v375 = v80.intern();
                                            v82 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 3582, v82);
                                        }
                                        xs.j[13] = v375;
                                        if (((int)(NativeSupport.raw(3583, v374))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x7B000200250027);
                                            v374 = v84.intern();
                                            v86 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 3583, v86);
                                        }
                                        xs.j[14] = v374;
                                        if (((int)(NativeSupport.raw(3584, v373))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x25005600200075);
                                            v373 = v88.intern();
                                            v90 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 3584, v90);
                                        }
                                        xs.j[15] = v373;
                                        if (((int)(NativeSupport.raw(3585, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x5007D00630015);
                                            v372 = v92.intern();
                                            v94 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 3585, v94);
                                        }
                                        xs.j[16] = v372;
                                        if (((int)(NativeSupport.raw(3586, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x73005000310005);
                                            v371 = v96.intern();
                                            v98 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 3586, v98);
                                        }
                                        xs.j[17] = v371;
                                        if (((int)(NativeSupport.raw(3587, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(stack);
                                            v370 = v100.intern();
                                            v102 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 3587, v102);
                                        }
                                        xs.j[18] = v370;
                                        if (((int)(NativeSupport.raw(3588, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v369 = v104.intern();
                                            v106 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 3588, v106);
                                        }
                                        xs.j[19] = v369;
                                        xs.j[20] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(3589, v368))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v368 = v115.intern();
                                            v117 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 3589, v117);
                                        }
                                        if (xs.k != 0) {
                                            xs.k[20] = v368;
                                            xs.j[21] = Boolean.TYPE;
                                            if (((int)(NativeSupport.raw(3590, v367))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v126 = NativeSupport.newString(stack);
                                                v367 = v126.intern();
                                                v128 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 3590, v128);
                                            }
                                            if (xs.k != 0) {
                                                xs.k[21] = v367;
                                                if (((int)(NativeSupport.raw(3592, v366))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0x55004B001F005F);
                                                    v366 = v130.intern();
                                                    v132 = NewGlobalRef(v366);
                                                    v366 = sub_46EF4360ED20(env, 3592, v132);
                                                }
                                                xs.j[22] = v366;
                                                xs.j[23] = Float.TYPE;
                                                if (((int)(NativeSupport.raw(3593, v365))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v141 = NativeSupport.newString(stack);
                                                    v365 = v141.intern();
                                                    v143 = NewGlobalRef(v365);
                                                    v365 = sub_46EF4360ED20(env, 3593, v143);
                                                }
                                                if (xs.k != 0) {
                                                    xs.k[23] = v365;
                                                    if (((int)(NativeSupport.raw(3595, v364))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v145 = NativeSupport.newString(&0x720047004A0002);
                                                        v364 = v145.intern();
                                                        v147 = NewGlobalRef(v364);
                                                        v364 = sub_46EF4360ED20(env, 3595, v147);
                                                    }
                                                    xs.j[24] = v364;
                                                    if (((int)(NativeSupport.raw(3596, v363))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v149 = NativeSupport.newString(&0x7D0047007F007D);
                                                        v363 = v149.intern();
                                                        v151 = NewGlobalRef(v363);
                                                        v363 = sub_46EF4360ED20(env, 3596, v151);
                                                    }
                                                    xs.j[25] = v363;
                                                    if (((int)(NativeSupport.raw(3597, v362))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v153 = NativeSupport.newString(&0x5D004700390041);
                                                        v362 = v153.intern();
                                                        v155 = NewGlobalRef(v362);
                                                        v362 = sub_46EF4360ED20(env, 3597, v155);
                                                    }
                                                    xs.j[26] = v362;
                                                    if (((int)(NativeSupport.raw(3598, v361))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v157 = NativeSupport.newString(&0x5E006E0021004B);
                                                        v361 = v157.intern();
                                                        v159 = NewGlobalRef(v361);
                                                        v361 = sub_46EF4360ED20(env, 3598, v159);
                                                    }
                                                    xs.j[27] = v361;
                                                    if (((int)(NativeSupport.raw(3599, v360))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v161 = NativeSupport.newString(&0xB00070007001C);
                                                        v360 = v161.intern();
                                                        v163 = NewGlobalRef(v360);
                                                        v360 = sub_46EF4360ED20(env, 3599, v163);
                                                    }
                                                    xs.j[28] = v360;
                                                    if (((int)(NativeSupport.raw(3600, v359))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v165 = NativeSupport.newString(&0x7005C00060034);
                                                        v359 = v165.intern();
                                                        v167 = NewGlobalRef(v359);
                                                        v359 = sub_46EF4360ED20(env, 3600, v167);
                                                    }
                                                    xs.j[29] = v359;
                                                    if (((int)(NativeSupport.raw(3601, v358))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(&0x1A0020002A0025);
                                                        v358 = v169.intern();
                                                        v171 = NewGlobalRef(v358);
                                                        v358 = sub_46EF4360ED20(env, 3601, v171);
                                                    }
                                                    xs.j[30] = v358;
                                                    if (((int)(NativeSupport.raw(3602, v357))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v173 = NativeSupport.newString(&0xC00700044007F);
                                                        v357 = v173.intern();
                                                        v175 = NewGlobalRef(v357);
                                                        v357 = sub_46EF4360ED20(env, 3602, v175);
                                                    }
                                                    xs.j[31] = v357;
                                                    if (((int)(NativeSupport.raw(3603, v356))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(stack);
                                                        v356 = v177.intern();
                                                        v179 = NewGlobalRef(v356);
                                                        v356 = sub_46EF4360ED20(env, 3603, v179);
                                                    }
                                                    xs.j[32] = v356;
                                                    if (((int)(NativeSupport.raw(3604, v355))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v181 = NativeSupport.newString(&0xB0079002B000F);
                                                        v355 = v181.intern();
                                                        v183 = NewGlobalRef(v355);
                                                        v355 = sub_46EF4360ED20(env, 3604, v183);
                                                    }
                                                    xs.j[33] = v355;
                                                    if (((int)(NativeSupport.raw(3605, v354))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v185 = NativeSupport.newString(stack);
                                                        v354 = v185.intern();
                                                        v187 = NewGlobalRef(v354);
                                                        v354 = sub_46EF4360ED20(env, 3605, v187);
                                                    }
                                                    xs.j[34] = v354;
                                                    if (((int)(NativeSupport.raw(3606, v353))) != 0) {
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
                                                        v189 = NativeSupport.newString(stack);
                                                        v353 = v189.intern();
                                                        v191 = NewGlobalRef(v353);
                                                        v353 = sub_46EF4360ED20(env, 3606, v191);
                                                    }
                                                    xs.j[35] = v353;
                                                    if (((int)(NativeSupport.raw(3608, v352))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v193 = NativeSupport.newString(stack);
                                                        v352 = v193.intern();
                                                        v195 = NewGlobalRef(v352);
                                                        v352 = sub_46EF4360ED20(env, 3608, v195);
                                                    }
                                                    xs.j[36] = v352;
                                                    if (((int)(NativeSupport.raw(3609, v351))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v197 = NativeSupport.newString(stack);
                                                        v351 = v197.intern();
                                                        v199 = NewGlobalRef(v351);
                                                        v351 = sub_46EF4360ED20(env, 3609, v199);
                                                    }
                                                    xs.j[37] = v351;
                                                    if (((int)(NativeSupport.raw(3611, v350))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v201 = NativeSupport.newString(stack);
                                                        v350 = v201.intern();
                                                        v203 = NewGlobalRef(v350);
                                                        v350 = sub_46EF4360ED20(env, 3611, v203);
                                                    }
                                                    xs.j[38] = v350;
                                                    if (((int)(NativeSupport.raw(3613, v349))) != 0) {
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
                                                        v349 = v205.intern();
                                                        v207 = NewGlobalRef(v349);
                                                        v349 = sub_46EF4360ED20(env, 3613, v207);
                                                    }
                                                    xs.j[39] = v349;
                                                    if (((int)(NativeSupport.raw(3614, v348))) != 0) {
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
                                                        v209 = NativeSupport.newString(stack);
                                                        v348 = v209.intern();
                                                        v211 = NewGlobalRef(v348);
                                                        v348 = sub_46EF4360ED20(env, 3614, v211);
                                                    }
                                                    xs.j[40] = v348;
                                                    if (((int)(NativeSupport.raw(3616, v347))) != 0) {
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
                                                        v213 = NativeSupport.newString(stack);
                                                        v347 = v213.intern();
                                                        v215 = NewGlobalRef(v347);
                                                        v347 = sub_46EF4360ED20(env, 3616, v215);
                                                    }
                                                    xs.j[41] = v347;
                                                    if (((int)(NativeSupport.raw(3617, v346))) != 0) {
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
                                                        v346 = v217.intern();
                                                        v219 = NewGlobalRef(v346);
                                                        v346 = sub_46EF4360ED20(env, 3617, v219);
                                                    }
                                                    xs.j[42] = v346;
                                                    if (((int)(NativeSupport.raw(3618, v345))) != 0) {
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
                                                        v221 = NativeSupport.newString(&0x2C0065006A005C);
                                                        v345 = v221.intern();
                                                        v223 = NewGlobalRef(v345);
                                                        v345 = sub_46EF4360ED20(env, 3618, v223);
                                                    }
                                                    xs.j[43] = v345;
                                                    if (((int)(NativeSupport.raw(3619, v344))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v225 = NativeSupport.newString(stack);
                                                        v344 = v225.intern();
                                                        v227 = NewGlobalRef(v344);
                                                        v344 = sub_46EF4360ED20(env, 3619, v227);
                                                    }
                                                    xs.j[44] = v344;
                                                    if (((int)(NativeSupport.raw(3620, v343))) != 0) {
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
                                                        v229 = NativeSupport.newString(stack);
                                                        v343 = v229.intern();
                                                        v231 = NewGlobalRef(v343);
                                                        v343 = sub_46EF4360ED20(env, 3620, v231);
                                                    }
                                                    xs.j[45] = v343;
                                                    if (((int)(NativeSupport.raw(3621, v342))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v233 = NativeSupport.newString(stack);
                                                        v342 = v233.intern();
                                                        v235 = NewGlobalRef(v342);
                                                        v342 = sub_46EF4360ED20(env, 3621, v235);
                                                    }
                                                    xs.j[46] = v342;
                                                    if (((int)(NativeSupport.raw(3623, v341))) != 0) {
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
                                                        v237 = NativeSupport.newString(&0x21001E00370012);
                                                        v341 = v237.intern();
                                                        v239 = NewGlobalRef(v341);
                                                        v341 = sub_46EF4360ED20(env, 3623, v239);
                                                    }
                                                    xs.j[47] = v341;
                                                    if (((int)(NativeSupport.raw(3629, v340))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v241 = NativeSupport.newString(stack);
                                                        v340 = v241.intern();
                                                        v243 = NewGlobalRef(v340);
                                                        v340 = sub_46EF4360ED20(env, 3629, v243);
                                                    }
                                                    xs.j[48] = v340;
                                                    if (((int)(NativeSupport.raw(3630, v339))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v245 = NativeSupport.newString(stack);
                                                        v339 = v245.intern();
                                                        v247 = NewGlobalRef(v339);
                                                        v339 = sub_46EF4360ED20(env, 3630, v247);
                                                    }
                                                    xs.j[49] = v339;
                                                    if (((int)(NativeSupport.raw(3631, v338))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v249 = NativeSupport.newString(stack);
                                                        v338 = v249.intern();
                                                        v251 = NewGlobalRef(v338);
                                                        v338 = sub_46EF4360ED20(env, 3631, v251);
                                                    }
                                                    xs.j[50] = v338;
                                                    if (((int)(NativeSupport.raw(3632, v337))) != 0) {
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
                                                        v337 = v253.intern();
                                                        v255 = NewGlobalRef(v337);
                                                        v337 = sub_46EF4360ED20(env, 3632, v255);
                                                    }
                                                    xs.j[51] = v337;
                                                    if (((int)(NativeSupport.raw(3633, v336))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v257 = NativeSupport.newString(stack);
                                                        v336 = v257.intern();
                                                        v259 = NewGlobalRef(v336);
                                                        v336 = sub_46EF4360ED20(env, 3633, v259);
                                                    }
                                                    xs.j[52] = v336;
                                                    if (((int)(NativeSupport.raw(3634, v335))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v261 = NativeSupport.newString(stack);
                                                        v335 = v261.intern();
                                                        v263 = NewGlobalRef(v335);
                                                        v335 = sub_46EF4360ED20(env, 3634, v263);
                                                    }
                                                    xs.j[53] = v335;
                                                    if (((int)(NativeSupport.raw(3635, v334))) != 0) {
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
                                                        v334 = v265.intern();
                                                        v267 = NewGlobalRef(v334);
                                                        v334 = sub_46EF4360ED20(env, 3635, v267);
                                                    }
                                                    xs.j[54] = v334;
                                                    if (((int)(NativeSupport.raw(3636, v333))) != 0) {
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
                                                        v269 = NativeSupport.newString(&0x3C007A00090064);
                                                        v333 = v269.intern();
                                                        v271 = NewGlobalRef(v333);
                                                        v333 = sub_46EF4360ED20(env, 3636, v271);
                                                    }
                                                    xs.j[55] = v333;
                                                    if (((int)(NativeSupport.raw(3637, v332))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v273 = NativeSupport.newString(stack);
                                                        v332 = v273.intern();
                                                        v275 = NewGlobalRef(v332);
                                                        v332 = sub_46EF4360ED20(env, 3637, v275);
                                                    }
                                                    xs.j[56] = v332;
                                                    if (((int)(NativeSupport.raw(3638, v331))) != 0) {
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
                                                        v277 = NativeSupport.newString(stack);
                                                        v331 = v277.intern();
                                                        v279 = NewGlobalRef(v331);
                                                        v331 = sub_46EF4360ED20(env, 3638, v279);
                                                    }
                                                    xs.j[57] = v331;
                                                    if (((int)(NativeSupport.raw(3639, v330))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v281 = NativeSupport.newString(stack);
                                                        v330 = v281.intern();
                                                        v283 = NewGlobalRef(v330);
                                                        v330 = sub_46EF4360ED20(env, 3639, v283);
                                                    }
                                                    xs.j[58] = v330;
                                                    if (((int)(NativeSupport.raw(3640, v329))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v285 = NativeSupport.newString(stack);
                                                        v329 = v285.intern();
                                                        v287 = NewGlobalRef(v329);
                                                        v329 = sub_46EF4360ED20(env, 3640, v287);
                                                    }
                                                    xs.j[59] = v329;
                                                    if (((int)(NativeSupport.raw(3641, v328))) != 0) {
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
                                                        v289 = NativeSupport.newString(&0x55003A00160063);
                                                        v328 = v289.intern();
                                                        v291 = NewGlobalRef(v328);
                                                        v328 = sub_46EF4360ED20(env, 3641, v291);
                                                    }
                                                    xs.j[60] = v328;
                                                    if (((int)(NativeSupport.raw(3643, v327))) != 0) {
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
                                                        v293 = NativeSupport.newString(stack);
                                                        v327 = v293.intern();
                                                        v295 = NewGlobalRef(v327);
                                                        v327 = sub_46EF4360ED20(env, 3643, v295);
                                                    }
                                                    xs.j[61] = v327;
                                                    if (((int)(NativeSupport.raw(3646, v326))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v297 = NativeSupport.newString(stack);
                                                        v326 = v297.intern();
                                                        v299 = NewGlobalRef(v326);
                                                        v326 = sub_46EF4360ED20(env, 3646, v299);
                                                    }
                                                    xs.j[62] = v326;
                                                    if (((int)(NativeSupport.raw(3647, v325))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v301 = NativeSupport.newString(stack);
                                                        v325 = v301.intern();
                                                        v303 = NewGlobalRef(v325);
                                                        v325 = sub_46EF4360ED20(env, 3647, v303);
                                                    }
                                                    xs.j[63] = v325;
                                                    if (((int)(NativeSupport.raw(3648, v324))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v305 = NativeSupport.newString(stack);
                                                        v324 = v305.intern();
                                                        v307 = NewGlobalRef(v324);
                                                        v324 = sub_46EF4360ED20(env, 3648, v307);
                                                    }
                                                    xs.j[64] = v324;
                                                    if (((int)(NativeSupport.raw(3649, v323))) != 0) {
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
                                                        v309 = NativeSupport.newString(&0x69000A00690017);
                                                        v323 = v309.intern();
                                                        v311 = NewGlobalRef(v323);
                                                        v323 = sub_46EF4360ED20(env, 3649, v311);
                                                    }
                                                    xs.j[65] = v323;
                                                    if (((int)(NativeSupport.raw(3650, v322))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v313 = NativeSupport.newString(stack);
                                                        v322 = v313.intern();
                                                        v315 = NewGlobalRef(v322);
                                                        v322 = sub_46EF4360ED20(env, 3650, v315);
                                                    }
                                                    xs.j[66] = v322;
                                                    if (((int)(NativeSupport.raw(3651, v321))) != 0) {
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
                                                        v317 = NativeSupport.newString(stack);
                                                        v321 = v317.intern();
                                                        v319 = NewGlobalRef(v321);
                                                        v321 = sub_46EF4360ED20(env, 3651, v319);
                                                    }
                                                    xs.j[67] = v321;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_230:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v377 = v73.intern();
                                    v75 = NewGlobalRef(v377);
                                    v377 = sub_46EF4360ED20(env, 3580, v75);
                                    if (xs.k != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_230;
                            }
                        }
                        // goto LABEL_230;
                    }
                }
                // goto LABEL_230;
            }
        }
        // goto LABEL_230;
    }

    // native EA: 0x46ef42bd6430  ((JJ)Ljava/lang/Class;)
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

        v53 = xs.a(arg0);
        v54 = v53;
        if (xs.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xs.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xs.j[0] == 0) || (v15 = xs.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xs.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xs.class == 0) {
            // goto LABEL_41;
        }
        if (xs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xs.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xs.class, xs.k);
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
        if (xs.class == 0) {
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
        if (xs.class == 0) {
            // goto LABEL_41;
        }
        if (xs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xs.class, xs.j);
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

    // native EA: 0x46ef42bd6c10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42bd7090  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xs.class == 0) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        v30 = xs.a(arg0);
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
                if (xs.class == 0) {
                    // goto LABEL_4;
                }
                if (xs.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xs.b(v30);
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

    // native EA: 0x46ef42bd7470  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xs.class == 0) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        v150 = xs.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xs.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xs.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xs.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xs.j[0] != 0) {
            v16 = xs.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xs.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xs.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xs.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xs.k[0] != 0) {
                        v150 = xs.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xs.k[0] != 0) {
                            v150 = xs.k[0].substring(v151);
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
                            if (xs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xs.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xs.b(v150);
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
                            if (xs.k[0] != 0) {
                                v150 = xs.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xs.k[0] != 0) {
                                    v150 = xs.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xs.k[0] != 0) {
                                        v150 = xs.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xs.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xs.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xs.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xs.j == 0) {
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
                                                if (xs.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xs.j[(int)v151] = v124;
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
                                                        if (xs.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xs.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xs.b(v150);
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
                                            if (xs.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xs.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(3591, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 3591, v94);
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
                                                if (((int)(NativeSupport.raw(3594, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 3594, v148);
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
                                            if (xs.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xs.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xs.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xs.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xs.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xs.b(&0x898D8186210D6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xs.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xs.class == 0) {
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
        v108 = xs.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xs.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xs.j[0].getKey();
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

    // native EA: 0x46ef42bd9450  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42bd9bd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xs.class == 0) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        v37 = xs.a(arg0);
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
                if (xs.class == 0) {
                    // goto LABEL_4;
                }
                if (xs.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xs.b(v37);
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

    // native EA: 0x46ef42bda030  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xs.class == 0) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        v315 = xs.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xs.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xs.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xs.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xs.j[0] == 0) || (v16 = xs.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xs.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xs.j[0] != 0) {
                v315 = xs.j[0].getKey();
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
        if (xs.class == 0) {
            // goto LABEL_4;
        }
        if (xs.b == 0) {
            // goto LABEL_4;
        }
        v315 = xs.b(v315);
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
                if (xs.class == 0) {
                    // goto LABEL_4;
                }
                if (xs.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xs.b(v315);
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
        if (xs.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xs.a == 0) {
                // goto LABEL_4;
            }
            v315 = xs.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (((int)(NativeSupport.raw(3607, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 3607, v105);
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
                v315 = xs.b(&0x898D8186210D6);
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
                            if (xs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xs.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xs.b(v315);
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
                        if (xs.j == 0) {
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
                        if (xs.j == 0) {
                            // goto LABEL_289;
                        }
                        xs.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(3610, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 3610, v172);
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
                        if (((int)(NativeSupport.raw(3612, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 3612, v197);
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
                        if (xs.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xs.j[0].getName();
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
                        if (xs.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xs.j[0].getName();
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
                                if (((int)(NativeSupport.raw(3615, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 3615, v223);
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
                        if (xs.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xs.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xs.b(&0x898D8186210D6);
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
            if (xs.class == 0) {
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

    // native EA: 0x46ef42bdd550  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 208)) > 0x2F) || (, !(_bittest64(&0x800000100001, (int)(v139 + 48))))) {
            if (((int)v139) != 82) {
                if (xs.class == 0) {
                    // goto LABEL_19;
                }
                if (xs.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (xs.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, xs.class, xs.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (xs.j == 0) {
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
                v139 = NativeSupport.raw(a1, xs.class, xs.j);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (xs.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, xs.class, xs.a, arg4);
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
                                    if (v139 == 253) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 170) {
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
        if (xs.class == 0) {
            // goto LABEL_19;
        }
        if (xs.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xs.class, xs.c, arg4);
        v20 = env;
        if (xs.j == 0) {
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
        v139 = NativeSupport.raw(a1, xs.class, xs.j);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (xs.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, xs.class, xs.a, arg4);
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
                            case 82:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 228:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 208:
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
        if (((int)(NativeSupport.raw(3625, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 3625, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(3626, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 3626, v111);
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
        if (((int)(NativeSupport.raw(3628, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 3628, v114);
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

    // native EA: 0x46ef42bdf370  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xs.a(arg0);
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

    // native EA: 0x46ef42bdf9f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xs.class == 0) {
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
        if (xs.class == 0) {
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
        if (((int)(NativeSupport.raw(3622, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 3622, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(3624, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 3624, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(3627, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 3627, v79);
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
            super.<init>(v86, xs.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42be0ba0  (()V)
    // lift confidence: low
    private static void _a98bcb5634f67e6fef8d1092c3d4d615() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v90;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v106;
            long v110;
            long v114;
            int v115;
            int v116;
            long v122;
            int v125;
            long v133;
            long v138;
            long v140;
            long v141;
            long v143;
            long v154;
            long v155;
            long v157;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            int v178;
            int v186;
            int v191;
            int v193;
            int v195;
            long v197;
            int v198;
            long v200;
            int v201;
            long v203;
            int v204;
            long v206;
            int v207;
            int v209;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v227;
            long v228;
            int v233;
            long v240;
            long v245;
            long v247;
            long v249;
            long v250;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v273;
            int v277;
            long v286;
            long v293;
            long v294;
            long v295;
            long v296;
            long v312;
            long v313;
            long v314;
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
            int v373;
            int v376;
            Object[] v377 = new Object[2];
            Object[] v379 = new Object[2];
            Object[] v381 = new Object[2];
            Object[] v383 = new Object[2];
            Object[] v384 = new Object[4];
            Object[] v386 = new Object[4];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[65];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v293 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v293 == 0) {
            // goto LABEL_317;
        }
        v293 = v293.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yy == 0) {
            // goto LABEL_4;
        }
        v293 = odd.yy(v293);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xs.class == 0) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        xs.a = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 68;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v293 = new Object[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (xs.j == 0) {
            // goto LABEL_4;
        }
        xs.j = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 68;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v293 = new String[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (xs.k == 0) {
            // goto LABEL_4;
        }
        xs.k = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        xs.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xs.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = xs.a ^ 0xD8E69302452;
        if (((int)(NativeSupport.raw(3642, v326))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v326 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v326);
            v24 = sub_46EF4360ED20(env, 3642, v44);
        }
        v293 = Cipher.getInstance(v24);
        v294 = (int)(((int)(v293 >>> 32)) >>> 32);
        v294 = 2;
        if (((int)(NativeSupport.raw(3644, v325))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v325 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v325);
            v29 = sub_46EF4360ED20(env, 3644, v47);
        }
        v295.m256i_i64[0] = v29;
        v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
        v295.m256i_i32[2] = 8;
        v33 = new byte[8];
        v295.m256i_i64[1] = v33;
        if (v33 != 0) {
            v295.m256i_i64[2] = v33;
            v295.m256i_i32[6] = 0;
            v35 = HIBYTE(xs.a);
            v296 = (int)(((int)(v35 >>> 32)) >>> 32);
            v314 = (byte)v35;
            v296 = (byte)v35;
            if ((v295.m256i_i32[6] >= v33.length) || (v295.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v296 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v52) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (0 >= 0xFF) {
                    v376 = *v295.m256i_i8;
                    *v295.m256i_i8 = v376;
                } else {
                    v49 = 0 + 1;
                }
                v295.m256i_i32[4] = ++v39;
                v295.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v295.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v59;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3645, v324))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v324 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v324);
                v64 = sub_46EF4360ED20(env, 3645, v79);
            }
            v294 = -1;
            if (((int)(NativeSupport.raw(3652, v323))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v323 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v323);
                v65 = sub_46EF4360ED20(env, 3652, v82);
            }
            v295.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v294 = v64.getBytes(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = v294;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v294 = v293.doFinal(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xs.class == 0) {
                // goto LABEL_4;
            }
            if (xs.a == 0) {
                // goto LABEL_4;
            }
            v294 = xs.a(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v294 == 0) {
                // goto LABEL_317;
            }
            v294 = v294.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (xs.class == 0) {
                // goto LABEL_4;
            }
            if (xs.b == 0) {
                // goto LABEL_4;
            }
            xs.b = v294;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v90 = new HashMap();
            if (v90 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v90 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xs.class == 0) {
                // goto LABEL_4;
            }
            if (xs.g == 0) {
                // goto LABEL_4;
            }
            xs.g = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(3653, v322))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v96 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v322 = v96.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v98 = NewGlobalRef(v322);
                v95 = sub_46EF4360ED20(env, 3653, v98);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v293 = Cipher.getInstance(v95);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v294 = (int)(((int)(v293 >>> 32)) >>> 32);
            v294 = 2;
            if (((int)(NativeSupport.raw(3655, v321))) != 0) {
            } else {
                __rdtsc();
                v104 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v321 = v104.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v106 = NewGlobalRef(v321);
                v103 = sub_46EF4360ED20(env, 3655, v106);
            }
            v295.m256i_i64[0] = v103;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i32[2] = 8;
            v110 = new byte[8];
            v295.m256i_i64[1] = v110;
            if (v110 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v110;
            v295.m256i_i32[6] = 0;
            v296 = __PAIR64__((int)(v35 >>> 32), v314);
            if ((v295.m256i_i32[6] >= v110.length) || (v295.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v110, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v122 = ((long)(v23 << 8)) >> 56;
                v296 = (int)(((int)(v122 >>> 32)) >>> 32);
                v296 = (byte)v122;
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v125 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v125) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (v76 >= 0xFF) {
                    v373 = *v295.m256i_i8;
                    *v295.m256i_i8 = v373;
                } else {
                    ++v116;
                }
                v295.m256i_i32[4] = ++v115;
                v295.m256i_i32[6] = 8;
                v114 = 8 + 8;
            } while (8 != 56);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v133 = new IvParameterSpec();
            v295.m256i_i64[1] = v133;
            if (v133 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v133;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v293 = 30;
            v138 = new long[30];
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v293 = 0;
            if (((int)(NativeSupport.raw(3657, v320))) != 0) {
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
                v141 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v320 = v141.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v143 = NewGlobalRef(v320);
                v140 = sub_46EF4360ED20(env, 3657, v143);
            }
            v293 = sub_46EF4360F510(env, v140);
            v294 = 0;
            v295.m256i_i32[0] = 8;
            // label LABEL_178:
            v312 = v293;
            v313 = 8;
            if (v140 == 0) {
                // goto LABEL_317;
            }
            v293 = v140.substring(v294);
            if (((int)(NativeSupport.raw(3662, v319))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v155 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v319 = v155.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v157 = NewGlobalRef(v319);
                v154 = sub_46EF4360ED20(env, 3662, v157);
            }
            if (v293 != 0) {
                v293 = v293.getBytes(v154);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v294 = 0;
                v295.m256i_i64[0] = v293;
                v295.m256i_i32[2] = 0;
                if (v293 != 0) {
                    if ((v295.m256i_i32[2] < v293.length) && (v295.m256i_i32[2] >= 0)) {
                        v161 = GetPrimitiveArrayCritical(v293, 0);
                        v295.m256i_i32[0] = *(v161 + v295.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v293, v161, 2);
                        v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                        v295.m256i_i64[1] = v293;
                        v295.m256i_i32[4] = 1;
                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                            v163 = GetPrimitiveArrayCritical(v293, 0);
                            v295.m256i_i32[2] = *(v163 + v295.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v293, v163, 2);
                            v295.m256i_i64[2] = 2;
                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                            v295.m256i_i64[1] = v293;
                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                v165 = GetPrimitiveArrayCritical(v293, 0);
                                v295.m256i_i32[2] = *(v165 + v295.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v293, v165, 2);
                                v295.m256i_i64[2] = 3;
                                v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                v295.m256i_i64[1] = v293;
                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                    v167 = GetPrimitiveArrayCritical(v293, 0);
                                    v295.m256i_i32[2] = *(v167 + v295.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v293, v167, 2);
                                    v295.m256i_i64[2] = 4;
                                    v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                    v295.m256i_i64[1] = v293;
                                    if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                        v169 = GetPrimitiveArrayCritical(v293, 0);
                                        v295.m256i_i32[2] = *(v169 + v295.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v293, v169, 2);
                                        v295.m256i_i64[2] = 5;
                                        v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                        v295.m256i_i64[1] = v293;
                                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                            v171 = GetPrimitiveArrayCritical(v293, 0);
                                            v295.m256i_i32[2] = *(v171 + v295.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v293, v171, 2);
                                            v295.m256i_i64[2] = 6;
                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                            v295.m256i_i64[1] = v293;
                                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                v173 = GetPrimitiveArrayCritical(v293, 0);
                                                v295.m256i_i32[2] = *(v173 + v295.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v293, v173, 2);
                                                v295.m256i_i64[2] = 7;
                                                v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                v295.m256i_i64[1] = v293;
                                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                    v175 = GetPrimitiveArrayCritical(v293, 0);
                                                    v295.m256i_i32[2] = *(v175 + v295.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v293, v175, 2);
                                                    v295.m256i_i64[0] = v295.m256i_u8[8];
                                                    v295.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                    v295.m256i_i64[0] = v295.m256i_i64[2];
                                                    v295.m256i_i32[2] = 8;
                                                    v177 = new byte[8];
                                                    v295.m256i_i64[1] = v177;
                                                    if (v177 != 0) {
                                                        v178 = 0 + 1;
                                                        while (1) {
                                                            v314 = v313;
                                                            v312 = v312;
                                                            v295.m256i_i64[2] = v177;
                                                            v295.m256i_i32[6] = 0;
                                                            v296 = (int)(SHIBYTE(v295.m256i_i64[1]));
                                                            v191 = jni_558(env);
                                                            if (v295.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v177, v295.m256i_u32[6], 1, v296, String.class);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v296 = (int)(SBYTE6(v295.m256i_i64[1]));
                                                            v193 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 2;
                                                            v296 = (int)(SBYTE5(v295.m256i_i64[1]));
                                                            v195 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 3;
                                                            v197 = (int)(v295.m256i_i64[1] >>> 32);
                                                            v197 = SBYTE4(v295.m256i_i64[1]);
                                                            v198 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v197);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 4;
                                                            v200 = v295.m256i_i64[1] >> 24;
                                                            v200 = SBYTE3(v295.m256i_i64[1]);
                                                            v201 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v201) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v200);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 5;
                                                            v203 = v295.m256i_i64[1] >> 16;
                                                            v203 = SBYTE2(v295.m256i_i64[1]);
                                                            v204 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v203);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 6;
                                                            v206 = v295.m256i_i64[1] >> 8;
                                                            v206 = SBYTE1(v295.m256i_i64[1]);
                                                            v207 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v207) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v206);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 7;
                                                            v296 = (int)(((int)(v295.m256i_i64[1] >>> 32)) >>> 32);
                                                            v296 = (byte)v295.m256i_i64[1];
                                                            v209 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v209) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v295.m256i_i64[1] = v295.m256i_i64[1].doFinal(v295.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v295.m256i_i32[4] = 0;
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v213 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[4] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[2] = *(v214 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v214, 2);
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u32[2]) << 56;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v215 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v216 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v216, 2);
                                                            v295.m256i_i64[3] = 2;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 48;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v217 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v218 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v218, 2);
                                                            v295.m256i_i64[3] = 3;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 40;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v219 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v220 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v220, 2);
                                                            v295.m256i_i64[3] = 4;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 32;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v221 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v222 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v222, 2);
                                                            v295.m256i_i64[3] = 5;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i32[4] << 24);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v223 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v224 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v224, 2);
                                                            v295.m256i_i64[3] = 6;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16] << 16;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v225 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v225) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v226 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v226, 2);
                                                            v295.m256i_i64[3] = 7;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i16[8] << 8);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v227 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v227) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v228 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v228, 2);
                                                            v295.m256i_i64[3] = 255;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16];
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v233 = 0 + 1;
                                                            }
                                                            if (v295.m256i_i32[2] != 0) {
                                                                if (v138 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v294) >= v138.length) || (((int)v294) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v294, 1, v295.m256i_i64[0], Cipher.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) < ((int)v312)) {
                                                                    if (v233 == 255) {
                                                                    } else {
                                                                        v273 = v233 + 1;
                                                                    }
                                                                    v294 = v314;
                                                                    v277 = v314 + 8;
                                                                    v295.m256i_i32[0] = v314 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(3664, v318))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v245 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v318 = v245.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v247 = NewGlobalRef(v318);
                                                                    v240 = sub_46EF4360ED20(env, 3664, v247);
                                                                }
                                                                v293 = sub_46EF4360F510(env, v240);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v293 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v240) >= v293.length) || (((int)v240) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v240, 1, v295.m256i_i64[0], String.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) >= ((int)v312)) {
                                                                    xs.d = v138;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        xs.f = v286;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v233 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v233;
                                                            }
                                                            // label LABEL_269:
                                                            v313 = 0;
                                                            v312 = v312;
                                                            v294 = v314;
                                                            v186 = v314 + 8;
                                                            v295.m256i_i32[0] = v186;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v140 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v140.substring(v294);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(3665, v317))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v250 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v317 = v250.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v252 = NewGlobalRef(v317);
                                                                v249 = sub_46EF4360ED20(env, 3665, v252);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v293.getBytes(v249);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v294 = v178;
                                                            v295.m256i_i64[0] = v293;
                                                            v295.m256i_i32[2] = 0;
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v295.m256i_i32[2] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[0] = *(v255 + v295.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v293, v255, 2);
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i32[4] = 1;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v257 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v257, 2);
                                                            v295.m256i_i64[2] = 2;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v259 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v259, 2);
                                                            v295.m256i_i64[2] = 3;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v261 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v261, 2);
                                                            v295.m256i_i64[2] = 4;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v263 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v263, 2);
                                                            v295.m256i_i64[2] = 5;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v265 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v265, 2);
                                                            v295.m256i_i64[2] = 6;
                                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v267 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v267, 2);
                                                            v295.m256i_i64[2] = 7;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                            v295.m256i_i64[1] = v293;
                                                            if ((v295.m256i_i32[4] >= v293.length) || (v295.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v269 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v269 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v269, 2);
                                                            *v295.m256i_i8 = v295.m256i_u8[8] | ((int)v295.m256i_u64[0]);
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            v295.m256i_i32[2] = 8;
                                                            v295.m256i_i64[1] = new byte[8];
                                                            v178 = v178 + 1;
                                                            if (v295.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
